package com.example.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.entity.Employee;

@Repository
public class EmployeeDao {
	
	 @Autowired
	    private SessionFactory sessionFactory;

	    public void save(Employee employee) {
	        Session session = sessionFactory.openSession();
	        session.beginTransaction();
	        session.persist(employee);
	        session.getTransaction().commit();
	        session.close();
	    }
	    
	}


	


