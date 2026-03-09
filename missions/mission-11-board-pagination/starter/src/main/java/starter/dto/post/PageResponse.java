package starter.dto.post;

import java.util.List;

public record PageResponse(List<PostResponse> content, int page, int size, long totalElements, int totalPages, boolean hasNext) {
}
