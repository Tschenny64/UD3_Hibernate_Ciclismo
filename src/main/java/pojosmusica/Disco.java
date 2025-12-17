package pojosmusica;
import java.io.Serializable;
import java.util.*;

import javax.persistence.*;

@Entity
@Table(name="disco")
public class Disco implements Serializable {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer cod;
	private String nombre;
	private Date fecha;
	private Integer cod_comp;
	private Integer cod_gru;
	
	@ManyToOne(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="cod_gru")
	private Grupo grupo;
	
	@ManyToOne(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="cod_comp")
	private Companyia companyia;

}
