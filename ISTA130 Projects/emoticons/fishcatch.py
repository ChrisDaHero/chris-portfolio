"""
Name: Chris Peña
Date: 11/30/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""


def fish_dict_from_file(filename):
    """
    Function will make a mapping from the numeric species code to the
    english fish name
    :param filename: string filename
    :return: will return the dictionary which maps fishes to multiple weights
    """
    readfile = open(filename, 'r')

    weightfishmap = {
        "Bream": [], "Whitefish": [], "Roach": [], "?": [],
        "Smelt": [], "Pike": [], "Perch": []
    }
    for currline in readfile:
        currline = currline.split()
        if currline[1] == "1" and currline[2] != "NA":
            weightfishmap["Bream"].append(float(currline[2]))
        elif currline[1] == "2" and currline[2] != "NA":
            weightfishmap["Whitefish"].append(float(currline[2]))
        elif currline[1] == "3" and currline[2] != "NA":
            weightfishmap["Roach"].append(float(currline[2]))
        elif currline[1] == "4" and currline[2] != "NA":
            weightfishmap["?"].append(float(currline[2]))
        elif currline[1] == "5" and currline[2] != "NA":
            weightfishmap["Smelt"].append(float(currline[2]))
        elif currline[1] == "6" and currline[2] != "NA":
            weightfishmap["Pike"].append(float(currline[2]))
        elif currline[1] == "7" and currline[2] != "NA":
            weightfishmap["Perch"].append(float(currline[2]))
    return weightfishmap


def main():
    """
    Main creates dictionary and will print amount of fish per species and the mean weight for each.
    :return:
    """
    fishdict = fish_dict_from_file("fishcatch.dat")
    fishnames = list(fishdict.keys())
    fishnames.sort()
    print(" #".rjust(4) + " NAME".ljust(12) + "MEAN WT".rjust(10))
    for fishname in fishnames:
        meanweight = 0.0
        for fishweights in fishdict[fishname]:
            meanweight += float(fishweights)
        meanweight /= len(fishdict[fishname])
        meanweight = round(meanweight, 1)
        meanweight = str(meanweight) + "g"
        print(str(len(fishdict[fishname])).rjust(4) + " " + fishname.ljust(11) + str(meanweight).rjust(10))


if __name__ == "__main__":
    main()
