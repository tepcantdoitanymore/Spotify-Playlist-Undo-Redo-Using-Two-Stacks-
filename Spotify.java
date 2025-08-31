
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Main {

	public static void main(String[] args) {
		ArrayList<String> songlist = new ArrayList<>();
		Stack<ArrayList<String>> undo= new Stack<>();
        Stack<ArrayList<String>> redo = new Stack<>();
		Scanner scan = new Scanner(System.in);
		boolean t = true;
		
		System.out.println("SPOTIFY MUSIC");
		
		while (t) {
		    System.out.println("\n1.) Add song");
		    System.out.println("2.) Remove song");
		    System.out.println("3.) Undo");
		    System.out.println("4.) Redo");
		    System.out.println("5.) View playlist");
		    System.out.println("6.) Exit");
		    
		    System.out.print("\nEnter choice: ");
		    int input;
		    
		    
		    try {
		        input = Integer.parseInt(scan.nextLine());
		    } catch (NumberFormatException e) {
		        System.out.println("Invalid input. Please enter a number.");
		        continue;
		    }
		    
		    if(input == 1) {
		        System.out.println("Enter a song: ");
		        String userSong = scan.nextLine();
		        songlist.add(userSong);
		        System.out.println(songlist);
		    }
		    else if(input == 2) {
		        if (songlist.isEmpty()) {
		            System.out.println("There is no next song");
		        } else {
		        	undo.push(new ArrayList<>(songlist));
		        	redo.clear();
		            System.out.print("Removing song: ");
		            String remove = songlist.remove(songlist.size() - 1);
		            System.out.println(remove);		            
		        }
		    }else if(input==3) {
		    	if (!undo.isEmpty()) {
                    redo.push(new ArrayList<>(songlist));
                    songlist = undo.pop();
                    System.out.println("Undo successful.");
                } else {
                    System.out.println("Nothing to undo.");
                }
                
		    }else if(input ==4) {
		    	if (!redo.isEmpty()) {
                    undo.push(new ArrayList<>(songlist));
                    songlist = redo.pop();
                    System.out.println("Redo successful.");
                } else {
                    System.out.println("Nothing to redo.");
                }
		    }
		    else if(input == 5) {
		    	System.out.println("\nCurrent Playlist:");
                if (songlist.isEmpty()) {
                    System.out.println("(Empty)");
                } else {
                    for (int i = 0; i < songlist.size(); i++) {
                        System.out.println((i + 1) + ". " + songlist.get(i));
                    }
                }
		    }
		    else if(input == 6) {
    			System.out.println("Exiting...");
    			t = false; 

		        
		    }
		}

	}

}
