package com.project.Bookstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.Bookstore.model.Book;
import com.project.Bookstore.model.MyBookList;
import com.project.Bookstore.service.BookService;
import com.project.Bookstore.service.MyBookListService;



@Controller
@RequestMapping
public class BookController {
	@Autowired
	BookService bookservice;
	@Autowired
	MyBookListService mybooklistservice;

	// Home page
	@GetMapping("/")
	public String home() {
		return "home";
	}

	// Open book registration page
	@GetMapping("/bookregister")
	public String bookRegister() {
		return "bookregister";
	}

	// Display all books
	@GetMapping("/availablebooks")
	public String getAllBook(Model model) {

		List<Book> list = bookservice.getAllBook();

		model.addAttribute("book", list);

		return "bookList";
	}

	// Save new book
	@PostMapping("/save")
	public String addBook(@ModelAttribute Book b) {

		bookservice.saveBook(b);

		return "redirect:/availablebooks";
	}

	// Show my books
	@GetMapping("/mybooks")
	public String getMyBooks(Model model) {

		List<MyBookList> list = mybooklistservice.getAllMyBookList();

		model.addAttribute("book", list);

		return "myBooks";
	}

	// Add book to MyBookList
	@RequestMapping("/mylist/{id}")
	public String getMyList(@PathVariable("id") int id) {

		Book b = bookservice.getBookById(id);

		MyBookList mb = new MyBookList( b.getName(), b.getAuthor(), b.getPrice());

		mybooklistservice.saveMyBookList(mb);

		return "redirect:/mybooks";
	}

	// Open edit page
	@GetMapping("/editBook/{id}")
	public String editBook(@PathVariable("id") int id, Model model) {

		Book b = bookservice.getBookById(id);

		model.addAttribute("book", b);

		return "bookEdit";
	}

	// UPDATE BOOK
	@PostMapping("/updateBook")
	public String updateBook(@ModelAttribute Book b) {

		bookservice.updateBook(b,b.getId());

		return "redirect:/availablebooks";
	}

	// Delete book
	@RequestMapping("/deleteBook/{id}")
	public String deleteBook(@PathVariable("id") int id) {

		bookservice.deleteById(id);

		return "redirect:/availablebooks";
	}
	
	@GetMapping("/search")
	public String searchBook(@RequestParam("keyword") String keyword, Model model){

	    List<Book> list = bookservice.searchBook(keyword);

	    model.addAttribute("book", list);

	    return "bookList";
	}

}
