package interfaz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import hibernate.UtilesHibernate;
import pojos.Etapa;

public class EjercicioExtra3 {

	public static void main(String[] args) {
		
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		//empieza transicion objetos
		sesion.beginTransaction();
		
		Etapa e = new Etapa(22,"Madrid","Madrid",150,null,null);
		
		sesion.save(e);
		
		
		sesion.getTransaction().commit();
		factory.close();
		
	}

}
