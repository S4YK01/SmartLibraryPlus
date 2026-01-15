package dao;

import entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
import java.util.List;

public class StudentDao {

    public void save(Student student) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(student);
        t.commit();
        s.close();
    }

    public Student getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Student st = s.get(Student.class, id);
        s.close();
        return st;
    }

    public List<Student> getAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Student> list = s.createQuery("from Student", Student.class).list();
        s.close();
        return list;
    }

    public void delete(Student student) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.delete(student);
        t.commit();
        s.close();
    }
}
