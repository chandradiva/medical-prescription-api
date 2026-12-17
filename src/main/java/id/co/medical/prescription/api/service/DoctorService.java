package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.DoctorRequestDto;
import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.response.DoctorResponseDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.model.Doctor;
import id.co.medical.prescription.api.repository.DoctorRepository;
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
public class DoctorService {

    private final DoctorRepository doctorRepo;

    public PaginatedResponseDto<DoctorResponseDto> getListPagination(PaginationRequestDto pageRequest, UUID pharmacyId, String keyword) {
        try {
            Sort.Direction direction = pageRequest.sortOrder().equals("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;

            Page<DoctorResponseDto> res = doctorRepo.getListPageable(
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

    public DoctorResponseDto save(DoctorRequestDto request, UserPrincipal principal) {
        UUID id = UUID.randomUUID();
        Doctor doctor = Doctor.builder()
                .id(id)
                .pharmacyId(request.getPharmacyId())
                .sipNo(request.getSipNo())
                .code(request.getCode())
                .name(request.getName())
                .address(request.getAddress())
                .email(request.getEmail())
                .phoneNo(request.getPhoneNo())
                .whatsappNo(request.getWhatsappNo())
                .remarks(request.getRemarks())
                .status(Status.ACTIVE)
                .createdDate(LocalDateTime.now())
                .createdById(principal.getId())
                .build();

        return transform(doctorRepo.save(doctor));
    }

    public DoctorResponseDto update(DoctorRequestDto request, UserPrincipal principal) {
        Doctor doctor = findById(request.getId());
        if (doctor == null) return null;

        doctor.setSipNo(request.getSipNo());
        doctor.setCode(request.getCode());
        doctor.setName(request.getName());
        doctor.setAddress(request.getAddress());
        doctor.setEmail(request.getEmail());
        doctor.setPhoneNo(request.getPhoneNo());
        doctor.setWhatsappNo(request.getWhatsappNo());
        doctor.setRemarks(request.getRemarks());
        doctor.setUpdatedDate(LocalDateTime.now());
        doctor.setUpdatedById(principal.getId());

        return transform(doctorRepo.save(doctor));
    }

    public DoctorResponseDto getById(UUID id) {
        return transform(findById(id));
    }

    public void deleteById(UUID id, UserPrincipal principal) {
        Doctor doctor = findById(id);
        if (doctor == null) return;

        doctor.setStatus(Status.DELETED);
        doctor.setUpdatedDate(LocalDateTime.now());
        doctor.setUpdatedById(principal.getId());

        doctorRepo.save(doctor);
    }

    public List<DoctorResponseDto> getList(UUID pharmacyId) {
        List<Doctor> doctors = doctorRepo.getListActive(pharmacyId);
        if (doctors.isEmpty()) return null;

        return doctors.stream()
                .map(this::transform)
                .collect(Collectors.toList());
    }

    private Doctor findById(UUID id) {
        return doctorRepo.findById(id).orElse(null);
    }

    private DoctorResponseDto transform(Doctor doctor) {
        if (doctor == null) return null;
        DoctorResponseDto res = new DoctorResponseDto();

        BeanUtils.copyProperties(doctor, res);

        return res;
    }

}
