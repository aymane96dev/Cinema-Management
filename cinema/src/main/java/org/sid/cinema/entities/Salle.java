package org.sid.cinema.entities;

import java.io.Serializable;
import java.util.Collection;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

@Entity
public class Salle implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nom;
	private int nombrePlaces;
	
	@ManyToOne
	@JsonProperty(access = Access.WRITE_ONLY)
	private Cinema cinema;
	
	@OneToMany(mappedBy = "salle")
	@JsonProperty(access = Access.WRITE_ONLY)
	private Collection<Place> places;
	
	@OneToMany(mappedBy = "salle")
	@JsonProperty(access = Access.WRITE_ONLY)
	private Collection<Projection> projections;

	public Salle() {
		super();
	}

	public Salle(Long id, String nom, int nombrePlaces, Cinema cinema) {
		super();
		this.id = id;
		this.nom = nom;
		this.nombrePlaces = nombrePlaces;
		this.cinema = cinema;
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

	public int getNombrePlaces() {
		return nombrePlaces;
	}

	public void setNombrePlaces(int nombrePlaces) {
		this.nombrePlaces = nombrePlaces;
	}

	public Cinema getCinema() {
		return cinema;
	}

	public void setCinema(Cinema cinema) {
		this.cinema = cinema;
	}

	public void setPlaces(Collection<Place> places) {
		this.places = places;
	}

	public void setProjections(Collection<Projection> projections) {
		this.projections = projections;
	}

	public Collection<Place> getPlaces() {
		return places;
	}

	public Collection<Projection> getProjections() {
		return projections;
	}

	@Override
	public String toString() {
		return "Salle [id=" + id + ", nom=" + nom + ", nombrePlaces=" + nombrePlaces + ", cinema=" + cinema + "]";
	}
}
