package com.Ass.StudentCourse;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

public class App {
	private static SessionFactory sf;

	public static void main(String[] args) {
		System.out.println("Hello World!");

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		sf = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		Scanner sc = new Scanner(System.in);

		int choice;

		do {
			System.out.println("\n---Student Course Registration---");
			System.out.println("\n1. Insert student data");
			System.out.println("2. Fetch all student");
			System.out.println("3. Fetch student enrolled in ('Java') course");
			System.out.println("4. Fetch studnet whose feespaid > 10000");
			System.out.println("5. Update course by id");
			System.out.println("6. Update status of students whose feespaid < 5000 to ('Dropped')");
			System.out.println("7. Sort student by feespaid in descending order");
			System.out.println("8. Count total students");
			System.out.println("9. Delete student by id");
			System.out.println("10. Delete student with status('Dropped')");
			System.out.println("11. Fetch student whose name start with A");
			System.out.println("12. Fetch student whose age between 20 and 30");
			System.out.println("13. Fetch student enrolled in course('Java', 'Python')");
			System.out.println("14. Find student with highest feespaid: ");
			System.out.println("15. Calculate average feespaid per course");
			System.out.println("16. Exit");

			System.out.println("Enter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				insertStudent(sc);
				break;
			case 2:
				fetchAllStudent(sc);
				break;
			case 3:
				fetchJavaStudents(sc);
				break;
			case 4:
				fetchHighPayingStudents(sc);
				break;
			case 5:
				updateCourseById(sc);
				break;
			case 6:
				bulkUpdateFeeStudents(sc);
				break;
			case 7:
				sortByFeesDesc(sc);
				break;
			case 8:
				countTotalStudents(sc);
				break;
			case 9:
				deleteStudentById(sc);
				break;
			case 10:
				bulkDeleteDropped(sc);
				break;
			case 11:
				nameStartsWithA(sc);
				break;
			case 12:
				ageBetween20And30(sc);
				break;
			case 13:
				fetchJavaOrPython(sc);
				break;
			case 14:
				findMaxFeeStudent(sc);
				break;
			case 15:
				averageFeePerCourse(sc);
				break;
			case 16:
				System.out.println("Existing...");
				break;
			default:
				System.out.println("Invalid choice.");

			}
		} while (choice != 16);
	}

	private static void insertStudent(Scanner sc) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		System.out.println("Enter student name: ");
		String name = sc.nextLine();

		System.out.println("Enter student email: ");
		String email = sc.nextLine();

		System.out.println("Enter student age: ");
		int age = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter student course ('Java', 'Python', 'React'): ");
		String course = sc.nextLine();

		System.out.println("Enter student status ('Active', 'Dropped', 'Passed'): ");
		String status = sc.nextLine();

		System.out.println("Enter student feespaid: ");
		Double feespaid = sc.nextDouble();

		StudentCourse st = new StudentCourse(name, email, age, course, status, feespaid);
		session.persist(st);
		System.out.println("Student inserted successfully");

