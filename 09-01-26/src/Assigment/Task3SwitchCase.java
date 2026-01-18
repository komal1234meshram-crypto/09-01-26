package Assigment;
import java. util.Scanner;


public class Task3SwitchCase {

	public static void main(String[] args) {
		//Day Type Identifier
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter day num between 1 to 7 :");
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1://Monday working day
			System.out.println("Working Day");
		break;
		case 2://Tuesday
			System.out.println("Working Day");
		break;
		case 3://Wednesday working day
			System.out.println("Working Day");
		break;
		case 4://Thursday working day
			System.out.println("Working Day");
		break;
		case 5://Friday working day
			System.out.println("Working Day");
		break;
		case 6://Saturday Weekend
			System.out.println("Weekend");
		break;
		case 7://Sunday Weekend
			System.out.println("Weekend");
		break;
		default://
			System.out.println("Invalid Choice");
		
		}
		sc.close();
		
	}
}