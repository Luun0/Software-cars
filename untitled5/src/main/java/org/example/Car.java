package org.example;

public class Car {
    private final String brand;
    private final String model;
    private final int year_of_manufacture;
    private String color;
    private final String transmission;
    private int horsePower;

    private Car(CarBuilder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.year_of_manufacture = builder.year_of_manufacture;
        this.color = builder.color;
        this.transmission = builder.transmission;
        this.horsePower = builder.horsePower;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year_of_manufacture=" + year_of_manufacture +
                ", color='" + color + '\'' +
                ", transmission='" + transmission + '\'' +
                ", horsePower=" + horsePower +
                '}';
    }

    public static CarBuilder builder() {
        return new CarBuilder();
    }


    public static class CarBuilder {
        private String brand;
        private String model;
        private int year_of_manufacture;
        private String color;
        private String transmission;
        private int horsePower;

        public CarBuilder brand(String brand) {
            this.brand = brand;
            return this;
        }

        public CarBuilder model(String model) {
            this.model = model;
            return this;
        }

        public CarBuilder year(int year) {
            this.year_of_manufacture = year;
            return this;
        }

        public CarBuilder color(String color) {
            this.color = color;
            return this;
        }

        public CarBuilder transmission(String transmission) {
            this.transmission = transmission;
            return this;
        }

        public CarBuilder horsePower(int horsePower) {
            this.horsePower = horsePower;
            return this;
        }

        public Car build() {
            return new Car(this);
        }

    }
}

