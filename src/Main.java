public class Main {
    public static void main(String[] args) {

        InsuranceOffice office = new InsuranceOffice();

        Policy p1 = new Policy("P001", "Vedika", 1000, 2, 60000, true, true);
        Policy p2 = new Policy("P002", "John", 1200, 3, 30000, false, false);
        Policy p3 = new Policy("P003", "Anna", 900, 1, 20000, true, true);

        office.addPolicy(p1);
        office.addPolicy(p2);
        office.addPolicy(p3);

        office.showAllPolicies();

        System.out.println("Total Premium: " + office.calculateTotalPremium());

        System.out.println("Total Policies Created: " + Policy.getCreatedPolicyCount());
    }
}
