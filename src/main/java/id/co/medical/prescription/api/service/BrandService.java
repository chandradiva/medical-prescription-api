package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.BrandRequestDto;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.BrandResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.model.Brand;
import id.co.medical.prescription.api.repository.BrandRepository;
import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.util.CommonCons;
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

    public BrandResponseDto save(BrandRequestDto request, UserPrincipal principal) {
        UUID id = UUID.randomUUID();
        Brand brand = Brand.builder()
                .id(id)
                .pharmacyId(request.getPharmacyId())
                .code(request.getCode())
                .name(request.getName())
                .status(Status.ACTIVE)
                .createdDate(LocalDateTime.now())
                .createdById(principal.getId())
                .build();

        return transform(brandRepo.save(brand));
    }

    public BrandResponseDto update(BrandRequestDto request, UserPrincipal principal) {
        Brand brand = findById(request.getId());
        if (brand == null) return null;

        brand.setCode(request.getCode());
        brand.setName(request.getName());
        brand.setUpdatedDate(LocalDateTime.now());
        brand.setUpdatedById(principal.getId());

        return transform(brandRepo.save(brand));
    }

    public BrandResponseDto getById(UUID id) {
        return transform(findById(id));
    }

    public void deleteById(UUID id, UserPrincipal principal) {
        Brand brand = findById(id);
        if (brand == null) return;

        brand.setStatus(Status.DELETED);
        brand.setUpdatedDate(LocalDateTime.now());
        brand.setUpdatedById(principal.getId());

        brandRepo.save(brand);
    }

    public List<BrandResponseDto> getList(UUID pharmacyId) {
        List<Brand> brands = brandRepo.getListActiveBrand(pharmacyId);
        if (brands.isEmpty()) return null;

        return brands.stream()
                .map(this::transform)
                .collect(Collectors.toList());
    }

    private Brand findById(UUID id) {
        return brandRepo.findById(id).orElse(null);
    }

    private BrandResponseDto transform(Brand brand) {
        if (brand == null) return null;
        BrandResponseDto res = new BrandResponseDto();

        BeanUtils.copyProperties(brand, res);

        return res;
    }

}
