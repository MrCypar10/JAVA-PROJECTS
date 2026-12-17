package collections.Stack.stackExample;

public class Stack {

        private int [] arr;
        private int tos;
        private int size;

        public Stack(int size){
                arr = new int[size];
                this.size = size;
                tos = -1;
        }
        public void push(int x){
            if(tos == size-1){
                System.out.println("Stack over Flow");
                return;
            }
            arr[++tos]=x;
        }

        public int pop(){
            if(tos==-1) {
                System.out.println("Stack under Flow");
                return -1;
            }
                int x = arr[tos];
                return arr[tos--];
            }
            public int peek(){
                if(tos==-1) {
                    System.out.println("Stack under Flow");
                    return -1;
                }
                return arr[tos];
        }
    }


