class DynamicArray {
    private int[] dynamicArr;
    private int capacity = 0;
    private int pushbackCtr = 0;

    public DynamicArray(int capacity) {
        if(capacity > 0){
            this.dynamicArr = new int[capacity];
            this.capacity = capacity;
        }
    }

    public int get(int i) {
        boolean done = false;
        int j = 0;
        while(! (done) ){
            if(j == i){
                return this.dynamicArr[j];
            }
            else{
                j++;
            }
        }
        return 0;
    }

    public void set(int i, int n) {
        this.dynamicArr[i] = n;
    }

    public void pushback(int n) {
        if(this.capacity > this.pushbackCtr){
            for(int i = 0; i < this.dynamicArr.length; i++){
                if(this.dynamicArr[i] == 0){
                    this.dynamicArr[i] = n;
                    break;
                }
            }
            this.pushbackCtr++;
        }else{
            this.capacity++;
            int[] temp = new int[this.capacity];
            for(int i = 0; i < this.dynamicArr.length; i++){
                temp[i] = this.dynamicArr[i];
            }
            this.dynamicArr = temp;
            this.dynamicArr[this.capacity - 1] = n;
            this.pushbackCtr++;   
        }
    }

    public int popback() {
        int temp = this.dynamicArr[this.dynamicArr.length - 1];
        this.dynamicArr[this.dynamicArr.length - 1] = 0;
        return temp;
    }

    private void resize() {
        this.dynamicArr = new int[capacity * 2];
    }

    public int getSize() {
        int counter = 0;
        for(int i = 0; i < dynamicArr.length; i++){
            if(this.dynamicArr[i] != 0){
                counter++;
            }
            else{
                continue;
            }
        }
        return counter;
    }

    public int getCapacity() {
        return this.capacity;
    }
}
