package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.request.UserDataRequestDto;
import id.co.medical.prescription.api.model.UserData;
import id.co.medical.prescription.api.repository.UserDataRepository;
import id.co.medical.prescription.api.util.CommonCons;
import id.co.medical.prescription.api.util.CommonUtil;
import id.co.medical.prescription.api.util.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserDataService {

    private final PasswordEncoder encoder;
    private final UserDataRepository userDataRepo;

    public void register(UserDataRequestDto request) {
        UUID id = UUID.randomUUID();
        String encodedPassword = encoder.encode(request.plainPassword());

        UserData user = UserData.builder()
                .id(id)
                .pharmacyId(CommonCons.PHARMACY_ID)
                .roleId(request.roleId())
                .username(request.username())
                .email(request.email())
                .password(encodedPassword)
                .firstName(request.firstName())
                .lastName(request.lastName())
                .isGlobalUser(request.isGlobalUser())
                .phoneNumber(CommonUtil.normalizePhone(request.phoneNumber()))
                .createdDate(LocalDateTime.now())
                .createdById(null)
                .status(Status.ACTIVE)
                .build();

        userDataRepo.save(user);
    }
}
