package Task5;

public class SaaSRevenue {

    public int calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        int base = getBaseRevenue(tier);

        int addonTotal = 0;
        String addonBreakdown = "";

        for (int i = 0; i < addons.length; i++) {
            int value = getAddonValue(addons[i]);
            addonTotal += value;

            addonBreakdown += value;
            if (i < addons.length - 1) {
                addonBreakdown += " + ";
            }
        }

        int subtotal = base + addonTotal;

        System.out.println("Base = " + base);
        System.out.println("Addons = " + addonBreakdown + " = " + addonTotal);
        System.out.println("Subtotal = " + subtotal);

        int afterDiscount = subtotal;

        if (yearly) {
            int discount = (int)(subtotal * 0.15);
            System.out.println("Yearly discount = " + discount);
            afterDiscount = subtotal - discount;
            System.out.println("After discount = " + afterDiscount);
        }

        int referralBonus = referrals * 500;
        System.out.println("Referrals = +" + referralBonus);

        int finalRevenue = afterDiscount + referralBonus;

        return finalRevenue;
    }

    private int getBaseRevenue(String tier) {
        switch (tier) {
            case "BASIC": return 3000;
            case "PRO": return 8000;
            case "ENTERPRISE": return 20000;
            default: return 0;
        }
    }

    private int getAddonValue(String addon) {
        switch (addon) {
            case "STORAGE": return 2000;
            case "SUPPORT": return 5000;
            case "AI-MODULE": return 12000;
            default: return 0;
        }
    }
}