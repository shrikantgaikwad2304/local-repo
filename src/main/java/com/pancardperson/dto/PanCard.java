package com.pancardperson.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class PanCard {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)    
private int panId;
@Column(unique = true)
private String panNumber;
private String name;

public PanCard() {
}

public PanCard(String panNumber, String name) {
    this.panNumber = panNumber;
    this.name = name;
}

public int getPanId() {
    return panId;
}

public String getPanNumber() {
    return panNumber;
}

public String getName() {
    return name;
}

public void setPanId(int panId) {
    this.panId = panId;
}

public void setPanNumber(String panNumber) {
    this.panNumber = panNumber;
}

public void setName(String name) {
    this.name = name;
}

@Override
public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + panId;
    result = prime * result + ((panNumber == null) ? 0 : panNumber.hashCode());
    result = prime * result + ((name == null) ? 0 : name.hashCode());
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
    PanCard other = (PanCard) obj;
    if (panId != other.panId)
        return false;
    if (panNumber == null) {
        if (other.panNumber != null)
            return false;
    } else if (!panNumber.equals(other.panNumber))
        return false;
    if (name == null) {
        if (other.name != null)
            return false;
    } else if (!name.equals(other.name))
        return false;
    return true;
}

@Override
public String toString() {
    return "PanCard [panId=" + panId + ", panNumber=" + panNumber + ", name=" + name + "]";
}

}
