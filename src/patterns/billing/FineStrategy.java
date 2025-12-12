package patterns.billing;

public interface FineStrategy {
    double calculateFine(int daysOverdue);
}
