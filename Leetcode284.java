import java.util.Iterator;

public class Leetcode284 {
    class PeekingIterator implements Iterator<Integer> {
        Iterator<Integer> it;
        private Integer nextElement;
        public PeekingIterator(Iterator<Integer> iterator) {
            // initialize any member here.
            this.it=iterator;
            if(it.hasNext()){
                nextElement=it.next();
            }
        }
        
        // Returns the next element in the iteration without advancing the iterator.
        public Integer peek() {
            return nextElement;
        }
        
        // hasNext() and next() should behave the same as in the Iterator interface.
        // Override them if needed.
        @Override
        public Integer next() {
            int result=nextElement;
            if(it.hasNext()){
                nextElement=it.next();
            }else{
                nextElement=null;
            }
            return result;
        }
        
        @Override
        public boolean hasNext() {
            return nextElement!=null;
        }
    }
}
