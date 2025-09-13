public class Car{
    private final String brand;
    private final String model;
    private final String color;
    private final int year;
    private final boolean hasSunroof;
    private final boolean hasGPS;
    private final int doors;

    private Car(Builder builder){
        this.brand= builder.brand;
        this.model= builder.model;
        this.color= builder.color;
        this.year= builder.year;
        this.hasSunroof= builder.hasSunroof;
        this.hasGPS= builder.hasGPS;
        this.doors= builder.doors;
    }
    public static class Builder{
        private String brand;
        private String model;
        private String color;
        private int year;
        private boolean hasSunroof;
        private boolean hasGPS;
        private int doors;

        public Builder brand(String brand){
            this.brand= brand;
            return this;
        }
        public Builder model(String model){
            this.model=model;
            return this;
        }
        public Builder color(String color){
            this.color=color;
            return this;
        }
        public Builder year(int year){
            this.year=year;
            return this;
        }
        public Builder hasSunroof(boolean hasSunroof){
            this.hasSunroof=hasSunroof;
            return this;
        }
        public Builder hasGPS(boolean hasGPS){
            this.hasGPS=hasGPS;
            return this;
        }
        public Builder doors(int doors){
            this.doors=doors;
            return this;
        }
        public Car build(){
            return new Car(this);
        }
    }
    @Override
    public String toString(){
        return brand+ " " +model+" (" +year+ "), Color: "+color + ", Sunroof: "
                +hasSunroof+ ", GPS: " + hasGPS + ", Doors: " + doors;
    }
}
