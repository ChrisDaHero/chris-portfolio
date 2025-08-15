cmake_minimum_required(VERSION 3.29)
project(CSC453)

set(CMAKE_CXX_STANDARD 20)


add_executable(coolScanner scanner-driver.c
        myScanner.c)

add_executable(coolParser driver.c
        myParser.c myScanner.c
        ast-print.c
        myCodeGen.c)

