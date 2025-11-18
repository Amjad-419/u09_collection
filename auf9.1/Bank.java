// u09_collection
// auf9.1

import java.util.*;

public class Bank
{
   public static void main (String[] args)
   {
      ArrayList<Konto> konten = new ArrayList<>();

      Konto konto1 = new Konto(30501);
      Konto konto2 = new Konto(30880);

      konten.add(new Konto(30501));
      konten.add(new Konto(30880));

      konten.get(0).einzahlen(2045);
      konten.get(0).ausgeben();
      konten.get(0).abheben(45);
      konten.get(0).ausgeben();

      konten.get(1).einzahlen(3005);
      konten.get(1).ausgeben();
      konten.get(1).abheben(125);
      konten.get(1).ausgeben();
   }
}	
