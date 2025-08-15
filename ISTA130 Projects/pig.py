import random

'''
Name: Chris Peña
Date: 10/14/24
Class: ISTA 130
Section Leader: Brooke Hesse
'''

""" 
This homework will simulate a simple game called pig.
"""


def print_scores(firstplayer, firstscore, secondplayer, secondscore):
    """
    print_scores makes sure to take multiple parameters and as the name suggests will print out the
    current score for all players after printing an empty line.
    :param firstplayer: The string containing the first players name.
    :param firstscore: The int containing the fitst players score.
    :param secondplayer: The string containing the second players name.
    :param secondscore: The int containing the second players score.
    """
    print()
    print("--- SCORES" +"\t"+ firstplayer + ": " + str(firstscore) +"\t"+secondplayer + ": " + str(secondscore) + " ---")



def check_for_winner(name, score):
    """
    Will check the parameter score whether greater than or equal to 50 and if so will print
    a victory message and return true otherwise will return false.
    :param name: The string containing the player name.
    :param score: The int containing the players score which will be checked if greter than or equal to 50.
    :return: Will return true if the player won otherwise false.
    """
    if score >= 50:
        print("THE WINNER IS: " + name + "!!!!!")
        return True
    else:
        return False


def roll_again(name):
    """
    roll_again is a while loop which will ask the player "name" if they want to roll again.
    If so the function will return true otherwise will return false or loop if nothing valid is typed.
    :param name:
    :return:
    """
    while True:
        currinput = input("Roll again, " + name + "?" + " (Y/N) ")
        if currinput == "N" or currinput == "n" or currinput == "Y" or currinput == "y":
            if currinput == "Y" or currinput == "y":
                return True
            else:
                return False
        else:
            print("I don't understand: " + '"' + currinput + '"' + '. Please enter either "Y" or "N".')

def play_turn(name):
    """
    This function contains all the logic for what a player will do in the game. Will print the name of the current
    player and will roll a random number between 1 and 6 print the value and increment the current points unless a
    one is rolled. This function keeps looping until one is found.
    :param name: The name of the player whose turn is being made.
    :return: Will return 0 if a pig is found otherwise loops or returns the current amount of points that need
    to be incremented if the player chooses not to roll again.
    """
    currpoints = 0
    print("---------- " + name + "'s turn ----------")
    while True:
        randomnumber = random.randint(1, 6)
        print("\t<<< " + name + " rolls a " + str(randomnumber) + " >>>")
        if randomnumber == 1:
            print("\t!!! PIG! No points earned, sorry " + name + " !!!")
            input("(enter to continue)")
            return 0
        else:
            currpoints += randomnumber
            print("\tPoints: " + str(currpoints))
            if not roll_again(name):
                return currpoints





def main():
    """
    Main which will call all the functions to simulate a two player game of pig.
    :return:  Will return if the game ends which simulates the end of the game.
    """
    print(" ")
    print(" ")
    print("Pig Dice")
    player1 = input("Enter name for player 1: ")
    player2 = input("Enter name for player 2: ")
    print("\tHello " + player1 + " and " + player2 + ", welcome to Pig Dice!")
    p1score = 0
    p2score = 0
    print_scores(player1, p1score, player2, p2score)
    while True:
        p1score += play_turn(player1)
        print_scores(player1, p1score, player2, p2score)
        if check_for_winner(player1, p1score):
            return
        p2score += play_turn(player2)
        print_scores(player1, p1score, player2, p2score)
        if check_for_winner(player2, p2score):
            return





if __name__ == '__main__':
    main()