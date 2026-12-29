
public class DiscountEligibility {
    public static void main(String [] args){
        int age = 22;
        boolean isStudent = true;
        if( age >= 60 || isStudent){
            System.out.println("DISCOUNT AVAILABLE");
        } else {
            System.out.println("DISCOUNT NOT AVAILABLE");
        }
    }
    
}
