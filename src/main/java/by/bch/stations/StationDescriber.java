package by.bch.stations;

import java.util.EnumMap;
import java.util.Map;

/** Выдаёт короткое описание станции. */
public class StationDescriber {

    private final Map<StationType, String> descriptions = new EnumMap<>(Map.of(
            StationType.PASSENGER, "пассажирская станция, посадка и высадка",
            StationType.FREIGHT, "грузовая станция, погрузка и выгрузка",
            StationType.SORTING, "сортировочная станция, формирование составов",
            StationType.PORT, "портовая станция, перевалка грузов"));

    public String describe(Station station) {
        String description = descriptions.get(station.getType());
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return station.getName() + ": " + description;
    }
}
