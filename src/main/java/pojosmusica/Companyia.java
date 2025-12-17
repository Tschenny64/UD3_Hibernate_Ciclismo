package pojosmusica;
import java.io.Serializable;
import java.util.*;

import javax.persistence.*;


@Entity
@Table(name="companyia")
public class Companyia implements Serializable {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer cod;
	private String nombre;
	private String dir;
	private String fax;
	private String tfno;
	
	@OneToMany(cascade=CascadeType.ALL, fetch=FetchType.LAZY, mappedBy="disco")
	List<Disco> discos = new ArrayList<Disco>();

}
