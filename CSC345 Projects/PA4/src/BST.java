// Author: Chris G. Peña
// PA4 Part 1: BST
import java.util.Objects;

public class BST<K extends Comparable<K>, V> {
    public static int nodeCount = 0; // do not get rid of this!
    public Node rootoftree;          // The root of the tree will be called rootoftree


    /* CONSTRUCTOR */
    public BST() {
        rootoftree = null;           // set rootoftree to be null
    }

    /* PUBLIC METHODS */

    /***
     *insert a new (key, val) into tree
     *or replace value associated with existing key
     */
    public void put(K key, V val) {
        rootoftree = put(rootoftree, key, val); // uses helper method
    }

    /***
     * will return a new node if node is null or put a new node in
     * the left or right of the node and otherwise make node.val
     * become val. It then updates the size and height of the node
     */
    private Node put(Node node, K key, V val)
    {
        if (node == null)
        {
            return new Node(key, val);
        }

        int keycompared = key.compareTo(node.key);

        if (keycompared < 0) {
            if (node.left == null) {
                node.left(new Node(key, val));
            } else {
                node.left = put(node.left(), key, val);
            }
        } else if (keycompared > 0) {
            if (node.right == null) {
                node.right(new Node(key, val));
            } else {
                node.right = put(node.right(), key, val);
            }
        } else {
            node.val = val;
        }

        node.N = 1 + size(node.left()) + size(node.right());
        node.height = height(rootoftree);

        return node;
    }
    
    /***
     *get the value associated with the given key;
     *return null if key doesn't exist
     */
    public V get(K key) {

        Node result = getspecific(key, rootoftree);
        if (result == null)
        {
            return null;
        }
        return result.val;
    }

    /**
     * Helper method which recursively gets a specific node
     * in the tree.
     */
    public Node getspecific(K key, Node node)
    {
        if(node == null || key == null)
        {
            return null;
        }

        if(node.key.compareTo(key) < 0)
        {
            if (node.right == null)
            {
                return null;
            }
            return getspecific(key, node.right());
        }

        else if(node.key.compareTo(key) > 0)
        {
            if (node.left == null)
            {
                return null;
            }
            return getspecific(key, node.left());
        }
        return node;
    }
    
    /***
     *return true if there is a value paired
     *with the given key and false otherwise
     ***/
    public boolean contains(K key) {
        return getspecific(key, rootoftree) != null;

    }

    /***
     *return true if the tree
     *is empty and false 
     *otherwise
     */
    public boolean isEmpty() {
        return rootoftree == null;
    }

    /***
     *return the number of Nodes
     *in the tree
     */
    public int size() {
        return size(rootoftree);
    }

    /***
     * Helper method which returns 0 if null and node.N otherwise
     */
    public int size(Node node)
    {
        if (node == null)
        {
            return 0;
        }
        return node.N;
    }

    /***
     *returns the height of the tree
     */
    public int height() {
        return rootoftree.height;
    }

    /**
     * Helper method which returns -1 if node is null and the max
     * of left nodes height and right nodes height + 1
     */
    private int height(Node node)
    {
        if (node == null)
        {
            return -1;
        }

        return Math.max(height(node.left), height(node.right)) + 1;
    }

    /***
     *returns the height of node 
     *with given key in the tree;
     *return -1 if the key does
     *not exist in the tree
     ***/
    public int height(K key) {
        Node coolnode = getspecific(key, rootoftree);
        if (coolnode == null)
        {
            return -1;
        }

        return height(coolnode);
    }

    /***
     *return the depth of the node
     *with the given key in the tree;
     *return -1 if the key does not exist
     *in the tree
     ***/
    public int depth(K key) {
        return depth(key, rootoftree, 0);
    }

    /**
     * Helper method for the depth which returns -1 if null and will
     * recursively return depth until you reach the specific value.
     */
    private int depth(K key, Node node, int cooldepth)
    {
        if (node == null)
        {
            return -1;
        }

        if (key.compareTo(node.key) < 0)
        {
            return depth(key, node.left(), cooldepth + 1);
        }

        else if(key.compareTo(node.key) > 0)
        {
            return depth(key, node.right(), cooldepth + 1);
        }

        else {
            return cooldepth;
        }
    }

 
    /***
     *return the size of the subtree
     *rooted at the node with the given key
     *return -1 if the key is not in the tree
     ***/
    public int size(K key) {
        Node node = getspecific(key, rootoftree);
        if (node == null)
        {
            return -1;
        }
        return node.N;
    }

    /***
     *return the minimum key or
     *null if the tree is empty
     ***/
    public K min() {
        if (rootoftree == null)
        {
            return null;
        }

        Node curr = rootoftree;
        while (curr.left() != null)
        {
            curr = curr.left;
        }

        return curr.key;
    }

