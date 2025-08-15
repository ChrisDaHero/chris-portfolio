"""
Name: Chris Peña
Date: 11/12/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""

def print_report(filename):
    """
    print_report takes a file name and will print out a report detailing the amount
    of vowels, consonants, punctuation, and spaces and will have it all in one fancy
    graph.
    :param filename: The string which contains the file name
    :return: will print graph
    """
    total = 0
    vowel_count = 0
    consonant_count = 0
    punctuation_count = 0
    space_count = 0
    vowels = 'aeiou'
    vowels += vowels.upper()
    consonnats = 'bcdfghjklmnpqrstvwxyz'
    consonnats += consonnats.upper()
    coolfile = open(filename, 'r')
    for line in coolfile:
        for ch in line:
            if ch in vowels:
                vowel_count += 1
                total += 1
            elif ch in consonnats:
                consonant_count += 1
                total += 1
            elif ch.isspace():
                space_count += 1
                total += 1
            else:
                punctuation_count += 1
                total += 1
    coolfile.close()
    print("\n")
    print(filename.center(25, '-'))
    print("Vowels:".ljust(20) + str(vowel_count).rjust(5))
    print("Consonants:".ljust(20) + str(consonant_count).rjust(5))
    print("Whitespace:".ljust(20) + str(space_count).rjust(5))
    print("Punctuation:".ljust(20) + str(punctuation_count).rjust(5))
    print("-------------------------")
    print("Total:".ljust(20) + str(total).rjust(5))
    print(" ")
    print("Percent vowels:".ljust(20) + str(round((vowel_count / total) * 100, 1)).rjust(5))
    print("Percent consonants:".ljust(20) + str(round((consonant_count / total) * 100, 1)).rjust(5))
    print("Percent spaces:".ljust(20) + str(round((space_count / total) * 100, 1)).rjust(5))
    print("Percent punctuation:".ljust(20) + str(round((punctuation_count / total) * 100, 1)).rjust(5))
    print("=========================")
    print(" ")


def replace_parts_of_speech(string, part_of_speech):
    """
    This function takes a string and replaces certain parts of speech with
    user input strings.
    :param string: The string which contains the string with parts of speech
    :param part_of_speech: the part of speech which will be replaced with user input string
    :return: Will return the string with modified parts of speech
    """
    count = string.count(part_of_speech)
    for i in range(count):
        entry = input("Enter " + part_of_speech.lower() + ": ")
        string = string.replace(part_of_speech, entry, 1)
    return string


def complete_mad_lib(temp_file):
    """
    The mad lib function which will read a file line by line and write the output
    to a separate file with all the mad lib modifications.
    :param temp_file:
    :return:
    """
    read_file = open(temp_file, 'r')
    write_file = open("MAD_" + temp_file, 'w')
    for line in read_file:
        line = replace_parts_of_speech(line, 'PLURAL NOUN')
        line = replace_parts_of_speech(line, 'VERB PAST')
        line = replace_parts_of_speech(line, 'VERB')
        line = replace_parts_of_speech(line, 'NOUN')
        line = replace_parts_of_speech(line, 'ADJECTIVE')
        write_file.write(line)

    read_file.close()
    write_file.close()

def main():
    """
    main which calls both report and mad lib functions using a user inputted
    file name
    :return: Will just call both functions.
    """
    filename = input("Enter file name: ")
    print_report(filename)
    complete_mad_lib(filename)


if __name__ == '__main__':
    main()