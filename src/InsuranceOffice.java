import java.util.ArrayList;

public class InsuranceOffice {

    private ArrayList<Policy> policies;

    public InsuranceOffice() {
        policies = new ArrayList<>();
    }

    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    public void showAllPolicies() {
        for (Policy p : policies) {
            System.out.println(p);
        }
    }

    public double calculateTotalPremium() {
        double sum = 0;
        for (Policy p : policies) {
            sum += p.calculateFinalPremium();
        }
        return sum;
    }
}
