class DaysInWeek{
public static void main(String[] args){
  int daynum=5;
 if(daynum>=1 && daynum<=7){
 switch(daynum){
     	case 1 : System.out.println("Monday");break;
	case 2 : System.out.println("Tuesday");break;
	case 3 : System.out.println("Wednesday");break;
	case 4 : System.out.println("Thursday");break;
	case 5 : System.out.println("Friday");break;
	case 6 : System.out.println("Saturday");break;
     default :System.out.println("Sunday");
}
}
}
}