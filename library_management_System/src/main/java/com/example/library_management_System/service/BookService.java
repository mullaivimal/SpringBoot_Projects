package com.example.library_management_System.service;

import java.util.List;

import com.example.library_management_System.entity.Book;

public interface BookService {
	
	Book saveBook(Book book);
	
	List<Book> getAllBooks();
	
	Book getBookById(long id);
	
	
}
