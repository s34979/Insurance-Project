public class Policy {

    private String policyNumber;
    private String clientName;
    private double basePremium;
    private int riskLevel;
    private double vehicleValue;
    private boolean hasAlarm;
    private boolean claimFreeClient;

    private static int createdPolicyCount = 0;
    private static final double ADMINISTRATIVE_FEE = 50.0;

    public Policy(String policyNumber, String clientName, double basePremium,
                  int riskLevel, double vehicleValue,
                  boolean hasAlarm, boolean claimFreeClient) {

        this.policyNumber = policyNumber;
        this.clientName = clientName;
        this.basePremium = basePremium;
        this.riskLevel = riskLevel;
        this.vehicleValue = vehicleValue;
        this.hasAlarm = hasAlarm;
        this.claimFreeClient = claimFreeClient;

        createdPolicyCount++;
    }

    public double calculateFinalPremium() {
        double premium = basePremium;

        premium += riskLevel * 100;

        if (vehicleValue > 50000) {
            premium += 200;
        }

        if (hasAlarm) {
            premium -= 100;
        }

        if (claimFreeClient) {
            premium -= 150;
        }

        return premium + ADMINISTRATIVE_FEE;
    }

    public double calculateRenewalPremium() {
        return calculateFinalPremium() * 0.9; // 10% discount
    }

    public String getRiskSummary() {
        return "Risk level: " + riskLevel;
    }

    public static int getCreatedPolicyCount() {
        return createdPolicyCount;
    }

    @Override
    public String toString() {
        return "Policy{" +
                "policyNumber='" + policyNumber + '\'' +
                ", clientName='" + clientName + '\'' +
                ", finalPremium=" + calculateFinalPremium() +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Policy other = (Policy) obj;
        return this.policyNumber.equals(other.policyNumber);
    }

    @Override
    public int hashCode() {
        return policyNumber.hashCode();
    }
}
