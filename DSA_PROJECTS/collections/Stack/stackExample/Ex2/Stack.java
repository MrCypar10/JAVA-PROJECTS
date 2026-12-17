package collections.Stack.stackExample.Ex2;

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
                Stack_Exception ex  = new Stack_Exception("Stack OverFlow");
                throw ex;
            }
            arr[++tos]=x;
        }

        public int pop(){
            if(tos==-1) {
                Stack_Exception ex  = new Stack_Exception("Stack UnderFlow");
                throw ex;
            }
                int x = arr[tos];
                return arr[tos--];
            }
            public int peek(){
                if(tos==-1) {
                    Stack_Exception ex  = new Stack_Exception("Stack UnderFlow");
                    throw ex;
                }
                return arr[tos];
        }
    }


