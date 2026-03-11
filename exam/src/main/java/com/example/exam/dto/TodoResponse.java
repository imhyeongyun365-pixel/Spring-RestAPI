package com.example.exam.dto;

import com.example.exam.domain.Todo;
import lombok.Getter;

@Getter

public class TodoResponse {
    private Long id;
    private String title;
    private String content;
    private boolean completed;

    public TodoResponse(Todo todo) {
        this.id = todo.getId();
        this.title = todo.getTitle();
        this.content = todo.getContent();
        this.completed = todo.isCompleted();
    }
}
