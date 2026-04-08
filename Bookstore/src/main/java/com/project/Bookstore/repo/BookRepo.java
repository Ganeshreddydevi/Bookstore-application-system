package com.project.Bookstore.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Bookstore.model.Book;
@Repository
public interface BookRepo extends JpaRepository <Book,Integer> {
	 List<Book> findByNameContainingIgnoreCase(String keyword);

}
