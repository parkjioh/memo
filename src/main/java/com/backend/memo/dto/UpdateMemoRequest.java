package com.backend.memo.dto;

import lombok.Getter;

@Getter
public class UpdateMemoRequest {
    private String title;
    private String content;
}
