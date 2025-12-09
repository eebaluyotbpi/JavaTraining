package bpi.activity.five;
import java.util.Scanner;

import bpi.activity.five.StudentGrading.GradeResult;



public class StudentForm {
	
	public static Scanner scan = new Scanner(System.in); //So we do not need to define the scanner
	
	//student

	//Class for average
	public static class Average{
		double stud_ave;
		String stud_status;
		
		//constructor
		public Average(double stud_ave, String stud_status) {
			this.stud_ave = stud_ave;
			this.stud_status = stud_status;
			
		}
	}
	public static class Student {
		  String stud_name;
	      int stud_id;
	      double[] stud_grades;
	      
	      //creating method student info and passing the parameters from Student class//
	      public  Student(String stud_name, int stud_id,double[] stud_grades ) {
	    	  this.stud_name = stud_name;
	    	  this.stud_id = stud_id;
	    	  this.stud_grades = stud_grades;
	    	  
	      }
	      
//	      public Average compute_average_student() {
//	    	  double stud_age = 0;
//	    	  double stud_grad = 0;
//	    	  
//	    	  
//	      }
	      public  Average compute_student_ave() {
	  		double stud_ave = 0.00;
	  		double sum_of_grade = 0.00;
	  		for (int i = 0; i < this.stud_grades.length ; i++) {
	              sum_of_grade += this.stud_grades[i];
	          }
	          String status = "";
	          stud_ave = sum_of_grade / this.stud_grades.length;
	          if (stud_ave < 75.0)
	              status = "FAIL";
	          else
	              status = "PASS";
	          return new Average(stud_ave, status);
	    	}//compute_student_ave
	      
	      

	     public void display_student_computed_average() {
	    	 Average results = compute_student_ave();
	    	 System.out.printf("Average: %.2f%n", results.stud_ave);
	    	 System.out.println("Status: " + results.stud_status);
	     }//display student computed average
	     
	     
	   //display_student_info
	     public void display_student_info() {
	            System.out.println("\n====== STUDENT DETAILS ======");
	            System.out.println("Student Name: " + this.stud_name);
	            System.out.println("Student ID: " + this.stud_id);
	            Average results = compute_student_ave();
	            System.out.printf("Average Grade: %.2f%n", results.stud_ave);
	            System.out.println("Status: " + results.stud_status);
	            System.out.println("=============================");

	        } //display_student_info()
	}
	
	//show the menu
	public static void showMenu(){
		System.out.println("==== Student Grading System ====\n"
				+ "A - Add Student Information\n"
				+ "B - Compute Student Average\n"
				+ "C - Display Student Information\n"
				+ "D - Exit\n");
    } 
	
	

	public static Student get_student_info() {
		System.out.println("==== Add Student Information ====");
		System.out.print("Enter Student Name: ");
		String student_name = scan.nextLine();
		System.out.println("Enter Student ID: ");
		int student_id = scan.nextInt();
		System.out.println("Enter number of subjects:");
		int student_no_subjects = scan.nextInt();
		
		//This will print how many lines or subjects based on the student subjects
		 double[] grades = new double[student_no_subjects];
	        for(int i = 0; i < student_no_subjects; i++){
	            System.out.print("Enter grade for subject " + (i + 1) + ": ");
	            grades[i] = scan.nextDouble();
	        }
	    scan.nextLine();
	    System.out.println("===== STUDENT SAVED =====\n");
	        return new Student(student_name, student_id, grades); //returning the stored data to Student using the parameters
		
	}//get_student_info
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean isExit = false;
		Student stud_info = null;
		
	       while (!isExit) {//WHILE
	    	   showMenu();
	    	   System.out.println("Please Select from the Option :"); 	
	    	   String selectedOpt = scan.nextLine();
	            switch (selectedOpt.toUpperCase()) {
	                case "A":   //Input Student information
	                	stud_info = get_student_info();
	                    break;
	                case "B":
	                	if(stud_info == null) System.out.println("No student data yet. Please choose option A in the menu.");
	                	else
	                		stud_info.display_student_computed_average();
	                		break;
	                case "C":   //
	                	if(stud_info == null) System.out.println("Please enter student info first (Option A)");
	                	else 
	                		stud_info.display_student_info();
	                	break;
	                case "D" :
	                	isExit = true;
	                	break;
	            } //switch
	        } // while
	       if (isExit = true) {
	    	   showMenu();
	       }else {
	    	   
	       }
	}

}