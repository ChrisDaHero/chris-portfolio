"""
Complete these three functions one at a time.
Write you own tests using assert() function calls.
We will use a separate unit test that will thoroughly test your code.

Programmers Rick Mercer and Chris G. Pena
"""


# --------------------------------------------------------------
# --------------------------------------------------------------
# Precondition: day is always of type int
# noinspection PyPep8Naming
def dayOfWeek(day):
    """
    Return the string "Monday" if the int argument passed to the parameter
    day is 1.
    Return "Unknown" if the argument is not in the range of 1 through 7.
    Return "Tuesday" if the argument 2.
    And so on up through returning "Sunday" if the argument is 7.
    This is case sensitive. The return values must be only these:
    "Unknown" "Monday" "Tuesday" "Wednesday" "Thursday" "Friday" "Saturday" "Sunday"

    dayOfWeek(0) returns "Unknown"
    dayOfWeek(1) returns "Monday"
    dayOfWeek(6) returns "Saturday"
    dayOfWeek(8) returns "Unknown"
    """

    if day <= 0:
        return "Unknown"
    elif day == 1:
        return "Monday"
    elif day == 2:
        return "Tuesday"
    elif day == 3:
        return "Wednesday"
    elif day == 4:
        return "Thursday"
    elif day == 5:
        return "Friday"
    elif day == 6:
        return "Saturday"
    elif day == 7:
        return "Sunday"
    elif day > 7:
        return "Unknown"


assert(dayOfWeek(-1) == "Unknown")
assert(dayOfWeek(0) == "Unknown")
assert(dayOfWeek(1) == "Monday")
assert(dayOfWeek(2) == "Tuesday")
assert(dayOfWeek(3) == "Wednesday")
assert(dayOfWeek(4) == "Thursday")
assert(dayOfWeek(5) == "Friday")
assert(dayOfWeek(6) == "Saturday")
assert(dayOfWeek(7) == "Sunday")
assert(dayOfWeek(8) == "Unknown")


# --------------------------------------------------------------
# --------------------------------------------------------------
# Precondition: firstDayInNovember is always a valid int
# noinspection PyPep8Naming
def thanksgivingDate(firstDayInNovember):
    """
    In the US, Thanksgiving falls on the 4th Thursday of each November.
    Function thanksgivingDate determines the day of the month that Thanksgiving
    falls on, no matter the day on which November begins. November can
    begin on ANY named day where 1 represents Monday, through 7 that
    represents Sunday. A valid call would be thanksgivingDate(2) to indicate
    the first day of November is Tuesday. thanksgivingDate should then return
    the day of the month upon which Thanksgiving falls, which is 24
    (consult a calendar for 8 consecutive years).  
    If the argument is out of the range of 1 through 7, return -1.

     thanksgivingDate(0) returns -1
     thanksgivingDate(2) returns 24  1-Nov is Tue
     thanksgivingDate(5) returns 28  1-Nov is Fri
     thanksgivingDate(8) returns -1
    """
    # TODO: Complete this function

    if firstDayInNovember < 1:
        return -1
    elif firstDayInNovember == 1:
        return 25
    elif firstDayInNovember == 2:
        return 24
    elif firstDayInNovember == 3:
        return 23
    elif firstDayInNovember == 4:
        return 22
    elif firstDayInNovember == 5:
        return 28
    elif firstDayInNovember == 6:
        return 27
    elif firstDayInNovember == 7:
        return 26
    elif firstDayInNovember > 7:
        return -1


assert(thanksgivingDate(0) == -1)
assert(thanksgivingDate(1) == 25)
assert(thanksgivingDate(2) == 24)
assert(thanksgivingDate(3) == 23)
assert(thanksgivingDate(4) == 22)
assert(thanksgivingDate(5) == 28)
assert(thanksgivingDate(6) == 27)
assert(thanksgivingDate(7) == 26)
assert(thanksgivingDate(8) == -1)


# --------------------------------------------------------------
# --------------------------------------------------------------
# Precondition: month and year are always valid integers
# noinspection PyPep8Naming
def daysInMonth(month, year):
    """
    Return the number of days in a month for the given year. There are 30 days
    in the months September, April, June, and November or months 9, 4, 6, and 11.

    February has 28 days unless it is a leap year when it has 29.
    All other months 1, 3, 5, 7, 8, 10, and 12 (December) have 31 days.
    Return -1 if month is not in the range of 1 through 12.

      daysInMonth(9, 2020) returns 30
      daysInMonth(10, 2020) returns 31
      daysInMonth(2, 2019) returns 28
      daysInMonth(2, 2020) returns 29
    """
    # noinspection SpellCheckingInspection
    leapyear = year / 4

    if month < 1:
        return -1
    elif month == 1 or month == 3 or month == 5 or month == 7 or month == 8 or month == 10 or month == 12:
        return 31
    elif month == 2 and leapyear % 1 > 0:
        return 28
    elif month == 2 and leapyear % 1 == 0:
        return 29
    elif month == 4 or month == 6 or month == 9 or month == 11:
        return 30
    else:
        return -1


assert(daysInMonth(0, 2020) == -1)
assert(daysInMonth(1, 2020) == 31)
assert(daysInMonth(2, 2020) == 29)
assert(daysInMonth(2, 2021) == 28)
assert(daysInMonth(3, 2020) == 31)
assert(daysInMonth(4, 2020) == 30)
assert(daysInMonth(5, 2020) == 31)
assert(daysInMonth(6, 2020) == 30)
assert(daysInMonth(7, 2020) == 31)
assert(daysInMonth(8, 2020) == 31)
assert(daysInMonth(9, 2020) == 30)
assert(daysInMonth(10, 2020) == 31)
assert(daysInMonth(11, 2020) == 30)
assert(daysInMonth(12, 2020) == 31)
assert(daysInMonth(13, 2020) == -1)
