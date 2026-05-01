# Restaurant Reservation Service

**Team Work**
This project was developed collaboratively by:
- [mikel-kyriakou](https://github.com/mikel-kyriakou)
- [ThanosGeorgakopoulos](https://github.com/ThanosGeorgakopoulos)

## Tech Stack
* **Language:** Java 21
* **Framework:** Quarkus 3.17.7
* **Architecture:** Monolithic

---

## Description:

The concept involves the development of a comprehensive online reservation platform for restaurants, catering to both owners and users. Owners have the ability to register their restaurant, providing information about the location, type of cuisine, contact phone number, and operating hours. Users can search for restaurants based on specific criteria (location, cuisine type, operating hours). Through the platform, users can make, cancel, and review reservations. The application will offer personalized recommendations based on each user's profile (recommendation system). At the same time, the application supports different access levels, with secure login for both users and owners, ensuring that every function is executed by authorized parties. The application aims to improve the experience for both users and owners, offering a solution for more effective reservation management in the food service sector.

### Specifications:

- A prerequisite for using the service is the **registration of restaurant owners and customers**.
- When **submitting a reservation**:<br/>
    1. The user will need to provide the following information:<br/>
  >>- The **number of people** for the reservation<br/>
  >>- The **time slot for the reservation**. Specifically, they can choose one of the following options: Breakfast, brunch, lunch, dinner<br/>
  >>- The **desired reservation time**. The duration of each reservation is calculated at 2 hours.<br/>
    2. The system will reserve a suitable table that is available for the specific time slot and has sufficient seating for the people in the reservation.<br/>
    3. The system will ensure that the **arrival times for consecutive reservations of the same table** are at least **2 hours** apart.<br/>
    4. In the event that **there is no table availability to fulfill the customer's reservation, the system will attempt to redistribute the reservations across tables.**<br/>
    5. If a reservation request **cannot be fulfilled, an appropriate message will be displayed to the user**.

- When recording the **restaurant details**, the owner:
    1. The owner will have the ability to appoint a **store manager**<br/>- Each restaurant will have one manager.
    2. Will record the **restaurant tables** with their numbering.
    3. Maximum number of people they can accommodate (e.g., 4-5 people for single tables, 8-10 people for double tables, etc.).
    4. The **peak time slots** will be determined by the owner of each restaurant.<br/> - They will register all or some of the following options: Season, days, and hours.
    5. The **operating hours** for each day as well as **specific days of the year related to an important event**.
    6. Information regarding the restaurant's contact details and location.
    7. The type of cuisine offered.

- The **store manager**:
    1. Will make telephone confirmations of reservations and will confirm or cancel the system's reservations.<br/>
    2. Will record the arrival of customers. If a customer is one hour late from the declared arrival time, the reservation will be automatically canceled.<br/>

- **Additional Customer Options:**<br/>
    1. Rating (1-5) and commenting on restaurants.<br/> **Note**: The customer does not necessarily need to have made a reservation to rate or leave a comment on a restaurant.
    2. Ability to search based on the customer's preferences.

- **Reservation Status:** (Status)
    1. Pending: Initial reservation status.
    2. Confirmed: Reservation confirmation following communication between the store manager and the customer.
    3. Canceled: Reservation cancellation either by the customer or the restaurant manager.
    4. Complete: Successful completion of the reservation.
    5. Expired: Expiration of the waiting time during which the reservation is kept open.<br/>
       <img src="./docs/images/State-Machine-Diagram.png" alt="Alt Text" width="250" height="250" object-fit="cover">


- **The system will provide statistics to the owners regarding the store's occupancy per time slot and day.**

# Domain Model

<img src="./docs/images/domain-model.png" alt="Alt Text" width="700" height="500" object-fit="cover">