public class ExamEligibility {
    public static void main(String[]args){
        int attendance = 80;
        boolean feespaid = true;
        if(attendance >= 75){
            if(feespaid){
                System.out.println("Eligible for exam");
            }else{
                System.out.println("Pay fees first");
            }
        }else{
            System.out.println("Attendance Shortage");
        }
    }
    
}
