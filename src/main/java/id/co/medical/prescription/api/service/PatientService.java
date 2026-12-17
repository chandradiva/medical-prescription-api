package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.request.PatientRequestDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.dto.response.PatientResponseDto;
import id.co.medical.prescription.api.model.Patient;
import id.co.medical.prescription.api.repository.PatientRepository;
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
public class PatientService {

    private final PatientRepository patientRepo;

    public PaginatedResponseDto<PatientResponseDto> getListPagination(PaginationRequestDto pageRequest, UUID pharmacyId, String keyword) {
        try {
            Sort.Direction direction = pageRequest.sortOrder().equals("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;

            Page<PatientResponseDto> res = patientRepo.getListPageable(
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

    public PatientResponseDto save(PatientRequestDto request, UserPrincipal principal) {
        UUID id = UUID.randomUUID();
        Patient patient = Patient.builder()
                .id(id)
                .pharmacyId(request.getPharmacyId())
                .medicalRecordNo(request.getMedicalRecordNo())
                .nik(request.getNik())
                .fullName(request.getFullName())
                .gender(request.getGender())
                .pob(request.getPob())
                .dob(request.getDob())
                .phoneNo(request.getPhoneNo())
                .address(request.getAddress())
                .remarks(request.getRemarks())
                .status(Status.ACTIVE)
                .createdDate(LocalDateTime.now())
                .createdById(principal.getId())
                .build();

        return transform(patientRepo.save(patient));
    }

    public PatientResponseDto update(PatientRequestDto request, UserPrincipal principal) {
        Patient patient = findById(request.getId());
        if (patient == null) return null;

        patient.setMedicalRecordNo(request.getMedicalRecordNo());
        patient.setNik(request.getNik());
        patient.setFullName(request.getFullName());
        patient.setGender(request.getGender());
        patient.setPob(request.getPob());
        patient.setDob(request.getDob());
        patient.setPhoneNo(request.getPhoneNo());
        patient.setAddress(request.getAddress());
        patient.setRemarks(request.getRemarks());
        patient.setUpdatedDate(LocalDateTime.now());
        patient.setUpdatedById(principal.getId());

        return transform(patientRepo.save(patient));
    }

    public PatientResponseDto getById(UUID id) {
        return transform(findById(id));
    }

    public void deleteById(UUID id, UserPrincipal principal) {
        Patient patient = findById(id);
        if (patient == null) return;

        patient.setStatus(Status.DELETED);
        patient.setUpdatedDate(LocalDateTime.now());
        patient.setUpdatedById(principal.getId());

        patientRepo.save(patient);
    }

    public List<PatientResponseDto> getList(UUID pharmacyId) {
        List<Patient> patients = patientRepo.getListActive(pharmacyId);
        if (patients.isEmpty()) return null;

        return patients.stream()
                .map(this::transform)
                .collect(Collectors.toList());
    }

    private Patient findById(UUID id) {
        return patientRepo.findById(id).orElse(null);
    }

    private PatientResponseDto transform(Patient patient) {
        if (patient == null) return null;
        PatientResponseDto res = new PatientResponseDto();

        BeanUtils.copyProperties(patient, res);

        return res;
    }

}
