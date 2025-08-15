"""
Name: Chris Peña
Date: 10/3/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""

"""
This homework has multiple functions which will each run and produce different results.
"""

def word_length(word, length):
    """
    This function will take a word and a length and print whether the word in shorter, longer
    or the same length of said word
    :param word: The string we are checking
    :param length: The length which will be compared
    :return: will print comment depending on result
    """
    if len(word) < length:
        print("Shorter than " + str(length) + " characters: " + word)

    if len(word) > length:
        print("Longer than " + str(length) + " characters: " + word)

    if len(word) == length:
        print("Exactly " + str(length) + " characters: " + word)


def stop_light(color, time):
    """
    Will return a specific stoplight color depending on the time
    :param color: Current stoplight color
    :param time: Time the light has been on for
    :return: Will return the current color of the stoplight depending on the color and time
    """
    if color == "green":
        if time > 60:
            return "yellow"
        else:
            return "green"
    if color == "yellow":
        if time > 5:
            return "red"
        else:
            return "yellow"
    if color == "red":
        if time > 55:
            return "green"
        else:
            return "red"


def is_normal_blood_pressure(sbp, dbp):
    """
    Will return true if there is a health blood pressure
    :param sbp: The "sbp" is the top number of a blood pressure machine
    :param dbp: The "dbp" is the bottom number of a blood pressure machine
    :return: Will return true if healthy false otherwise
    """
    if sbp < 120 and dbp < 80:
        return True
    else:
        return False


def doctor():
    """
    This function will use is_normal_blood_pressure to check imputed numbers whether
    the patient has a healthy blood pressure or nor.
    :return: Will print comment depending on result.
    """
    systolic = input("Enter your systolic reading: ")
    diastolic = input("Enter your diastolic reading: ")

    if is_normal_blood_pressure(int(systolic), int(diastolic)):
        print("Your blood pressure is normal.")
    else:
        print("Your blood pressure is high.")


def pants_size(inches):
    """
    Will return large, medium or small depending on inches of waist imputed
    :param inches:
    :return:
    """
    if inches >= 34:
        return "large"
    if 30 <= inches <= 34:
        return "medium"
    else:
        return "small"


def pants_fitter():
    """
    Will take multiple imputs and print out multiple comments depending on what is imputed
    :return: Will print out the pants ordered and price etc.
    """
    name = input("Enter your name: ")
    print("Greetings " + name + " welcome to Pants-R-Us")
    waist = input("Enter you waist size in inches: ")
    pantsamount = input("How many pairs of pants would you like: ")
    fancyorno = input("Would you like regular or fancy pants? ")

    if fancyorno == "fancy":
        total = int(pantsamount) * 100
        amountofpants = str(pantsamount)
        sizeofpants = pants_size(int(waist))
        print(amountofpants + " pairs of " + sizeofpants + " " + fancyorno + " pants: $ " + str(total))

    else:
        total = int(pantsamount) * 40
        amountofpants = str(pantsamount)
        sizeofpants = pants_size(int(waist))
        print(amountofpants + " pairs of " + sizeofpants + " " + fancyorno + " pants: $ " + str(total))


def digdug(integer):
    """
    Will check range from 1 to the integer and if number is divisible by 3 will print dig
    and if 5 print dug if both digdug
    :param integer: The range of integer i.e. from 1 to integer
    :return: Will print the number colon and either dig or dug depending on the number
    """
    for index in range(1, integer + 1):
        helper = " "
        if index % 3 == 0:
            helper += "dig"
        if index % 5 == 0:
            helper += "dug"
        if (index % 3 == 0) or (index % 5 == 0):
            print(str(index) + " :" + helper)


def beef_type(percent_lean):
    """
    Depending on the percent_lean parameter will print the type of meat
    :param percent_lean: Percentage of fat in meat
    :return: Will return the type of meat
    """
    if percent_lean < 78:
        return "Hamburger"
    if 78 <= percent_lean < 85:
        return "Chuck"
    if 85 <= percent_lean < 90:
        return "Round"
    if 90 <= percent_lean <= 95:
        return "Sirloin"
    else:
        return "Unknown"

def species_height(species, height):
    """
    Will take a species and height and print whether they are below, above or just average depending
    on their species.
    :param species: Either be "Human" or "Klingon"
    :param height: Height in inches determining the height of a species
    :return: Will print if above, below or average depending on their species.
    """
    if species == "Human" and height < 67:
        print("Below Average")
    if species == "Human" and height > 67:
        print("Above Average")
    if species == "Human" and height == 67:
        print("Average")

    if species == "Klingon" and height < 71:
        print("Below Average")
    if species == "Klingon" and height > 71:
        print("Above Average")
    if species == "Klingon" and height == 71:
        print("Average")


def sooner_date(month1, day1, month2, day2):
    """
    Takes two dates and will print the onle closest to 1/1
    :param month1: First month
    :param day1: First date associated with first month
    :param month2: Second month
    :param day2: Second date associated with second month
    :return: Will print the date closest to 1/1
    """
    if month1 == month2 and day1 < day2:
        print(str(month1) + " / " + str(day1))

    elif month1 == month2 and day2 < day1:
        print(str(month2) + " / " + str(day2))

    elif month1 == month2 and day1 == day2:
        print(str(month1) + " / " + str(day1))

    elif month1 < month2:
        print(str(month1) + " / " + str(day1))
    else:
        print(str(month2) + " / " + str(day2))
