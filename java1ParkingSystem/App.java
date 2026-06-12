package java1ParkingSystem;

public class App {

    public static void main(String[] args) {


        Parking vehicles[] = {
                new Carparking(),
                new Bikeparking(),
                new Truckparking(),
                new Carparking(),
                new Bikeparking(),
                new Carparking()
        };


        int bike = 0;
        int truck = 0;
        int car = 0;

        int countOfBike = 0;
        int countOfCar = 0;
        int countOfTruck = 0;


        for(Parking v : vehicles) {


            if(v instanceof Carparking) {

                car = car + v.toll();
                countOfCar++;

            } 
            else if(v instanceof Bikeparking) {

                bike = bike + v.toll();
                countOfBike++;

            } 
            else if(v instanceof Truckparking) {

                truck = truck + v.toll();
                countOfTruck++;
            }
        }


        System.out.println("Ajj ka total toll: " + (bike + car + truck));


        System.out.println("Total Cars: " + countOfCar + 
                           " and total was: " + car);


        System.out.println("Total Bikes: " + countOfBike + 
                           " and total was: " + bike);


        System.out.println("Total Trucks: " + countOfTruck + 
                           " and total was: " + truck);
    }
}