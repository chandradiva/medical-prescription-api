package id.co.medical.prescription.api.service;

import id.co.medical.prescription.api.dto.response.LovResponseDto;
import id.co.medical.prescription.api.model.Lov;
import id.co.medical.prescription.api.repository.LovRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class LovService {

    private final LovRepository lovRepo;

    public List<LovResponseDto> getListByCategory(String category) {
        List<Lov> lovs = lovRepo.findByCategory(category);
        if (lovs.isEmpty()) return null;

        return lovs.stream()
                .map(this::transform)
                .collect(Collectors.toList());
    }

    public LovResponseDto getById(UUID id) {
        return transform(lovRepo.findById(id).orElse(null));
    }

    public LovResponseDto getByCategoryAndKey(String category, String key) {
        return transform(lovRepo.findByCategoryAndKey(category, key).orElse(null));
    }

    private LovResponseDto transform(Lov lov) {
        if (lov == null) return null;
        LovResponseDto res = new LovResponseDto();

        BeanUtils.copyProperties(lov, res);

        return res;
    }

}
