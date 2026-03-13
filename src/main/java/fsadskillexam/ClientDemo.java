package fsadskillexam;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        
        // Insert Operation
        insertVehicle(factory);
        
        // Update Operation
        updateVehicle(factory, 1, "Updated Car Name", "Active");
        
        factory.close();
    }
    
    public static void insertVehicle(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        
        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("A four-wheeler vehicle");
        v.setDate(new Date());
        v.setStatus("Available");
        
        session.persist(v);
        tx.commit();
        session.close();
        
        System.out.println("Vehicle inserted successfully!");
    }
    
    public static void updateVehicle(SessionFactory factory, int id, String newName, String newStatus) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        
        Vehicle v = session.get(Vehicle.class, id);
        if(v != null) {
            v.setName(newName);
            v.setStatus(newStatus);
            session.update(v);
            tx.commit();
            System.out.println("Vehicle updated successfully!");
        } else {
            System.out.println("Vehicle not found!");
        }
        
        session.close();
    }
}
