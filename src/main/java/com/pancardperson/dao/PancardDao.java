package com.pancardperson.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.pancardperson.dto.PanCard;

public class PancardDao {
EntityManagerFactory factory=Persistence.createEntityManagerFactory("shrikant");
EntityManager manager=factory.createEntityManager();
EntityTransaction transaction=manager.getTransaction();
public void fetchAadhar(int panId) {
PanCard panCard=manager.find(PanCard.class, panId);
if (panCard!=null) {
    System.out.println(panCard);
    
}else{
    System.out.println("DATA NOT FOUND");
}
}
public void updateName(int panId,PanCard panCard) {
    PanCard panCard2=manager.find(PanCard.class, panId);
if (panCard!=null) {

    panCard.setPanId(panCard2.getPanId());
    panCard.setPanNumber(panCard2.getPanNumber());
    transaction.begin();
    manager.merge(panCard);

    transaction.commit();
    System.out.println("NAME IS UPDATED");
    System.out.println(panCard);
}else{
  System.out.println("NO DATA FOUND");
}

}
public void fetchByName(String name) {
    
        Query query = manager.createQuery("Select p from PanCard p where p.name=?1");
        query.setParameter(1, name); 
        try {
            PanCard panCard = (PanCard) query.getSingleResult();
            System.out.println(panCard);
        } catch (NoResultException e) {
            System.out.println("No data found");
        } catch (NonUniqueResultException e) {
            System.out.println("More than 1 result");
        }
}
}
