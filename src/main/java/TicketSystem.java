import java.util.*;
import java.util.regex.Pattern;
import java.util.logging.Logger;

public class TicketSystem{
    Logger logger = Logger.getLogger(getClass().getName());
    Passenger passenger = new Passenger.Builder()
            .firstName("Dan")
            .secondName("Murphy")
            .age(100)
            .gender("Man")
            .email("lm@domain.com")
            .phoneNumber("0423115611")
            .passport("EL2299")
            .cardNumber("222333444555")
            .securityCode(23)
            .build();
    Ticket ticket = new Ticket();
    Flight flight;
    Scanner in = new Scanner(System.in);

    private static final Pattern VALID_ENGLISH_PATTERN = Pattern.compile("^[a-zA-Z\\s'-]+$");

    public TicketSystem() {
        new Passenger.Builder()
                .firstName("John")
                .secondName("Doe")
                .age(30)
                .gender("Male")
                .build();

        ticket = new Ticket();
    }

    public void showTicket() {
        try {
            System.out.println("You have bought a ticket for flight " + flight.getDepartFrom() + " - " + flight.getDepartTo() + "\n\nDetails:");
            String ticketInfo = this.ticket.toString();
            System.out.println(ticketInfo);
        } catch (NullPointerException e) {
            // Do nothing
        }
    }

    public void buyTicket(int ticketID)
    //method for buying one ticket with direct flight
    {
        int flightID = 0;

        //select ticket where ticket_id="+ticket_id"
        Ticket validTicket = TicketCollection.getTicketInfo(ticketID);

        //if there is a valid ticket id was input then we buy it, otherwise show message
        if(validTicket == null) {
            System.out.println("This ticket does not exist.");
            return;
        }

        if(validTicket.ticketStatus()) {
            System.out.println("Ticket is purchased by another passenger");

        }
        else{

            flightID = validTicket.getFlight().getFlightID();

            int purch = requestInfo();

            if (purch == 0)
            {
                return;
            } else
            {

                flight = FlightCollection.getFlightInfo(flightID);

                Airplane airplane = flight.getAirplane();

                ticket = TicketCollection.getTicketInfo(ticketID);

                changeSitNumber(ticket, airplane);

            }
            System.out.println("Your bill: " + ticket.getPrice() + "\n");

            System.out.println("Enter your card number:");
            String cardNumber = in.nextLine();
            passenger.setCardNumber(cardNumber);

            System.out.println("Enter your security code:");
            int securityCode = in.nextInt();
            passenger.setSecurityCode(securityCode);

            System.out.println("Purchase Success");
        }
    }

    @SuppressWarnings("null")
    public void buyTicket(int ticketIDFirst, int ticketIDSecond){
        //method for buying two tickets with transfer flight
        int flightIDFirst = 0;

        int flightIDSecond = 0;

        String message = ticketIDFirst + " " + ticketIDSecond;
        System.out.println(message);

        Ticket validTicketFirst = TicketCollection.getTicketInfo(ticketIDFirst);

        Ticket validTicketSecond = TicketCollection.getTicketInfo(ticketIDSecond);


        System.out.println("Processing...");

        //if there is a valid ticket id was input then we buy it, otherwise show message


        if(validTicketFirst==null || validTicketSecond==null) {
            System.out.println("This ticket does not exist.");
            return;
        }
        if(validTicketFirst.ticketStatus() || validTicketSecond.ticketStatus()) {
            System.out.println("Ticket is purchased by another passenger");
        }

        else
        {
            flightIDFirst = validTicketFirst.getFlight().getFlightID();

            flightIDSecond = validTicketSecond.getFlight().getFlightID();



            int purch = requestInfo();

            if (purch == 0)
            {
                // Do nothing
            }
            else
            {

                Flight flightFirst = FlightCollection.getFlightInfo(flightIDFirst);
                Flight flightSecond = FlightCollection.getFlightInfo(flightIDSecond);

                Airplane airplaneFirst = flightFirst.getAirplane();
                Airplane airplaneSecond = flightSecond.getAirplane();


                Ticket ticketFirst = TicketCollection.getTicketInfo(ticketIDFirst);
                Ticket ticketSecond = TicketCollection.getTicketInfo(ticketIDSecond);
                ticketFirst.setPassenger(passenger);

                changeSitNumber(ticketFirst, airplaneFirst);

                System.out.println("--*-*-*");

                changeSitNumber(ticketSecond, airplaneSecond);

                System.out.println("--*-*--");
                ticket.setPassenger(passenger);
                ticket.setPrice(ticketFirst.getPrice() + ticketSecond.getPrice());

                System.out.println("Your bill: " + ticket.getPrice() + "\n");

                System.out.println("Enter your card number:");

                String cardNumber = in.nextLine();
                passenger.setCardNumber(cardNumber);

                System.out.println("Enter your security code:");
                int securityCode = in.nextInt();
                passenger.setSecurityCode(securityCode);

                System.out.println("Purchase Success");
            }

        }

    }

