cmake_minimum_required(VERSION 3.29)
project(352Stuff C)

set(CMAKE_C_STANDARD 99)

add_executable(352Stuff main.c)
add_executable(MATH math.c)
add_executable(FactorialFun isFactorial.c
        isFactorial.c)
add_executable(GetThatPrime
        getPrime.c)

add_executable(ReverseThatSum
        sumReverse.c)
add_executable(anagramTime
        anagrams.c)

add_executable(changeThatBase
        changeBase.c)

add_executable(countThem
        count.c)

add_executable(rotateThat
        rotate.c)

add_executable(stringMath
        strmath.c)

add_executable(countThemAgain
        count2.c)

add_executable(reachThat
        reach.c)

add_executable(sumThatLine
        sumLine.c)

add_executable(secondAnagramTime
        anagrams2.c)

add_executable(shortestPath
        shortestPaths.c)

add_executable(commandGraph
        helperCommand.c)

add_executable(finalMakeTime
        finalMake.c coolCommands.c)

add_executable(baconTime
        baconGraph.c
        finalBacon.c)