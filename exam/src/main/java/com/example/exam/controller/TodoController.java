package com.example.exam.controller;


import com.example.exam.dto.CreateTodoRequest;
import com.example.exam.dto.TodoResponse;
import com.example.exam.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/todos")
public class TodoController {
    private final TodoService todoService;

    @PostMapping
    public TodoResponse create(@RequestBody CreateTodoRequest request){
        return  todoService.create(request);
    }

    @GetMapping
    public List<TodoResponse> findAll(){
        return todoService.findAll();
    }
}
