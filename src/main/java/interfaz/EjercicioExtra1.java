package interfaz;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import hibernate.UtilesHibernate;
import pojos.Ciclista;
import pojos.Etapa;
import pojos.Puerto;

public class EjercicioExtra1 {

	public static void main(String[] args) {
		Etapa e= new Etapa();

		
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		
		//Empezamos la sesion transaccion
		sesion.beginTransaction();
		//Aqui cojo la etapa 10
		e = sesion.get(Etapa.class, 10);
		
	
		//aqui opbtendremos los puertos
		for (Puerto p : e.getPuertos()) {
			System.out.println("Los puertos de la etapa 10 son " + p.getNompuerto() + "con el ganador " + p.getCiclista().getNombre());
		}
		sesion.getTransaction().commit();
		factory.close();
	}

}
