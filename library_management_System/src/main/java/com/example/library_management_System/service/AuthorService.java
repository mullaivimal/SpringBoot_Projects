package com.example.library_management_System.service;

import java.util.List;

import com.example.library_management_System.entity.Author;
import com.example.library_management_System.entity.Book;

public interface AuthorService {
	
	Author saveAuthor(Author author);
	
	List<Author> getAllAuthors();
	
	List<Book> getAllBooks(long id);
	
	Author getAuthor(long id);
}
