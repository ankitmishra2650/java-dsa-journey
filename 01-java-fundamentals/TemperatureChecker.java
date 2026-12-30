public class TemperatureChecker {
    public static void main(String[] args){
        int temprature = 28;
        if (temprature > 35){
            System.out.println("Very Hot");
        }else if(temprature > 25){
            System.out.println("Warm");
        }else if (temprature > 15){
            System.out.println("Pleasant");
        }else{
            System.out.println("Cold");
        }
        
    }
    
}
