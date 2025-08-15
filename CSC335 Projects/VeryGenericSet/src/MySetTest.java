/*

 * This java file will test the methods of the generic set using Junit.

 *

 * @author Chris Pena

 *

 * Precondition: T must have an equals and compareTo method like Integer or String

 */

import static org.junit.jupiter.api.Assertions.*;
import java.util.Iterator;
import org.junit.jupiter.api.Test;

class MySetTest {

	@Test

	// will test if set returns true if zero elements have been added to this set
	// or false otherwise
	public void testisEmpty() {
		MySet<String> set = new MySet<>();
		assertEquals(0, set.size());
		assertTrue(set.isEmpty());
		assertTrue(set.add("7"));
		assertFalse(set.isEmpty());

		MySet<Integer> num = new MySet<>();
		assertTrue(num.add(7));
		assertFalse(num.isEmpty());

		MySet<String> blank = new MySet<>();
		assertEquals(0, blank.size());
		assertTrue(blank.isEmpty());
	}

	@Test

	// will test if return the number of elements that have been successfully added
	// to
	// this set.
	public void testSize() {
		MySet<String> set = new MySet<>();
		assertTrue(set.add("1"));
		assertTrue(set.add("2"));
		assertTrue(set.add("10"));
		assertFalse(set.add("1"));
		assertEquals(set.size(), 3);

		MySet<Integer> emptySet = new MySet<>();
		assertEquals(emptySet.size(), 0);
	}

	@Test

	// will test if the set can add an element if element is not in this set and
	// also return true
	// and if this set already contains element, does not change the set and return
	// false

	public void testAdd() {
		MySet<String> set = new MySet<>();
		assertTrue(set.add("1"));
		assertFalse(set.add("1"));

		MySet<Integer> numberSet = new MySet<>();
		assertTrue(numberSet.add(1));
		assertFalse(numberSet.add(1));
		
		MySet<Double> doubleSet = new MySet<>();
		assertTrue(doubleSet.add(1.0));
		assertFalse(doubleSet.add(1.0));
	}

	@Test

	// will test if the set returns true if there is an element in the set and false
	// if it
	// is not in the set
	public void testContains() {
		MySet<String> set = new MySet<>();
		assertTrue(set.add("1"));
		assertTrue(set.add("2"));
		assertFalse(set.contains("3"));
		assertTrue(set.contains("1"));

		MySet<Integer> integerSet = new MySet<>();
		assertTrue(integerSet.add(1));
		assertTrue(integerSet.add(2));
		assertFalse(integerSet.contains(3));
		assertTrue(integerSet.contains(1));

		MySet<Integer> emptySet = new MySet<>();
		assertFalse(emptySet.contains(4));
	}

	@Test

	// will test if the set remove an element in the set if it exists and return
	// true.
	// Otherwise will return false.
	public void testRemove() {
		MySet<String> set = new MySet<>();
		assertTrue(set.add("1"));
		assertTrue(set.add("2"));
		assertFalse(set.remove("3"));
		assertTrue(set.remove("2"));
		assertFalse(set.contains("2"));

		MySet<Integer> integerSet = new MySet<>();
		assertTrue(integerSet.add(1));
		assertTrue(integerSet.add(2));
		assertFalse(integerSet.remove(3));
		assertTrue(integerSet.remove(1));
		assertFalse(integerSet.contains(1));
	}

	@Test

	// will test if the iterator method works as required.
	public void testIterator() {

		MySet<String> set = new MySet<>();

		assertTrue(set.add("one"));

		assertTrue(set.add("two"));

		assertTrue(set.add("three"));

		assertTrue(set.add("four"));
		assertFalse(set.add("four")); // "four" already exists

		String allElements = "";

		Iterator<String> itr = set.iterator();

		while (itr.hasNext()) {

			allElements += itr.next() + "_";

		}

		assertEquals("one_two_three_four_", allElements);

	}

}
