package com.example.todo.Service;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.todo.TodoRepository.TodoRepository;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    @Override
    public TodoModel postTodo(TodoRequest request) {
        TodoModel todo = new TodoModel();
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed());
        return todoRepository.save(todo);
    }

    @Override
    public List<TodoModel> getAllTodo() {
        return todoRepository.findAll();
    }

    @Override
    public TodoModel getTodoById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                     "Todo not found"));    
                    }
    @Override
    public TodoModel updateTodo(Long id, TodoRequest request) {
        TodoModel todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                     "Todo not found"));
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed());
        return todoRepository.save(todo);
    }

    @CacheEvict(
        cacheNames = "deleteTodobyId", 
        key = "#p0")

    @Override
    public void deleteTodo(Long id) {
        TodoModel todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                     "Todo not found"));
        todoRepository.delete(todo);
    }


    @Override
    public Page<TodoModel> pagination(Pageable pageable){
        return todoRepository.findAll(pageable);
    }

}



