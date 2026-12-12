package com.real.dao;

import com.real.entity.Student;
import com.real.helper.FactoryProduct;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentDao {

    // Save Student
    public void saveStudent(Student student) {

        Transaction transaction = null;

        try (Session session = FactoryProduct.getFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(student);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // Get All Students
    public List<Student> getAllStudents() {

        try (Session session = FactoryProduct.getFactory().openSession()) {

            return session
                    .createQuery("from Student", Student.class)
                    .list();
        }
    }

    // Get Student By ID
    public Student getStudentById(int id) {

        try (Session session = FactoryProduct.getFactory().openSession()) {

            return session.get(Student.class, id);
        }
    }

    // Update Student
    public void updateStudent(Student student) {

        Transaction transaction = null;

        try (Session session = FactoryProduct.getFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(student);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        Transaction transaction = null;

        try (Session session = FactoryProduct.getFactory().openSession()) {

            transaction = session.beginTransaction();

            Student student = session.get(Student.class, id);

            if (student != null) {
                session.remove(student);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
}