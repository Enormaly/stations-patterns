# Диаграммы классов: Observer и Strategy

Вариант 6. На диаграммах подписаны роли участников шаблонов.

## Observer (Наблюдатель)

Роли: `StationRegistry` — издатель (Subject), `StationListener` — подписчик (Observer),
конкретный подписчик (в коде это лямбда-выражение или отдельный класс) получает уведомления
о добавлении станции.

```mermaid
classDiagram
    direction LR

    class StationRegistry {
        <<Издатель (Subject)>>
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(StationListener listener) void
        +add(Station station) void
        +getStations() List~Station~
    }

    class StationListener {
        <<Подписчик (Observer)>>
        +stationAdded(Station station) void
    }

    class ConcreteListener {
        <<Конкретный подписчик>>
        +stationAdded(Station station) void
    }

    StationRegistry o-- "*" StationListener : "хранит подписчиков"
    StationListener <|.. ConcreteListener : "реализует"
    StationRegistry ..> Station : "уведомляет о новой"
```

В `StationRegistry.add(...)` после добавления станции выполняется цикл оповещения:

```java
for (StationListener listener : listeners) {
    listener.stationAdded(station);
}
```

## Strategy (Стратегия)

Роли: `TariffStrategy` — стратегия, `StandardTariff` и `DiscountTariff` — конкретные стратегии,
`TariffCalculator` — контекст, который хранит выбранную стратегию и делегирует ей расчёт.

```mermaid
classDiagram
    direction LR

    class TariffCalculator {
        <<Контекст>>
        -TariffStrategy strategy
        +TariffCalculator(TariffStrategy strategy)
        +setStrategy(TariffStrategy strategy) void
        +calculate(int wagons) double
    }

    class TariffStrategy {
        <<Стратегия>>
        +cost(int wagons) double
    }

    class StandardTariff {
        <<Конкретная стратегия>>
        +cost(int wagons) double
    }

    class DiscountTariff {
        <<Конкретная стратегия>>
        +cost(int wagons) double
    }

    TariffCalculator o--> TariffStrategy : "strategy"
    TariffStrategy <|.. StandardTariff : "реализует"
    TariffStrategy <|.. DiscountTariff : "реализует"
```

В `TariffCalculator.calculate(...)` выбор алгоритма сведён к вызову метода стратегии:

```java
public double calculate(int wagons) {
    return strategy.cost(wagons);
}
```
