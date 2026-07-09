package com.backend.memo.dto;

import lombok.Getter;

@Getter
public class UpdateMemoResponse {
    private Long id;
    private String title;
    private String content;

    public UpdateMemoResponse(Long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }
}
