
public class IntArrayList {
    private int[] array;
    private int last;//індекс останнього доданого елемента
    public IntArrayList(int size) {
        array = new int[size];
        last = -1;
    }
    public boolean add(int value) {
        if(isFull()){
          return false;
        }
        array[++last] = value;
        return true;
    }

    public boolean add(int index, int value) {
        if(isFull() || index < 0 || index > last+1) {
            return false;
        }

        for(int i = last; i >= index; i--) {
            array[i+1] = array[i];
        }
        array[index] = value;
        last++;
        return true;
    }

    public int remove(int index) {
        if(isEmpty() || index < 0 || index > last) {
            throw new IndexOutOfBoundsException();
        }
        int value = array[index];
        for(int i = index+1; i <= last; i++) {
            array[i-1] = array[i];
        }
        array[last] = 0;
        last--;
        return value;
    }

    public void print() {
        for(int i = 0; i <=last; i++) {
            System.out.print(array[i] + " ");
        }
    }

    private boolean isFull(){
        return last == array.length - 1;
    }

    private boolean isEmpty(){
        return last == -1;
    }
}
