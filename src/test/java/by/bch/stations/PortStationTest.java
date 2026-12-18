package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Проверка нового типа станции PORT (вариант 6). */
class PortStationTest {
    @Test
    void portDescription() {
        Station station = StationFactory.create(StationType.PORT, "Пинск");
        assertEquals("Пинск: портовая станция, перевалка грузов",
                new StationDescriber().describe(station));
    }
}
