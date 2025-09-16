package com.example.Todolist.Controller;

import com.example.Todolist.service.TodoService;
import com.example.Todolist.models.Todo;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TodoController {
    @Autowired
    TodoService todoService;
    @GetMapping("/simple")
    public String simple() {
        return "Hello World";
    }
    @GetMapping("/getid/{id}")
    public ResponseEntity<Todo> getuser(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(todoService.getTodoById(id), HttpStatus.OK);
        }
        catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/alltodo")
    public ResponseEntity<List<Todo>> getAllTodo()
    {
        return new ResponseEntity<>(todoService.alltodo(),HttpStatus.OK);
    }
    @PostMapping("/createuser")
    public ResponseEntity<Todo> createUser( @RequestBody Todo todo) {

        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Todo>> getallpages(@RequestParam int page, @RequestParam int size)
    {
        return new ResponseEntity<>(todoService.getalltodopages(page,size),HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<Todo> updateUser(@RequestBody Todo todo) {

        return new ResponseEntity<>(todoService.update(todo), HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    void deleteUser(@PathVariable Long id) {
        todoService.deleteTodobyId(id);
    }
}
