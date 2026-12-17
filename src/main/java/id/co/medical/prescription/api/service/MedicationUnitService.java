package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.MedicationUnitRequestDto;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.MedicationUnitResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.model.MedicationUnit;
import id.co.medical.prescription.api.repository.MedicationUnitRepository;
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
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicationUnitService {

    private final MedicationUnitRepository medicationUnitRepo;

    public PaginatedResponseDto<MedicationUnitResponseDto> getListPagination(PaginationRequestDto pageRequest, UUID pharmacyId, String keyword) {
        try {
            Sort.Direction direction = pageRequest.sortOrder().equals("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;

            Page<MedicationUnitResponseDto> res = medicationUnitRepo.getListPageable(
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
                    pageRequest.page(),
                    res.getTotalElements());
        } catch (Exception e) {
            log.error("Error on getListPagination(): {}", e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    public MedicationUnitResponseDto save(MedicationUnitRequestDto request, UserPrincipal principal) {
        UUID id = UUID.randomUUID();
        MedicationUnit unit = MedicationUnit.builder()
                .id(id)
                .pharmacyId(request.getPharmacyId())
                .code(request.getCode())
                .description(request.getDescription())
                .status(Status.ACTIVE)
                .createdDate(LocalDateTime.now())
                .createdById(principal.getId())
                .build();

        return transform(medicationUnitRepo.save(unit));
    }

    public MedicationUnitResponseDto update(MedicationUnitRequestDto request, UserPrincipal principal) {
        MedicationUnit unit = findById(request.getId());
        if (unit == null) return null;

        unit.setCode(request.getCode());
        unit.setDescription(request.getDescription());
        unit.setUpdatedDate(LocalDateTime.now());
        unit.setUpdatedById(principal.getId());

        return transform(medicationUnitRepo.save(unit));
    }

    public MedicationUnitResponseDto getById(UUID id) {
        return transform(findById(id));
    }

    public void deleteById(UUID id, UserPrincipal principal) {
        MedicationUnit unit = findById(id);
        if (unit == null) return;

        unit.setStatus(Status.DELETED);
        unit.setUpdatedDate(LocalDateTime.now());
        unit.setUpdatedById(principal.getId());

        medicationUnitRepo.save(unit);
    }

    public List<MedicationUnitResponseDto> getList(UUID pharmacyId) {
        List<MedicationUnit> units = medicationUnitRepo.getListActive(pharmacyId);
        if (units.isEmpty()) return null;

        return units.stream()
                .map(this::transform)
                .collect(Collectors.toList());
    }

    private MedicationUnit findById(UUID id) {
        return medicationUnitRepo.findById(id).orElse(null);
    }

    private MedicationUnitResponseDto transform(MedicationUnit medicationUnit) {
        if (medicationUnit == null) return null;
        MedicationUnitResponseDto res = new MedicationUnitResponseDto();

        BeanUtils.copyProperties(medicationUnit, res);

        return res;
    }
}
