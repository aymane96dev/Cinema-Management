package org.sid.cinema.entities;

import java.io.Serializable;
import java.util.Collection;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Ville implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nom;
	private double longitude,latitude,altitude;
	
	@OneToMany(mappedBy = "ville")
	private Collection<Cinema> cinemas;

	public Ville() {
		super();
	}

	public Ville(Long id, String nom, double longitude, double latitude, double altitude) {
		super();
		this.id = id;
		this.nom = nom;
		this.longitude = longitude;
		this.latitude = latitude;
		this.altitude = altitude;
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

	public void setCinemas(Collection<Cinema> cinemas) {
		this.cinemas = cinemas;
	}

	public Collection<Cinema> getCinemas() {
		return cinemas;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	@Override
	public String toString() {
		return "Ville [id=" + id + ", nom=" + nom + ", longitude=" + longitude + ", latitude=" + latitude
				+ ", altitude=" + altitude + ", cinemas=" + cinemas + "]";
	}
	
}
