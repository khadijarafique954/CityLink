package project;

import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Road> heap = new ArrayList<>();

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void insert(Road road) {
        heap.add(road);
        int i = heap.size() - 1;

        while (i > 0) {
            int parent = (i - 1) / 2;

            if (heap.get(parent).distance <= heap.get(i).distance)
                break;

            swap(i, parent);
            i = parent;
        }
    }

    public Road extractMin() {
        if (heap.isEmpty())
            return null;

        Road min = heap.get(0);
        Road last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapify(0);
        }

        return min;
    }

    private void heapify(int i) {
        int smallest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < heap.size() &&
                heap.get(left).distance < heap.get(smallest).distance) {
            smallest = left;
        }

        if (right < heap.size() &&
                heap.get(right).distance < heap.get(smallest).distance) {
            smallest = right;
        }

        if (smallest != i) {
            swap(i, smallest);
            heapify(smallest);
        }
    }

    private void swap(int a, int b) {
        Road temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }
}
