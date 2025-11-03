package com.example.library_management_System.service_implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library_management_System.entity.Author;
import com.example.library_management_System.entity.Book;
import com.example.library_management_System.repository.AuthorRepository;
import com.example.library_management_System.service.AuthorService;

@Service
public class AuthorServiceIImple implements AuthorService {

	@Autowired
	private AuthorRepository authorRepository;

	@Override
	public Author saveAuthor(Author author) {
		return authorRepository.save(author);
	}

	@Override
	public List<Author> getAllAuthors() {
		return authorRepository.findAll();
	}

	@Override
	public List<Book> getAllBooks(long id) {
		Author author = getAuthor(id);
		return author.getBooks();
	}

	@Override
	public Author getAuthor(long id) {
		return authorRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Author with id "+id+" is not found"));
	}
}
