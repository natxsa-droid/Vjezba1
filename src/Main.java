public class Main
{ public static void main (String[] args)
{
    int i;
    int n = 0;
    int sum = 0;

    for (i = 1; i <= 1000; i++)
    { System.out.println(i); }

while (n > 0)
{ int broj = n % 10;

    sum = broj * broj * broj;
    n /= 10; }
if (sum == i)
{ System.out.println(i); }

else
{ }
}
}

