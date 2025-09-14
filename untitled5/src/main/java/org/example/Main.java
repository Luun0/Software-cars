package org.example;
public class Main {
    public static void main(String[] args) {
        Car bmw = Car.builder()
                .brand("BMW")
                .model("M5")
                .year(2020)
                .color("Black")
                .transmission("Automatic")
                .horsePower(600)
                .build();

        Car lada = Car.builder()
                .brand("Lada")
                .model("Granta")
                .year(2018)
                .color("white")
                .transmission("Manual")
                .horsePower(106)
                .build();

        System.out.println(lada);
        lada.setColor("red");
        lada.setHorsePower(120);
        System.out.println(bmw);
        System.out.println(lada);

    }
}