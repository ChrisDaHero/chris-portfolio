"""
    File: pokemon.py
    Author: Chris G. Peña
    Purpose: To look through a csv file and produce the max averages of
    specific stats in pokemon
"""

infile = open(input(), "r")
finaldictionary = {}  # Dictionary for csv file
averagesdic = {}  # Dictionary used for averages


for line in infile:
    if line[0] != "#":
        line_list = line.strip().split(",")
        # will get rid of first unnecessary layer
        typekey = line_list[2]
        namekey = line_list[1]
        if typekey not in finaldictionary.keys():
            finaldictionary[typekey] = {}
        for item in line_list:
            finaldictionary[typekey][namekey] = line_list[4:11]
            # the above slices the necessary stats


true = "true"
while true == "true":
    # the "true" statement ensures a constant loop
    total_dict = {}
    # this dictionary will compile all stats in a specific column
    counter = 0
    # this counter is used to insure a count on the number of pokemon in a type
    values = []
    # this will store the values found in total_dict
    check = input()
    if check.lower() == "total":
        for type, info in finaldictionary.items():
            loopcount = 0
            # this counter is used to remmeber how far the list we are in
            for pokemon, stats in info.items():
                if type not in averagesdic:
                    averagesdic[type] = [stats[0]]
                    # the index is on the stat "total"
                    loopcount += int(stats[0])
                else:
                    averagesdic[type].append(stats[0])
                    loopcount += int(stats[0])
                counter += 1
            total_dict[type] = loopcount/counter
            counter = 0
        for key, value in total_dict.items():
            values.append(value)
        max_average = max(values)
        for a, b in total_dict.items():
            if max_average == b:
                pokemon_type = a
        print("{}: {}".format(pokemon_type, max_average))


    elif check.lower() == "hp":
        for type, info in finaldictionary.items():
            loopcount = 0
            for pokemon, stats in info.items():
                if type not in averagesdic:
                    averagesdic[type] = [stats[1]]
                    loopcount += int(stats[1])
                    # the index here is on the stat "hp"
                else:
                    averagesdic[type].append(stats[1])
                    loopcount += int(stats[1])
                counter += 1
            total_dict[type] = loopcount/counter
            counter = 0
        for key, value in total_dict.items():
            values.append(value)
        max_average = max(values)
        for a, b in total_dict.items():
            if max_average == b:
                pokemon_type = a
        print("{}: {}".format(pokemon_type, max_average))



    elif check.lower() == "attack":
        for type, info in finaldictionary.items():
            loopcount = 0
            for pokemon, stats in info.items():
                if type not in averagesdic:
                    averagesdic[type] = [stats[2]]
                    loopcount += int(stats[2])
                else:
                    averagesdic[type].append(stats[2])
                    loopcount += int(stats[2])
                    # the index here is on the stat "attack"
                counter += 1
            total_dict[type] = loopcount/counter
            counter = 0
        for key, value in total_dict.items():
            values.append(value)
        max_average = max(values)
        for a, b in total_dict.items():
            if max_average == b:
                pokemon_type = a
        print("{}: {}".format(pokemon_type, max_average))


    elif check.lower() == "defense":
        for type, info in finaldictionary.items():
            loopcount = 0
            for pokemon, stats in info.items():
                if type not in averagesdic:
                    averagesdic[type] = [stats[3]]
                    loopcount += int(stats[3])
                    # the index here is on the stat "defense"
                else:
                    averagesdic[type].append(stats[3])
                    loopcount += int(stats[3])
                counter += 1
            total_dict[type] = loopcount/counter
            counter = 0
        for key, value in total_dict.items():
            values.append(value)
        max_average = max(values)
        for a, b in total_dict.items():
            if max_average == b:
                pokemon_type = a
        print("{}: {}".format(pokemon_type, max_average))


    elif check.lower() == "specialattack":
        for type, info in finaldictionary.items():
            loopcount = 0
            for pokemon, stats in info.items():
                if type not in averagesdic:
                    averagesdic[type] = [stats[4]]
                    loopcount += int(stats[4])
                    # the index here is on the stat "specialattack"
                else:
                    averagesdic[type].append(stats[4])
                    loopcount += int(stats[4])
                counter += 1
            total_dict[type] = loopcount/counter
            counter = 0
        for key, value in total_dict.items():
            values.append(value)
        max_average = max(values)
        for a, b in total_dict.items():
            if max_average == b:
                pokemon_type = a
        print("{}: {}".format(pokemon_type, max_average))


    elif check.lower() == "specialdefense":
        for type, info in finaldictionary.items():
            loopcount = 0
            for pokemon, stats in info.items():
                if type not in averagesdic:
                    averagesdic[type] = [stats[5]]
                    loopcount += int(stats[5])
                    # the index here is on the stat "specialdefense"
                else:
                    averagesdic[type].append(stats[5])
                    loopcount += int(stats[5])
                counter += 1
            total_dict[type] = loopcount/counter
            counter = 0
        for key, value in total_dict.items():
            values.append(value)
        max_average = max(values)
        for a, b in total_dict.items():
            if max_average == b:
                pokemon_type = a
        print("{}: {}".format(pokemon_type, max_average))


    elif check.lower() == "speed":
        for type, info in finaldictionary.items():
            loopcount = 0
            for pokemon, stats in info.items():
                if type not in averagesdic:
                    averagesdic[type] = [stats[6]]
                    loopcount += int(stats[6])
                    # the index here is on the stat "speed"
                else:
                    averagesdic[type].append(stats[6])
                    loopcount += int(stats[6])
                counter += 1
            total_dict[type] = loopcount/counter
            counter = 0
        for key, value in total_dict.items():
            values.append(value)
        max_average = max(values)
        for a, b in total_dict.items():
            if max_average == b:
                pokemon_type = a
        print("{}: {}".format(pokemon_type, max_average))

    elif check.lower() == "":
        # this will ensure a break if string is empty
        break

infile.close()





