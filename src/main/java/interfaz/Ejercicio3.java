package interfaz;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import hibernate.UtilesHibernate;
import pojos.Ciclista;
import pojos.Etapa;
import pojos.Puerto;

public class Ejercicio3 {

	public static void main(String[] args) {
		//AFEGIX UN NOU PORT AMB LES SEGÜENTS DADES NOM DEL 
		//PORT: AMPRIU 
		//ALTURA :1911 
		//CATEGORIA: E 
		//PENDIENTE: 8 
		//ETAPA: 12 
		//DORSAL: 10
		Etapa e = new Etapa();
		Ciclista c = new Ciclista();
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		//empieza transicion objetos
		sesion.beginTransaction();
		c = sesion.get(Ciclista.class, 10);
		e = sesion.get(Etapa.class, 12);
		
		Puerto pu = new Puerto("AMPRIU", 1911,"E" ,10.0,e,c);
		
		sesion.save(pu);
		//Cerrar transaccion
		sesion.getTransaction().commit();
		factory.close();

	}

}
