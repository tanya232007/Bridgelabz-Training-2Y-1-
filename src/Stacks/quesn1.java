package Stacks;

import java.util.Stack;

public class quesn1 {

    int top;
    int arr[];

    public quesn1(int size) {
        this.top = 1;
        this.arr = new int[size];

    }

    void push(int x) {
        if (top == arr.length - 1) {
            System.out.println("Stack full" + " ");
            return;
        }
        top++;
        arr[top] = x;
    }

    public void display() {
        if (top == -1) {
            System.out.println("Stack empty");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i] + " ");
        }
    }


    public static void main(String[] args) {
        quesn1 st = new quesn1(5);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.display();

    }
}




