package org.sid.cinema.web;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.sid.cinema.dao.IFilmRespository;
import org.sid.cinema.dao.ITicketRespository;
import org.sid.cinema.entities.Film;
import org.sid.cinema.entities.Ticket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CinemaRestController {

	@Autowired
	private IFilmRespository filmRepo;
	
	@Autowired
	private ITicketRespository ticketRepo;
	
	@GetMapping(path = "/listFilms/{id}",produces = MediaType.IMAGE_JPEG_VALUE)
	public byte[] image(@PathVariable(value = "id") Long id) throws IOException
	{
		Film film= filmRepo.findById(id).get();
		String photoName= film.getPhoto();
		File file=new File(System.getProperty("user.home")+"/cinema/images/"+photoName);
		Path path=Paths.get(file.toURI());
		return Files.readAllBytes(path);
	}
	
	@PostMapping(path = "/payerTickets")
	@Transactional
	@CrossOrigin("*")
	public void payerTickets(@RequestBody TicketForm ticketform)
	{
		List<Ticket> tickets=new ArrayList<Ticket>();
		ticketform.getTickets().forEach(id->{
			Ticket ticket= ticketRepo.findById(id).get();
			ticket.setNomClient(ticketform.getNomClient());
			ticket.setReserve(true);
			ticket.setCodePayement(ticketform.getCodePayement());
			ticketRepo.save(ticket);
			tickets.add(ticket);
		});
	}
}

class TicketForm{
	
	private String nomClient;
	private int codePayement;
	private List<Long> tickets=new ArrayList<>();
	
	public String getNomClient() {
		return nomClient;
	}
	public void setNomClient(String nomClient) {
		this.nomClient = nomClient;
	}
	public List<Long> getTickets() {
		return tickets;
	}
	public void setTickets(List<Long> tickets) {
		this.tickets = tickets;
	}
	public int getCodePayement() {
		return codePayement;
	}
	public void setCodePayement(int codePayement) {
		this.codePayement = codePayement;
	}
}
