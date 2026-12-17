package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.response.ActivityLogResponseDto;
import id.co.medical.prescription.api.model.ActivityLog;
import id.co.medical.prescription.api.repository.ActivityLogRepository;
import id.co.medical.prescription.api.util.ActionName;
import id.co.medical.prescription.api.util.ModuleName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityLogService {

    private final ActivityLogRepository activityLogRepo;

    public void insertLog(
            UUID pharmacyId,
            ActionName actionName,
            ModuleName moduleName,
            UUID moduleId,
            String moduleNo,
            String activityBody,
            UUID userId
    ) {
        UUID id = UUID.randomUUID();
        ActivityLog log = ActivityLog.builder()
                .id(id)
                .pharmacyId(pharmacyId)
                .actionName(actionName)
                .moduleName(moduleName)
                .moduleId(moduleId)
                .moduleNo(moduleNo)
                .activity("")
                .activityBody(activityBody)
                .activityById(userId)
                .createdDate(LocalDateTime.now())
                .build();

        activityLogRepo.save(log);
    }

    public List<ActivityLogResponseDto> getListByModuleId(UUID pharmacyId, UUID moduleId) {
        List<ActivityLog> logs = activityLogRepo.getListByModuleId(pharmacyId, moduleId);
        if (logs.isEmpty()) return null;

        return logs.stream()
                .map(this::transform)
                .collect(Collectors.toList());
    }

    private ActivityLogResponseDto transform(ActivityLog log) {
        if (log == null) return null;
        ActivityLogResponseDto res = new ActivityLogResponseDto();

        BeanUtils.copyProperties(log, res);

        return res;
    }

}
