"""
Name: Chris Peña
Date: 11/19/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""


def find_insert_position(name, listofstrings):
    """
    Returns integer indicating position index
    in the list such that if you inserted the given
    mammal's name into the list at that index
    the list would still be in alphabetical order.
    :param name: Curr name
    :param listofstrings: list of strings
    :return: will return integer
    """
    for index in range(len(listofstrings)):
        if listofstrings[index].lower() >= name.lower():
            return index
    return len(listofstrings)


def populate_lists(namelist, weighlists, brainlist):
    """
    Will read through csv file and populate three different lists
    with string name and floats for weight and brain weights.
    :param namelist: list of names will be populated
    :param weighlists: list of weights will be populated
    :param brainlist: list of brain weights will be populated
    :return:
    """
    coollist = open('BrainBodyWeightKilos.csv', 'r')
    for line in coollist:
        line = line.strip()
        line = line.split(',')
        namelist.append(line[0].title())
        weighlists.append(float(line[1]))
        brainlist.append(float(line[2]))


def write_converted_csv(writefile, namelist, weightlist, brainlist):
    """
    Will write to a file to the name associated with the writefile parameter
    and will write a csv file line by line in the required structure of name,weight,brainweight
    :param writefile: Name of file which will be written to
    :param namelist: list of names
    :param weightlist: list of weights
    :param brainlist: list of brain weights
    :return:
    """
    finalfile = open(writefile, 'w')
    for items in range(len(namelist)):
        line = namelist[items].title() + "," + str(round(float(weightlist[items]) * 2.205, 2)) + "," + str(
            round(float(brainlist[items]) * 0.0022, 2))
        finalfile.write(line + '\n')

    finalfile.close()


def main():
    """
    Main uses helper functions to populate lists of names and weights
    then ask user for animal names and if it exists will show you
    it's stats and will give you the option to remove the animal name.
    If the animal name doesn't exist you can add it with weights and brain
    weights. This will keep going until the user decides to quit.
    :return:
    """
    namelist = []
    weighlists = []
    brainlist = []

    populate_lists(namelist, weighlists, brainlist)

    while True:
        wasfound = 0
        print("\n")
        query = input('Enter animal name (or "q" to quit): ')
        if query != 'q':
            for index in range(len(namelist)):
                query = query.title()
                if namelist[index] == query:
                    print(namelist[index] + ": " + "body = " + str(weighlists[index]) + ", " + "brain = " + str(
                        brainlist[index]))
                    wasfound = 1
                    break

            if wasfound == 1:
                deletequery = input("Delete " + '"' + namelist[index] + '"' + "? (y|n) ")
                if deletequery.lower() == 'y':
                    del namelist[index]
                    del weighlists[index]
                    del brainlist[index]
                else:
                    continue
            else:
                print("File does not contain " + '"' + query + '".')
                addquery = input("Add " + '"' + query + '"' + " to file? (y|n) ")
                if addquery.lower() == 'y':
                    bodyweight = input("Enter body weight for " + '"' + query + '" in kilograms: ')
                    brainweight = input("Enter brain weight for " + '"' + query + '" in grams: ')
                    coolindex = find_insert_position(query, namelist)
                    namelist.insert(coolindex, query)
                    weighlists.insert(coolindex, bodyweight)
                    brainlist.insert(coolindex, brainweight)
        else:
            write_converted_csv("BrainBodyWeightPounds.csv", namelist, weighlists, brainlist)
            break


if __name__ == "__main__":
    main()
