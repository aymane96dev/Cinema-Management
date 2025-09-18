package org.sid.cinema.entities;

import java.io.Serializable;
import java.util.Collection;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

@Entity
public class Cinema implements Serializable{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
		
	private String nom;
	private double longitude,latitude,altitude;
	private int nombreSalles;
	
	@OneToMany(mappedBy = "cinema")
	private Collection<Salle> salles;
	
	@ManyToOne
	private Ville ville;
	
	public Cinema() {
		super();
	}

	public Cinema(Long id, String nom, double longitude, double latitude, double altitude, int nombreSalles,
			Ville ville) {
		super();
		this.id = id;
		this.nom = nom;
		this.longitude = longitude;
		this.latitude = latitude;
		this.altitude = altitude;
		this.nombreSalles = nombreSalles;
		this.ville = ville;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getAltitude() {
		return altitude;
	}

	public void setAltitude(double altitude) {
		this.altitude = altitude;
	}

	public int getNombreSalles() {
		return nombreSalles;
	}

	public void setNombreSalles(int nombreSalles) {
		this.nombreSalles = nombreSalles;
	}

	public void setSalles(Collection<Salle> salles) {
		this.salles = salles;
	}

	public void setVille(Ville ville) {
		this.ville = ville;
	}

	public Collection<Salle> getSalles() {
		return salles;
	}

	public Ville getVille() {
		return ville;
	}

	@Override
	public String toString() {
		return "Cinema [id=" + id + ", nom=" + nom + ", longitude=" + longitude + ", latitude=" + latitude
				+ ", altitude=" + altitude + ", nombreSalles=" + nombreSalles + "]";
	}
	
}
