package com.backend.memo.dto;

import lombok.Getter;

@Getter
public class CreateMemoRequest {
    private String title;
    private String content;
}
