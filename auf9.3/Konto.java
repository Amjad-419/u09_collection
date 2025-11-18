// u07_methode
// auf7.14

public class Konto
{
   private int nummer;
   private int  stand;

   public Konto(int nummer)
   {
      this.nummer = nummer;
      this.stand  = 0;
   }

   public int getNummer()
   {
      return this.nummer;
   }

   public int getStand()
   {
      return this.stand;
   }

   public void einzahlen(int betrag)
   { 
         stand += betrag;
   }

   public void abheben(int betrag)
   {
         stand -= betrag;
   }

   public void ausgeben()
   {
      System.out.println("Kontonummer: " + nummer + "   Kontostand: " + stand+ " Euro");
   }
}
