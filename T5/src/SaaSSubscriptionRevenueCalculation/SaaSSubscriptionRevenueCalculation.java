package SaaSSubscriptionRevenueCalculation;


// Main Class
public class SaaSSubscriptionRevenueCalculation {

    public static void main(String[] args) {

        SaaSSubscription subscription = new SaaSSubscription();

        // Hardcoded Data
        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        double base = subscription.calculateRevenue(tier);
        double addonTotal = subscription.calculateRevenue(tier, addons) - base;
        double subtotal = base + addonTotal;
        double discount = yearly ? subtotal * 0.15 : 0;
        double afterDiscount = subtotal - discount;
        double finalRevenue = subscription.calculateRevenue(tier, addons, yearly, referrals);

        // Printing detailed breakdown as required
        System.out.println("Base = " + (int)base);
        System.out.println("Addons = 2000 + 12000 = " + (int)addonTotal);
        System.out.println("Subtotal = " + (int)subtotal);
        System.out.println("Yearly discount = " + (int)discount);
        System.out.println("After discount = " + (int)afterDiscount);
        System.out.println("Referrals = +" + (referrals * 500));
        System.out.println("Final Revenue = " + (int)finalRevenue);
    }
}