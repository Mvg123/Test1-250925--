package com.du.test1.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Test1 {
    private Long id;
    private String title;
    private String writer;
    private LocalDateTime watchedDate;
    private int rating;
    private String reviewText;
    private int viewCount;
}
