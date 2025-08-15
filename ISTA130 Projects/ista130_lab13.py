"ISTA 130: Immutable and Mutable Objects"
"Date: "

'''
This week, we'll be working with mutable and immutable object as well as reveiwing previous topics.
'''

def replace_string(string):
    '''
    Write a function that takes a string that will replace all the vowels in the string with an *. Print the string with the original string and the new string.
    '''
    originalstring = string
    newstring = string
    for letter in originalstring:
        if letter in 'aeiouAEIOU':
            newstring = newstring.replace(letter, '*')



    print("Original String: " + originalstring)
    print("New String: " + newstring)




def double_list(list):
    '''
    Write a function that takes a list and doubles all of the numbers in the list. Do not create a new list, modify the existing one. Return the resutling list then follow further instructions in main.
    '''
    for index in range(len(list)):
        list[index] = list[index] * 2

    return list

def ages(dictionary, number):
    '''
    Write a function that takes a dictionary (already defined in main) with people and their ages and a number, then, wihtout altering the original dictionary, add the number to all peoples ages in the dictionary.
    '''
    for people in dictionary:
        dictionary[people] = dictionary[people] + number


def total_age(dictionary):
    '''
    Write a function that takes a dictionary of people with their ages, then calcualte the total age of all the people in the dictionary.
    '''
    coolages = dictionary.values()
    finalage = 0
    for number in coolages:
        finalage += number
    return finalage




def new_year():
    '''
    Write a function that takes a year, and returns the number of years until the year inputted. Don't worry about the day of year, so if someone inputs 2026, and it is currently 2024, this fucntion would return 2
    '''
    inputyear = input("Input year: ")
    curryear = 2024
    return int(inputyear) - curryear

#==========================================================
def main():
    '''
    When you are running these functions, first initialize the variables you will pass into the functions.

    For the double_list print the list before and after you call the function. Create a copy of the list, then double all the numbers in the copied list, then print the copy and the original
    '''

    people = {"Sam":19, "Frank":30, "Hannah":10, "Jason":22}

    '''
    Once you have ages, total_age working, and new_year write a few lines of code that will create a copy of people, then ask user input for two more rows of people with their ages. Then ask the user how many years they want to add. Finally, make a print statment something like this:

    Current People:
    (print people before adding anything)
    New Person: (input)
    New Person Age: (input)
    New Person: (input)
    New Person Age: (input)
    New Year: (input)
    Current Total Age: x
    Future Total Age: x
    '''
    currlist = [23, 10, 31, 10]
    replace_string("Vowels are very common")
    print(currlist)
    print(double_list(currlist))
    print("Current people: ")
    print(people)
    ages(people, 10)
    print("People all aged 10 years")
    print(people)
    print("Total Age: ")
    print(total_age(people))
    print(new_year())


if __name__ == '__main__':
    main()
