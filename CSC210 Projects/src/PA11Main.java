/**
 * Chris Peña 4/28/23
 * Project #7 Traveling Salesman Problem
 * The Traveling Salesman Problem is a problem in which a set of cities and the distances between each
 * is analyzed in which you are supposed to find the shortest path between all paths! This project will
 * use a directed weighted graph in DGraph.java which represents a network of cities in a TSP.
 * This graph is stored in a file and filename which is given to the program as a command line
 * argument in a .mtx file and a directive as well which indicates which algorithm will be used to solve
 * said Traveling Salesman Problem. These commands involve a Heuristic, Backtrack, Mine and Time algorithims
 * which will give you specific outputs given the file and directive!
 */


import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;


/**
 * Main function which will create a new DGraph, check file, split file to make sure it is valid and add specific
 * nodes to the created graph and finally check which directive is input and will output that result!
 */
public class PA11Main {
    public static void main(String[] args) throws FileNotFoundException {
        DGraph<Integer, Integer> coolgraph = new DGraph<>(); // creates new graph
        File coolfile = new File(args[0]);
        Scanner newscan = new Scanner(coolfile);
        while (newscan.hasNextLine()) { // checks each line of scanned file
            String nextLine = newscan.nextLine();
            if (!nextLine.substring(0, 1).equalsIgnoreCase("%")) {
                String[] command = nextLine.split(" ");
                if (command.length != 3)
                    command = nextLine.split("  ");
                if (!coolgraph.nodes.containsKey(Integer.parseInt(command[0])))
                    coolgraph.addNode(Integer.parseInt(command[0]), null); // adds first node
                if (!coolgraph.nodes.containsKey(Integer.parseInt(command[1])))
                    coolgraph.addNode(Integer.parseInt(command[1]), null); // adds second node
                coolgraph.addEdge(Integer.parseInt(command[0]), Integer.parseInt(command[1]),
                        Double.parseDouble(command[2])); // adds edge weight!
            }
        }
        if (args[1].equals("HEURISTIC")) {
            ArrayList<Integer> path = new ArrayList<>();
            Double cost = coolgraph.tspHueristic(1, path); // uses tspHueristic from DGraph
            System.out.println("cost = " + (Math.round(cost * 10.0) / 10.0) + "," + " visitOrder = " +
                    coolgraph.minPath);
        }
        else if (args[1].equals("BACKTRACK")) {
            ArrayList<Integer> path = new ArrayList<>();
            Double cost = coolgraph.tspBacktracking(1, path); // uses tspBacktracking from DGraph
            System.out.println("cost = " + (Math.round(cost * 10.0) / 10.0) + "," + " visitOrder = " +
                    coolgraph.minPath);
        }
        else if (args[1].equals("TIME")) {
            // time found for all three methods
            ArrayList<Integer> path = new ArrayList<>();
            long startTime = System.nanoTime();
            Double cost = coolgraph.tspHueristic(1, path);
            long endTime = System.nanoTime();
            float duration = (endTime - startTime)/1000000.0f;
            System.out.println("heuristic: cost = " + cost + ", " + duration + " milliseconds");

            startTime = System.nanoTime();
            cost = coolgraph.tspBacktracking(1, path);
            endTime = System.nanoTime();
            duration = (endTime - startTime)/1000000.0f;
            System.out.println("backtrack: cost = " + cost + ", " + duration + " milliseconds");

            startTime = System.nanoTime();
            cost = coolgraph.improvedmethod(1, path);
            endTime = System.nanoTime();
            duration = (endTime - startTime)/1000000.0f;
            System.out.println("mine: cost = " + cost + ", " + duration + " milliseconds");
        }
        else if (args[1].equals("MINE")){
            ArrayList<Integer> path = new ArrayList<>();
            Double cost = coolgraph.improvedmethod(1, path); // uses "mine" method from DGraph
            System.out.println("cost = " + (Math.round(cost * 10.0) / 10.0) + "," + " visitOrder = " +
                    coolgraph.minPath);

        }
    }

}
