/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Repositorys;

import org.springframework.data.repository.CrudRepository;
import pAnwendung.Entitäten.Pickup_Station;


/**
 * CRUD Repo für Stationen.
 * @author maxim
 */
public interface Pickup_Station_Repository extends CrudRepository<Pickup_Station, Long>{
    
}
