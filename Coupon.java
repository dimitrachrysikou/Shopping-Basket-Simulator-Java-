public class Coupon extends Item{
    private double coup;
     
    public Coupon (String description, double coup){
        super(description);
        this.coup = coup;
    }
    
    @Override
    public double value() {
        return -coup;
    }

    public double getCoup(){
        return coup;
    }

    public void setCoup(double coup){
        this.coup = coup;
    }
}
