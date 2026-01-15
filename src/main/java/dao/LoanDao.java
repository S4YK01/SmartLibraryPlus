package dao;

import entity.Loan;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
import java.util.List;

public class LoanDao {

    public void save(Loan loan) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(loan);
        t.commit();
        s.close();
    }

    public void update(Loan loan) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.update(loan);
        t.commit();
        s.close();
    }

    public List<Loan> getAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Loan> list = s.createQuery("from Loan", Loan.class).list();
        s.close();
        return list;
    }
}
