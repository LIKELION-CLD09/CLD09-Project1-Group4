package com.likelion.project1.dto;

import org.springframework.data.domain.Page;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;

@Getter
public class PageResponseMonthly<T> {
    private final String month;
    private final List<T> content;
    private final int page;
    private final int size;
    private final long totalElements;
    private final int totalPages;

    public <E> PageResponseMonthly(LocalDateTime date, Page<E> source, Function<E, T> mapper) {
        this.month = date.format(DateTimeFormatter.ofPattern("yyyy-MM"));
        this.content = source.getContent().stream().map(mapper).toList();
        this.page = source.getNumber();
        this.size = source.getSize();
        this.totalElements = source.getTotalElements();
        this.totalPages = source.getTotalPages();
    }
}
