// NAME: Axel Alton
import java.util.Scanner;
public class MusicLibraryManager {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        // creating core variables
        int capacity = 1000; // no one should really surpass 1000 songs to be honest
        int[] ids = new int[capacity];
        String[] titles = new String[capacity];
        String[] artists = new String[capacity];
        int[] ratings = new int[capacity];
        int count = 0;
        int nextId = 1;

        System.out.println("Welcome to the MLM (Music Library Manager)!");
        System.out.println();

        // adding the 5 songs preset with the program
        ids[count] = nextId;
        titles[count] = "Bohemian Rhapsody";
        artists[count] = "Queen";
        ratings[count] = 98; count++;
        nextId++;
        ids[count] = nextId;
        titles[count] = "Blinding Lights";
        artists[count] = "The Weeknd";
        ratings[count] = 84; count++; nextId++;
        ids[count] = nextId;
        titles[count] = "Shape of You";
        artists[count] = "Ed Sheeran";
        ratings[count] = 67; count++; nextId++;
        ids[count] = nextId;
        titles[count] = "Old Town Road";
        artists[count] = "Lil Nas X";
        ratings[count] = 55;
        count++;
        nextId++;
        ids[count] = nextId;
        titles[count] = "Friday";
        artists[count] = "Rebecca Black";
        ratings[count] = 30;
        count++;
        nextId++;

