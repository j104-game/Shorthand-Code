public class Main
{
    public static void main(String[] args)
    {
        String[] myFriends = {"Carlie", "Liz", "Brian", "Danny", "Eddy"};

        for (int i = 0; i < myFriends.length; i++)
        {
            System.out.println(myFriends[i]);
        }

        for (String k : myFriends)
        {
            System.out.println(k);
        }
    }
}