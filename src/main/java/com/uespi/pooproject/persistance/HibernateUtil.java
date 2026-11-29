/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uespi.pooproject.persistance;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author andre
 */
public class HibernateUtil {
    private static final SessionFactory FACTORY = 
        new Configuration()
            .configure()
            .buildSessionFactory();
    
    public static SessionFactory getSessionFactory() {
        return FACTORY;
    }
    
    public static void shutdown() {
        FACTORY.close();
    }
}