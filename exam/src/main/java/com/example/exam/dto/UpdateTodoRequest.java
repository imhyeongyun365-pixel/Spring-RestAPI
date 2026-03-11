package com.example.exam.dto;

import lombok.Getter;

@Getter
public class UpdateTodoRequest {
    private String title;
    private String content;
    private boolean completed;
}
