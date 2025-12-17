package interfaz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import hibernate.UtilesHibernate;
import pojos.Equipo;

public class Ejercicio1_Borrar {

	public static void main(String[] args) {
		Equipo eq = new Equipo("dam55","iker",null);
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		
		//Empezamos la sesion transaccion
		sesion.beginTransaction();
		
		//aqui guardas en la base de datos el equipo
		//sesion.save(eq);
		
		//Aqui eq vale lo que sacamos del get
		eq = sesion.get(Equipo.class, "dam55");
		
		sesion.delete(eq);
		//Cerrar transaccion
		sesion.getTransaction().commit();
		factory.close();
		
		
	
	}

}

