import java.util.Scanner;

public class Switch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char ch=sc.next().charAt(0);
        String c;
        ch=Character.toUpperCase(ch);
        switch (ch) {
            case 'V':
                c = "Violet";
                break;
            case 'I':
                c="Indigo";
                break;
            case 'B':
                c="Blue";
                break;
            case 'G':
                c="Green";
                break;
            case 'Y':
                c="Yellow";
                break;
            case 'O':
                c="Orange";
                break;
            case 'R':
                c="Red";
                break;
            default:
                c="not a color here";

        }
        System.out.println("Color is " +c);


        }


    }
