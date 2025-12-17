package com.example.junit.sourcecode;

public class MathOperation {
    public static void main(String[] args) {
        System.out.println("MathOperation");
        int sum = getAddition(5, 10);
        System.out.println("Result: " + sum);

        System.out.println(complexOperation(20, 20, "mul", true));
    }

    public static int getAddition(int i, int j) {
        if(i < 0 || j < 0) {
            throw new IllegalArgumentException("Inputs must be non-negative");
        }else{
            int sum = i + j;
            return sum;
        }
    }

    public static String complexOperation(int a, int b, String mode, boolean verbose) { //20    20, "MUL", true
        if (mode == null) {
            throw new IllegalArgumentException("mode must not be null");
        }

        String m = mode.trim().toUpperCase();       //mul -> MUL
        StringBuilder sb = new StringBuilder();  //sb = ""

        // basic input classification
        if (a < 0 && b < 0) {
            sb.append("both-negative;");
        } else if (a < 0 || b < 0) {
            sb.append("one-negative;");
        } else {
            sb.append("non-negative;");         //sb = "non-negative;"
        }

        // boundary checks
        if (a == Integer.MIN_VALUE || b == Integer.MIN_VALUE) {
            sb.append("min-value-present;");
        }

        // mode-specific logic with multiple conditional blocks
        switch (m) {        //MUL
            case "SUM":
                long sum = (long) a + (long) b;
                if (sum > Integer.MAX_VALUE || sum < Integer.MIN_VALUE) {
                    sb.append("overflow;");
                    if (verbose) {
                        sb.append("sum=").append(sum).append(";");
                    }
                } else {
                    sb.append("sum=").append((int) sum).append(";");
                }
                break;

            case "DIFF":
                int diff = a - b;
                if (diff == 0) {
                    sb.append("equal;");
                } else if (diff > 0) {
                    sb.append("a-greater;");
                } else {
                    sb.append("b-greater;");
                }
                sb.append("diff=").append(diff).append(";");
                break;

            case "MUL":   //case matched here   //MUL
                long prod = (long) a * (long) b;  //prod = 400
                if (prod == 0) {
                    sb.append("zero-product;");
                } else if (Math.abs(prod) > 1_000_000) {  //abs(400) > 1_000_000 --> false
                    sb.append("large-product;");
                }
                sb.append("product=").append(prod).append(";");  //sb = "non-negative;product=400;"
                break;

            case "DIV":
                if (b == 0) {
                    throw new ArithmeticException("division by zero");
                }
                int quot = a / b;
                int rem = a % b;
                sb.append("quotient=").append(quot).append(";remainder=").append(rem).append(";");
                if (rem != 0) {
                    sb.append("not-exact;");
                }
                break;

            case "COMPARE":
                if (a == b) {
                    sb.append("same;");
                } else {
                    sb.append(a > b ? "a> b;" : "a< b;");
                }
                break;

            case "PARITY":
                boolean aEven = (a % 2) == 0;
                boolean bEven = (b % 2) == 0;
                if (aEven && bEven) {
                    sb.append("both-even;");
                } else if (!aEven && !bEven) {
                    sb.append("both-odd;");
                } else {
                    sb.append("mixed-parity;");
                }
                break;

            default:
                throw new IllegalArgumentException("unsupported mode: " + mode);
        }

        // additional conditional augmentation
        if (verbose) {   //true
            sb.append("a=").append(a).append(";b=").append(b).append(";");   //sb = "non-negative;product=400;a=20;b=20;"
            if (m.equals("SUM") && sb.indexOf("overflow") < 0) {   //false
                sb.append("small-sum;");
            }
        }

        return sb.toString();  //return "non-negative;product=400;a=20;b=20;"
    }

    //first flow: both inputs positive or zero
    //second flow: one input negative
}