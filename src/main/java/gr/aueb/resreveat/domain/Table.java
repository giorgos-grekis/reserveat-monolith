package gr.aueb.resreveat.domain;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@Entity
@jakarta.persistence.Table(name = "tables")
public class Table {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Integer id;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Column(name = "table_number", nullable = false)
    private Integer tableNumber;


    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

//    @OneToMany(mappedBy = "table", cascade = CascadeType.ALL, orphanRemoval = true)
//    private Set<Reservation> reservations = new HashSet<>();

    public Table() {
    }

    public Table(Integer capacity) {
        this.capacity = capacity;
    }

    public Table(Integer capacity, Restaurant restaurant) {
        this.capacity = capacity;
        this.restaurant = restaurant;
    }

    public Table(Integer tableNumber, Integer capacity, Restaurant restaurant) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.restaurant = restaurant;
    }

    public Integer getTableNumber() {
        return tableNumber;
    }

    // ✅ Προσθήκη setter
    public void setTableNumber(Integer tableNumber) {
        this.tableNumber = tableNumber;
    }



//    public Set<Reservation> getReservations() {
//        return reservations;
//    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Table table = (Table) o;

        if (id != null) return id.equals(table.id) && Objects.equals(capacity, table.capacity) && Objects.equals(tableNumber, table.tableNumber);

        return Objects.equals(capacity, table.capacity) && Objects.equals(tableNumber, table.tableNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, capacity, tableNumber);
    }
}
