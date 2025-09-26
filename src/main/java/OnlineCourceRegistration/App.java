package OnlineCourceRegistration;

import java.util.Scanner;

import online.crud.CRUD;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       CRUD cr=new CRUD();
       
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter 1 to Register For Course :");
       System.out.println("Enter 2 Get All Registration Details :");
       System.out.println("Enter 3 to Update Fees :");
       System.out.println("Enter 4 to Delete Registration by ID :");
       
       int i=sc.nextInt();
       
       switch (i) {
	case 1:{
		cr.add();
		break;
	}
	case 2:{
		cr.getAll();
		break;
	}
	case 3:{
		cr.update();
		break;
	}
	case 4:{
		cr.delete();
		break;
	}
		
		
	}
    }
}
