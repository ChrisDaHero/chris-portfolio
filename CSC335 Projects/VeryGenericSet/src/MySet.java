/*

 * This class has implemented methods which create a generic set.

 *

 * @author Chris Pena

 *

 * Precondition: T must have an equals and compareTo method like Integer or String

 */

import java.util.ArrayList;
import java.util.Iterator;

public class MySet<T> implements GenericSet<T>, Iterable<T> {
	private int arraySize = 0;
	private ArrayList<T> genericSet;

	public MySet() {
		genericSet = new ArrayList<>();
	}

	// Return true if zero elements have been added to this set or false otherwise
	@Override
	public boolean isEmpty() {
		if (genericSet.isEmpty() == true) {
			return true;
		}
		return false;

	}

	// Return the number of elements that have been successfully added to this set.
	@Override
	public int size() {
		return arraySize;
	}

	// Add element if element is not in this set and also return true.

	// If this set already contains element, do not change the set and return false

	@Override
	public boolean add(T element) {
		if (genericSet.contains(element) == true) {
			return false;
		}
		arraySize++;
		genericSet.add(element);
		return true;
	}

	// Return true if element is in this set. If element is not in this set, return
	// false.
	@Override
	public boolean contains(T element) {
		if (genericSet.contains(element) == true) {
			return true;
		}
		return false;
	}

	// If element is successfully removed return true, otherwise return false.
	@Override
	public boolean remove(T element) {
		if (genericSet.remove(element) == true) {
			genericSet.remove(element);
			return true;
		}
		return false;
	}

	// Iterator returns SetIter class
	@Override
	public Iterator<T> iterator() {
		return new SetIter();
	}

	// class will implement Iterator and have two methods hasNext and next
	private class SetIter implements Iterator<T> {
		private int coolIndex = 0;

		// hasNext checks if the current index is at the end by comparing it with the
		// size
		// true if there is a next and false otherwise
		@Override
		public boolean hasNext() {
			if (coolIndex < genericSet.size()) {
				return true;
			}
			return false;
		}

		// uses hasNext to check if there is a next number and if so uses get to return
		// the current item. Otherwise method returns null.
		@Override
		public T next() {
			if (hasNext() == true) {
				T element = genericSet.get(coolIndex);
				coolIndex += 1;
				return element;
			}
			return null;

		}

	}

}
