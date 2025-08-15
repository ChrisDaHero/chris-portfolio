"""
Name: Chris Peña
Date: 11/04/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""
import string

""" 
This homework will have multiple functions which will involve strings and file I/O
manipulation
"""

def US_to_EU(date):
    """
    US_to_EU is a function that takes a date as an argument and using
    string manipulation to convert a US date it into an EU date!
    :param date: Will be a string containing a standard US date
    :return: Will return the string of an EU date
    """
    num_1st = date.split('/')
    new_date = num_1st[1] + "." + num_1st[0] + "." + num_1st[2]
    return new_date


def is_phone_num(pnumber):
    """
    Will return True if string is structured like a phone number and false
    otherwise
    :param pnumber: String representing a phone number
    :return: Will return a boolean determining if a phone number is valid
    """
    num_lst = pnumber.split('-')
    if len(num_lst) == 3:
        for index in range (3):
            if not num_lst[index].isdigit():
                return False
            if len(num_lst[0]) > 3 or len(num_lst[1]) > 3 or len(num_lst[0]) < 3 or len(num_lst[1]) < 3:
                return False
            elif len(num_lst[2]) > 4 or len(num_lst[2]) < 4:
                return False
        return True
    else:
        return False


def redact_line(pnumber):
    """
    Will check a phone number string and if fits a phone number will replace string with
    redacted XXX-XXX-XXXX format.
    :param pnumber: Phone number string
    :return: Will return the redacted phone number string if valid.
    """
    for i in range(len(pnumber) - 12):
        if ((i == 0 or pnumber[i - 1] == ' ') and
                pnumber[i + 12] in ' \n' and is_phone_num(pnumber[i:i + 12])):
            pnumber = pnumber[:i] + pnumber[i:].replace(pnumber[i:i + 12],
                                               "XXX-XXX-XXXX", 1)
    return pnumber


def redact_file(filename):
    """
    Will read a file build a redacted version of said file and will write
    each line in the file into a redacted version making sure to censor any
    valid phone numbers.
    :param filename: The file which will be read and redacted if phone numbers are found
    :return: will not return anything instead write to file
    """
    read_file = open(filename, 'r')   # read original file

    filenameonly = filename.split('.') # build output file name
    redactedfile = filenameonly[0] + "_redacted.txt"

    write_newfile = open(redactedfile, 'w') # open new file in write mode
    for line in read_file:
        write_newfile.write(redact_line(line))

    read_file.close()
    write_newfile.close()


def plagiarism(file1, file2):
    """
    Will take two files and check each line one by one and return true if they match
    up exactly otherwise will return false.
    :param file1: First file which will be read.
    :param file2: Second file which will be read.
    :return: Will return true if two lines match exactly otherwise will return false.
    """
    officialfile1 = open(file1, 'r')
    for line1 in officialfile1:
        officialfile2 = open(file2, 'r')
        for line2 in officialfile2:
            if line1 == line2:
                return True
        officialfile2.close()
    return False


def count_word(filename, keyword):
    """
    Will count the number of times the string keyword appears in filename.
    :param filename: File which will be checked line by line
    :param keyword: The keyword which will be counted
    :return: will return the integer which counts the times the keyword appears.
    """
    officalfile = open(filename, 'r')
    keywordamount = 0
    for line in officalfile:
        line = line.replace('-', ' ') # will replace all dashes in phonenumbers
        line = line.translate(str.maketrans('', '', string.punctuation)) # will utilize translate string method to get rid of all punctuation
        splitline = line.split()
        keywordamount += splitline.count(keyword)

    officalfile.close()
    return keywordamount