		tx.commit();
		session.close();
	}

	private static void fetchAllStudent(Scanner sc) {
		Session session = sf.openSession();

		List<StudentCourse> l = session.createQuery("from StudentCourse", StudentCourse.class).getResultList();
		for (StudentCourse st1 : l) {
			System.out.println(st1);
		}
		session.close();
	}

	private static void fetchJavaStudents(Scanner sc) {
		Session session = sf.openSession();

		List<StudentCourse> l = session.createQuery("from StudentCourse where course = 'java'", StudentCourse.class)
				.getResultList();
		for (StudentCourse st1 : l) {
			System.out.println(st1);
		}
		session.close();
	}

	private static void fetchHighPayingStudents(Scanner sc) {
		Session session = sf.openSession();

		List<StudentCourse> l = session.createQuery("from StudentCourse where feespaid > 10000", StudentCourse.class)
				.getResultList();
		for (StudentCourse st1 : l) {
			System.out.println(st1);
		}
		session.close();
	}

	private static void updateCourseById(Scanner sc) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		System.out.println("Enter id to update student: ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter student course to update ('Java', 'Python', 'React'): ");
		String course = sc.nextLine();

		String hql = "update StudentCourse set course = :course where id = :id";
		Query q = session.createQuery(hql);
		q.setParameter("course", course);
		q.setParameter("id", id);

		int result = q.executeUpdate();

		if (result > 0) {
			System.out.println("Student updated successfully");
		} else {
			System.out.println("Student not found");
		}
		tx.commit();
		session.close();
	}

	private static void bulkUpdateFeeStudents(Scanner sc) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		String hql = "update StudentCourse set status = :status where feespaid < :feespaid";
		Query q = session.createQuery(hql, StudentCourse.class);
		q.setParameter("status", "dropped");
		q.setParameter("feespaid", 5000.0);

		int result = q.executeUpdate();

		if (result > 0) {
			System.out.println("Student updated successfully");
		} else {
			System.out.println("Student not found");
		}
		tx.commit();
		session.close();
	}

	private static void sortByFeesDesc(Scanner sc) {
		Session session = sf.openSession();

		String hql = "from StudentCourse order by feespaid desc";

		List<StudentCourse> l = session.createQuery(hql, StudentCourse.class).getResultList();
		for (StudentCourse st1 : l) {
			System.out.println(st1);
		}
		session.close();
	}

	private static void countTotalStudents(Scanner sc) {
		Session session = sf.openSession();

		String hql = "select count(*) from StudentCourse";
		Query<Long> q = session.createQuery(hql, Long.class);

		Long count = q.uniqueResult();
		System.out.println("Total students: " + count);
		session.close();
	}

	private static void deleteStudentById(Scanner sc) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		System.out.println("Enter student id to delete: ");
		int id = sc.nextInt();
		sc.nextLine();

		String hql = "delete StudentCourse where id = :id";
		Query q = session.createQuery(hql);
		q.setParameter("id", id);

		int result = q.executeUpdate();

		if (result > 0) {
			System.out.println("Student deleted successfully.");
		} else {
			System.out.println("Student not found.");
		}

		tx.commit();
		session.close();
	}

	private static void bulkDeleteDropped(Scanner sc) {
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		String hql = "delete StudentCourse where status = :status";
		Query q = session.createQuery(hql);
		q.setParameter("status", "dropped");

		int result = q.executeUpdate();

		if (result > 0) {
			System.out.println("Student deleted successfully.");
		} else {
			System.out.println("Student not found.");
		}

		tx.commit();
		session.close();
	}

	private static void nameStartsWithA(Scanner sc) {
		Session session = sf.openSession();

		List<StudentCourse> l = session.createQuery("from StudentCourse where name like 'a%'", StudentCourse.class)
				.getResultList();
		for (StudentCourse st1 : l) {
			System.out.println(st1);
		}
		session.close();
	}

	private static void ageBetween20And30(Scanner sc) {
		Session session = sf.openSession();

		List<StudentCourse> l = session.createQuery("from StudentCourse where age between 20 and 30", StudentCourse.class)
				.getResultList();
		for (StudentCourse st1 : l) {
			System.out.println(st1);
		}
		session.close();
	}

	private static void fetchJavaOrPython(Scanner sc) {
		Session session = sf.openSession();

		List<StudentCourse> l = session.createQuery("from StudentCourse where course in('java', 'python')", StudentCourse.class)
				.getResultList();
		for (StudentCourse st1 : l) {
			System.out.println(st1);
		}
		session.close();
	}

	private static void findMaxFeeStudent(Scanner sc) {
		Session session = sf.openSession();

		String hql = "select max(feespaid) from StudentCourse";
		Query<Double> q = session.createQuery(hql,Double.class);

		Double maxf = q.uniqueResult();
		System.out.println("Max fees student: " + maxf);
		session.close();
	}

	private static void averageFeePerCourse(Scanner sc) {
		Session session = sf.openSession();

		String hql = ("select course, avg(feespaid) from StudentCourse group by course");
		Query<Object[]> q = session.createQuery(hql, Object[].class);
		List<Object[]> l = q.getResultList();
		
		for(Object[] obj : l)
		{
			Object course = obj[0];
			Double avgFee = (Double) obj[1];
			
			System.out.println("Course: " +course+ " ,Average feespaid: " +avgFee);
		}
		session.close();
	}
}
