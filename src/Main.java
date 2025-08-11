import builder.Car;
import singleton.Singleton;
import util.MathUtil;

public class Main {
    public static void main(String[] args) {
        Car car = new Car.CarBuilder("caterpillar 3512b", 4).setCargoComponent(true).build();
        System.out.println(car.toString());

        Singleton singleton = Singleton.getInstance();

        Integer sum = MathUtil.getSum(2,2);
        System.out.println(sum);
    }


}