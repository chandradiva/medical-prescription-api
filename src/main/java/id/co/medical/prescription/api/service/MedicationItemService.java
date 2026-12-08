package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.MedicationBatchRequestDto;
import id.co.medical.prescription.api.dto.request.MedicationItemRequestDto;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.MedicationBatchResponseDto;
import id.co.medical.prescription.api.dto.response.MedicationItemResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.model.MedicationBatch;
import id.co.medical.prescription.api.model.MedicationItem;
import id.co.medical.prescription.api.repository.MedicationBatchRepository;
import id.co.medical.prescription.api.repository.MedicationItemRepository;
import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.util.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicationItemService {

    private final MedicationBatchRepository medicationBatchRepo;
    private final MedicationItemRepository medicationItemRepo;

    public PaginatedResponseDto<MedicationItemResponseDto> getListPagination(PaginationRequestDto pageRequest, UUID pharmacyId, String keyword) {
        try {
            Sort.Direction direction = pageRequest.sortOrder().equals("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;

            Page<MedicationItemResponseDto> res = medicationItemRepo.getListPageable(
                            pharmacyId,
                            keyword.isEmpty() ? null : keyword.toLowerCase(),
                            PageRequest.of(
                                    pageRequest.page(),
                                    pageRequest.size(),
                                    Sort.by(direction, pageRequest.sortBy())
                            ))
                    .map(this::transform);

            return PaginatedResponseDto.of(
                    res.getContent(),
                    pageRequest.page(),
                    pageRequest.size(),
                    res.getTotalElements());
        } catch (Exception e) {
            log.error("Error on getListPagination(): {}", e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    public MedicationItemResponseDto save(MedicationItemRequestDto request, UserPrincipal principal) {
        UUID id = UUID.randomUUID();
        MedicationItem item = MedicationItem.builder()
                .id(id)
                .pharmacyId(request.getPharmacyId())
                .brandId(request.getBrandId())
                .unitId(request.getUnitId())
                .itemCode(request.getItemCode())
                .name(request.getName())
                .itemType(request.getItemType())
                .variant(request.getVariant())
                .category(request.getCategory())
                .warehouse(request.getWarehouse())
                .purchasePrice(request.getPurchasePrice())
                .sellPrice(request.getSellPrice())
                .minimumStock(request.getMinimumStock())
                .image(request.getImage())
                .status(Status.ACTIVE)
                .createdById(principal.getId())
                .createdDate(LocalDateTime.now())
                .build();

        MedicationItem savedItem = medicationItemRepo.save(item);

        if (!request.getBatches().isEmpty()) {
            LocalDateTime createdDate = LocalDateTime.now();
            List<MedicationBatch> batches = new ArrayList<>();

            for (MedicationBatchRequestDto obj : request.getBatches()) {
                batches.add(MedicationBatch.builder()
                        .id(UUID.randomUUID())
                        .medicationId(id)
                        .batchNo(obj.getBatchNo())
                        .expiryDate(obj.getExpiryDate())
                        .createdDate(createdDate)
                        .build());
            }

            if (!batches.isEmpty()) medicationBatchRepo.saveAll(batches);
        }

        return transform(savedItem);
    }

    public MedicationItemResponseDto update(MedicationItemRequestDto request, UserPrincipal principal) {
        MedicationItem item = findById(request.getId());
        if (item == null) return null;

        item.setBrandId(request.getBrandId());
        item.setUnitId(request.getUnitId());
        item.setName(request.getName());
        item.setItemType(request.getItemType());
        item.setVariant(request.getVariant());
        item.setCategory(request.getCategory());
        item.setWarehouse(request.getWarehouse());
        item.setPurchasePrice(request.getPurchasePrice());
        item.setSellPrice(request.getSellPrice());
        item.setMinimumStock(request.getMinimumStock());
        item.setImage(request.getImage());
        item.setUpdatedById(principal.getId());
        item.setUpdatedDate(LocalDateTime.now());

        MedicationItem updatedItem = medicationItemRepo.save(item);

        if (!request.getBatches().isEmpty()) {
            LocalDateTime createdDate = LocalDateTime.now();
            List<MedicationBatch> batches = new ArrayList<>();

            for (MedicationBatchRequestDto obj : request.getBatches()) {
                batches.add(MedicationBatch.builder()
                        .id(UUID.randomUUID())
                        .medicationId(request.getId())
                        .batchNo(obj.getBatchNo())
                        .expiryDate(obj.getExpiryDate())
                        .createdDate(createdDate)
                        .build());
            }

            if (!batches.isEmpty()) {
                medicationBatchRepo.deleteByMedicationId(request.getId());
                medicationBatchRepo.saveAll(batches);
            }
        }

        return transform(updatedItem);
    }

    public MedicationItemResponseDto getById(UUID id) {
        return transform(findById(id));
    }

    public void deleteById(UUID id, UserPrincipal principal) {
        MedicationItem item = findById(id);
        if (item == null) return;

        item.setStatus(Status.DELETED);
        item.setUpdatedDate(LocalDateTime.now());
        item.setUpdatedById(principal.getId());

        medicationItemRepo.save(item);
    }

    private MedicationItem findById(UUID id) {
        return medicationItemRepo.findById(id).orElse(null);
    }

    private MedicationItemResponseDto transform(MedicationItem item) {
        if (item == null) return null;
        MedicationItemResponseDto res = new MedicationItemResponseDto();

        BeanUtils.copyProperties(item, res);
        List<MedicationBatch> batches = medicationBatchRepo.findByMedicationId(item.getId());
        if (!batches.isEmpty()) {
            res.setBatches(batches.stream()
                    .map(this::transformBatch)
                    .collect(Collectors.toList()));
        }

        return res;
    }

    private MedicationBatchResponseDto transformBatch(MedicationBatch batch) {
        if (batch == null) return null;
        MedicationBatchResponseDto res = new MedicationBatchResponseDto();

        BeanUtils.copyProperties(batch, res);

        return res;
    }
}
