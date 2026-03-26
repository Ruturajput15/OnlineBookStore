package com.bookStore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.bookStore.entity.Book;
import com.bookStore.entity.MyBookList;
import com.bookStore.service.BookService;
import com.bookStore.service.MyBookListService;

@Controller
public class BookController {

	@Autowired
	private MyBookListService myBookListService;
	
	@Autowired
	private BookService bookService;
	
	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@GetMapping("/book_register")
	public String bookRegister() {
		return "bookRegister";
	}
	
	@GetMapping("/available_books")
	public ModelAndView getAllBooks() {
		List<Book> list=bookService.getAllBook();
//		ModelAndView mv=new ModelAndView();
//		mv.setViewName("BookList");
//		mv.addObject("Book",list);
		return new ModelAndView("bookList","book",list);
	}
	@PostMapping("/save")
	public String addBook(@ModelAttribute Book book) {
		bookService.save(book);
		return "redirect:/available_books";
	}
	@GetMapping("/my_books")
	public String getMyBooks(Model model) {
		List<MyBookList>list=myBookListService.getAllMyBooks();
		model.addAttribute("books",list);
		return"myBooks";
	}
	@RequestMapping("/mylist/{id}")
	public String getMyBookList(@PathVariable("id") int id) {
		Book book=bookService.getBookById(id);
		MyBookList mybookList=new MyBookList(book.getId(),book.getName(),book.getAuther(),book.getPrice()); 
		myBookListService.saveMyBooks(mybookList);
		return "redirect:/my_books";
	}
	@RequestMapping("/editBook/{id}")
	public String editBook(@PathVariable("id") int id,Model model) {
		Book book=bookService.getBookById(id);
		model.addAttribute("book",book);
		return"bookEdit";
	}
	
	@RequestMapping("/deleteBook/{id}")
	public String deleteBook(@PathVariable("id") int id) {
	    bookService.deleteById(id);
		return"redirect:/available_books";
	}
	
	
	
	

}
