public class Main {

    public static void main(String[] args) {

        HomeInsurance insurance = new HomeInsurance();

        System.out.println(insurance);

        // Testing setters
        insurance.setName("My House Insurance");
        insurance.setPremium(1500);
        insurance.setExcess(700);
        insurance.setAmountInsured(300000);

        System.out.println("\nAfter updating:");
        System.out.println(insurance);

        // Testing getters
        System.out.println("\nInsurance Details:");
        System.out.println("Name: " + insurance.getName());
        System.out.println("Premium: " + insurance.getPremium());
        System.out.println("Excess: " + insurance.getExcess());
        System.out.println("Amount Insured: " + insurance.getAmountInsured());
    }
}


class HomeInsurance {

    private String name;
    private double premium;
    private double excess;
    private double amountInsured;


    public HomeInsurance() {
        this.name = "Default Home";
        this.premium = 1000.0;
        this.excess = 500.0;
        this.amountInsured = 200000.0;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public double getPremium() {
        return premium;
    }


    public void setPremium(double premium) {
        this.premium = premium;
    }


    public double getExcess() {
        return excess;
    }


    public void setExcess(double excess) {
        this.excess = excess;
    }


    public double getAmountInsured() {
        return amountInsured;
    }


    public void setAmountInsured(double amountInsured) {
        this.amountInsured = amountInsured;
    }


    @Override
    public String toString() {
        return "HomeInsurance [name=" + name +
                ", premium=" + premium +
                ", excess=" + excess +
                ", amountInsured=" + amountInsured + "]";
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        HomeInsurance other = (HomeInsurance) obj;

        return name.equals(other.name)
                && premium == other.premium
                && excess == other.excess
                && amountInsured == other.amountInsured;
    }


    @Override
    public int hashCode() {

        int result = name.hashCode();

        result = 31 * result + Double.valueOf(premium).hashCode();
        result = 31 * result + Double.valueOf(excess).hashCode();
        result = 31 * result + Double.valueOf(amountInsured).hashCode();

        return result;
    }
}