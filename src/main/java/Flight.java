import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Flight {
    private int flightID;
    private String departTo;
    private String departFrom;
    private String code;
    private String company;
    private Timestamp dateFrom;
    private Timestamp dateTo;
    Airplane airplane;
    public Flight(int flightID, String departTo, String departFrom, String code, String company, Timestamp dateFrom,Timestamp dateTo, Airplane airplane)
    {
            setFlightID(flightID);
            setDepartTo(departTo);
            setDepartFrom(departFrom);
            setCode(code);
            setCompany(company);
            setDateTo(dateTo);
            setDateFrom(dateFrom);
            this.airplane = airplane;
    }

    public int getFlightID() {
        return flightID;
    }

    public void setFlightID(int flightid) {
        if (flightid < 0) {
            throw new IllegalArgumentException("Flight ID is invalid");
        }
        this.flightID = flightid;
    }

    public String getDepartTo() {
        return departTo;
    }

    public void setDepartTo(String departTo) {
        if (departTo == null) {
            throw new IllegalArgumentException("Depart to cannot be null");
        }
        this.departTo = departTo;
    }

    public String getDepartFrom() {
        return departFrom;
    }

    public void setDepartFrom(String departFrom) {
        if (departFrom == null) {
            throw new IllegalArgumentException("Depart from cannot be null");
        }
        this.departFrom = departFrom;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null) {
            throw new IllegalArgumentException("Code cannot be null");
        }
        this.code = code;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        if (company == null) {
            throw new IllegalArgumentException("Company cannot be null");
        }
        this.company = company;
    }

    public Timestamp getDateFrom() {
        return dateFrom;
    }

    public String getFormattedDateFrom() {
        return formatTimestamp(this.dateFrom);
    }

    public void setDateFrom(Timestamp dateFrom) {
        if (dateFrom == null) {
            throw new IllegalArgumentException("Date from should not be null");
        }
        if (this.dateTo != null && dateFrom.after(this.dateTo)) {
            throw new IllegalArgumentException("Date from must be before date to");
        }
        this.dateFrom = dateFrom;
    }

    public Timestamp getDateTo() {
        return dateTo;
    }

    public String getFormattedDateTo() {
        return formatTimestamp(this.dateTo);
    }

    public void setDateTo(Timestamp dateTo) {
        if (dateTo == null) {
            throw new IllegalArgumentException("Date from cannot be null");
        }
        if (this.dateFrom != null && dateTo.before(this.dateFrom)) {
            throw new IllegalArgumentException("Date to must be after date from");
        }
        this.dateTo = dateTo;
    }

    public void setAirplane(Airplane airplane) {
        if (airplane == null) {
            throw new IllegalArgumentException("Date from cannot be null");
        }
        this.airplane = airplane;
    }

    public Airplane getAirplane() {
        return airplane;
    }

    private String formatTimestamp(Timestamp timestamp) {
        LocalDateTime dateTime = timestamp.toLocalDateTime();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss");
        return dateTime.format(formatter);
    }

    public String toString()
    {
            return "Flight{" + airplane.toString() +
                    ", date to=" +  getFormattedDateTo() + ", " + '\'' +
                    ", date from='" + getFormattedDateFrom() + '\'' +
                    ", depart from='" + getDepartFrom() + '\'' +
                    ", depart to='" + getDepartTo() + '\'' +
                    ", code=" + getCode() + '\'' +
                    ", company=" + getCompany() + '\'' +
                    '}';
    }
}
