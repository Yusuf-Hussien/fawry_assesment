package radar;

import radar.enums.CarType;
import radar.enums.SeatBeltStatus;

public class Observation {

    private final String plateNumber;
    private final String date;
    private final CarType carType;
    private final int speed;
    private final SeatBeltStatus seatBeltStatus;

    public Observation(String plateNumber, String date, CarType caType, int speed, SeatBeltStatus seatBeltStatus) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = caType;
        this.speed = speed;
        this.seatBeltStatus = seatBeltStatus;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getDate() {
        return date;
    }

    public CarType getCarType() {
        return carType;
    }

    public int getSpeed() {
        return speed;
    }

    public SeatBeltStatus getSeatBeltStatus() {
        return seatBeltStatus;
    }
}
