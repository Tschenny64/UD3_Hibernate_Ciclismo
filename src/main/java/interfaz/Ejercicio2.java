package interfaz;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import hibernate.UtilesHibernate;
import pojos.Ciclista;
import pojos.Etapa;
import pojos.Puerto;

public class Ejercicio2 {

	public static void main(String[] args) {
		Etapa e= new Etapa();
		Ciclista c = new Ciclista();
		
		List <Puerto> puertos = new ArrayList<Puerto>();
		List <Etapa> etapasganadas = new ArrayList<Etapa>();
		String nombrepuerto ;
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		//Empezamos la sesion transaccion
		sesion.beginTransaction();
		
		//Aqui cojo el ciclista con el dorsal 4
		c = sesion.get(Ciclista.class, 4 );
		
		
		etapasganadas = c.getEtapas();
		for (Etapa et : etapasganadas) {
			System.out.println("La salida "+et.getSalida()+"La llegada "+et.getLlegada());
		}
		
		puertos = c.getPuertos();
		for (Puerto p : puertos) {
			System.out.println("El nombre del puerto que ha ganado el ciclista con DORSAL 4 ES : "+p.getNompuerto());
		}
		
		
		sesion.getTransaction().commit();
		factory.close();
		
		
	}

}
