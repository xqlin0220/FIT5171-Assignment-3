public class Airplane
{
    private int airplaneID;
    private String airplaneModel;
    private int businessSitsNumber;
    private int economySitsNumber;
    private int crewSitsNumber;

    public Airplane() {}

    public Airplane(int airplaneID, String airplaneModel, int businessSeatsNumber, int economySeatsNumber, int crewSeatsNumber) throws IllegalArgumentException
    {
        setAirplaneID(airplaneID);
        setAirplaneModel(airplaneModel);
        setBusinessSitsNumber(businessSeatsNumber);
        setEconomySitsNumber(economySeatsNumber);
        setCrewSitsNumber(crewSeatsNumber);
    }

    public int getAirplaneID() {
        return airplaneID;
    }

    public void setAirplaneID(int airplaneID) {
        if(airplaneID < 0)
        {
            throw new IllegalArgumentException("Invalid airplane ID.");
        }
        else
        {
            this.airplaneID = airplaneID;
        }
    }

    public String getAirplaneModel() {
        return airplaneModel;
    }

    public void setAirplaneModel(String airplaneModel) {
        if(airplaneModel == null || airplaneModel.isEmpty())
        {
            throw new IllegalArgumentException("Invalid airplane model.");
        }
        else
        {
            this.airplaneModel = airplaneModel;
        }
    }

    public int getBusinessSitsNumber() {
        return businessSitsNumber;
    }

    public void setBusinessSitsNumber(int businessSitsNumber) {
        if (checkSeatsNumber(businessSitsNumber)) {
            this.businessSitsNumber = businessSitsNumber;
        }
        else
        {
            throw new IllegalArgumentException("Invalid number of business seats.");
        }
    }

    public int getEconomySitsNumber() {
        return economySitsNumber;
    }

    public void setEconomySitsNumber(int economSitsNumber) {
        if (checkSeatsNumber(economSitsNumber)) {
            this.economySitsNumber = economSitsNumber;
        }
        else
        {
            throw new IllegalArgumentException("Invalid number of economy seats.");
        }
    }

    public int getCrewSitsNumber() {
        return crewSitsNumber;
    }

    public void setCrewSitsNumber(int crewSitsNumber) {
        if (checkSeatsNumber(crewSitsNumber)) {
            this.crewSitsNumber = crewSitsNumber;
        }
        else
        {
            throw new IllegalArgumentException("Invalid number of crew seats.");
        }
    }

    public String toString()
    {
        return "Airplane{" +
                "model=" + getAirplaneModel() + '\'' +
                ", business sits=" + getBusinessSitsNumber() + '\'' +
                ", economy sits=" + getEconomySitsNumber() + '\'' +
                ", crew sits=" + getCrewSitsNumber() + '\'' +
                '}';
    }

    public static Airplane getAirPlaneInfo(int airplaneID) {
        if (airplaneID == 1) {
            return new Airplane(1, "Boeing 777", 22, 170, 10);
        } else if (airplaneID == 2) {
            return new Airplane(2, "Airbus A330", 18, 100, 8);
        } else {
            return null;
        }
    }

    public boolean checkSeatsNumber(int seatNumber) {
        return seatNumber >= 1 && seatNumber <= 300;
    }
}