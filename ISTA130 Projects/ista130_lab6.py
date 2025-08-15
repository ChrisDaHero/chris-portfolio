'''
ISTA 130: Boolean Expressions
Date: 10/2/24
'''

def check_number(num):
    '''
    Write a function that takes one parameter, a number (as a string). 
    Check if the number is even or odd and print the result. This function does not return anything,
    '''
    intofstring = int(num)
    if intofstring % 2 == 0:
        print("Number is Even")
    else:
        print("Number is Odd")


def check_string(string):
    '''
    Write a function that takes one parameter, a string. The string could contain words or numbers
    separated by spaces. To separate a string on a certain character, use the string method split
    with the syntax my_string.split(character_to_split_on).
    Return a list of all the words from the string. 
    
    ex. input string: "abc 123 abc 123"
    return: "abc abc"
    '''
    list_of_words = []
    num = "1234567890"
    string = string.split(" ")
    for i in string:
        if i not in num:
            list_of_words.append(i)
    return list_of_words



def add_or_subtract(num):
    '''
    Write a function that takes one parameter, a number (as an integer).
    If the number is greater than or equal to 100, return the value of number
    minus 99. If the number is less than 100, return the value of the number 
    plus 100. 
    
    ex. number: 250
    return: 151
    
    ex. number: 50
    return: 150
    '''
    if num >= 100:
        return num - 99
    else:
        return num + 100


def main():
    '''
    Get a number as input from the user and check if the number is even or odd
    using the check_number() function.
    '''
    number = int(input("Enter a number: "))
    check_number(number)

    '''
    Call your check_string function and print the result. Your string should be
    a mix of words and numbers separated by spaces just like the example given in
    the spec for the function.
    '''
    print(check_string(input("Enter a string: ")))


    '''
    Call your add_or_subtract function and print the result. Call the function twice, 
    once with a number >= 100 and once with a number < 100 to show that both work. 
    '''
    print(add_or_subtract(4000))
    print(add_or_subtract(90))

if __name__ == "__main__":
    main()