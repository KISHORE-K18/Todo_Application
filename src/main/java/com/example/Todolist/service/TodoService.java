package com.example.Todolist.service;

import com.example.Todolist.Repository.TodoRepository;
import com.example.Todolist.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo createTodo(Todo todo)
    {
        return todoRepository.save(todo);//if it is in the db it will replace it else create new todoo
    }
    public Page<Todo> getalltodopages(int page, int size)
    {
        //page->total no of pages size->each page how many should be listed
        Pageable pageable = PageRequest.of(page, size);
        return  todoRepository.findAll(pageable);
    }
    public Todo getTodoById(Long id)
    {
        return todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo not found"));
    }

    public List<Todo> alltodo()
    {
        return todoRepository.findAll();
    }

    public Todo update(Todo todo)
    {
        return todoRepository.save(todo);//if it is in the db it will replace it else create new todoo
    }

    public void deleteTodobyId(Long id)
    {
        todoRepository.delete(getTodoById(id));
    }


    public void deleteTodo(Todo todo)
    {
        todoRepository.delete(todo);
    }
}
