import java.util.Scanner;
class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter date : ");
        int date = sc.nextInt();
        System.out.print("Enter month : ");     
        String month = sc.next();
        int days;
        switch(month){  
            case "January" : days = 31;
            break;      
            case "February" : days = 28;
            break;

            case "March" : days = 31;
            break;
            

            case "April" : days = 30;
            break;  

            case "May" : days = 31;
            break;


            case "June" : days = 30;
            break;
        
            case "July" : days = 31;
            break;

            case "August" : days = 31;
            break;

            case "September" : days = 30;
            break;


            case "October" : days = 31;
            break;


            case "November" : days = 30;
            break;


            case "December" : days = 31;

            break;
            default : days = 0;

        }
        if (days == 0) {
            System.out.println("Invalid month");
        } else {
            System.out.println(days + " days");
            if (date < 1 || date > days) {
                System.out.println("Invalid date");
            }
        }
        sc.close();


    }
}