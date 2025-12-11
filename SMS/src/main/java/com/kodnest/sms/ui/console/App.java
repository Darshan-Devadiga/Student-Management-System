package com.kodnest.sms.ui.console;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.kodnest.sms.entity.Student;
import com.kodnest.sms.util.HibernateUtil;

public class App {
	static Scanner sc = new Scanner(System.in);
	static SessionFactory factory = HibernateUtil.getSessionFactory();

	public static void main(String[] args) {
		System.out.println("WELCOME TO STUDENT MANAGEMENT SYSTEM");
		while (true) {
			System.out.println("\n============\n1 => Add Student");
			System.out.println("2 => Get Student");
			System.out.println("3 => Update Student");
			System.out.println("4 => Delete Student");
			System.out.println("5 => EXIT");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				addStudent();
				break;
			case 2:
				getStudent();
				break;
			case 3:
				updateStudent();
				break;
			case 4:
				deleteStudent();
				break;
			case 5:
				System.out.println("THANK YOU for using SMS... VISIT AGAIN :)");
				factory.close();
				sc.close();
				return;
			default:
				System.out.println("Invalid Choice Try Again...");
			}
		}
	}

	public static void addStudent() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the details(name, phoneNo, email, cgpa, yop, isGraduated, gender) of Student to be added");
		String name = sc.next();
		long phoneNo = sc.nextLong();
		String email = sc.next();
		float cgpa = sc.nextFloat();
		int yop = sc.nextInt();
		boolean isGraduated = sc.nextBoolean();
		char gender = sc.next().charAt(0);
		Student e = new Student(name, phoneNo, email, cgpa, yop, isGraduated, gender);
		session.persist(e);
		transaction.commit();
		session.close();
	}

	public static void getStudent() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the id to display the detials of Student");
		int id = sc.nextInt();

		Student s = session.get(Student.class, id);
		if (s != null)
			System.out.println(s);
		else
			System.out.println("The Student with id: " + id + " doesn't exist");

		transaction.commit();
		session.close();
	}

	public static void updateStudent() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the id to update the detials of Student");
		int id = sc.nextInt();
		Student e = session.get(Student.class, id);
		if (e != null) {
			System.out.println("Enter choice for updation 1=>name 2=>phoneNo  3=>email");
			int ch = sc.nextInt();
			String name = null;
			long phoneNo = 0L;
			String email = null;
			switch (ch) {
			case 1:
				System.out.println("Enter name for updation: ");
				name = sc.next();
				e.setName(name);
				session.merge(e);
				break;
			case 2:
				System.out.println("Enter Phone Number for updation: ");
				phoneNo = sc.nextLong();
				e.setPhoneNo(phoneNo);
				session.merge(e);
				break;
			case 3:
				System.out.println("Enter email for updation: ");
				email = sc.next();
				e.setEmail(email);
				session.merge(e);
				break;
			default:
				System.out.println("Invalid Choice");
			}
		} else
			System.out.println("The Student with id: " + id + " doesn't exist");

		transaction.commit();
		session.close();
	}

	public static void deleteStudent() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the id to delete the detials of Student");
		int id = sc.nextInt();

		Student e = session.get(Student.class, id);
		if (e != null) {
			session.remove(e);
			System.out.println("Student with id: " + id + " deleted sucessfully");
		} else
			System.out.println("The Student with id: " + id + " doesn't exist");

		transaction.commit();
		session.close();
	}
}
