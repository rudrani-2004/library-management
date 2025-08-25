package com.spring.librarymanagement.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.librarymanagement.entity.Library;
import com.spring.librarymanagement.service.LibraryService;


@Controller
@RequestMapping("/libraries")
public class LibraryController {
	private final LibraryService libraryService;

	public LibraryController(LibraryService libraryService) {
		this.libraryService = libraryService;
	}
	
	//List of Books
	@GetMapping
	public String listLibrary(Model model) {
		model.addAttribute("libraries",libraryService.findAll());
		return "library-list";
	}
	
	// show form to add new book
	@GetMapping("/new")
	public String showCreateForm(Model model) {
		model.addAttribute("library",new Library());
		return "library-form";
	}
	
	
	// save new hotel
	@PostMapping("/save")
	public String saveLibrary(@ModelAttribute("library") Library library) {
		libraryService.save(library);
		return "redirect:/libraries";
	}
	
	// show form for edit
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable Long id,Model model) {
		libraryService.findById(id).ifPresent(library -> model.addAttribute("library", library));
		return "library-form";
	}
	
	//delete book
	@GetMapping("/delete/{id}")
	public String deleteLibrary(@PathVariable Long id) {
		libraryService.deleteById(id);
		return "redirect:/libraries";
	}

}

