package com.example.library_management_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management_System.entity.Author;
import com.example.library_management_System.entity.Book;
import com.example.library_management_System.entity.Category;
import com.example.library_management_System.entity.User;
import com.example.library_management_System.service.AuthorService;
import com.example.library_management_System.service.BookService;
import com.example.library_management_System.service.CategoryService;
import com.example.library_management_System.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Book API", description = "CRUD operation on Book")
public class BookController {

	@Autowired
	private BookService bookService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private AuthorService authorService;
	
	@Autowired
	private CategoryService categoryService;
	
	@PostMapping("/books/{authorId}/{categoryId}")
	@Operation(summary = "Save Book")
	public Book createBook(@RequestBody Book book, @PathVariable long authorId, @PathVariable long categoryId) {
		
		Author author =authorService.getAuthor(authorId);
		if(author!=null)
			book.setAuthor(author);
		Category category = categoryService.getCategory(categoryId);
		if(category!=null)
			book.addCategory(category);
		return bookService.saveBook(book);
	}
	
	@GetMapping("/books")
	@Operation(summary = "Get All Books")
	public List<Book> getAllBooks(){
		return bookService.getAllBooks();
	}
	
	@GetMapping("/books/{id}")
	@Operation(summary = "Get Book By ID")
	public Book getBookById(@PathVariable long id) {
		return bookService.getBookById(id);
	}
	
	@PutMapping("/books/{bookId}/borrow/{userId}")
	@Operation(summary = "Borrow Book")
	public Book borrowBook(@PathVariable long bookId,@PathVariable long userId) {
		Book book = bookService.getBookById(bookId);
		User user = userService.getUserById(userId);
		
		book.setBorrowedBy(user);
		book.setIsAvailable(false);
		
		user.setBorrowedBooks(book);
		
		return bookService.saveBook(book);
	}
	
	@PutMapping("/books/{bookId}/return")
	@Operation(summary = "Return Book")
	public Book returnBook(@PathVariable long bookId) {
		Book book = bookService.getBookById(bookId);
		User user = book.getBorrowedBy();
		
		book.setIsAvailable(true);
		book.setBorrowedBy(null);
		
		if(user != null) {
			user.getBorrowedBooks().remove(book);
			userService.saveUser(user); // update user
		}
		return bookService.saveBook(book); // update Book
	}
}
