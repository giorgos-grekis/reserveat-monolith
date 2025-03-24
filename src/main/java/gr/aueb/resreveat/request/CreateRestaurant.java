package gr.aueb.resreveat.request;

import gr.aueb.resreveat.domain.FloorManager;
import gr.aueb.resreveat.domain.Owner;
import gr.aueb.resreveat.representation.RestaurantRepresentation;
import gr.aueb.resreveat.representation.TableRepresentation;
import gr.aueb.resreveat.representation.UserRepresentation;

import java.util.List;

public class CreateRestaurant {
    public RestaurantRepresentation restaurant;
    public List<TableRepresentation> tables;
    public String floorManager;
}
