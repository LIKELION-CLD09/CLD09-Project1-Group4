package com.likelion.project1.dto;

import org.springframework.data.domain.Page;
import lombok.Getter;
import java.util.List;
import java.util.function.Function;

@Getter
public class PageResponse<T> {
    private final List<T> content;
    private final int page;
    private final int size;
    private final long totalElements;
    private final int totalPages;

    public <E> PageResponse(Page<E> source, Function<E, T> mapper) {
        this.content = source.getContent().stream().map(mapper).toList();
        this.page = source.getNumber();
        this.size = source.getSize();
        this.totalElements = source.getTotalElements();
        this.totalPages = source.getTotalPages();
    }
}