    public void chooseTicket(String city1, String city2){

        if (city1 == null || city2 == null || !VALID_ENGLISH_PATTERN.matcher(city1).matches() || !VALID_ENGLISH_PATTERN.matcher(city2).matches()) {
            throw new IllegalArgumentException("Please enter a valid city name");
        }


        //search for direct flight from city1 to city2
        try {
            flight = FlightCollection.getFlightInfo(city1, city2);

            System.out.println("Here are the tickets");

            TicketCollection.getAllTickets();

            System.out.println("\nEnter ID of ticket you want to choose:");

            int ticketID = in.nextInt();
            in.nextLine();

            //validate ticker here

            //buy ticket here
            buyTicket(ticketID);
        } catch (Exception e) {

            // If the Exception is that no flight exists, try to find two-way trips
            findTwoWayTrip(e, city1, city2);

        }
    }

    public void findTwoWayTrip(Exception exception, String city1, String city2){
        int counter = 1;
        int idFirst = 0;
        int idSecond = 0;

        if(exception.getMessage().equals("Flight doesn't exist")) {
            System.out.println("Finding connecting flights");

            try {
                Flight departTo = FlightCollection.getFlightInfo(city2);

                String connectCity = departTo.getDepartFrom();

                try {
                    Flight flightConnectingTwoCities = FlightCollection.getFlightInfo(city1, connectCity);

                    if (flightConnectingTwoCities != null) {

                        String message = "There is special way to go there. And it is transfer way, like above. Way №" + counter;
                        System.out.println(message);

                        idFirst = departTo.getFlightID();

                        idSecond = flightConnectingTwoCities.getFlightID();

                        counter++;

                        buyTicket(idFirst, idSecond);
                    }

                    if (counter <= 1) {
                        System.out.println("Could not find any possible variants");
                    }
                } catch (Exception e){
                    System.out.println("There is no possible variants");
                }

            } catch (Exception e2) {
                System.out.println("Couldn't find any alternative flights");
            }

        }
    }

    public int requestInfo(){
        System.out.println("Enter your First Name: ");
        String firstName = in.nextLine();
        passenger.setFirstName(firstName);


        System.out.println("Enter your Second name:");
        String secondName = in.nextLine();
        passenger.setSecondName(secondName); //setting passengers info

        System.out.println("Enter your age:");
        int age = in.nextInt();
        in.nextLine();
        passenger.setAge(age);

        System.out.println("Enter your gender: ");
        String gender = in.nextLine();
        passenger.setGender(gender);

        System.out.println("Enter your e-mail address");
        String email = in.nextLine();
        passenger.setEmail(email);

        System.out.println("Enter your phone number (+7):");
        String phoneNumber = in.nextLine();
        passenger.setPhoneNumber(phoneNumber);

        System.out.println("Enter your passport number:");
        String passportNumber = in.nextLine();
        passenger.setPassport(passportNumber);

        System.out.println("Do you want to purchase?\n 1-YES 0-NO");
        int purch = in.nextInt();
        in.nextLine();

        return purch;
    }

    public void changeSitNumber(Ticket ticket, Airplane airplane){
        if (ticket.getClassVip())
        {
            airplane.setBusinessSitsNumber(airplane.getBusinessSitsNumber() - 1);
        } else
        {
            airplane.setEconomySitsNumber(airplane.getEconomySitsNumber() - 1);
        }
    }
}


