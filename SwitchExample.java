import java.util.Scanner;
class SwitchExample{
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter The Number :");
		
        int key = sc.nextInt();


		switch (key) 
		{
		case 1 : {
			int a = sc.nextInt();
		    int b = sc.nextInt(); 
			int sum = a+b;
			System.out.println("Addition : " + sum);
			break;
		}
	    case 2 : {
	    	int a = sc.nextInt();
		    int b = sc.nextInt();
	    	int sub = a-b;
	    	System.out.println("Substraction  :" + sub);
	    	break;
	    }
	    case 3 : {
	    	int a = sc.nextInt();
		    int b = sc.nextInt();
	    	int mul = a*b;
	    	System.out.println("Multiplication  :" + mul);
	    	break;
		}
	    case 4 : {
	    	int a = sc.nextInt();
		    int b = sc.nextInt();
	    	int div = a/b;
	    	System.out.println("Division  :" + div);
	    	break;
	    }
    }
  }
}
