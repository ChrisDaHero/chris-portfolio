/**
 * This is a DGraph or a weighted directed graph which will represent the cities and their distances
 * The graph will support operations which will be needed by the algorithms which will find the vertices
 * that are adjacent to a given vertex. This file also holds the Heuristic Approach which is a simple
 * way to arrive at an approximate solution to the TSP which will traverse the graph and at each vertex
 * will make a decision about which way to go dependent on the weight of the incident edges. The backtracking
 * method will bruteforce the search by exploring a possible solution recording its value and backing up to the
 * previous vertex to make a different decision and record the value of that solution, ergo will backtrack!
 * Then my own variation is a modified version of hueristic and backtracking which is much faster than the other
 * two approaches!
 */


import java.util.*;
import java.util.LinkedList;

/**
 * This class is the directed graph which will be used in the TSP!
 * @param <K> -- The Key!
 * @param <V> -- The Value!
 */
public class DGraph<K, V> {
    /**
     * The Node which will be used throughout!
     */
    private class Node {
        K key;
        V value;
        List<Edge> adjList = new ArrayList<>();

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    Map<K, Node> nodes = new HashMap<>();
    ArrayList<K> minPath = new ArrayList<>();

    /**
     * The edge which represents the "sink" which is the Node and the "weight" which represents the distance
     * between cities.
     */
    private class Edge {
        Node sink;
        double weight;

        Edge(Node v, double w) {
            sink = v;
            weight = w;
        }
    }

    /**
     * This will add the key value pair to the Map!
     * @param key -- the key which will be put in the map.
     * @param value -- the value which will be put in the map.
     */
    void addNode(K key, V value) {
        nodes.put(key, new Node(key, value));
    }

    /**
     * This method will add the edge between two keys!
     * @param k1 -- first key which will be "get" and represented as "u"
     * @param k2 -- first key which will be "get" and represented as "v"
     * @param w -- the double value which represents the distance between "u" and "v"
     */
    void addEdge(K k1, K k2, double w) {
        Node u = nodes.get(k1);
        Node v = nodes.get(k2);
        u.adjList.add(new Edge(v, w));
    }

    /**
     * This method will append the keys to a string!
     * @return -- returns appended keys into a string!
     */
    public String toString() {
        StringBuilder str = new StringBuilder();
        for (K key : nodes.keySet()) {
            str.append(key).append(": [");
            Node u = nodes.get(key);
            for (Edge adj : u.adjList)
                str.append(adj.sink.key).append(", ");
            str.append("]\n");
        }
        return str.toString();
    }

    /**
     * The hueristic apprach is found in tspHueristic which traverses the graph and each vertex
     * will make a decision about which way to go based on the weight of the incident edges!
     * @param startkey -- The key which is the starting point in which the hueristic approach begins to
     *                 analyze!
     * @param path -- The path in which the nodes get added to.
     * @return -- will return a double which represents the tspCost of the graph.
     */
    public double tspHueristic(K startkey, List<K> path) {
        Node startNode = nodes.get(startkey);
        LinkedList<Node> queue = new LinkedList<>();
        queue.add(startNode);
        Set<Node> discovered = new HashSet<>();
        discovered.add(startNode);

        double tspCost = 0.0;

        while (queue.size() != 0) {
            Node current = queue.pollFirst();
            path.add(current.key);
            double minEdgeWeight = Double.MAX_VALUE;
            Node minNode = null;
            for (Edge e : current.adjList) {
                if (discovered.contains(e.sink) != true) {
                    if (e.weight < minEdgeWeight) {
                        minEdgeWeight = e.weight; // will make e.weight and e.sink the min edge and node
                        minNode = e.sink;
                    }
                }

            }
            if (minNode != null) {
                discovered.add(minNode);
                tspCost += minEdgeWeight; // will add to the tspCost
                queue.add(minNode); // AND add minNode to the queue!
            }
        }
        Node lastNode = nodes.get(path.get(path.size() - 1));
        for (Edge e : lastNode.adjList) {
            if (e.sink.key == startkey)
                tspCost += e.weight; // if key matches startkey will add to the tspcost
        }
        minPath = new ArrayList<K>(path);
        return tspCost;
    }

