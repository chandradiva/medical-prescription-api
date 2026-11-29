package id.co.medical.prescription.api.dto.request;

public record PaginationRequestDto(
        int page,
        int size,
        String sortBy,
        String sortOrder
) {

    public static PaginationRequestDto defaults() {
        return new PaginationRequestDto(0, 10, "id", "ASC");
    }

    public PaginationRequestDto(String sortBy, String sortOrder) {
        this(0, 10, sortBy, sortOrder);
    }

}
