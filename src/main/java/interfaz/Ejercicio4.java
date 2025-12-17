package interfaz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import hibernate.UtilesHibernate;
import pojos.Ciclista;
import pojos.Puerto;

public class Ejercicio4 {

	public static void main(String[] args) {
		
		Ciclista c = new Ciclista();
		Puerto p = new Puerto(); 
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		
		//empieza transicion objetos
		sesion.beginTransaction();
		
		p = sesion.get(Puerto.class, "AMPRIU");
		
		
		
		c = sesion.get(Ciclista.class, 8);
		
		p.setCiclista(c);
		

		sesion.getTransaction().commit();
		factory.close();
		
	}

}
