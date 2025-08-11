package builder;

public class Car {
    private final String engine;
    private final Integer wheels;
    private final Boolean cargoComponent;
    private final Boolean sportSpoiler;
    private final Boolean crane;

    public static class CarBuilder {
        //Required params
        private final String engine;
        private final Integer wheels;

        //Optional params
        private Boolean cargoComponent = false;
        private Boolean sportSpoiler = false;
        private Boolean crane = false;

        public CarBuilder(String engine, Integer wheels) {
            this.engine = engine;
            this.wheels = wheels;
        }

        public CarBuilder setCargoComponent(Boolean cargoComponent) {
            this.cargoComponent = cargoComponent;
            return this;
        }

        public CarBuilder setSportSpoiler(Boolean sportSpoiler) {
            this.sportSpoiler = sportSpoiler;
            return this;
        }

        public CarBuilder setCrane(Boolean crane) {
            this.crane = crane;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }

    private Car(CarBuilder builder) {
        this.engine = builder.engine;
        this.wheels = builder.wheels;
        this.cargoComponent = builder.cargoComponent;
        this.sportSpoiler = builder.sportSpoiler;
        this.crane = builder.crane;
    }

    @Override
    public String toString() {
        return "Car{" +
                "engine='" + engine + '\'' +
                ", wheels=" + wheels +
                ", cargoComponent=" + cargoComponent +
                ", sportSpoiler=" + sportSpoiler +
                ", crane=" + crane +
                '}';
    }
}
