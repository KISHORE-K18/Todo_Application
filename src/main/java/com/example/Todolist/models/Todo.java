package com.example.Todolist.models;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;

import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.NotBlank;
import org.hibernate.validator.constraints.NotEmpty;
import lombok.*;

@Entity
@Data
//@Getter ->this will internally create getter for this class elements
//@Setter->this will internally create setter for this class elements
//@NoArgsContructor->no argument constructor @AllArgsConstructor->this will create a constructor with all arguments
public class Todo {
    @Id
    @GeneratedValue
    Long id;

    
    String title;
     Boolean iscompleted;
//    @NotEmpty
//    //@Size()//checking the size the feild length
//    String description;

//    @Email //to valid email
//    String email;


}
