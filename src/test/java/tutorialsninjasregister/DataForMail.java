package tutorialsninjasregister;

import java.util.Date;

public class DataForMail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Date date =new Date();
                                                      //System.out.print(date); 
                                                        //to create date stamp into string format
String stringdate= date.toString();
                                                            //System.out.println(stringdate);
String nospace=stringdate.replaceAll("\\s", "");
String nocolon=nospace.replaceAll("\\:", "");
String email= nocolon+"@gmail.com";
System.out.println(email);


//above code shortcut format//

//public String generatenewemail() {
//return new Date().toString().replaceAll("\\s","").replaceAll("\\:","")+"@gmail.com"	;
}



	}


