class TaxCalculation{
    public static void main(String[] args){
        Tax indiaTax = new IndiaTax();
        Tax usTax = new USTax();
        double inTotal = indiaTax.calculateTax(100);
        double usTotal = usTax.calculateTax(100);

        System.out.println(inTotal);
        System.out.println(usTotal);

    }
}
interface Tax{
    public double calculateTax(double amount);
}

class IndiaTax implements Tax{
    @Override
    public double calculateTax(double amount){
        return amount * 0.18;
    }
}

class USTax implements Tax{
    @Override
    public double calculateTax(double amount){
        return amount * 0.10;
    }
}