package id.co.medical.prescription.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaginatedResponseDto<T> {

    private List<T> entries;
    private PaginationInfoResponseDto paginationInfo;

    public static <T> PaginatedResponseDto<T> of(List<T> entries, int page, int size, long totalElements) {
        int totalPages = (int) Math.ceil((double) totalElements / size);

        return PaginatedResponseDto.<T>builder()
                .entries(entries)
                .paginationInfo(PaginationInfoResponseDto.builder()
                        .page(page)
                        .size(size)
                        .totalElements(totalElements)
                        .totalPages(totalPages)
                        .hasNext(page < totalPages - 1)
                        .hasPrevious(page > 0)
                        .build())
                .build();
    }

}
