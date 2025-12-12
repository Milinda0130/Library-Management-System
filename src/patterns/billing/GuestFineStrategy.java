package patterns.billing;

public class GuestFineStrategy implements FineStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        return daysOverdue * 1.00;
    }
}
