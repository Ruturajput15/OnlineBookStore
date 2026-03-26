package com.bookStore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookStore.entity.MyBookList;
import com.bookStore.repository.MyBookListRepository;

@Service
public class MyBookListService {

	@Autowired
	private MyBookListRepository myBookListRepository;

	public void saveMyBooks(MyBookList MyBookList) {
		myBookListRepository.save(MyBookList);
	}
	
	public List<MyBookList> getAllMyBooks(){
		return myBookListRepository.findAll();
	}
	
	public void deleteById(int id) {
		myBookListRepository.deleteById(id);
	}
}
