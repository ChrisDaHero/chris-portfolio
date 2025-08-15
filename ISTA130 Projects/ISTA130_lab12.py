'''
ISTA 130: Dictionaries
Date:
'''

def create_dict_from_input():
    '''
    Write a function that takes no parameters. The function should prompt the user to input a key.
    Once the user inputs a key, the function must prompt the user to input a value. Continue allowing the
    user to enter as many values per key as they want. When they are done adding values, check if they want
    to add another key. If they do, repeat the process above. If they are done adding keys and values,
    create a dictionary from the key-value pairs and return the result.
    '''
    coolDict = {}
    while True:
        inputkey = input("Enter a key: ")
        keepaddingval = 1
        coolDict[inputkey] = []
        while keepaddingval == 1:
            inputval = input("Enter a value: ")
            coolDict[inputkey].append(inputval)
            question = input("Would you like to add another val???? Y/N \n")
            if question.upper() == "N":
                keepaddingval = 0
        question2 = input("Would you like to add another key???? Y/N \n")
        if question2.upper() == "N":
            break

    return coolDict




def find_in_dict(dict, lst):
    '''
    Write a function that takes two parameters, a dictionary and a list.
    Check if each item in the list is a key in the dictionary. For any matches
    (list item is a dictionary key), create a new dictionary containing only
    those key-value pairs. Return the new dictionary. If there are no matches,
    return none.
    '''
    new_dict = {}
    for keys in dict.keys():
        if keys in lst:
            new_dict[keys] = dict[keys]

    return new_dict



def main():
    '''
    Test all of your functions!
    '''
    dictEx = {
        "cool": 23,
        "awesome": 100,
        3: 3,
        "ha" : "ha"
    }
    print(create_dict_from_input())
    print(find_in_dict(dictEx, ["cool", "awesome", "ha"]))
if __name__ == "__main__":
    main()