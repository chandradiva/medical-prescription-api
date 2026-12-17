package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.PaginationRequestDto;
import id.co.medical.prescription.api.dto.request.PatientPrescriptionRequestDto;
import id.co.medical.prescription.api.dto.request.PatientRegistrationRequestDto;
import id.co.medical.prescription.api.dto.response.PaginatedResponseDto;
import id.co.medical.prescription.api.dto.response.PatientPrescriptionResponseDto;
import id.co.medical.prescription.api.dto.response.PatientRegistrationResponseDto;
import id.co.medical.prescription.api.model.PatientPrescription;
import id.co.medical.prescription.api.model.PatientRegistration;
import id.co.medical.prescription.api.repository.PatientPrescriptionRepository;
import id.co.medical.prescription.api.repository.PatientRegistrationRepository;
import id.co.medical.prescription.api.security.UserPrincipal;
import id.co.medical.prescription.api.util.PrescriptionStatus;
import id.co.medical.prescription.api.util.RegistrationStatus;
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
public class PatientRegistrationService {

    private final PatientRegistrationRepository patientRegistrationRepo;
    private final PatientPrescriptionRepository patientPrescriptionRepo;

    public PaginatedResponseDto<PatientRegistrationResponseDto> getListPagination(
            PaginationRequestDto pageRequest,
            UUID pharmacyId,
            String keyword,
            UUID doctorId,
            UUID patientId
    ) {
        try {
            Sort.Direction direction = pageRequest.sortOrder().equals("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;

            Page<PatientRegistrationResponseDto> res = patientRegistrationRepo.getListPageable(
                            pharmacyId,
                            keyword.isEmpty() ? null : keyword.toLowerCase(),
                            doctorId,
                            patientId,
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

    public PatientRegistrationResponseDto save(PatientRegistrationRequestDto request, UserPrincipal principal) {
        UUID id = UUID.randomUUID();
        PatientRegistration registration = PatientRegistration.builder()
                .id(id)
                .pharmacyId(request.getPharmacyId())
                .doctorId(request.getDoctorId())
                .patientId(request.getPatientId())
                .registrationNo(request.getRegistrationNo())
                .registrationType(request.getRegistrationType())
                .prescriptionInfo(request.getPrescriptionInfo())
                .medicationTotalQty(request.getMedicationTotalQty())
                .remarks(request.getRemarks())
                .registrationFee(request.getRegistrationFee())
                .paymentType(request.getPaymentType())
                .paymentAmount(request.getPaymentAmount())
                .registrationStatus(RegistrationStatus.POSTED)
                .prescriptionStatus(PrescriptionStatus.NOT_YET_PROCESSED)
                .patientInfo(request.getPatientInfo())
                .status(Status.ACTIVE)
                .createdById(principal.getId())
                .createdDate(LocalDateTime.now())
                .build();

        PatientRegistration savedRegistration = patientRegistrationRepo.save(registration);
        if (!request.getPrescriptions().isEmpty()) {
            List<PatientPrescription> prescriptions = new ArrayList<>();
            for (PatientPrescriptionRequestDto obj : request.getPrescriptions()) {
                prescriptions.add(PatientPrescription.builder()
                                .id(UUID.randomUUID())
                                .registrationId(id)
                                .medicationId(obj.getMedicationId())
                                .qty(obj.getQty())
                                .total(obj.getTotal())
                                .signaPerDay(obj.getSignaPerDay())
                                .dosePerUnit(obj.getDosePerUnit())
                                .dosageInstruction(obj.getDosageInstruction())
                        .build());
            }

            if (!prescriptions.isEmpty()) patientPrescriptionRepo.saveAll(prescriptions);
        }

        return transform(savedRegistration);
    }

    private PatientRegistrationResponseDto transform(PatientRegistration registration) {
        if (registration == null) return null;
        PatientRegistrationResponseDto res = new PatientRegistrationResponseDto();

        BeanUtils.copyProperties(registration, res);
        List<PatientPrescription> prescriptions = patientPrescriptionRepo.findByRegistrationId(registration.getId());
        if (!prescriptions.isEmpty()) {
            res.setPrescriptions(prescriptions.stream()
                    .map(this::transformPrescription)
                    .collect(Collectors.toList()));
        }

        return res;
    }

    private PatientPrescriptionResponseDto transformPrescription(PatientPrescription prescription) {
        if (prescription == null) return null;
        PatientPrescriptionResponseDto res = new PatientPrescriptionResponseDto();

        BeanUtils.copyProperties(prescription, res);

        return res;
    }

}
