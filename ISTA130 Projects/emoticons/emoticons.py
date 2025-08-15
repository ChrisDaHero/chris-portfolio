"""
Name: Chris Peña
Date: 11/30/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""


def load_twitter_dicts_from_file(filename, emoticons_to_ids, ids_to_emoticons):
    """
    This function will open filename and create two dictionaries one with emoticons as keys and another
    as id's as keys
    :param filename: string filename
    :param emoticons_to_ids: empty dictionary
    :param ids_to_emoticons: another empty dictionary
    :return:
    """
    readfile = open(filename, 'r')
    for currline in readfile:
        currline = currline.split()  # 0 would be the emoticon 1 is the id and 2 is the user
        stripped_emoticons = currline[0].strip('"')
        stripped_usernames = currline[2].strip('"')
        if stripped_emoticons in emoticons_to_ids:
            emoticons_to_ids[stripped_emoticons].append(currline[1])
        else:
            emoticons_to_ids[stripped_emoticons] = [currline[1]]

        if stripped_usernames in ids_to_emoticons:
            ids_to_emoticons[stripped_usernames].append(currline[0].strip('"'))
        else:
            ids_to_emoticons[stripped_usernames] = [currline[0].strip('"')]


def find_most_common(single_dictionary):
    """
    Will print the most occuring emoticon and the times it occurs and returns key
    :param single_dictionary: dictionary we are looking through
    :return: Will return the key of the most occuring emoticon
    """
    current_best = ""
    current_high = 0
    all_emoticons = list(single_dictionary.keys())
    for emoticon in all_emoticons:
        if current_best == "":
            current_best = emoticon
            continue
        if current_high < len(single_dictionary[emoticon]):
            current_high = len(single_dictionary[emoticon])
            current_best = emoticon

    print(current_best.ljust(21) + "occurs" + str(current_high).rjust(9) + " times")
    return current_best


def main():
    """
    Main function utilizes the previous two functions to create both dictionaries print and will print
    the amount of emoticons and id's also the most common emoticon and be popped 5 times in a row
    :return:
    """
    emoticons_to_ids = {}
    ids_to_emoticons = {}
    load_twitter_dicts_from_file("twitter_emoticons.dat", emoticons_to_ids, ids_to_emoticons)
    emoticoncount = 0
    idcount = 0
    for key in emoticons_to_ids.keys():
        if key in emoticons_to_ids:
            emoticoncount += 1

    for key in ids_to_emoticons.keys():
        if key in ids_to_emoticons:
            idcount += 1


    print("Emoticons: " + str(emoticoncount))
    print("UserIDs:   " + str(idcount))
    print(" ")
    for index in range(5):
        emoticons_to_ids.pop(find_most_common(emoticons_to_ids))


if __name__ == "__main__":
    main()
