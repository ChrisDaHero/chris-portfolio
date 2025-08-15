"ISTA 130: Lists"
"Date: "

'''
This week, we'll be practicing creating, using, and manipulting lists in python.
'''

def top_five_movies():
    '''
    Write a function that asks the user for their top five favorite movies, then prints the favorite movies in the following fromat:
    Your Favorite Movies:
    1. xxxx
    2. xxxx
    3. xxxx
    4. xxxx
    5. xxxx
    '''
    movielist = []
    print("Please enter your favorite movies:")
    movies = input()
    moviesplit = movies.split(' ')
    for movie in moviesplit:
        movielist.append(movie)

    i = 1
    for movie in movielist:
        print(str(i) + "." + movie)
        i += 1



def in_list(list):
    '''
    Write a function that takes a list of any size and checks to see if the word "python" occurs in the list. Make sure the function prints yes or no depending on the result
    '''
    for words in list:
        if words.lower() == "python":
            print("Yes, python is a word that showed up")
            return True

    print("Nah Python Never Showed")
    return False


def string_to_list(string):
    '''
    Write a function that takes a string and turns it into a list, with each letter being an item in the list.
    '''
    listofletters = []
    for letter in string:
        listofletters.append(letter)
    print(listofletters)

def list_to_string(coollist):
    '''
    Write a function that takes a list and turns it into a string, with each item being a letter in the string.
    '''
    string = ""
    for letter in coollist:
        string += letter
    print(string)

def skip_first(coollist):
    '''
    Write a function that takes a list and then uses string splicing to return a list with all of the list elements except for the first one.
    '''

    newlistskipfirst = coollist[1:]
    print(newlistskipfirst)


def sublists(coollist):
    '''
    Write a list that takes a list of length 9 and returns three sublists: the first three items, middle three items, and last three items.
    '''
    listone = coollist[:3]
    listtwo = coollist[3:6]
    listthree = coollist[6:]
    print(listone)
    print(listtwo)
    print(listthree)

#==========================================================
def main():
    '''
    When you are running these functions, first initialize the variables you will pass into the functions
    '''
    top_five_movies()
    in_list(["word1", "word2", "word3", "Python"])
    string_to_list("hello")
    list_to_string(["c", "h", "r", "i", "s"])
    skip_first(["c", "h", "r", "i", "s"])
    sublists(["c", "h", "r", "i", "s", "p", "e", "n", "a"])






if __name__ == '__main__':
    main()
