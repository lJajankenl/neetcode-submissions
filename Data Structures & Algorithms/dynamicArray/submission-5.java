class DynamicArray {
    private int[] dynamicArr;
    private int capacity = 0;
    private int pushbackCtr = 0;

    public DynamicArray(int capacity) {
        if (capacity > 0) {
            this.dynamicArr = new int[capacity];
            Arrays.fill(this.dynamicArr, -1);
            this.capacity = capacity;
        }
    }

    public int get(int i) {
        boolean done = false;
        int j = 0;
        while (!(done)) {
            if (j == i) {
                return this.dynamicArr[j];
            } else {
                j++;
            }
        }
        return 0;
    }

    public void set(int i, int n) {
        this.dynamicArr[i] = n;
    }

    public void pushback(int n) {
        if (this.capacity > this.pushbackCtr) {
            for (int i = 0; i < this.dynamicArr.length; i++) {
                if (this.dynamicArr[i] == -1) {
                    this.dynamicArr[i] = n;
                    break;
                }
            }
            this.pushbackCtr++;
        } else {
            // First we want to store all the current values of the array in a temp array
            int[] temp = new int[this.capacity];
            for (int i = 0; i < this.dynamicArr.length; i++) {
                temp[i] = this.dynamicArr[i];
            }
            resize();
            // Now we repopulate the dynamic array with new cap with prev values in temp array.
            for (int i = 0; i < temp.length; i++) {
                this.dynamicArr[i] = temp[i];
            }
            // Now we find where the next -1 value is to add the new value.  
            for (int i = 0; i < this.dynamicArr.length; i++) {
                if (this.dynamicArr[i] == -1) {
                    this.dynamicArr[i] = n;
                    break;
                }
            }
            this.pushbackCtr++;
        }
    }

    public int popback() {
        int temp = 0;
        for (int i = 0; i < this.dynamicArr.length; i++) {
            if (this.dynamicArr[i] == -1) {
                this.dynamicArr[i - 1] = -1;
                break;
            } else if (i == this.dynamicArr.length - 1) {
                temp = this.dynamicArr[i];
                this.dynamicArr[i - 1] = -1;
                break;
            } else {
                temp = this.dynamicArr[i];
            }
        }
        return temp;
    }

    private void resize() {
        this.capacity = this.capacity * 2;
        this.dynamicArr = new int[this.capacity];
        Arrays.fill(this.dynamicArr, -1);

    }

    public int getSize() {
        int counter = 0;
        for (int i = 0; i < this.dynamicArr.length; i++) {
            if (this.dynamicArr[i] != -1) {
                counter++;
            } else {
                continue;
            }
        }
        return counter;
    }

    public int getCapacity() {
        return this.capacity;
    }
}
