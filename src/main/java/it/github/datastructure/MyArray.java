package it.github.datastructure;

/**
 * MyArray - A generic fixed-size array data structure implementation
 *
 * This class simulates a pure array behavior with fixed size and direct access.
 * Unlike dynamic collections like ArrayList, this structure maintains a constant
 * size and allows null values in any position.
 *
 * @param <T> the type of elements stored in this array
 * @author Luca Colaianni
 * @version 1.0
 */
public class MyArray<T> {

    /**
     * Internal array to store elements of any type
     * Uses Object[] to support generics with type erasure
     */
    private Object[] data;

    /**
     * Fixed size of the data structure
     * Once set in constructor, it cannot be changed
     */
    private final int size;

    /**
     * Constructor to create a new MyArray with specified size
     *
     * @param size the fixed size of the array (must be non-negative)
     * @throws IllegalArgumentException if size is negative
     */
    public MyArray(int size) {
        if(size < 0){
            throw new IllegalArgumentException("Size cannot be negative");
        }
        this.size = size;
        this.data = new Object[size];
    }

    /**
     * Retrieves the element at the specified index
     *
     * @param index the index of the element to retrieve (0-based)
     * @return the element at the specified index, or null if not set
     * @throws IndexOutOfBoundsException if index is out of bounds
     */
    @SuppressWarnings("unchecked")
    public T getValue(int index){
        checkIndex(index);
        return (T) data[index];

    }

    /**
     * Sets the element at the specified index to the given value
     *
     * @param value the value to store (can be null)
     * @param index the index where to store the value (0-based)
     * @throws IndexOutOfBoundsException if index is out of bounds
     */
    public void setValue(T value, int index){
        checkIndex(index);
        data[index] = value;
    }


    /**
     * Removes the element at the specified index by setting it to null
     * Note: This doesn't shrink the array, just clears the position
     *
     * @param index the index of the element to remove (0-based)
     * @throws IndexOutOfBoundsException if index is out of bounds
     */
    public void removeValue(int index){
        checkIndex(index);
        data[index] = null;
    }

    /**
     * Returns the fixed size of this array
     *
     * @return the size of the array
     */
    public int getSize(){
        return size;
    }

    /**
     * Returns a string representation of the array
     * Format: [element1, element2, element3, ...]
     * Null elements are displayed as "null"
     *
     * @return string representation of the array
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for(int i = 0 ; i<size; i++){
            if(i>0){
                sb.append(", ");
            }
                sb.append(data[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Private helper method to validate array index bounds
     *
     * @param index the index to validate
     * @throws IndexOutOfBoundsException if index is out of valid range [0, size-1]
     */
    private void checkIndex(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException(
                    "Index " + index + " out of bounds. Array size: " + size
            );
        }
    }
}