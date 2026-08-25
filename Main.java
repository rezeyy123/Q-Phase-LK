// Main Methode, die ein Array von Paket-Objekten erstellt und deren Informationen anzeigt
public class Main {
    public static void main(String[] args) {
        Paket [] pakete = new Paket[4];

        pakete[0] = new Paket("P1001", 4.5, "offen");
        pakete[1] = new Paket("P1002", 12.8, "sortiert");
        pakete[2] = new Paket("P1003", 25.4, "eingegangen");
        pakete[3] = new Paket("P1004", 8.2, "versendet");
// Ausgabe der Informationen jedes Pakets im Array
        for (int i = 0; i < pakete.length; i++) {
            if(pakete[i] != null){
                pakete[i].anzeigen();  

                gewichtAusgeben(pakete);

            }
            }
        }

        // Methode, die das Gewicht jedes Pakets im Array ausgibt
public static void gewichtAusgeben(Paket[] pakete) {
for (int i = 0; i < pakete.length; i++) {
if (pakete[i] != null) {
    System.out.println("Gewicht: " + pakete[i].gewicht);
}
}
}
}
// Klasse Paket, die die Eigenschaften eines Pakets definiert
class Paket {
String sendungsNr;
Double gewicht;
String status;
    
// Konstruktor, der die Sendungsnummer, das Gewicht und den Status des Pakets initialisiert
    Paket(String sendungsNr, Double gewicht, String status){
        this.sendungsNr = sendungsNr;
        this.gewicht = gewicht;
        this.status = status;
    }
    public void anzeigen(){
        System.out.println("Sendungsnummer: " + sendungsNr);
        System.out.println("Gewicht: " + gewicht);
        System.out.println("Status: " + status);
    }
}