import java.util.Scanner;
public class cricketl {
  // code to implement method playerandRuns
  public static void playerandRuns(String[] cricketers,int[]score) {
    for(int i=0;i<11;i++) {
      System.out.println(cricketers[i]+"'s score:"+score[i]);
    }

  }
  // code to implement method teamTotal
public static void teamTotal(int[]score){
  int total=0;
  for(int i=0;i<11;i++) {
    total+=score[i];
  }
  System.out.println("Total score of the team is:"+total);
}
  // code to implement method lowScore 
  public static void lowScore(String[] cricketers,int[]score){
    int lowScore=score[0];
    int playerindex=-1;
    for(int i=0;i<11;i++){
      if(score[i]<lowScore){
        lowScore=score[i];
        playerindex=i;
      }
    }
    System.out.println("Lowest score is:"+lowScore+" by "+cricketers[playerindex]);
  }
  // code to implement method highScore
  public static void highScore(String[] cricketers,int[]score){
    int highScore=score[0];
    int playerindex=-1;
    for(int i=0;i<11;i++){
      if(score[i]>highScore){
        highScore=score[i];
        playerindex=i;
      }
    }
    System.out.println("highest score is:"+highScore+" by "+cricketers[playerindex]);
  }
   // code to implement method secondhighScore
  public static void secondhighScore(String[] cricketers,int[]score){
    int highScore=score[0];
    int playerindex=-1;
    int secondhighScore=0;
    for(int i=0;i<11;i++){
      if(score[i]>highScore){
        highScore=score[i];
        playerindex=i;
      }
    }
    highScore=score[0];
    for(int i=0;i<11;i++){
      if(i!=playerindex&&score[i]>highScore){//if score is not equal to highest score and is greater than highest score
        secondhighScore=score[i];
        playerindex=i;
      }
    }
    System.out.println("the second highest score is:"+secondhighScore+" by "+cricketers[playerindex]);
  }
  public static int Menu() {
    Scanner keyboard= new Scanner(System.in);
    // complete the menu method
    System.out.println("1. Display the player and their runs");
    System.out.println("2. Display the total runs scored by the team");
    System.out.println("3. Display the lowest score");
      System.out.println("4. Display the highest score");
      System.out.println("5. Display the second highest score");
      System.out.println("0. Exit");
    System.out.println();
    return(keyboard.nextInt());
  }
    public static void endOfProcessing() {
      System.out.println("\n \t End of Processing\n");
      System.exit(0);
    }
  public static void main(String[] args) {
    Scanner keyboard =new Scanner(System.in);
    //declare two one dimensional arrays called players and score that store the data  shown in the assignment. 
    String[]playerName= {"Larry Cummings","Bill Hassel","Simon Williams","Don Worrell","Darrian Weeks","Neal Wolcott","Brian Lara","Anthony Ambrose","Bernard Cummings","Dennis Young","Kamal Tandukar"};
    int[]playerScore= {54,93,26,12,85,77,127,68,51,98,37};
    while(true){//infinite loop except when user chooses to exit
    int choice =Menu();//call the menu method to show the menu and get the user's choice
    switch (choice) { 
    case 1: {//call the method to perform playerandRuns 
      playerandRuns(playerName,playerScore);
      break;
    }
    case 2: { // call the method to perform teamTotal 
      teamTotal(playerScore);
    break; 
    } 
    case 3: { // call the method to perform lowScore 
      lowScore(playerName,playerScore);
    break; 
    } 
    case 4: { // call the method to perform highScore
      highScore(playerName,playerScore);
    break; 
    } 

    case 5: { // call the method to perform secondhighScore
      secondhighScore(playerName,playerScore);

    break; 
    } 
      case 0:{
        endOfProcessing();
        break;
    }
    default :{ System.out.print("\n \t Error in input");  
    } 
    } // end of switch ... case statement 
    }//end of while loop
  }// end of main method 
}// end of class

