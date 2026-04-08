package com.project.Bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Bookstore.model.Book;
import com.project.Bookstore.repo.BookRepo;

@Service
public class BookService {
	@Autowired
	BookRepo bookrepo;

	public Book saveBook(Book book) {
		return bookrepo.save(book);

	}

	public List<Book> getAllBook() {
		return bookrepo.findAll();

	}

	public Book getBookById(int id) {
		return bookrepo.findById(id).orElseThrow();
	}

	public Book updateBook(Book book, int id) {
		Book existing = bookrepo.findById(id).orElse(null);
		existing.setName(book.getName());
		existing.setAuthor(book.getAuthor());
		existing.setPrice(book.getPrice());

		return bookrepo.save(existing);
	}

	public void deleteById(int id) {
		bookrepo.deleteById(id);

	}
	
	public List<Book> searchBook(String keyword){
	    return bookrepo.findByNameContainingIgnoreCase(keyword);
	}

	
}
