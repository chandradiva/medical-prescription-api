package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.BrandRequestDto;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.BrandResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.model.Brand;
import id.co.medical.prescription.api.repository.BrandRepository;
import id.co.medical.prescription.api.util.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BrandService {

    private final BrandRepository brandRepo;

    public PaginatedResponseDto<BrandResponseDto> getListPagination(PaginationRequestDto pageRequest, UUID pharmacyId, String keyword) {
        try {
            Sort.Direction direction = pageRequest.sortOrder().equals("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;

            Page<BrandResponseDto> res = brandRepo.getListPageable(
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

    public BrandResponseDto save(BrandRequestDto request) {
        UUID id = UUID.randomUUID();
        Brand brand = Brand.builder()
                .id(id)
                .pharmacyId(request.getPharmacyId())
                .code(request.getCode())
                .name(request.getName())
                .status(Status.ACTIVE)
                .createdDate(LocalDateTime.now())
                .createdById(null)
                .build();

        return transform(brandRepo.save(brand));
    }

    public BrandResponseDto update(BrandRequestDto request) {
        Brand brand = findById(request.getId());
        if (brand == null) return null;

        brand.setCode(request.getCode());
        brand.setName(request.getName());
        brand.setUpdatedDate(LocalDateTime.now());
        brand.setUpdatedById(null);

        return transform(brandRepo.save(brand));
    }

    public BrandResponseDto getById(UUID id) {
        return transform(findById(id));
    }

    public void deleteById(UUID id) {
        Brand brand = findById(id);
        if (brand == null) return;

        brand.setStatus(Status.DELETED);
        brand.setUpdatedDate(LocalDateTime.now());
        brand.setUpdatedById(null);

        brandRepo.save(brand);
    }

    private Brand findById(UUID id) {
        return brandRepo.findById(id).orElse(null);
    }

    public BrandResponseDto transform(Brand brand) {
        BrandResponseDto res = new BrandResponseDto();

        BeanUtils.copyProperties(brand, res);

        return res;
    }

}
