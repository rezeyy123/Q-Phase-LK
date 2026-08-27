class Paket {
  String sendungsNr;
  double gewicht;
  String status;
  double preisVersand;
  //boolean expressLieferung;

  Paket (String sendungsNr, double gewicht, String status) {
    this.sendungsNr = sendungsNr;
    this.gewicht = gewicht;
    this.status = status;
    //this.expressLieferung = expressLieferung;
  }

}




public class Main {
    public static void main(String[] args) {
      
      Paket[] pakete = new Paket [6];

      pakete[0] = new Paket("P1001", 4.5, "offen");
      pakete[1] = new Paket("P1002", 12.8, "sortiert");
      pakete[2] = new Paket("P1003", 25.4, "eingegangen");
      pakete[3] = new Paket("P1004", 8.2, "versendet");
      pakete[4] = new Paket("P1005", 0.1, "eingegangen");
      pakete[5] = new Paket("P1006", 6.7, "eingegangen");
      paketStatus(pakete);
      

    }
    public static void gewichtAusgeben(Paket[] pakete) {
      for (int i=0; i < pakete.length; i++) {
        System.out.println("Gewicht von "+pakete[i].sendungsNr+" beträgt: "+pakete[i].gewicht);
        System.out.println("------------");

      }
    }

    public static void versandKosten(Paket[] pakete) {
      for (int i=0; i < pakete.length; i++) {
        if (pakete[i].gewicht <= 2) {
          pakete[i].preisVersand = 4.99;

        }
        else if (pakete[i].gewicht <= 5) {
          pakete[i].preisVersand = 6.99;

        }
        else if (pakete[i].gewicht <= 10) {
          pakete[i].preisVersand = 8.99;

        }
        else {
          pakete[i].preisVersand = 12.99;
        }
      }
    }

    public static void paketStatus(Paket[] pakete) {
      versandKosten(pakete);
      for (int i=0; i < pakete.length; i++) {
        System.out.println("Gewicht von "+pakete[i].sendungsNr+" beträgt: "+pakete[i].gewicht+"kg");
        System.out.println("Die Versandkosten betragen: "+pakete[i].preisVersand+"€");
        System.out.println("Status: "+pakete[i].status);
        System.out.println("------------");

      }
      statusAendern(pakete);
    }

    public static void statusAendern(Paket[] pakete) {
      int zahl = 0;
      for (int i=0; i < pakete.length; i++) {
        if (pakete[i].status.equals("eingegangen")) {
          pakete[i].status = "sortieren";
          System.out.println("HINWEIS: Der Status von "+pakete[i].sendungsNr+" wurde gerade auf sortieren gesetzt!");
          zahl ++;
        }
      }
      System.out.println("Anzahl der Statusänderungen: "+zahl);
    }

}
