

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

public class colorsGame {

	public static void main(String[] args) {
		int changer = 0;
		do
		{
		
		
		
				
			System.out.println("Would you please choose one of the 4 options from the menu:");
			System.out.println("1-read the first 16 names of colors from a file colors.txt.");
			System.out.println("2-read the first 10 names of colors from a file colors.txt.");
			System.out.println("3-read the first 5 names of colors from a file colors.txt.");
			System.out.println("4-Exit from the program");
			
			System.out.println("(Use thge numbers on the side, use an integer)\nEnter an option: ");
			
			Scanner keyboard=new Scanner(System.in);
			int opt=keyboard.nextInt();
			int count=0;
			int r=2;
			
			boolean playAgain=true;
			int pass=0;
			
			int words=0;
			
			String C1 = "black";
			String C2 = "white";
			String C3 = "gray";
			String C4 = "silver";
			String C5 = "maroon";
			String C6 = "red";
			String C7 = "purple";
			String C8 = "fuchsia";
			String C9 = "green";
			String C10 = "lime";
			String C11 = "olive";
			String C12 = "yellow";
			String C13 = "navy";
			String C14 = "blue";
			String C15 = "teal";
			String C16 = "aqua";
			
					
			
			
			if(opt==1) 
			{
				
				try 
				{	
					File file=new File("colors.txt");
					Scanner keyboard1=new Scanner(file);
					while(keyboard1.hasNext())
					{
						System.out.println(keyboard1.nextLine());
						words++;
					}			
				
				}
		
			
		
		        catch(FileNotFoundException e) 
				{			
			         System.out.println("File was not found");
			    	
				}
		
	
		        
		        
		        	
		        	for(int j=0;j<3;j++) {
		        		System.out.println("");
		        		System.out.println("I am thinking of a color\nIt is  among one of the ones above?\nEnter your guess: ");
		        		Random rand=new Random();
		
		
	
		        		String num=keyboard.nextLine();
		        		keyboard.nextLine();
	
	
		        		int chance =1+rand.nextInt(words);
		 
		        		for(int i=1;i<=16;i++) 
		        		{
		        			if(i==1&&i==chance) 
		        			{
		        				System.out.println("I was thinking of "+C1);
		        			}
		        			if(i==2&&i==chance) 
		        			{
		        				System.out.println("I was thinking of "+C2);
		        			}
							if(i==3&&i==chance) 
							{
								System.out.println("I was thinking of "+C3);
							}
							if(i==4&&i==chance) 
							{
								System.out.println("I was thinking of "+C4);
							}
							if(i==5&&i==chance) 
							{
								System.out.println("I was thinking of "+C5);
							}
							if(i==6&&i==chance) 
							{
								System.out.println("I was thinking of "+C6);
							}
							if(i==7&&i==chance) 
							{
								System.out.println("I was thinking of "+C7);
							}
							if(i==8&&i==chance) 
							{
								System.out.println("I was thinking of "+C8);
							}
							if(i==9&&i==chance) 
							{
								System.out.println("I was thinking of "+C9);
							}
							if(i==10&&i==chance) 
							{
								System.out.println("I was thinking of "+C10);
							}
							if(i==11&&i==chance) 
							{
								System.out.println("I was thinking of "+C11);
							}
							if(i==12&&i==chance) 
							{
								System.out.println("I was thinking of "+C12);
							}
							if(i==13&&i==chance) 
							{
								System.out.println("I was thinking of "+C13);
							}
							if(i==14&&i==chance)
							{
								System.out.println("I was thinking of "+C14);
							}
							if(i==15&&i==chance) 
							{
								System.out.println("I was thinking of "+C15);
							}
							if(i==16&&i==chance) 
							{
								System.out.println("I was thinking of "+C16);
							}
							
							if(chance==1&&num==C1) 
							{
								pass++;
							}
							if(chance==2&&num==C2) 
							{
								pass++;
							}
							if(chance==3&&num==C3) 
							{
								pass++;
							}
							if(chance==4&&num==C4) 
							{
								pass++;
							}
							if(chance==5&&num==C5) 
							{
								pass++;
							}
							if(chance==6&&num==C6) 
							{
								pass++;
							}
							if(chance==7&&num==C7) 
							{
								pass++;
							}
							if(chance==8&&num==C8)
							{
								pass++;
							}
							if(chance==9&&num==C9) 
							{
								pass++;
							}
							if(chance==10&&num==C10) 
							{
								pass++;
							}
							if(chance==11&&num==C11) 
							{
								pass++;
							}
							if(chance==12&&num==C12) 
							{
								pass++;
							}
							if(chance==113&&num==C13)
							{
								pass++;
							}
							if(chance==14&&num==C14)
							{
								pass++;
							}
							if(chance==15&&num==C15)
							{
								pass++;
							}
							if(chance==16&&num==C16) 
							{
								pass++;
							}
							
				
		        		}
			
			
			
		        		if(r<4) 
		        		{
		        			System.out.println();
		        			System.out.println("Round "+r );
		        			
		        		}
		        		r++;
		        		
		        		
				
		
	
		
		
		        	}
		        	System.out.println();
		        	System.out.println("You passed "+pass+" out of 3");
		        	System.out.println();
		        	System.out.println("Would you like to play again?");
		        	System.out.println("Use 'y' for yes and 'n' for no");
		        	Scanner scanner=new Scanner(System.in);
		        	String ent=scanner.next();
		        	changer= (int)ent.charAt(0);

		
	
		
	
				
		       
		
			}else if(opt==2) 
			{	
				try {
					File file=new File("colors.txt");
					Scanner keyboard1=new Scanner(file);
					while(keyboard1.hasNext()&&count<10) 
					{
					System.out.println(keyboard1.nextLine());
					count++;
					}
					}catch(FileNotFoundException e)
					{			
				     System.out.println("File was not found");
						
					}
				
				
					for(int j=0;j<3;j++) 
					{
						
						System.out.println("");
					
						if(r<4) 
						{
							
							System.out.println();
							System.out.println("Round "+r );
							
						}
						r++;
							
						
					
						System.out.println("I am thinking of a color\nIt is  among one of the ones above?\nEnter your guess: ");
						Random rand=new Random();
					
					
				
						String num=keyboard.nextLine();
						keyboard.nextLine();
				
				
						
						int chance =rand.nextInt(10);
					 
						for(int i=1;i<=10;i++) 
						{
							
							if(i==1&&i==chance)
							{
								System.out.println("I was thinking of "+C1);
							}
							if(i==2&&i==chance) 
							{
								System.out.println("I was thinking of "+C2);
							}
							if(i==3&&i==chance) 
							{
								System.out.println("I was thinking of "+C3);
							}
							if(i==4&&i==chance) 
							{
								System.out.println("I was thinking of "+C4);
							}
							if(i==5&&i==chance) 
							{
								System.out.println("I was thinking of "+C5);
							}
							if(i==6&&i==chance) 
							{
								System.out.println("I was thinking of "+C6);
							}
							if(i==7&&i==chance) 
							{
								System.out.println("I was thinking of "+C7);
							}
							if(i==8&&i==chance) 
							{
								System.out.println("I was thinking of "+C8);
							}
							if(i==9&&i==chance) 
							{
								System.out.println("I was thinking of "+C9);
							}
							if(i==10&&i==chance) 
							{
								System.out.println("I was thinking of "+C10);
							}
							if(chance==1&&num==C1) 
							{
								pass++;
							}
							if(chance==2&&num==C2) 
							{
								pass++;
							}
							if(chance==3&&num==C3) 
							{
								pass++;
							}
							if(chance==4&&num==C4) 
							{
								pass++;
							}
							if(chance==5&&num==C5) 
							{
								pass++;
							}
							if(chance==6&&num==C6) 
							{
								pass++;
							}
							if(chance==7&&num==C7) 
							{
								pass++;
							}
							if(chance==8&&num==C8)
							{
								pass++;
							}
							if(chance==9&&num==C9) 
							{
								pass++;
							}
							if(chance==10&&num==C10) 
							{
								pass++;
							}
							
							
							
							
							
						}
						
						
						
						
					
				
					
					
					}
					System.out.println();
		        	System.out.println("You passed "+pass+" out of 3");

					System.out.println("Would you like to play again?");
					System.out.println("Use 'y' for yes and 'n' for no");
					Scanner scanner=new Scanner(System.in);
					String ent=scanner.next();
					  changer= (int)ent.charAt(0);

					
				
					
				
							
				
					
					
				
			}else if(opt==3)
			{
				try {
					File file=new File("colors.txt");
					Scanner keyboard1=new Scanner(file);
					while(keyboard1.hasNext()&&count<5) 
					{
						System.out.println(keyboard1.nextLine());
						count++;
					}
					}catch(FileNotFoundException e) 
					{			
						System.out.println("File was not found");
						
					}
				
				
					for(int j=0;j<3;j++) 
					{
						System.out.println("");
						System.out.println("I am thinking of a color\nIt is  among one of the ones above?\nEnter your guess: ");
						Random rand=new Random();
					
					
				
						String num=keyboard.nextLine();
						keyboard.nextLine();
				
				
						int chance =rand.nextInt(5);
					 
						for(int i=1;i<=5;i++)
						{
							if(i==1&&i==chance) 
							{
								System.out.println("I was thinking of "+C1);
							}
							if(i==2&&i==chance) 
							{
								System.out.println("I was thinking of "+C2);
							}
							if(i==3&&i==chance) 
							{
								System.out.println("I was thinking of "+C3);
							}
							if(i==4&&i==chance) 
							{
								System.out.println("I was thinking of "+C4);
							}
							if(i==5&&i==chance) 
							{
								System.out.println("I was thinking of "+C5);
							}
							if(chance==1&&num==C1) 
							{
								pass++;
							}
							if(chance==2&&num==C2) 
							{
								pass++;
							}
							if(chance==3&&num==C3) 
							{
								pass++;
							}
							if(chance==4&&num==C4) 
							{
								pass++;
							}
							if(chance==5&&num==C5) 
							{
								pass++;
							}
							
							
							
							
							
						}
						
						
						
						if(r<4) 
						{
							
							System.out.println();
							System.out.println("Round "+r );
							
						}
						r++;
							
							
					
				
					
					
					}
					System.out.println();
		        	System.out.println("You passed "+pass+" out of 3");
					System.out.println("Would you like to play again?");
					System.out.println("Use 'y' for yes and 'n' for no");
					Scanner scanner=new Scanner(System.in);
					String ent=scanner.next();
					  changer= (int)ent.charAt(0);

					
				
					
				
							
					
				
			}
						
			
			else if(opt==4) 
			{
				
				;
				
				
			}
		 }while(changer==121||changer==89);
			
			
			
			
			
			
			
	}
			
			}	
			
			
		
			
			

		

	


