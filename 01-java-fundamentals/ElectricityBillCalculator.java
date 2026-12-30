public class ElectricityBillCalculator {
    public static void main(String[] args){
        int units = 250;
        if(units > 300){
            System.out.println("High Consumption");
        }else if(units > 200){
            System.out.println("Moderate consumption");
        }else if(units > 100){
            System.out.println("Normal Consumption");
        }else{
            System.out.println("Low Consumption");
        }
    }
    
}
