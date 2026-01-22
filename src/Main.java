public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        double height = 1.87;
        int weight = 98;
        int bmi = service.calculate(weight, height);
        System.out.println(bmi);
        System.out.println(service.calculate(55, 1.62));
        System.out.println(service.calculate(97, 1.74));
        System.out.println(service.calculate(61, 1.82));


    }
}