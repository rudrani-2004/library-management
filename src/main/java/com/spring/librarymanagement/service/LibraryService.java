package com.spring.librarymanagement.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.spring.librarymanagement.entity.Library;
import com.spring.librarymanagement.repository.LibraryRepository;


@Service
public class LibraryService {	
	private final LibraryRepository libraryRepository;
		
		public LibraryService(LibraryRepository libraryRepository) {
			this.libraryRepository = libraryRepository;
		}
		
		public List<Library> findAll(){
			return libraryRepository.findAll();
		}
		
		public Optional<Library> findById(Long id){
			return libraryRepository.findById(id);
		}
		
		public Library save (Library library) {
			return libraryRepository.save(library);
		}
		
		public void deleteById(Long id) {
			libraryRepository.deleteById(id);
			
		}


}