    /**
     * The backtracking method can be found here as an approach that brute forces the solution to the
     * problem by recursively choosing different options by backing up to a previous vertex! This
     * part of the backtracking method takes a startkey and path but calls a different method
     * to get the tspcost of the graph!
     * @param startKey -- The key which is the starting point in which the backtracking approach begins to
     *      *                 analyze!
     * @param path -- The path in which the nodes get added to.
     * @return --  will return a double which represents the tspCost of the graph.
     */
    public double tspBacktracking(K startKey, List<K> path) {
        path.add(startKey);
        Node startNode = nodes.get(startKey);
        if (startNode == null) return -1.0;
        Set<Node> visited = new HashSet<>();
        return tspBacktracking(startNode, startKey, path, visited, Double.MAX_VALUE, 0.0);
        // above return statement will call method to get tspcost!
    }

    /**
     * This is the backtracking method which will brute force the solution of the problem by checking
     * each node for specific aspects and recurse until they are no more nodes to check!
     * @param current -- the current node which will be added to the "current" node.
     * @param startkey -- The key which is the starting point in which the backtracking approach begins to
     *                    analyze!
     * @param path -- The path in which the nodes get added to.
     * @param visited -- visited represents the node which is being "visited" and checked for certain conditions.
     * @param tspCost -- represents the lowest tspCost
     * @param currCost -- represents the current cost which will check if larger or smaller than tspcost
     * @return -- will return the tspCost!
     */
    public double tspBacktracking(Node current, K startkey, List<K> path, Set<Node> visited,
                                  double tspCost, double currCost) {
        visited.add(current); // will add current to visited
        if (visited.size() == nodes.size()) {

            for (Edge e : current.adjList) {
                if (e.sink.key == startkey)
                    currCost += e.weight; // adds currcost to keep track
            }
            if (currCost < tspCost) {
                tspCost = currCost; // creates a tspcost!
                minPath = new ArrayList<K>(path);
            }
        } else
            for (Edge e : current.adjList) {
                Node v = e.sink;
                double w = e.weight;
                if (!visited.contains(v)) // is not visited...)
                {
                    path.add(v.key); // adds to path
                    currCost += w; // cost is added to
                    tspCost = tspBacktracking(v, startkey, path, visited, tspCost, currCost); // recurse here
                    currCost -= w; // cost is subtracted to
                    path.remove(path.size() - 1); // removes from path and removes from "visited"
                    visited.remove(v);
                }
            }
        return tspCost;
    }

    /**
     * This improved "mine" method uses the best parts of the heuristic and backtracking methods to
     * create a faster "improved" method!
     * @param startkey -- The key which is the starting point in which the "mine" approach begins to analyze!
     * @param path -- The path in which the nodes get added to.
     * @return -- will return the tspcost!
     */
    public double improvedmethod(K startkey, List<K> path) {
        Node startNode = nodes.get(startkey); // take from backtracking method.....
        LinkedList<Node> betterqueue = new LinkedList<>();
        betterqueue.add(startNode);
        Set<Node> discovered = new HashSet<>();
        discovered.add(startNode);
        double tspCost = 0.0;
        path.add(startkey);
        if (startNode == null) return -1;
        while (betterqueue.size() != 0) { // with heuristic approach elements....
            Node current = betterqueue.pollFirst();
            path.add(current.key);
            double minEdgeWeight = Double.MAX_VALUE;
            Node minNode = null;
            for (Edge e : current.adjList) {
                if (!discovered.contains(e.sink)) {
                    if (e.weight < minEdgeWeight) {
                        minEdgeWeight = e.weight;
                        minNode = e.sink;
                    }
                }

            }
            if (minNode != null) {
                discovered.add(minNode);
                tspCost += minEdgeWeight;
                betterqueue.add(minNode);
            }
        }
        Node lastNode = nodes.get(path.get(path.size() - 1));
        for (Edge e : lastNode.adjList) {
            if (e.sink.key == startkey)
                tspCost += e.weight;
        }
        minPath = new ArrayList<K>(path);
        return tspCost; // creates the best of both world's method!
    }
}