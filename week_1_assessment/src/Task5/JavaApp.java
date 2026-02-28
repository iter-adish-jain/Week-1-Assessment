package Task5;

public class JavaApp {

	public static void execution() {
		SaaSRevenue revenue = new SaaSRevenue();

        
        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        int finalRevenue = revenue.calculateRevenue(tier, addons, yearly, referrals);

        System.out.println("Final Revenue = " + finalRevenue);

	}

}
