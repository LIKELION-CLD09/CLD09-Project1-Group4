package com.likelion.project1.dto;

import org.springframework.data.domain.Page;
import lombok.Getter;
import java.util.List;
import com.likelion.project1.common.Category;
import java.util.function.Function;

@Getter
public class PageResponseCategory<T> {
    private final Category category;
    private final List<T> content;
    private final int page;
    private final int size;
    private final long totalElements;
    private final int totalPages;

    public <E> PageResponseCategory(Category category, Page<E> source, Function<E, T> mapper) {
        this.category = category;
        this.content = source.getContent().stream().map(mapper).toList();
        this.page = source.getNumber();
        this.size = source.getSize();
        this.totalElements = source.getTotalElements();
        this.totalPages = source.getTotalPages();
    }
}
