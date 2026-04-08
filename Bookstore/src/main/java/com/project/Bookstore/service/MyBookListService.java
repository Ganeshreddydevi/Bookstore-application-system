package com.project.Bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Bookstore.model.MyBookList;
import com.project.Bookstore.repo.MyBookListRepo;

@Service
public class MyBookListService {
	
	@Autowired
	MyBookListRepo mybooklistrepo;
	
	public MyBookList  saveMyBookList(MyBookList mybooklist) {
		return mybooklistrepo.save(mybooklist);
		
	}
	
	public List<MyBookList> getAllMyBookList(){
		return mybooklistrepo.findAll();
	}
	
	public void deleteById(int id) {
		mybooklistrepo.deleteById(id);
		
	}
	
	
	
	
	

}
