// u09_collection
// auf9.3

import java.util.*;

public class Bank
{
   public static void main (String[] args)
   {
      HashMap<Integer, Konto> konten = new HashMap<>();

      Konto konto1 = new Konto(30501);
      Konto konto2 = new Konto(30880);

      konten.put(konto1.getNummer(), konto1);
      konten.put(konto2.getNummer(), konto2);

      konten.get(30501).einzahlen(2045);
      konten.get(30501).ausgeben();
      konten.get(30501).abheben(45);
      konten.get(30501).ausgeben();

      konten.get(30880).einzahlen(3005);
      konten.get(30880).ausgeben();
      konten.get(30880).abheben(125);
      konten.get(30880).ausgeben();
   }
}	
