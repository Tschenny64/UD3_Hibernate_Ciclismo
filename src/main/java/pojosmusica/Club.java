package pojosmusica;

import java.io.Serializable;
import java.util.*;

import javax.persistence.*;

@Entity
@Table(name="club")
public class Club implements Serializable {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer cod;
	private String nombre;
	private String sede;
	private Integer num;
	private Integer cod_gru;
	
	@ManyToOne(cascade=CascadeType.ALL, fetch=FetchType.LAZY)
	@JoinColumn(name="cod_gru")
	private Grupo grupo;

	@Override
	public String toString() {
		return "Club [cod=" + cod + ", nombre=" + nombre + ", sede=" + sede + ", num=" + num + ", cod_gru=" + cod_gru
				+ ", grupo=" + grupo + "]";
	}

	public Club() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public int hashCode() {
		return Objects.hash(cod, cod_gru, grupo, nombre, num, sede);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Club other = (Club) obj;
		return Objects.equals(cod, other.cod) && Objects.equals(cod_gru, other.cod_gru)
				&& Objects.equals(grupo, other.grupo) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(num, other.num) && Objects.equals(sede, other.sede);
	}

	public Integer getCod() {
		return cod;
	}

	public void setCod(Integer cod) {
		this.cod = cod;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getSede() {
		return sede;
	}

	public void setSede(String sede) {
		this.sede = sede;
	}

	public Integer getNum() {
		return num;
	}

	public void setNum(Integer num) {
		this.num = num;
	}

	public Integer getCod_gru() {
		return cod_gru;
	}

	public void setCod_gru(Integer cod_gru) {
		this.cod_gru = cod_gru;
	}

	public Grupo getGrupo() {
		return grupo;
	}

	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}

	public Club(Integer cod, String nombre, String sede, Integer num, Integer cod_gru, Grupo grupo) {
		super();
		this.cod = cod;
		this.nombre = nombre;
		this.sede = sede;
		this.num = num;
		this.cod_gru = cod_gru;
		this.grupo = grupo;
	}
}
