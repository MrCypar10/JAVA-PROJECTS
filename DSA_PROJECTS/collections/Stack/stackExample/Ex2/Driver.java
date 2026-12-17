package collections.Stack.stackExample.Ex2;

public class Driver {
    public static void main(String[] args) {
        Stack st = new Stack(5);
        int x  = 10;

        try{
        for (int i = 1; i <=6; i++) {
            st.push(x);
            System.out.println("Pushed "+x);
            x += 10;
        }
        }catch(Stack_Exception ex){
            System.out.println(ex.getMessage());
        }
            System.out.println();
            System.out.println("Top Element : "+st.peek());
            System.out.println();

        try{
        for(int i = 1; i<=6; i++){
             x = st.pop();
            System.out.println("Popped Element :"+x);
        }
        } catch (Stack_Exception ex) {
            System.out.println(ex.getMessage());;
        }

    }

}

