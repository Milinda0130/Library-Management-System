package patterns.billing;

public class FacultyFineStrategy implements FineStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        return daysOverdue * 0.10;
    }
}
