package com.nandan.bind;


import lombok.Data;

@Data
public class Customer {

	private Integer id;
	private String name;
	private String email;
	private String phno;

	private Address adr;

}
