import java.io.*;

public class Eta {
    public static void main(String s[]) {
        int num, età1, età2, età3;
        float media;
        InputStreamReader leggi = new InputStreamReader(System.in);
        BufferedReader tastiera = new BufferedReader(leggi);
        num = 1;
        try {
                do {
                    System.out.println("Inserisci un numero compreso tra 0 e 101: ");
                    età1 = tastiera.readLine();
                    Integer.parseInt(età1);
                } while(età < 0 || età > 101)
            }
            catch(Exception e){
                System.out.print("Error");
                System.out.println("Hai sbagliato l'inserimento dei numeri: rifare");
        }
        try {
                do {
                    System.out.println("Inserisci un numero compreso tra 0 e 101: ");
                    età2 = tastiera.readLine();
                    Integer.parseInt(età2);
                } while(età < 0 || età > 101)
            }
            catch(Exception e){
                System.out.print("Error");
                System.out.println("Hai sbagliato l'inserimento dei numeri: rifare");
        }
        try {
                do {
                    System.out.println("Inserisci un numero compreso tra 0 e 101: ");
                    età3 = tastiera.readLine();
                    Integer.parseInt(età3);
                } while(età < 0 || età > 101)
            }
            catch(Exception e){
                System.out.print("Error");
                System.out.println("Hai sbagliato l'inserimento dei numeri: rifare");
        }
        media = (età1 + età2 + età3) / 3;            
    }
}
