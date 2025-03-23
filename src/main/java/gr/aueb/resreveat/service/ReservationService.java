package gr.aueb.resreveat.service;


import gr.aueb.resreveat.domain.Reservation;
import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.persistence.ReservationRepository;
import gr.aueb.resreveat.persistence.UserRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotAuthorizedException;

import java.util.List;

@RequestScoped
public class ReservationService {

    @Inject
    ReservationRepository reservationRepository;

        public List<Reservation> superUserGetAllReservations(String username, String password) {
        //  Αν δεν δοθούν στοιχεία, απορρίπτουμε το αίτημα
        if (username == null || password == null) {
            throw new NotAuthorizedException("Missing username or password.");
        }

        //  Αν τα credentials δεν είναι "userUser"
        if (!"superUser".equals(username) || !"superUser".equals(password)) {
            throw new ForbiddenException("Access denied");
        }

        return reservationRepository.findAllReservations();
    }

}