        // main code
        boolean running = true;
        while (running) {

            System.out.println();
            System.out.println("MAIN MENU");
            System.out.println("1. Add a song");
            System.out.println("2. Average rating of the library");
            System.out.println("3. Minimum and Maximum rated song");
            System.out.println("4. Display the list of songs");
            System.out.println("5. Display the Rating Distribution");
            System.out.println("6. Search a song");
            System.out.println("7. Display the top and bottom 20%");
            System.out.println("8. Exit the program");

            int choice = 0;
            boolean validChoice = false;
            while (!validChoice) {
                System.out.print("Enter your choice (1-8): ");
                String line = input.nextLine().trim();

                boolean isNumber = line.length() > 0;
                for (int i = 0; i < line.length(); i++) {
                    if (line.charAt(i) < '0' || line.charAt(i) > '9') {
                        isNumber = false;
                    }
                }

                if (isNumber) {
                    choice = Integer.parseInt(line);
                    if (choice >= 1 && choice <= 8) {
                        validChoice = true;
                    } else {
                        System.out.println("Please enter a number between 1 and 8.");
                    }
                } else {
                    System.out.println("That is not a valid number. Try again.");
                }
            }

            // add a song
            if (choice == 1) {
                boolean keepAdding = true;
                int added = 0;
                while (keepAdding && added < 2) {
                    System.out.print("Enter the title: ");
                    String newTitle = input.nextLine();

                    System.out.print("Enter the artist: ");
                    String newArtist = input.nextLine();

                    int newRating = 0;
                    boolean validRating = false;
                    while (!validRating) {
                        System.out.print("Enter the rating (0-100): ");
                        String ratingStr = input.nextLine().trim();

                        boolean isNum = ratingStr.length() > 0;
                        for (int i = 0; i < ratingStr.length(); i++) {
                            if (ratingStr.charAt(i) < '0' || ratingStr.charAt(i) > '9') {
                                isNum = false;
                            }
                        }

                        if (isNum) {
                            newRating = Integer.parseInt(ratingStr);
                            if (newRating >= 0 && newRating <= 100) {
                                validRating = true;
                            } else {
                                System.out.println("Rating must be between 0 and 100.");
                            }
                        } else {
                            System.out.println("That is not a valid number.");
                        }
                    }

                    ids[count] = nextId;
                    titles[count] = newTitle;
                    artists[count] = newArtist;
                    ratings[count] = newRating;
                    count++;
                    nextId++;
                    added++;

                    System.out.println(newTitle + " by " + newArtist + " was added.");

                    if (added < 2) {
                        boolean validAnswer = false;
                        while (!validAnswer) {
                            System.out.print("Would you like to add another song? (yes/no): ");
                            String answer = input.nextLine().trim().toLowerCase();
                            if (answer.equals("yes") || answer.equals("y")) { // allows for both yes/no or y/n answers (both very common)
                                validAnswer = true;
                            } else if (answer.equals("no") || answer.equals("n")) {
                                keepAdding = false;
                                validAnswer = true;
                            } else {
                                System.out.println("Please answer yes or no.");
                            }
                        }
                    } else {
                        System.out.println("You have added the maximum of 2 songs this round.");
                    }
                }
            }

            // average rating
            else if (choice == 2) {
                if (count == 0) {
                    System.out.println("The library is empty.");
                } else {
                    int total = 0;
                    for (int i = 0; i < count; i++) {
                        total = total + ratings[i];
                    }
                    double average = (double) total / count;
                    System.out.println("The average rating of the library is " + Math.round(average * 100.0) / 100.0 + ".");
                }
            }

            // minimum and maximum
            else if (choice == 3) {
                if (count == 0) {
                    System.out.println("The library is empty.");
                } else {
                    int minIndex = 0;
                    int maxIndex = 0;
                    for (int i = 0; i < count; i++) {
                        if (ratings[i] < ratings[minIndex]) {
                            minIndex = i;
                        }
                        if (ratings[i] > ratings[maxIndex]) {
                            maxIndex = i;
                        }
                    }
                    System.out.println("Highest: " + titles[maxIndex] + " by " + artists[maxIndex] + " (rating " + ratings[maxIndex] + ")");
                    System.out.println("Lowest: " + titles[minIndex] + " by " + artists[minIndex] + " (rating " + ratings[minIndex] + ")");
                }
            }

            // display list of songs
            else if (choice == 4) {
                boolean inSubMenu = true;
                while (inSubMenu) {

                    if (count == 0) {
                        System.out.println("There are no songs in the library.");
                    } else {
                        System.out.println("ID\tTitle\t\tArtist\t\tRating");
                        for (int i = 0; i < count; i++) {
                            System.out.println(ids[i] + "\t" + titles[i] + "\t" + artists[i] + "\t" + ratings[i]);
                        }
                    }

                    System.out.println(); // adds space between list of songs and the 3 options below
                    System.out.println("1. Edit a Song");
                    System.out.println("2. Remove a Song");
                    System.out.println("3. Return to the main menu");

                    int subChoice = 0;
                    boolean validSub = false;
                    while (!validSub) {
                        System.out.print("Enter your choice (1-3): ");
                        String subLine = input.nextLine().trim();

                        boolean isSubNum = subLine.length() > 0;
                        for (int i = 0; i < subLine.length(); i++) {
                            if (subLine.charAt(i) < '0' || subLine.charAt(i) > '9') {
                                isSubNum = false;
                            }
                        }

                        if (isSubNum) {
                            subChoice = Integer.parseInt(subLine);
                            if (subChoice >= 1 && subChoice <= 3) {
                                validSub = true;
                            } else {
                                System.out.println("Please enter 1, 2, or 3.");
                            }
                        } else {
                            System.out.println("That is not a valid number.");
                        }
                    }

                    if (subChoice == 1) {
                        if (count == 0) {
                            System.out.println("There are no songs to edit.");
                        } else {
                            int editId = 0;
                            boolean validId = false;
                            while (!validId) {
                                System.out.print("Enter the ID of the song to edit: ");
                                String idStr = input.nextLine().trim();

                                boolean isIdNum = idStr.length() > 0;
                                for (int i = 0; i < idStr.length(); i++) {
                                    if (idStr.charAt(i) < '0' || idStr.charAt(i) > '9') {
                                        isIdNum = false;
                                    }
                                }

                                if (isIdNum) {
                                    editId = Integer.parseInt(idStr);
                                    validId = true;
                                } else {
                                    System.out.println("Please enter a whole number.");
                                }
                            }

                            int foundIndex = -1;
                            for (int i = 0; i < count; i++) {
                                if (ids[i] == editId) {
                                    foundIndex = i;
                                }
                            }

                            if (foundIndex == -1) {
                                System.out.println("No song found with ID " + editId + ".");
                            } else {
                                System.out.print("Enter the new title: ");
                                titles[foundIndex] = input.nextLine();

                                System.out.print("Enter the new artist: ");
                                artists[foundIndex] = input.nextLine();

                                int newRating = 0;
                                boolean validRating = false;
                                while (!validRating) {
                                    System.out.print("Enter the rating (0-100): ");
                                    String ratingStr = input.nextLine().trim();

                                    boolean isNum = ratingStr.length() > 0;
                                    for (int i = 0; i < ratingStr.length(); i++) {
                                        if (ratingStr.charAt(i) < '0' || ratingStr.charAt(i) > '9') {
                                            isNum = false;
                                        }
                                    }

                                    if (isNum) {
                                        newRating = Integer.parseInt(ratingStr);
                                        if (newRating >= 0 && newRating <= 100) {
                                            validRating = true;
                                        } else {
                                            System.out.println("Rating must be between 0 and 100.");
                                        }
                                    } else {
                                        System.out.println("That is not a valid number.");
                                    }
                                }
                                ratings[foundIndex] = newRating;
                                System.out.println("Song ID " + editId + " has been updated.");
                            }
                        }
                    }

                    else if (subChoice == 2) {
                        if (count == 0) {
                            System.out.println("There are no songs to remove.");
                        } else {
                            int removeId = 0;
                            boolean validId = false;
                            while (!validId) {
                                System.out.print("Enter the ID of the song to remove: ");
                                String removeStr = input.nextLine().trim();

                                boolean isRemoveNum = removeStr.length() > 0;
                                for (int i = 0; i < removeStr.length(); i++) {
                                    if (removeStr.charAt(i) < '0' || removeStr.charAt(i) > '9') {
                                        isRemoveNum = false;
                                    }
                                }

                                if (isRemoveNum) {
                                    removeId = Integer.parseInt(removeStr);
                                    validId = true;
                                } else {
                                    System.out.println("Please enter a whole number.");
                                }
                            }

                            int foundIndex = -1;
                            for (int i = 0; i < count; i++) {
                                if (ids[i] == removeId) {
                                    foundIndex = i;
                                }
                            }

                            if (foundIndex == -1) {
                                System.out.println("No song found with ID " + removeId + ".");
                            } else {
                                System.out.println(titles[foundIndex] + " by " + artists[foundIndex] + " has been removed.");
                                for (int i = foundIndex; i < count - 1; i++) {
                                    ids[i] = ids[i + 1];
                                    titles[i] = titles[i + 1];
                                    artists[i] = artists[i + 1];
                                    ratings[i] = ratings[i + 1];
                                }
                                count--;
                            }
                        }
                    }

                    else if (subChoice == 3) {
                        inSubMenu = false;
                    }
                }
            }

            // rating distribution
            else if (choice == 5) {
                int[] counts = new int[5];
                for (int i = 0; i < count; i++) {
                    if (ratings[i] >= 90) { // 5 star
                        counts[0]++;
                    } else if (ratings[i] >= 75) { // 4 star
                        counts[1]++;
                    } else if (ratings[i] >= 60) { // 3 star
                        counts[2]++;
                    } else if (ratings[i] >= 40) { // 2 star
                        counts[3]++;
                    } else { // 1 star
                        counts[4]++;
                    }
                }

                int max = 0;
                for (int i = 0; i < 5; i++) {
                    if (counts[i] > max) {
                        max = counts[i];
                    }
                }

                if (max == 0) {
                    System.out.println("There are no songs to chart.");
                } else {
                    for (int row = max; row >= 1; row--) { // printing the chart
                        String line = "";
                        for (int col = 0; col < 5; col++) {
                            if (counts[col] >= row) {
                                line = line + "#";
                            } else {
                                line = line + " ";
                            }
                            if (col < 4) {
                                line = line + " ";
                            }
                        }
                        System.out.println(line);
                    }
                    System.out.println("__________");
                    System.out.println("5* 4* 3* 2* 1*");
                }
            }

            // search a song
            else if (choice == 6) {
                if (count == 0) {
                    System.out.println("The library is empty.");
                } else {
                    System.out.print("Enter a title or artist (or part of one) to search: ");
                    String query = input.nextLine().trim().toLowerCase(); // removing case sensitivity of input

                    int total = 0;
                    for (int i = 0; i < count; i++) {
                        total = total + ratings[i];
                    }
                    double average = (double) total / count;

                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (titles[i].toLowerCase().contains(query) || artists[i].toLowerCase().contains(query)) { // checking if name of any song or artist matches input
                            found = true;
                            System.out.println("[ID " + ids[i] + "] " + titles[i] + " by " + artists[i] + " (rating " + ratings[i] + ")");
                            if (ratings[i] > average) { // compare song rating to lib average
                                System.out.println("This rating is above the library average (" + (Math.round(average * 100.0) / 100.0) + ").");
                            } else if (ratings[i] < average) {
                                System.out.println("This rating is below the library average (" + (Math.round(average * 100.0) / 100.0) + ").");
                            } else {
                                System.out.println("This rating is equal to the library average (" + (Math.round(average * 100.0) / 100.0) + ").");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("No songs matched your search."); // back to main menu
                    }
                }
            }

            // top and bottom 20%
            else if (choice == 7) {
                if (count == 0) {
                    System.out.println("The library is empty.");
                } else {
                    int[] sIds = new int[count];
                    String[] sTitles = new String[count];
                    String[] sArtists = new String[count];
                    int[] sRatings = new int[count];
                    for (int i = 0; i < count; i++) {
                        sIds[i] = ids[i];
                        sTitles[i] = titles[i];
                        sArtists[i] = artists[i];
                        sRatings[i] = ratings[i];
                    }

                    for (int i = 0; i < count - 1; i++) {
                        int best = i;
                        for (int j = i + 1; j < count; j++) {
                            if (sRatings[j] > sRatings[best]) {
                                best = j;
                            }
                        }
                        int tr = sRatings[i];
                        sRatings[i] = sRatings[best];
                        sRatings[best] = tr;
                        int ti = sIds[i];
                        sIds[i] = sIds[best];
                        sIds[best] = ti;
                        String tt = sTitles[i];
                        sTitles[i] = sTitles[best];
                        sTitles[best] = tt;
                        String ta = sArtists[i];
                        sArtists[i] = sArtists[best];
                        sArtists[best] = ta;
                    }

                    int num = (int) Math.ceil(count * 0.20);
                    if (num < 1) {
                        num = 1;
                    }

                    System.out.println("Top 20%:");
                    for (int i = 0; i < num; i++) {
                        System.out.println("[ID " + sIds[i] + "] " + sTitles[i] + " by " + sArtists[i] + " (rating " + sRatings[i] + ")");
                    }

                    System.out.println("Bottom 20%:");
                    for (int i = 0; i < num; i++) {
                        int pos = count - 1 - i;
                        System.out.println("[ID " + sIds[pos] + "] " + sTitles[pos] + " by " + sArtists[pos] + " (rating " + sRatings[pos] + ")");
                    }
                }
            }

            // exit
            else if (choice == 8) {
                running = false;
            }
        }

        System.out.println("Thank you for using the MLM!");
    }
}