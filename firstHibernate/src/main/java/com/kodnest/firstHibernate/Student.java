package com.kodnest.firstHibernate;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table
public class Student {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   int id;
   @Column
   String name;
   @Column
   int mark;
   @Column
   String email;
   
   public Student() {
	// TODO Auto-generated constructor stub
}

public Student(int id, String name, int mark, String email) {
	super();
	this.id = id;
	this.name = name;
	this.mark = mark;
	this.email = email;
}

public Student(String name, int mark, String email) {
	super();
	this.name = name;
	this.mark = mark;
	this.email = email;
}

@Override
public int hashCode() {
	return Objects.hash(email, id, mark, name);
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Student other = (Student) obj;
	return Objects.equals(email, other.email) && id == other.id && mark == other.mark
			&& Objects.equals(name, other.name);
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public int getMark() {
	return mark;
}

public void setMark(int mark) {
	this.mark = mark;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

@Override
public String toString() {
	return "Student [id=" + id + ", name=" + name + ", mark=" + mark + ", email=" + email + "]";
}
   
   
}
