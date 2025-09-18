import { Injectable } from '@angular/core';
import {  HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class CinemaService {

  public host="http://localhost:9090"
  constructor(private http:HttpClient) 
  {

  }

  public getVilles()
  {
    return this.http.get(`${this.host}/villes`);
  }

  public getCinemas(ville)
  {
    return this.http.get(ville._links.cinemas.href);
  }

  public getSalles(cinema)
  {
    return this.http.get(cinema._links.salles.href);
  }

  public getProjections(salle)
  {
    let url= salle._links.projections.href.replace("{?projection}","");
    return this.http.get(url+"?projection=p1");
  }

  public getTicketsPlaces(p)
  {
    let url= p._links.tickets.href.replace("{?projection}","");
    return this.http.get(url+"?projection=ticketProj");
  }

  public PayerTickets(data)
  {
    return this.http.post(`${this.host}/payerTickets`,data);
  }
}
