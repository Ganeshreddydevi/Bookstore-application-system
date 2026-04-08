package com.project.Bookstore.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Bookstore.model.MyBookList;
@Repository
public interface MyBookListRepo  extends JpaRepository <MyBookList,Integer>{

}
