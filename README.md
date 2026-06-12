# MLM Final Project: Variable Overview

This goes over every single variable used in the code. The work log is written after all of the variables are defined.

## Core data

input (scanner): reads everything the user enters into the program

capacity (int): maximum number of songs each array can hold (set to 1000 because that value seems like enough for anyone using the program [i'd be very shocked if anyone could surpass 1000])

ids (integer array): holds the ID of each song, the position of each integer corresponds with the same song in titles, artists, and ratings

titles (string array): holds title of each song

artists (string array): holds artist of each song

ratings (integer array): holds rating of each song (0-100 only)

count (integer): how many songs are stored (starts at 5, only changes when user adds/removes songs)

nextId (integer): the id given to the next song that gets added (it only goes up, so there will be no repeat IDs even if the original ID is deleted)

## Main menu loop

running (boolean): continuously produces the main menu until the user chooses to exit

choice (integer): the number picked corresponding to the numbers of each menu option (1-8)

validChoice (boolean): checks if choice is between 1 and 8, if not, is used to prompt the user again for a number between 1 and 8

line (string): grabs the user's input as a string

isNumber (boolean): checks if the user has entered only digits

## Adding a song

keepAdding (boolean): checks if the program should keep adding songs (set to false when the user answers no)

added (integer): counts how many songs are added in a round (max. 2)

newTitle (string): the title that the user typed for the new song

newArtist (string): artist inputted by user

newRating (integer): rating inputted by user

ratingStr (string): grabs the rating input as a string before it gets converted to a number

isNum (boolean): checks if ratingStr is only digits

validRating (boolean): stays false until user enters number from 0-100 for newRating

validAnswer (boolean): stays false until user says yes or no to adding another song

answer (string): user's yes/no answer made lowercase so the question is not case sensitive

## Average rating

total (integer): adds up every rating in the library so the average can be found

average (double): the average rating of all the songs (double so it can keep decimals)

## Minimum and maximum

minIndex (integer): position of the lowest rated song found so far

maxIndex (integer): position of the highest rated song found so far

## Display list & edit/remove submenu

inSubMenu (boolean): keeps the edit/remove/return submenu repeating until the user picks return

subChoice (integer): the number picked in the submenu (1-3)

validSub (boolean): checks if subChoice is between 1 and 3, prompts again if not

subLine (string): grabs the submenu input as a string

isSubNum (boolean): checks if subLine is only digits

editId (integer): the id of the song the user wants to edit

idStr (string): grabs the edit id input as a string before converting it

isIdNum (boolean): checks if idStr is only digits

removeId (integer): the id of the song the user wants to remove

removeStr (string): grabs the remove id input as a string before converting it

isRemoveNum (boolean): checks if removeStr is only digits

validId (boolean): stays false until a whole number is entered for the id (used for both edit and remove)

foundIndex (integer): the position of the song with the matching id, stays -1 if nothing matches so the program knows the id wasn't found

newRating (integer): the new rating entered while editing a song

ratingStr (string): grabs the new rating as a string while editing before converting it

isNum (boolean): checks if ratingStr is only digits while editing

validRating (boolean): stays false until the edited rating is between 0 and 100

## Rating distribution chart

counts (integer array): holds how many songs fall in each star group (position 0 is 5 star, down to position 4 for 1 star)

max (integer): the largest count, tells the chart how many rows tall to draw

row (integer): the current row being drawn, counts down from the top

col (integer): the current column (star group) being checked for that row

line (string): builds up one row of the chart symbol by symbol

## Search a song

query (string): what the user typed to search for, made lowercase so it is not case sensitive

total (integer): adds up the ratings to work out the average for comparison

average (double): the library average, used to say if a matched song is above, below, or equal to it

found (boolean): becomes true if at least one song matches, so the program knows whether to say no matches were found

## Top and bottom 20%

sIds (integer array): a copy of the ids so the list can be sorted without changing the real library

sTitles (string array): a copy of the titles to sort alongside the ratings

sArtists (string array): a copy of the artists

sRatings (integer array): a copy of the ratings, sorted from highest to lowest

best (integer): during the sort, the position of the highest rating found so far in the unsorted part

tr, ti, tt, ta (integers and strings): temporary holders used to swap two songs' rating, id, title, and artist during the sort

num (integer): how many songs make up 20% of the library (rounded up, at least 1)

pos (integer): used to count from the bottom of the sorted list when showing the lowest 20%

i and j were used as values for the for loops

# Work Log

- June 4-8th considered ideas until landed on MLM
- June 8th begun coding, made the welcome message and created the first variables and songs
- June 9th started working on the main menu, wrote basic outline for most of the code (although still some errors in the code at the end of the day)
- June 10th fixed up errors from previous day, continued working through the last few steps (was still working on distribution chart when day ended)
- June 11th finished up code, fixed final errors, took a break for the rest of the period after finishing
- June 12th attempted to optimize some of the code before submitting
