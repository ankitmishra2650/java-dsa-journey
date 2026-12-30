public class ScholarshipEligibility {
    public static void main(String [] args){
        int marks = 90;
        int familyIncome = 250000;
        if(marks >= 85){
            if(familyIncome < 300000){
                System.out.println("Full Scholarship");
            } else {System.out.println("Partial Scholarship");
            }
        }else{
            System.out.println("Not Eligible");
        }

    }
    
}
