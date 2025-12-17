package interfaz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import hibernate.UtilesHibernate;
import pojos.Ciclista;
import pojos.Etapa;

public class EjercicioExtra4 {

	public static void main(String[] args) {
		Ciclista c = new Ciclista();
		Etapa e = new Etapa();
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		//empieza transicion objetos
		sesion.beginTransaction();
		c = sesion.get(Ciclista.class, 5);
		e = sesion.get(Etapa.class, 22);
		
		e.setCiclista(c);
		
		sesion.update(e);
		
		
		//Cerrar transaccion
		sesion.getTransaction().commit();
		factory.close();
	}

}
