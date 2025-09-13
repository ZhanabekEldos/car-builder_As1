public class Main {
    public static void main(String[]args){
        Car car1=new Car.Builder()
                .brand("KIA")
                .model("K5")
                .color("Black")
                .year(2023)
                .hasSunroof(true)
                .hasGPS(true)
                .doors(4)
                .build();
        Car car2=new Car.Builder()
                .brand("Mercedes")
                .model("S 63 amg")
                .color("Black")
                .year(2025)
                .hasSunroof(true)
                .hasGPS(true)
                .doors(4)
                .build();
        System.out.println(car1);
        System.out.println(car2);
    }
}
