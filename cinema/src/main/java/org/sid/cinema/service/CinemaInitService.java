package org.sid.cinema.service;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

import javax.transaction.Transactional;

import org.sid.cinema.dao.ICategorieRespository;
import org.sid.cinema.dao.ICinemaRespository;
import org.sid.cinema.dao.IFilmRespository;
import org.sid.cinema.dao.IPlaceRespository;
import org.sid.cinema.dao.IProjectionRespository;
import org.sid.cinema.dao.ISalleRespository;
import org.sid.cinema.dao.ISeanceRespository;
import org.sid.cinema.dao.ITicketRespository;
import org.sid.cinema.dao.IVilleRespository;
import org.sid.cinema.entities.Categorie;
import org.sid.cinema.entities.Cinema;
import org.sid.cinema.entities.Film;
import org.sid.cinema.entities.Place;
import org.sid.cinema.entities.Projection;
import org.sid.cinema.entities.Salle;
import org.sid.cinema.entities.Seance;
import org.sid.cinema.entities.Ticket;
import org.sid.cinema.entities.Ville;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CinemaInitService implements ICinemaInitService {

	@Autowired
	private IVilleRespository villeRepository;
	
	@Autowired
	private ICinemaRespository cinemaRepository;

	@Autowired
	private ISalleRespository salleRepository;
	
	@Autowired
	private IPlaceRespository placeRepository;
	
	@Autowired
	private ISeanceRespository seanceRepository;
	
	@Autowired
	private IFilmRespository filmRepository;
	
	@Autowired
	private ITicketRespository ticketRepository;
	
	@Autowired
	private IProjectionRespository projectionRepository;
	
	@Autowired
	private ICategorieRespository categorieRepository;
	
	@Override
	public void initVilles() {
		Stream.of("Casablanca","Marrakech","Rabat","Tanger").forEach(nom ->{
		   Ville v=new Ville();
		   v.setNom(nom);
		   villeRepository.save(v);
		});
	}

	@Override
	public void initCinemas() {
		villeRepository.findAll().forEach(ville ->{
			Stream.of("Megarama","IMAX","Founoun","Kolizi","Daouliz").forEach(nom->{
				Cinema cinema=new Cinema();
				cinema.setNom(nom);
				cinema.setNombreSalles(3+(int)(Math.random()*7));
				cinema.setVille(ville);
				cinemaRepository.save(cinema);
			});
		});
	}

	@Override
	public void initSalles() {
		cinemaRepository.findAll().forEach(cinema->{
			for(int i=0;i<cinema.getNombreSalles();i++) {
				Salle salle=new Salle();
				salle.setNom("salle "+(i+1));
				salle.setNombrePlaces(15+(int)(Math.random()*20));
				salle.setCinema(cinema);
				salleRepository.save(salle);
			}
		});
	}

	@Override
	public void initPlaces() {
		salleRepository.findAll().forEach(salle->{
			for(int i=0;i<salle.getNombrePlaces();i++) {
				Place place=new Place();
				place.setNumero(i+1);
				place.setSalle(salle);
				placeRepository.save(place);
			}
		});
	}

	@Override
	public void initSeances() {
		DateFormat dateformat=new SimpleDateFormat("HH:mm");
		Stream.of("12:00","15:00","17:00","19:00","21:00").forEach(s->{
			Seance seance=new Seance();
			try {
				seance.setHeureDebut(dateformat.parse(s));
				seanceRepository.save(seance);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		});
	}

	@Override
	public void initCategories() {
		Stream.of("Histoire","Action","Science-fiction","Drama").forEach(c->{
			Categorie categorie=new Categorie();
			categorie.setNom(c);
			categorieRepository.save(categorie);
		});
	}

	@Override
	public void initFilms() {
		double[] durees=new double[] {1,1.5,2,2.5,3};
		List<Categorie> categories= categorieRepository.findAll();
		Stream.of("predestination","inception","the-hills-have-eyes","john-wick","joker").forEach(f->{
			Film film=new Film();
			film.setTitre(f);
			film.setDuree(durees[new Random().nextInt(durees.length)]);
			film.setPhoto(f+".jpg");
			film.setCategorie(categories.get(new Random().nextInt(categories.size())));
			filmRepository.save(film);
		});
	}

	@Override
	public void initProjections() {
		double[] prices=new double[] {30,50,60,70,90,100};
		List<Film> films=filmRepository.findAll();
		villeRepository.findAll().forEach(ville->{
			ville.getCinemas().forEach(cinema->{
				cinema.getSalles().forEach(salle->{
					int index=new Random().nextInt(films.size());
					Film film=films.get(index);
						seanceRepository.findAll().forEach(seance->{
							Projection projection=new Projection();
							projection.setDateProjection(new Date());
							projection.setPrix(prices[new Random().nextInt(prices.length)]);
							projection.setFilm(film);
							projection.setSalle(salle);
							projection.setSeance(seance);
							projectionRepository.save(projection);
					});
			});
		});
	});
		
	}

	@Override
	public void initTickets() {
		projectionRepository.findAll().forEach(pro->{
			pro.getSalle().getPlaces().forEach(place->{
				Ticket ticket=new Ticket();
				ticket.setPlace(place);
				ticket.setProjection(pro);
				ticket.setPrix(pro.getPrix());
				ticket.setReserve(false);
				ticketRepository.save(ticket);
			});
		});
	}

}
