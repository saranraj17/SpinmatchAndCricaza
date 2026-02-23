package Com.operator;
//
public class IncrementDecrementOperator {



public static void main (String []args) {
    int a = 10;
    int b= a++;
    System.out.println(a--);
    System.out.println(++b);
    int c=--a;
    System.out.println(++c);
    System.out.println(b--);
    System.out.println(--a);
    System.out.println(c--);
    System.out.println(a--);
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
    

}
}


//public class IncrementDecrementOperator {
//	
//	public static void main ( String [] args) {
//		
//		int i = 5 ;
//		
//		int temp ;
//		temp = i;
//		i++;
//		i = temp; // you will get answer as 5 
//		temp = i;    // you will get answer as 6
//		
//		//or 
//		
//		//i = i++;
//		
//		System.out.println(i); 
//	}
//	
//}





