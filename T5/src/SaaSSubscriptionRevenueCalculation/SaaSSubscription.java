package SaaSSubscriptionRevenueCalculation;

class SaaSSubscription {

    // Method 1: Only Tier
    public double calculateRevenue(String tier) {
        return getBaseRevenue(tier);
    }

    // Method 2: Tier + Addons
    public double calculateRevenue(String tier, String[] addons) {
        double base = getBaseRevenue(tier);
        double addonTotal = getAddonRevenue(addons);
        return base + addonTotal;
    }

    // Method 3: Tier + Addons + Yearly + Referrals
    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = getBaseRevenue(tier);
        double addonTotal = getAddonRevenue(addons);

        double subtotal = base + addonTotal;

        if (yearly) {
            double discount = subtotal * 0.15;
            subtotal = subtotal - discount;
        }

        subtotal += referrals * 500;

        return subtotal;
    }

    // Helper method for base revenue
    private double getBaseRevenue(String tier) {
        switch (tier.toUpperCase()) {
            case "BASIC":
                return 3000;
            case "PRO":
                return 8000;
            case "ENTERPRISE":
                return 20000;
            default:
                return 0;
        }
    }

    // Helper method for addons
    private double getAddonRevenue(String[] addons) {

        double total = 0;

        for (String addon : addons) {
            switch (addon.toUpperCase()) {
                case "STORAGE":
                    total += 2000;
                    break;
                case "SUPPORT":
                    total += 5000;
                    break;
                case "AI-MODULE":
                    total += 12000;
                    break;
            }
        }

        return total;
    }
}

