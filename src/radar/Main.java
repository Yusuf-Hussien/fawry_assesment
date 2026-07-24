package radar;

import radar.enums.CarType;
import radar.enums.SeatBeltStatus;
import radar.rules.SeatBeltRule;
import radar.rules.SpeedLimitRule;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Radar radar = new Radar(List.of(
                new SeatBeltRule(),
                new SpeedLimitRule(CarType.PRIVATE, 80, 300),
                new SpeedLimitRule(CarType.TRUCK,   60, 400),
                new SpeedLimitRule(CarType.BUS,     70, 350)
        ));

        radar.proccess(new Observation(
                "ABC1234",
                "2026-07-23",
                CarType.PRIVATE,
                94,
                SeatBeltStatus.NOT_FASTENED)
        );

        radar.proccess(new Observation(
                "TRK5678",
                "2026-07-24",
                CarType.TRUCK,
                55,
                SeatBeltStatus.FASTENED)
        );

        radar.proccess(new Observation(
                "TRK9999",
                "2026-07-25",
                CarType.TRUCK,
                75,
                SeatBeltStatus.FASTENED)
        );

        radar.proccess(new Observation(
                "BUS9999",
                "2026-07-26",
                CarType.BUS,
                65,
                SeatBeltStatus.NOT_FASTENED)
        );

        radar.proccess(new Observation(
                "CAR9999",
                "2026-07-27",
                CarType.PRIVATE,
                70,
                SeatBeltStatus.FASTENED)
        );


        radar.printAllFines();
        radar.printRuleStatistics();
    }
}
