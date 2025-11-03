package com.example.library_management_System.service_implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library_management_System.entity.Book;
import com.example.library_management_System.repository.BookRepository;
import com.example.library_management_System.service.BookService;

@Service
public class BookServiceImple implements BookService {
	
	@Autowired
	private BookRepository bookRepository;

	@Override
	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}

	@Override
	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	@Override
	public Book getBookById(long id) {
		return bookRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Book with id "+id+" not found"));
	}
}
