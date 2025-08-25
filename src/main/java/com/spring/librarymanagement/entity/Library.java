package com.spring.librarymanagement.entity;

import jakarta.persistence.*;

@Entity
public class Library {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false)
	private String location;
	
	private int totalBooks;
	
	@Column(length = 2000)
	private String description;
	
	public Library() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Library(Long id, String name, String location, int totalBooks, String description) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.totalBooks = totalBooks;
		this.description = description;
	}

	@Override
	public String toString() {
		return "Library [id=" + id + ", name=" + name + ", location=" + location + ", totalBooks=" + totalBooks + ", description="
				+ description + "]";
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getTotalBooks() {
		return totalBooks;
	}

	public void setTotalBooks(int totalBooks) {
		this.totalBooks = totalBooks;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	

}