     /***
     *return the maximum key
     *or nul if the tree is empty
     ***/
    public K max() {
        if (rootoftree == null)
        {
            return null;
        }

        Node curr = rootoftree;
        while (curr.right() != null)
        {
            curr = curr.right;
        }
        return curr.key;
    }

    /***
     *return the largest key
     *that is less than or equal
     *to the parameter or null
     *if such a key does not exist
     ***/
    public K floor(K key) {
        Node epicfinal = floor(rootoftree, key);
        if (epicfinal == null)
        {
            return null;
        }

        else
        {
            return epicfinal.key;
        }

	//to be implemented

    }

    /**
     * helper method for floor which returns null if node is null
     * and if key = 0 returns node and if less than 0 will return
     * floor of the left node and key.
     */
    private Node floor(Node node, K key)
    {
        if (node == null)
        {
            return null;
        }

        if (key.compareTo(node.key) == 0)
        {
            return node;
        }

        if (key.compareTo(node.key) < 0)
        {
            return floor(node.left(), key);
        }

        Node rightfloor = floor(node.right(), key);
        return Objects.requireNonNullElse(rightfloor, node);
    }

     /***
     *return the smallest key
     *that is greater than or equal
     *to the parameter or null
     *if such a key does not exist
     ***/
    public K ceil(K key) {
        Node result = ceil(rootoftree, key);
        if (result == null)
        {
            return null;
        }
        else
        {
            return result.key;
        }
    }

    /**
     * helper method for ceil which returns null if node is null.
     * if the key compared to node key is 0 return node and if comparison
     * is greater than 0 will return recursion on right node and key.
     * Lastly will return null if leftceil is null and the key of it otherwise.
     */
    private Node ceil(Node node, K key)
    {
        if (node == null)
        {
            return null;
        }

        if (key.compareTo(node.key) == 0)
        {
            return node;
        }

        if (key.compareTo(node.key) > 0)
        {
            return ceil(node.right, key);
        }

        Node leftceil = ceil(node.left(), key);

        return Objects.requireNonNullElse(leftceil, node);
    }

    /***
     *return the number of keys
     *that are less than the parameter
     *or -1 if the key does not exist
     ***/
    public int rank(K key) {
        if (key == null)
        {
            return -1;
        }

        return rank(rootoftree, key);
    }

    /**
     * helper method for rank which returns -1 of null
     * and recurse if node comparison is less than 0 and
     * return 1 + size of left node + rank of right node and
     * otherwise returns size of left node.
     */
    private int rank(Node node, K key)
    {
        if (node == null)
        {
            return -1;
        }

        if (key.compareTo(node.key) < 0)
        {
            return rank(node.left(), key);
        }

        else if(key.compareTo(node.key) > 0)
        {
            return 1 + size(node.left()) + rank(node.right(), key);
        }

        else {
            return size(node.left());
        }
    }

    /***
     *return the key at the given rank
     *or null if the rank passed in 
     *does not make sense given the tree
     ***/
    public K select(int rank) {
        if (rank < 0 || rank >= size())
        {
            return null;
        }

        return select(rootoftree, rank);
    }

    /**
     * helper method for select which returns null if node is null and
     * if size of left node is greater than rank then return the recursion
     * of left node and rank. if the size of left node is less than rank
     * then return the recursion with the right node with the rank - size
     * of the left node -1. in any other case return node.key
     */
    private K select(Node node, int rank)
    {
        if (node == null)
        {
            return null;
        }

        int sizeofleft = size(node.left());
        if (sizeofleft > rank)
        {
            return select(node.left(), rank);
        }

        else if (sizeofleft < rank)
        {
            return select(node.right(), rank - sizeofleft - 1);
        }
        else {
            return node.key;
        }

    }

    /***
     *return the number of keys in [lo...hi]
     ***/
    public int size(K lo, K hi) {
        if (lo.compareTo(hi) > 0)
        {
            return 0;
        }

        int lorank = rank(lo);
        int hirank = rank(hi);

        if (lorank == -1 || hirank == -1)
        {
            return 0;
        }

        return hirank - lorank + 1;
    }


    /* NODE CLASS */
    /***WARNING: DO NOT CHANGE THIS CLASS!***/
    private class Node {
	K key;//the key
	V val;//the value
	private Node left, right;//left and right children
	int height;//height of the node
	int N;//number of nodes in the subtree

	//constructor
	public Node(K key, V val) {
	    this.key = key;
	    this.val = val;
	    this.N = 1;
	}

	//getter for the left child
	public Node left() {
	    nodeCount++;
	    return this.left;
	}
	
	//getter for the right child
	public Node right() {
	    nodeCount++;
	    return this.right;
	}

	//setter for the left child
	public void left(Node l) {
	    nodeCount++;
	    this.left = l;
	}

	//getter for the right child
	public void right(Node r) {
	    nodeCount++;
	    this.right = r;
	}
	
	//toString method
	public String toString() {
	    return "(" + key + ", " + val + ")";
	}
    }
}    
