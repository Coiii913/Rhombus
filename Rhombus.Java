import java.util.Scanner;

public class Rhombus
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        int variable;
        System.out.println("input an int number");
        variable = scan.nextInt();
        for (int i = 1; i <= variable; i++)
        {
            for (int j = 1; j <= 2 * variable - 1; j++)
            {
                if (( j <= i + variable - 1)&&(j >= variable - i + 1))
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
            for (int i = variable + 1 ; i <= 2 * variable - 1; i++)
            {
                for (int j = 1; j <= 2 * variable - 1; j++)
                {
                    if (((j >= i - variable + 1)) && (j <= 3 * variable - 1 - i))
                    {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }

        }


