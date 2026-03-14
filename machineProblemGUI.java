import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class machineProblemGUI {  //Rhen Penada, BSIT 2-2
    public static void main (String[] args){ //main method to test
		studentGrade studentGradeCalcu= new studentGrade(); //instantiating child class of the abstract class
		studentGradeCalcu.getDisplayInfo();
    }    
}

abstract class grade{ //application of abstract class just because
	public String studentID, firstName, lastName, courseGrade, displayGWA, displayAvgPercent;
	public double labs, projects, finalExam, avgPercent, gwa;
	public JTextField inputStudentID, inputFirstName, inputLastName, displayCourse, inputLabpoints, inputProjectPoints, inputFinalExam, showGWA, showAvg, displayCourseGrade;

	abstract void displayGrade();
	abstract void getDisplayInfo(); 
	abstract void calculateGrade();
	abstract void errorMessage();
	abstract void clearFields();
	abstract void emptyError();
}

class studentGrade extends grade{ //inheritance
	
    @Override
	void getDisplayInfo(){ //getting user input
		JFrame frame = new JFrame("Student Grade"); //the frame of the gui using layout manager
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setSize(450, 400);
			frame.setLayout(new BorderLayout());
			frame.setResizable(false);
        
		JPanel mainPanel = new JPanel(); //main panel of gui using layout manager
			mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
			mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
		JPanel studentIDPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)); //studentID panel 
			JLabel askStudentID= new JLabel("Student ID:");
			inputStudentID= new JTextField(15);
			
			studentIDPanel.add(askStudentID); //adding label and text field to the panel
			studentIDPanel.add(inputStudentID);

		JPanel namePanel= new JPanel(new FlowLayout(FlowLayout.LEFT)); //name panel
			JLabel askFirstName= new JLabel("First Name:");
			inputFirstName= new JTextField(12); 
			JLabel askLastName= new JLabel("Last Name:");
			inputLastName= new JTextField(12);
			
			namePanel.add(askFirstName); //adding labels and text fields to the panel
			namePanel.add(inputFirstName);
			namePanel.add(askLastName);
			namePanel.add(inputLastName);

		JPanel coursePanel= new JPanel(new FlowLayout(FlowLayout.LEFT)); //course panel, not editable
			JLabel course= new JLabel("Course:");
			displayCourse= new JTextField("COMSC-51 Java Programming Part 1",25);
			displayCourse.setEditable(false);
			
			coursePanel.add(course);//adding label and text field to the panel
			coursePanel.add(displayCourse);

		JPanel labPanel = new JPanel(); //panel for inputting lab scores, uses absolute layout
			labPanel.setLayout(null);
			labPanel.setPreferredSize(new Dimension(420, 30));

			JLabel askLabPoints = new JLabel("Total Points Lab Exercises (Max: 750 pts):");
			askLabPoints.setBounds(5, 5, 280, 20);

			inputLabpoints = new JTextField(8);
			inputLabpoints.setBounds(250, 5, 100, 20);

			labPanel.add(askLabPoints);//adding label and text field to the panel
			labPanel.add(inputLabpoints);
		
		JPanel projectsPanel = new JPanel(); //panel for inputting project scores, uses absolute layout
			projectsPanel.setLayout(null);
			projectsPanel.setPreferredSize(new Dimension(420, 30));
			
			JLabel askProjectPoints = new JLabel("Total Points Projects (Max: 150 pts):");
			askProjectPoints.setBounds(5, 5, 280, 20);
			
			inputProjectPoints = new JTextField(8);
			inputProjectPoints.setBounds(250, 5, 100, 20);
			
			projectsPanel.add(askProjectPoints);//adding label and text field to the panel
			projectsPanel.add(inputProjectPoints);
		
		JPanel examPanel = new JPanel(); //panel for inputting exam score, uses absolute layout
			examPanel.setLayout(null);
			examPanel.setPreferredSize(new Dimension(420, 30));
			
			JLabel askFinalExam = new JLabel("Total Points Final Exam (Max: 100 pts):");
			askFinalExam.setBounds(5, 5, 280, 20);
			
			inputFinalExam = new JTextField(8);
			inputFinalExam.setBounds(250, 5, 100, 20);
			
			examPanel.add(askFinalExam);//adding label and text field to the panel
			examPanel.add(inputFinalExam);
		
		JPanel avgPanel= new JPanel(); //panel for displaying average, uses absolute layout, not editable
			avgPanel.setLayout(null);
			avgPanel.setPreferredSize(new Dimension(420, 30));

			JLabel totalPointsEarned= new JLabel("Percentage of Average: ");
			totalPointsEarned.setBounds(5, 5, 280, 20);

			showAvg= new JTextField(displayAvgPercent, 8);
			showAvg.setBounds(250, 5, 100, 20);
			showAvg.setEditable(false);

			avgPanel.add(totalPointsEarned);//adding label and text field to the panel
			avgPanel.add(showAvg);

		JPanel gwaPanel= new JPanel(); //panel for displaying gwa, uses absolute layout, not editable
			gwaPanel.setLayout(null);
			gwaPanel.setPreferredSize(new Dimension(420, 30));

			JLabel gwaLabel= new JLabel("GWA: ");
			gwaLabel.setBounds(5, 5, 280, 20);

			showGWA= new JTextField(displayGWA, 8);
			showGWA.setBounds(250, 5, 100, 20);
			showGWA.setEditable(false);

			gwaPanel.add(gwaLabel);//adding label and text field to the panel
			gwaPanel.add(showGWA);

		JPanel gradePanel= new JPanel(); //panel for displaying letter grade, uses absolute layout, not editable
			gradePanel.setLayout(null);
			gradePanel.setPreferredSize(new Dimension(420, 30));

			JLabel labelCourseGrade= new JLabel("Course Grade: ");
			labelCourseGrade.setBounds(5, 5, 280, 20);

			displayCourseGrade= new JTextField(courseGrade, 8);
			displayCourseGrade.setBounds(250, 5, 100, 20);
			displayCourseGrade.setEditable(false);

			gradePanel.add(labelCourseGrade);//adding label and text field to the panel
			gradePanel.add(displayCourseGrade);
		
		JPanel buttonPanel= new JPanel(new FlowLayout(FlowLayout.CENTER)); //centered button pannel
		
			JButton clearButton= new JButton("Clear"); //clear button
			clearButton.addActionListener(new ActionListener() { //event once button is clicked using ActionEvent and ActionListener
				@Override
				public void actionPerformed (ActionEvent e){
					clearFields(); 
				}
			});

			JButton calcuButton= new JButton("Calculate Grade"); //calculate grade button
			calcuButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed (ActionEvent e){
					displayGrade();
				}
			});

			JButton exitButton= new JButton("Exit"); //exit button
			exitButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed (ActionEvent e){
					System.exit(0);
				}
			});

		//adding buttons to button panel
		buttonPanel.add(clearButton);
		buttonPanel.add(calcuButton);
		buttonPanel.add(exitButton);
		
		//adding everything to the main panel
		mainPanel.add(studentIDPanel);
        mainPanel.add(namePanel);
        mainPanel.add(coursePanel);
        mainPanel.add(labPanel);
        mainPanel.add(projectsPanel);
        mainPanel.add(examPanel);
        mainPanel.add(avgPanel);
		mainPanel.add(gwaPanel);
        mainPanel.add(gradePanel);
        mainPanel.add(buttonPanel);

        // adding main panel to frame
        frame.add(mainPanel, BorderLayout.CENTER);
        
        frame.setLocationRelativeTo(null); // centered window
        frame.setVisible(true); //frame is visible
	}
	
	@Override
	void clearFields(){ //method for clear button
		inputStudentID.setText(""); //setText method to empty string
		inputLastName.setText("");
		inputFirstName.setText("");
		inputLabpoints.setText("");
		inputProjectPoints.setText("");
		inputFinalExam.setText("");
		showAvg.setText("");
		showGWA.setText("");
		displayCourseGrade.setText("");
	}

    @Override
	void displayGrade(){//displayGrade method for "calculate grade" button; grade computation happens internnally within this method
		try { //try-catch statement to check if user entered numbers for the scores text boxes
			studentID=inputStudentID.getText(); //getting user-inputs of String objects to be used for validation later
			firstName=inputFirstName.getText();
			lastName=inputLastName.getText();

			//if string inputs are not empty, then...
			if (studentID != null && !studentID.isEmpty() && lastName != null && !lastName.isEmpty() && firstName != null && !firstName.isEmpty()){
				//converting String user-inputs into float to be used for grade computation
				labs= Double.parseDouble(inputLabpoints.getText());
				projects= Double.parseDouble(inputProjectPoints.getText());
				finalExam= Double.parseDouble(inputFinalExam.getText());
				
				if (labs>750 || projects>150 || finalExam>100){ //if entered scores are greater than what was only needed, then...
					errorMessage(); //...error
				} else{
					calculateGrade(); //...else, grade will be calculated. method call for grade computation.

					//setting text for these two textboxes
					showAvg.setText(displayAvgPercent);
					showGWA.setText(displayGWA);
					displayCourseGrade.setText(courseGrade);
				}
			} else{ //else, if the string inputs are empty, program yields an error message
				emptyError();
			}

		} catch (NumberFormatException e) { //catch statement if user enters non-numeric characters for scores text boxes
			errorMessage(); //error message
		}
	}
	
	@Override
	void calculateGrade(){ //method for grade calculation
		avgPercent= ((labs+projects+finalExam)/1000)*100; //formula for average percentage
		
		//series of double validations
		if(avgPercent>=99){
			gwa=1; //declaration of gwa equivalent
			courseGrade="A+"; //declaration of letter equivalent
		}
	
		else if (avgPercent>=93){
			if (avgPercent>=93 && avgPercent<=95){
				gwa=1.25;
			}

			else if (avgPercent>=96 && avgPercent<=98){
				gwa=1.5;
			}
			courseGrade="A";
		}
		
		else if (avgPercent>=90){
			gwa=1.75;
			courseGrade="B+";
		}

		else if (avgPercent>=87){
			gwa=2;
			courseGrade="B";
			
		}
		else if (avgPercent>=84){
			gwa=2.25;
			courseGrade="B-";
		}
		else if (avgPercent>=81){
			gwa=2.5;
			courseGrade="C+";
		}
		else if (avgPercent>=78){
			gwa=2.75;
			courseGrade="C";
		}
		else if (avgPercent>=75){
			gwa=3;
			courseGrade="C-";
		}
		else if (avgPercent>=60){
			gwa=4;
			courseGrade="D";
		}
		else {
			gwa=5;
			courseGrade="F";
		}
		
		//convert double data to string to be used for output display
		displayGWA=Double.toString(gwa);
		displayAvgPercent= Double.toString(avgPercent);
		
	}	

	//methods for error messages
	@Override
	void errorMessage(){
		JOptionPane.showMessageDialog(null, "Enter valid numbers for score fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
	}

	@Override
	void emptyError(){
		JOptionPane.showMessageDialog(null, "Student ID and name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
	}
}