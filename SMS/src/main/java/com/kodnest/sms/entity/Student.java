package com.kodnest.sms.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Studentms")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column
	String name;
	@Column
	long phoneNo;
	@Column
	String email;
	@Column
	float cgpa;
	@Column
	int yop;
	@Column
	boolean isGraduated;
	@Column
	char gender;

	public Student() {

	}

	public Student(String name, long phoneNo, String email, float cgpa, int yop, boolean isGraduated, char gender) {
		super();
		this.name = name;
		this.phoneNo = phoneNo;
		this.email = email;
		this.cgpa = cgpa;
		this.yop = yop;
		this.isGraduated = isGraduated;
		this.gender = gender;
	}

	public Student(int id, String name, long phoneNo, String email, float cgpa, int yop, boolean isGraduated,
			char gender) {
		super();
		this.id = id;
		this.name = name;
		this.phoneNo = phoneNo;
		this.email = email;
		this.cgpa = cgpa;
		this.yop = yop;
		this.isGraduated = isGraduated;
		this.gender = gender;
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

	public long getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(long phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public float getCgpa() {
		return cgpa;
	}

	public void setCgpa(float cgpa) {
		this.cgpa = cgpa;
	}

	public int getYop() {
		return yop;
	}

	public void setYop(int yop) {
		this.yop = yop;
	}

	public boolean isGraduated() {
		return isGraduated;
	}

	public void setGraduated(boolean isGraduated) {
		this.isGraduated = isGraduated;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", phoneNo=" + phoneNo + ", email=" + email + ", cgpa=" + cgpa
				+ ", yop=" + yop + ", isGraduated=" + isGraduated + ", gender=" + gender + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(cgpa, email, gender, id, isGraduated, name, phoneNo, yop);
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
		return Float.floatToIntBits(cgpa) == Float.floatToIntBits(other.cgpa) && Objects.equals(email, other.email)
				&& gender == other.gender && id == other.id && isGraduated == other.isGraduated
				&& Objects.equals(name, other.name) && phoneNo == other.phoneNo && yop == other.yop;
	}

}
