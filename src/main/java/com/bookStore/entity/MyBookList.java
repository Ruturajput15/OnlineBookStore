package com.bookStore.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="mybooks")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class MyBookList {
	
	@Id
	private int id;
	private String name;
	private String auther;
	private String price;

}
