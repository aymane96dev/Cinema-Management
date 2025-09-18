import { Component, OnInit } from '@angular/core';
import { CinemaService } from '../services/cinema.service';

@Component({
  selector: 'app-cinema',
  templateUrl: './cinema.component.html',
  styleUrls: ['./cinema.component.css']
})
export class CinemaComponent implements OnInit {

  public villes; public cinemas; public salles;public projections;public places;
  public currentVille;public curretCinema;
  public currentProjection;
  public selectedTickets;

  constructor(public cinemaService:CinemaService) {
   }

  ngOnInit(): void {
     this.cinemaService.getVilles().subscribe(
       ville => this.villes = ville,
       error => console.log(error)
     )
  }

  onGetCinemas(ville)
  {
    this.currentVille=ville;
    this.salles=undefined;
    this.cinemaService.getCinemas(ville).subscribe(
      cinema => this.cinemas= cinema,
      error=> console.log(error)
    )
  }

  onGetSalles(c)
  {
    this.curretCinema=c;
    this.cinemaService.getSalles(c).subscribe(salle =>{
      this.salles = salle;
      this.salles._embedded.salles.forEach(salle => {
        this.cinemaService.getProjections(salle).subscribe(data=>
          salle.projections = data 
        )
      });
      error=> console.log(error);
     }
    )
  }

  onGetTicketsPlaces(p)
  {
    this.currentProjection=p;
    this.cinemaService.getTicketsPlaces(p).subscribe(data=>{
      this.currentProjection.tickets = data,
      this.selectedTickets=[];
      error=> console.log(error)
    })
  }

  onSelectTicket(ticket)
  {
    if(!ticket.selected){
      ticket.selected=true;
      this.selectedTickets.push(ticket);
    }else{
      ticket.selected=false;
      this.selectedTickets.splice(this.selectedTickets.indexof(ticket,1));
    }
  }

  onPayTickets(dataform)
  {
     let tickets=[];
     this.selectedTickets.forEach(ticket=> {
       tickets.push(ticket.id);
     });
     dataform.tickets=tickets;
       this.cinemaService.PayerTickets(dataform).subscribe(result=>{
           this.onGetTicketsPlaces(this.currentProjection),
           error=> console.log(error)
          }
        )
  }

  getTicketClass(ticket)
  {
    let str="btn ";
    if(ticket.reserve==true)
    {
      str+="btn-danger ticket";
    }else if(ticket.selected){
      str+="btn-warning ticket"; 
    }else{
      str+="btn-success ticket";
    }
    return str;
  }

}
