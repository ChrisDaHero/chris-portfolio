myParser.o: myParser.c
	gcc -Wall -c -g myParser.c -o myParser.o

driver.o: driver.c
	gcc -Wall -c -g driver.c -o driver.o

ast-print.o: ast-print.c
	gcc -Wall -c -g ast-print.c -o ast-print.o 

myScanner.o: myScanner.c
	gcc -Wall -c -g myScanner.c -o myScanner.o

myCodeGen.o: myCodeGen.c
	gcc -Wall -c -g myCodeGen.c -o myCodeGen.o

compile: myScanner.o driver.o myParser.o ast-print.o myCodeGen.o
	gcc -Wall -g myScanner.o driver.o myParser.o ast-print.o myCodeGen.o -o compile

.PHONY: clean
clean:
	rm -f *.o compile
