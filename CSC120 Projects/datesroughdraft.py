"""
    File: dates.py
    Author: Chris G. Peña
    Purpose: This program will read a file and process each date and print each
    empty date with an associated event
    CSC 120, 001 , Fall 2022
"""

class Date:
    """
    This class will initialize the date and event values, append the event
    to a list and canonicalize the date associated with the event, check if
    Date objects are the same and finally "get" the date and event.
    """
    def __init__(self, date, event):
        """
        This function will initialize the "date" and canonicalize it while also
        initializing the event which will include the "event" associated with
        the date.

        Parameters:
            date -- This parameter will take a date structure initialize
            and canonicalize it.
            event -- This parameter represents a string of the event which is
            usually associated with the date and will be initialized.

        Returns: This function will not return anything only initializing the
        parameters
        """
        self._date = canonicalize_date(date)
        self._event = []
        self._add_event(event)

    def _add_event(self, event):
        """
         This function will append the event to a list of objects Date
        which is a collection if events.

        Parameters:
            event --  string which includes an event

        Returns: This function will not return anything instead appending
        the event string.
        """
        self._event.append(event)

    def get_date(self):
        return self._date

    def get_event(self):
        return self._event

    def __str__(self):
        """
        This function will return a string representation of a Date object

        Parameters:
            Does not have parameters as it will return a string of the object
            Date

        Returns: This function will return a formatted date along with
        any event that occured on that canon date.
        """
        return ("{}: {}".format(self._date, self._event))


class DateSet:
    """
    This class will initialize a dictionary add a date as a key and event as
    value and will finally return a string representation of the dictionary.
    """
    def __init__(self):
        """
        This function will initialize and create a dictionary

        Parameter:
            Does not have a parameter instead only has self which is used for
            initialization.

        Returns: Does not return anything only initializing a dictionary
        """
        self._dict = {}

    def add_date(self, date, event):
        """
        This function will check if the date string is in self._dict and
        if not will append the key (which is the date) with the
        associated value (which is the event associated with the date). If
        the date is in the dictionary the event object will be added to the
        date

        Parameters:
            date -- This parameter is the date object which will be checked to
            see if already in self._dict. If it is not in dictionary a new
            object will be created along with the date and if the date already
            exists in the dictionary an event value will be added to the date

            event -- This parameter will be added to a new date object in the
            dictionary or added to an already present date if already included
            in the dictionary

        Returns: This function does not return anything only adding dates and
        events or events to dates within a dictionary
        """
        if date not in self._dict:
            self._dict[date] = Date(date, event)
        else:
            self._dict[date]._event.append(event)

    def __str__(self):
        """
        This function will return the string representation of the Data object

        Parameter:
            This function does not have a Parameter

        Returns: This function returns a string representation of the
        dictionary found in self._dict
        """
        return str(self._dict)


def canonicalize_date(date_str):
    """
    This function will canonicalize three potential date types and will return
    them in a standard year-month-date type

    Parameter:
        date_str -- This parameter will be a date string structured in either
        yyyy - mm - dd, mmm dd yyyy, or mm/dd/yyyy format and will
        canonicalize it into a yyyy-m-d format removing any leading zeros and
        turning a month name into a value

    Returns: The canon date of whatever date_str will be
    """
    dic = {"Jan": '1', "Feb": '2', "Mar": '3', "Apr": '4', "May": '5',
        "Jun": '6', "Jul": '7', "Aug": '8', "Sep": '9', "Oct": '10', "Nov":
        '11', "Dec": '12'}
    if "-" in date_str:
        splitdate = date_str.split("-")
        yyyy = int(splitdate[0])
        mm = int(splitdate[1])
        dd = int(splitdate[2])
        new = str(yyyy) + "-" + str(mm) + "-" + str(dd)

    elif "/" in date_str:
        splitdate = date_str.split("/")
        yyyy = int(splitdate[2])
        mm = int(splitdate[0])
        dd = int(splitdate[1])
        new = str(yyyy) + "-" + str(mm) + "-" + str(dd)

    else:
        splitdate = date_str.split(" ")
        yyyy = int(splitdate[2])
        dd = int(splitdate[1])
        new = str(yyyy) + "-" + dic[splitdate[0]] + "-" + str(dd)
    return new


def main(dataset):
    """
    This function will open and read an inputed file loop through it and if
    the first character in the string is represented with "I" the date and
    event will be added to the dataset, if the first character is an "R" an
    event will be assigned to the date and the dates and events will be
    print one at a time, otherwise "Error - Illegal operation." will be print
    and the file will continue to be proccesed.

    Parameter:
        dataset -- This is the dataset which will be checked to see if the date
        exists within a dictionary and to add an event if it does

    Return: A formatted date and event with a colon inbetween them
    """
    readfile = open(input(), 'r')
    for items in readfile:
        if items[0] == "I":
            stripitems = items[2:].strip(" \n")
            splititems = stripitems.split(":", 1)
            date = canonicalize_date(splititems[0])
            event = splititems[1]
            dataset.add_date(date, event)

        elif items[0] == "R":
            date = canonicalize_date(items[2:])
            if date in dataset._dict:
                for event in sorted(dataset._dict[date]._event):
                    print("{}: {}".format(date,event))

        else:
            print("Error - Illegal operation.")
