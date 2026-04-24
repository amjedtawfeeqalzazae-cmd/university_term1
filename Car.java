public class Car {
    String nameCar;
    int priceCar;
    String colorCar;
    int modelCar;
    int maxSpeedCar;

    public void mod(int mode) {
        if (mode > 2015)
            modelCar = mode;
        else
            System.out.println("Sorry,we don't accept this model ");
    }
     public void setNameCar(String nameCar) {
        this.nameCar = nameCar;
    }

    public String getNameCar() {
         return nameCar;
    }
    public void printCar() {
        System.out.println("Name Car "+this.nameCar+"\nPrice Car "+this.priceCar+"\nColor Car "+this.colorCar);
    }
}
