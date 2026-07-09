public class Stack {

    int top=-1;
    int stack[] = new int[5];
    public void push(int x) {
        if(top>=4)
        {
            System.out.println("Stack overflow");
            return;
        }
       top++;
       stack[top]=x;

    }
    public int pop() {
        if(top==-1)
        {
            System.out.println("Stack underflow");
            return -1;
        }
        int x = stack[top];
        top--;
        return x;
    }
    public void display()
    {
        for(int i =top;i>=0;i--)
        {
            System.out.print(stack[i]+" ");
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.display();
        System.out.println();
        System.out.println(s.pop());
        System.out.println(s.pop());
        s.display();
    }
}
