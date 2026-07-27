public class HomeInsurance {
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
        return "HomeInsurance [name=" + name + ", premium=" + premium + ", excess=" + excess + ", amountInsured="
                + amountInsured + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        long temp;
        temp = Double.doubleToLongBits(premium);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(excess);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(amountInsured);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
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
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (Double.doubleToLongBits(premium) != Double.doubleToLongBits(other.premium))
            return false;
        if (Double.doubleToLongBits(excess) != Double.doubleToLongBits(other.excess))
            return false;
        if (Double.doubleToLongBits(amountInsured) != Double.doubleToLongBits(other.amountInsured))
            return false;
        return true;
    }


}