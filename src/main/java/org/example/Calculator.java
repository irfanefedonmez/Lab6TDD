package org.example;

public class Calculator {
    public int add(int firstNum, int secondNum)
    {
        if (firstNum == Integer.MAX_VALUE || secondNum == Integer.MAX_VALUE)
        {
            throw new ArithmeticException("value out of range");
        }
        return firstNum + secondNum;
    }

    public int substract(int Subs1, int Subs2) 
    {
        if (Subs1 == Integer.MIN_VALUE || Subs2 == Integer.MIN_VALUE)
        {
            throw new ArithmeticException("value out of range");
        }
        return Subs1 - Subs2;
    }

    public int multiply(int multiply1, int multiply2)
    {
        if (multiply1 == Integer.MAX_VALUE || multiply2 == Integer.MAX_VALUE)
        {
            throw new ArithmeticException("value out of range");
        }
        return multiply1 * multiply2;
    }

    public int divide(int divide1, int divide2)
    {
        if (divide1 == Integer.MAX_VALUE || divide2 == Integer.MAX_VALUE)
        {
            throw new ArithmeticException("value out of range");
        }
        return divide1 / divide2;
    }
}
