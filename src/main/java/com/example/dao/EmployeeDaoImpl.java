package com.example.dao;

import java.util.List;

import com.example.entity.Car;
import com.example.entity.CarCompany;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.example.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

    private SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void save(Employee emp) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            Car carObj = new Car();
            carObj.setModel("Toyota");
            carObj.setPrice(2500000.56);

            CarCompany ccObj = new CarCompany();
            ccObj.setName("Toyota Motors");

            carObj.setCarCompany(ccObj);


            session.save(carObj);
            //session.save(emp);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Employee> getAll() {
        Session session = sessionFactory.openSession();
        try {
            return session.createQuery("from Employee").list();
        } finally {
            session.close();
        }
    }
}
