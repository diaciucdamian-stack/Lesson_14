public class Cash extends Payment {
    @Override
    void processPayment(double amount) {
        System.out.println("Paid " + amount + " using cash");
    }
}
