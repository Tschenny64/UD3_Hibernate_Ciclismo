package interfaz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import hibernate.UtilesHibernate;
import pojos.Coche;
import pojos.Equipo;
import pojos.Representante;

public class EjercicioExtra2 {

	public static void main(String[] args) {
		Equipo e = new Equipo();
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		//empieza transicion objetos
		sesion.beginTransaction();
		

		e = sesion.get(Equipo.class, "Euskadi");
		
		Coche c = new Coche("23434342F","druni",null,null,null,null,e);
		Representante r = new Representante(2,"Juan Marí",e);
		sesion.save(c);
		sesion.save(r);
		
		sesion.getTransaction().commit();
		factory.close();
	}
}
