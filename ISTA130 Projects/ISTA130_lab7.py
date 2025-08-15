"ISTA 130: While Loops"
"Date: "

'''
This week, we'll be writing functions that will use while loops to do various things. We will work on translating for loops to while loops and vice versa. We will also practice debugging infinite loops.
'''

def f_loop():
    '''
    Write a function that uses a for loop to add each of the numbers up to 10 (i.e. 1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9 + 10). 
    '''
    i = 1
    for i in range(10):
        i += 1
    return i



def w_loop():
    '''
    Write a function that uses a while loop to add each of the numbers up to 10 (i.e. 1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9 + 10). 
    '''
    i = 0
    while i < 10:
        i += 1
    return i
    
def fix_loop():
    '''
    This function calculates the factorial of a number. The following function is an infinite loop. Fix the function so that it runs correctly.
    '''
    num = str(input("Please input a positive integer: "))
    factorial = 1
    i = int(num)
    while i >= 1:
        factorial *= i
        i -= 1
    print("The factorial is: " + str(factorial))

def countdown(seconds):
    '''
    Write a function that takes a number of seconds and does a countdown, printing the number of seconds left until zero, when it prints a take off statement.
    '''
    while seconds > 0:
        print(str(seconds))
        seconds -= 1

    print("Take off!")
    
   
def vowels(string):
    '''
    Write a function that finds the number of vowels in a string using a while loop. Write a print statement with the number of vowels. Hint, you will need to use an if statement.
    '''
    length = len(string)
    count = 0
    index = 0
    string = string.lower()
    while index < length:
        if string[index] == 'a' or string[index] == 'e' or string[index] == 'i' or string[index] == 'o' or string[index] == 'u':
            count += 1
        index += 1
    print("There are " + str(count) + " vowels.")



    
    


#==========================================================
def main():
    '''
    When you are running these functions, first initialize the variables you will pass into the functions
    '''
    print(str(f_loop()))
    print(str(w_loop()))
    fix_loop()
    countdown(10)
    vowels("CoolString")


    



if __name__ == '__main__':
    main()
