public class RBT<K extends Comparable<K>, V> {
    private static final boolean RED = true;
    private static final boolean BLACK = false;
    private Node root;
    private int n;

    /* CONSTRUCTOR */
    public RBT() {
        root = null;        // makes the root of the tree null
        n = 0;              // int n starts at 0;
    }

    /* PUBLIC METHODS */

    /***
     *insert a new (key, val) into tree
     *or replace value of existing key
     */
    public void put(K key, V val) {
        //to be implemented

        root = put(root, key, val);

    }

    /**
     * Helper method for put!
     */
    private Node put(Node node, K key, V val)
    {
        if (node == null)
        {
            return new Node(key, val);
        }

        int keycompared = key.compareTo(node.key);

        if (keycompared < 0) {
            node.left = put(node.left, key, val);
        }

        else if (keycompared > 0)
        {
            node.right = put(node.right, key, val);
        }

        else
        {
            node.val = val;
        }

        node.N = 1 + size(node.left) + size(node.right);


        return node;
    }

    
    /***
     *get the value associated with the given key;
     *return null if key doesn't exist
     */
    public V get(K key) {
        Node result = getspecific(key, root);
        if (result == null)
        {
            return null;
        }
        return result.val;
    }

    /**
     * Helper method for get!
     */
    public Node getspecific(K key, Node node)
    {
        if(node == null || key == null)
        {
            return null;
        }

        if(key.compareTo(node.key) < 0)
        {
            return getspecific(key, node.left);
        }

        else if(node.key.compareTo(key) > 0)
        {

            return getspecific(key, node.right);
        }
        else {
            return node;
        }
    }

    /***
     *get the color of a node;
     *return "RED" if it is red,
     *"BLACK" if it is black,
     *and null if it does not exist
     ***/
    public String getColor(K key) {
        Node node = getnodecolor(root, key);
        if (node != null)
        {
            if (node.color)
            {
                return "RED";
            }

            else {
                return "BLACK";
            }
        }
        return null;

    }

    /**
     * Method to return the node of a specific color
     */
    private Node getnodecolor(Node node, K key) {
        while (node != null) {
            if (key.compareTo(node.key) < 0) {
                node = node.left;
            } else if (key.compareTo(node.key)> 0) {
                node = node.right;
            } else {
                return node;
            }
        }
        return null;
    }

    /***
     *return true if the tree
     *is empty and false 
     *otherwise
     */
    public boolean isEmpty() {
        return root == null;
	//to be implemented
    }

    /***
     *return the number of Nodes
     *in the tree
     */
    public int size() {
        return size(root);
	//to be implemented
    }

    /**
     * Helper method to find the size of a red black tree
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
        return height(root);
	//to be implemented
    }

    /**
     * Helper method to find the height of a red black tree!
     */
    private int height(Node node)
    {
        if (node == null)
        {
            return -1;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    /***
     *returns the height of node 
     *with given key in the tree;
     *return -1 if the key does
     *not exist in the tree
     */
    public int height(K key) {
        Node node = getnodecolor(root, key);
        if (node == null)
        {
            return -1;
        }

        return height(node);
    }

     /***
     *return the depth of the node
     *with the given key in the tree;
     *return -1 if the key does not exist
     *in the tree
     ***/
    public int depth(K key) {
        return superdepth(root, key, 0);
    }

    /**
     * Helper method to find the required depth of a red black tree!
     */
    private int superdepth(Node node, K key, int curr)
    {
        if (node == null)
        {
            return -1;
        }

        if (key.compareTo(node.key) < 0) {
            return superdepth(node.left, key, curr + 1);
        } else if (key.compareTo(node.key) > 0) {
            return superdepth(node.right, key, curr + 1);
        } else {
            return curr;
        }
    }

    /***
     *return true if the key exists in the tree
     *and false otherwise
     ***/
    public boolean contains(K key) {
        return getnodecolor(root, key) != null;
    }

    /***
     *return the number of nodes in the subtree
     *that is rooted at the node with the given key
     *or -1 if the key does not exist
     ***/
    public int size(K key) {
        Node node = getnodecolor(root, key);
        if (node == null)
        {
            return -1;
        }
        return node.N;
    }


    /* PRIVATE METHODS */

    /***
     *performs the rotate left operation
     ***/
    private Node rotateLeft(Node h) {
	Node x = h.right;
	h.right = x.left;
	x.left = h;
	x.color = h.color;
	h.color = RED;
	return x;
    }

    /***
     *performs the rotate right operation
     ***/
    private Node rotateRight(Node h) {
	Node x = h.left;
	h.left = x.right;
	x.right = h;
	x.color = h.color;
	h.color = RED;
	return x;
    }

    /***
     *performs the color flip operation
     ***/
    private void colorFlip(Node h) {
	h.color = RED;
	h.left.color = BLACK;
	h.right.color = BLACK;
	if(h == root)
	    h.color = BLACK;
    }

    /* NODE CLASS */
    /***WARNING: DO NOT CHANGE THIS CLASS!***/
    public class Node {
	K key;
	V val;
	Node left, right;
	int height;
	int N;
	boolean color;

	public Node(K key, V val) {
	    this.key = key;
	    this.val = val;
	    this.N = 1;
	    this.color = RED;
	}

	public String toString() {
	    return "(" + key + ", " + val + ")";
	}
    }
}    
