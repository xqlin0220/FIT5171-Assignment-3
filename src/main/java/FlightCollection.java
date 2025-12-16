import java.util.*;
import java.util.regex.Pattern;

public class FlightCollection {

	private FlightCollection()
	{

	}
	
	protected static ArrayList<Flight> flights = new ArrayList<>();

	public static List<Flight> getFlights() {
		return flights;
	}

	private static final Pattern VALID_ENGLISH_PATTERN = Pattern.compile("^[a-zA-Z\\s'-]+$");

	public static void addFlight(Flight newFlight) {
		if (newFlight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		for(Flight itemFlight : flights) {
			if (itemFlight.getFlightID() == newFlight.getFlightID() || itemFlight.getCode().equals(newFlight.getCode())) {
				throw new IllegalArgumentException("There can't be duplicate flights");
			}
		}
		flights.add(newFlight);
	}

	public static void addFlights(List<Flight> newFlights) {
		if (newFlights.isEmpty() || newFlights.contains(null)) {
			throw new IllegalArgumentException("List is empty");
		}
		Set<Integer> existingIds = new HashSet<>();
		Set<String> existingCodes = new HashSet<>();
		for (Flight existingFlight : flights) {
			existingIds.add(existingFlight.getFlightID());
			existingCodes.add(existingFlight.getCode());
		}

		for (Flight newFlight: newFlights) {
			if (existingIds.contains(newFlight.getFlightID()) || existingCodes.contains(newFlight.getCode())) {
				throw new IllegalArgumentException("There can't be duplicate flights");
			}
			existingIds.add(newFlight.getFlightID());
			existingCodes.add(newFlight.getCode());
		}
		flights.addAll(newFlights);
	}
	
	public static Flight getFlightInfo(String city1, String city2) {
    	if(city1 == null || city2 == null || !VALID_ENGLISH_PATTERN.matcher(city1).matches() || !VALID_ENGLISH_PATTERN.matcher(city2).matches()) {
			throw new IllegalArgumentException("cities cannot be null");
		}

		for (Flight flight : flights) {

			if(flight.getDepartFrom().equals(city1) && flight.getDepartTo().equals(city2)) {
				return flight;
			}
		}

		throw new NoSuchElementException("Flight doesn't exist");

    }
    
    public static Flight getFlightInfo(String city) {
    	if(city == null || !VALID_ENGLISH_PATTERN.matcher(city).matches()) {
			throw new IllegalArgumentException("Please enter valid city");
		}

		for (Flight flight : flights) {
			if(flight.getDepartTo().equals(city)) {
				return flight;
			}
		}
		throw new NoSuchElementException("Flight doesn't exist");

    }
    public static Flight getFlightInfo(int flightId) {
		if (flightId < 0)
		{
			throw new IllegalArgumentException("Please enter valid flight ID");
		}

		for(Flight flight : flights) {
			if(flight.getFlightID() == flightId) {
				return flight;
			}
		}

		throw new NoSuchElementException("Flight does not exist");
    }
}
