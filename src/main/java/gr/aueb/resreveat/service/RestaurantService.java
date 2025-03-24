package gr.aueb.resreveat.service;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.domain.*;
import gr.aueb.resreveat.persistence.*;
import gr.aueb.resreveat.representation.*;
import gr.aueb.resreveat.request.CreateRestaurant;
import gr.aueb.resreveat.util.RepresentationValidator;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequestScoped
public class RestaurantService {

    @Inject
    RestaurantMapper restaurantMapper;

    @Inject
    ScheduleMapper scheduleMapper;

    @Inject
    PeakZoneMapper peakZoneMapper;

    @Inject
    RestaurantRepository restaurantRepository;

    @Inject
    ScheduleRepository scheduleRepository;

    @Inject
    PeakZoneRepository peakZoneRepository;

    @Inject
    TableMapper tableMapper;

    @Inject
    TableRepository tableRepository;

    @Inject
    UserRepository userRepository;

    @Transactional
    public Response getRestaurant(Integer id){
        Restaurant restaurant = restaurantRepository.findRestaurantById(id);
        if(restaurant == null){
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        List<Schedule> schedules = scheduleRepository.findScheduleForRestaurant(restaurant.getId());
        restaurant.setSchedules(new HashSet<>(schedules));

        List<PeakZone> zones = peakZoneRepository.getPeakZoneForRestaurant(restaurant.getId());
        restaurant.setPeakZones(new HashSet<>(zones));

        return Response.ok(restaurantMapper.toRepresentation(restaurant)).build();
    }

    @Transactional
    public List<RestaurantRepresentation> getAllRestaurants(String cuisine){
        List<Restaurant> restaurants;
        if (cuisine != null && !cuisine.isEmpty()){
            restaurants = restaurantRepository.findAllRestaurantsFilter(cuisine);
        }
        else{
            restaurants = restaurantRepository.findAllRestaurants();
        }

        for (Restaurant restaurant : restaurants) {
            List<Schedule> schedules = scheduleRepository.findScheduleForRestaurant(restaurant.getId());
            restaurant.setSchedules(new HashSet<>(schedules));

            List<PeakZone> zones = peakZoneRepository.getPeakZoneForRestaurant(restaurant.getId());
            restaurant.setPeakZones(new HashSet<>(zones));
        }

        return  restaurantMapper.toRepresentationList(restaurants);
    }

    @Transactional
    public Response addRestaurant(RestaurantRepresentation restaurantRepresentation, List<TableRepresentation> tables, String manager, String owner){
        if(!RepresentationValidator.validateNotNullFields(restaurantRepresentation)){
            return Response.status(Response.Status.BAD_REQUEST).build();
        }

        if(manager.isEmpty()){
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity("Provider manager username is empty.")
                    .build();
        }

        Restaurant r = restaurantMapper.toModel(restaurantRepresentation);
        restaurantRepository.persist(r);

        for(GeneralScheduleRepresentation gsr : restaurantRepresentation.generalSchedules){
            GeneralSchedule gs = scheduleMapper.toModel(gsr);
            r.addSchedule(gs);
            scheduleRepository.insertGeneralSchedule(gs);
        }

        for(SpecialScheduleRepresentation ssr : restaurantRepresentation.specialSchedules){
            SpecialSchedule ss = scheduleMapper.toModel(ssr);
            r.addSchedule(ss);
            scheduleRepository.insertSpecificSchedule(ss);
        }

        for(PeakZoneRepresentation pz : restaurantRepresentation.peakZones){
            PeakZone zone = peakZoneMapper.toModel(pz);
            zone.setRestaurant(r);
            peakZoneRepository.insertPeakZone(zone);
        }

        for(TableRepresentation tre : tables){
            Table table = tableMapper.toModel(tre);
            r.addTable(table);
            tableRepository.persist(table);
        }

        User storedManager = userRepository.findManagerByUsername(manager);
        if(storedManager == null){
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(String.format("Floor Manager %s does not exist", manager))
                    .build();
        }
        r.setManager((FloorManager) storedManager);

        User storedOwner = userRepository.findOwnerByUsername(owner);
        if(storedOwner == null){
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(String.format("Owner %s does not exist", owner))
                    .build();
        }
        r.setOwner((Owner) storedOwner);

        CreateRestaurant response = new CreateRestaurant();
        response.restaurant = restaurantMapper.toRepresentation(r);
        response.tables = tableMapper.toRepresentationList(new ArrayList<>(r.getTables()));
        response.floorManager = r.getManager().getUsername();

        return Response.ok().entity(response).build();
    }
}
