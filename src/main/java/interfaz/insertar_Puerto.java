package interfaz;


import org.hibernate.Session;
import org.hibernate.SessionFactory;

import hibernate.UtilesHibernate;
import pojos.Etapa;
import pojos.Puerto;

public class insertar_Puerto {

	public static void main(String[] args) {
		Etapa e = new Etapa();
		SessionFactory factory = UtilesHibernate.getSessionFactory();
		Session sesion = factory.getCurrentSession();
		
		//empieza transicion objetos
		sesion.beginTransaction();
		//Buscar la etpa con numetapa 9
		e = sesion.get(Etapa.class, 9);
		Puerto pu = new Puerto("Penyagolosa", 1823,"E" ,10.0,e,null);
		//sesion.save(pu);
		
		System.out.println("nombre del director del ciclista que gano la etapa "+e.getCiclista().getEquipo().getDirector());
		
		//Cerrar transaccion
		sesion.getTransaction().commit();
		factory.close();
	
	}

}
