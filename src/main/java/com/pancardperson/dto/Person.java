package com.pancardperson.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Person {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)    
private int personId;
private String name;
@Column(unique = true)
private long mobNumber;
@OneToOne
private PanCard panCard;
public Person() {
}
public Person(String name, long mobNumber, PanCard panCard) {
    this.name = name;
    this.mobNumber = mobNumber;
    this.panCard = panCard;
}
public int getPersonId() {
    return personId;
}
public String getName() {
    return name;
}
public long getMobNumber() {
    return mobNumber;
}
public PanCard getPanCard() {
    return panCard;
}
public void setPersonId(int personId) {
    this.personId = personId;
}
public void setName(String name) {
    this.name = name;
}
public void setMobNumber(long mobNumber) {
    this.mobNumber = mobNumber;
}
public void setPanCard(PanCard panCard) {
    this.panCard = panCard;
}
@Override
public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + personId;
    result = prime * result + ((name == null) ? 0 : name.hashCode());
    result = prime * result + (int) (mobNumber ^ (mobNumber >>> 32));
    result = prime * result + ((panCard == null) ? 0 : panCard.hashCode());
    return result;
}
@Override
public boolean equals(Object obj) {
    if (this == obj)
        return true;
    if (obj == null)
        return false;
    if (getClass() != obj.getClass())
        return false;
    Person other = (Person) obj;
    if (personId != other.personId)
        return false;
    if (name == null) {
        if (other.name != null)
            return false;
    } else if (!name.equals(other.name))
        return false;
    if (mobNumber != other.mobNumber)
        return false;
    if (panCard == null) {
        if (other.panCard != null)
            return false;
    } else if (!panCard.equals(other.panCard))
        return false;
    return true;
}
@Override
public String toString() {
    return "Person [personId=" + personId + ", name=" + name + ", mobNumber=" + mobNumber + ", panCard=" + panCard
            + "]";
}


}
