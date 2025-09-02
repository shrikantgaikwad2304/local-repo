package com.pancardperson.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.pancardperson.dto.Person;

public class PersonDao {
  EntityManagerFactory factory = Persistence.createEntityManagerFactory("shrikant");
    EntityManager manager = factory.createEntityManager();
    EntityTransaction transaction = manager.getTransaction();


public void savadata(Person person) {
    transaction.begin();
    manager.persist(person.getPanCard());
    manager.persist(person);
    transaction.commit();
    System.out.println("DATA SAVE ");
}


public void fetchbyid(int personId) {
   Person person= manager.find(Person.class, personId);
   if (person!=null) {
    System.out.println(person);
    
   }else{
   System.out.println("NO DATA FOUND");
   }

}


public void updatePhone(int personId, Person phone) {
Person person2=manager.find(Person.class, personId);
if(person2!=null){
    phone.setPersonId(personId);
    phone.setName(person2.getName());
    phone.setPanCard(phone.getPanCard());
    transaction.begin();
    manager.merge(phone);
    transaction.commit();
    System.out.println("Phone number is updated");
    System.out.println(phone);
}
}


public void delete(int nextInt) {
    Person person=manager.find(Person.class, nextInt);
    if (person!=null) {
        transaction.begin();
        manager.remove(person.getPanCard());
        manager.remove(person);
        transaction.commit();
        System.out.println("DATA DELETED");
    }
}


public void fetchByName(String name) {
        Query query = manager.createQuery("Select p from Person p where p.name=?1");
        query.setParameter(1, name); 
        try {
            Person person = (Person) query.getSingleResult();
            System.out.println(person);
        } catch (NoResultException e) {
            System.out.println("No data found");
        } catch (NonUniqueResultException e) {
            System.out.println("More than 1 result");
        }
}
}
