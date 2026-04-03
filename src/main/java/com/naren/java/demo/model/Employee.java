package com.naren.java.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employee")
@Data
@AllArgsConstructor
public class Employee {

	@Id
	private int empId;
	private String empName;
	private String empEmail;

}
