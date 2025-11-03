package com.example.library_management_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management_System.entity.Author;
import com.example.library_management_System.entity.Book;
import com.example.library_management_System.service.AuthorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Author API", description = "CRUD operation on Author")
public class AuthorController {

	@Autowired
	private AuthorService authorService;
	
	@PostMapping("/authors")
	@Operation(summary = "Save Author")
	public Author createAuthor(@RequestBody Author author) {
		return authorService.saveAuthor(author);
	}
	
	@GetMapping("/author/{id}")
	@Operation(summary = "Get Author By ID")
	public Author getAuthor(@PathVariable long id) {
		return authorService.getAuthor(id);
	}
	
	@GetMapping("/authors")
	@Operation(summary = "Get All Authors")
	public List<Author> getAllAuthors(){
		return authorService.getAllAuthors();
	}
	
	@GetMapping("/authors/{id}")
	@Operation(summary = "Get All Book By Author ID")
	public List<Book> getAllBooks(@PathVariable long id){
		return authorService.getAllBooks(id);
	}
}
