package Biblioteca;

import java.time.LocalDate;
import java.util.*;
import java.util.Collections;
public class Main {
    static LocalDate oggi = LocalDate.now();
    void main() {

        Biblioteca biblioteca=new Biblioteca("Biblioteca Comunale", "Dalmine");
        Log log=new Log();
        Random random=new Random();
        IO.println("Benvenuto in "+biblioteca.getNome()+"\n");

        Lettore lettore1=new Lettore("Alessio",17);
        Lettore lettore2=new Lettore("Luca",40);
        ArrayList<Lettore> listaLettori=new ArrayList<>(List.of(lettore1, lettore2));
        ArrayList<String> eventiRandom=new ArrayList<>(List.of(
                "Presta libro", "Restituisci libro", "Nuovo libro", "Nuovo lettore"
        ));

        Libro libro1=new Libro("It","Stephen King", GenereLibro.horror, 1998, 350);
        Libro libro2=new Libro("La compagnia dell'Anello", "J.R.R.Tolkien", GenereLibro.fantasy, 1987, 500);
        Libro libro3=new Libro("I Promessi Sposi", "Alessandro Manzoni", GenereLibro.romanzo, 1840, 370);
        biblioteca.addLibro(libro1,log);
        biblioteca.addLibro(libro2,log);
        biblioteca.addLibro(libro3,log);

        boolean esci=false;
        while (!esci) {
            String evento=eventiRandom.get(random.nextInt(0, eventiRandom.size()));
            Lettore lettore=listaLettori.get(random.nextInt(0, listaLettori.size()));
            switch (evento) {
                case "Presta libro":
                    if (biblioteca.getListaLibri().isEmpty()) {
                        IO.println("La lista dei libri è vuota!");
                    } else {
                        IO.println("Evento - Presa in prestito di un libro!");
                        Libro libroP=biblioteca.getListaLibri().get(
                                random.nextInt(0, biblioteca.getListaLibri().size()
                                ));
                        IO.println(lettore.getNome()+" prende in prestito "+libroP.getTitolo()+"\n");
                        if (biblioteca.getListaLibri().contains(libroP)) {
                            try {lettore.PrendiLibro(libroP,biblioteca,log);}
                            catch (IllegalArgumentException IAE) {IO.println(IAE.getMessage());}
                            //il try-catch evita di far prendere un libro già prestato
                        }
                        else IO.println(libroP.getTitolo()+" non è presente!");
                    }
                    break;

                case "Restituisci libro":
                    IO.println("Evento - Restituzione di un libro!");
                    if (lettore.getLibri().isEmpty()) {
                        IO.println("Il lettore non ha alcun libro da restituire!\n");
                    } else {
                        try {
                            //lista contenente i libri del lettore, si prende per l'evento casuale
                            Libro libroR=new ArrayList<>(lettore.getLibri().keySet()).get(
                                    random.nextInt(0, lettore.getLibri().size()
                                    ));
                            IO.println("Evento - "+lettore.getNome()+" restituisce "+libroR.getTitolo()+"\n");
                            lettore.RestituisciLibro(libroR,biblioteca,log);
                            //biblioteca.getListaLibri().add(libroR); //così si aggiornano bene quando un libro è prestato
                        }
                        catch (IllegalArgumentException IAE) {IO.println(IAE.getMessage());}
                    }
                    break;

                case "Nuovo libro":
                    IO.println("Evento - Viene aggiunto un nuovo libro!");
                    String titolo=IO.readln("Inserisci il titolo: ").strip();
                    String autore=IO.readln("Inserisci l'autore: ").strip();
                    IO.println("\nThriller, Giallo, Horror,\nFantasy, Scifi, Romanzo,\nCommedia, Storico, Romance");

                    boolean continua=false;
                    GenereLibro genere=null;
                    while (!continua){
                        try {
                            genere=GenereLibro.valueOf(IO.readln("Inserisci il genere: ").strip().toLowerCase());
                            continua=true;
                        } catch (IllegalArgumentException IAE) {IO.println("Non esiste questo genere!");}
                    }
                    int anno=0;
                    continua=false;
                    while (!continua) {
                        try {
                            anno=Integer.parseInt(IO.readln("Inserisci l'anno di uscita: ").strip());
                            continua=true;
                        } catch (IllegalArgumentException IAE) {IO.println(IAE.getMessage());}
                    }
                    int pagine=0;
                    continua=false;
                    while (!continua) {
                        try {
                            pagine=Integer.parseInt(IO.readln("Inserisci il numero di pagine: ").strip());
                            continua=true;
                        } catch (IllegalArgumentException IAE) {IO.println(IAE.getMessage());}
                    }

                    Libro newLibro=new Libro(titolo, autore, genere, anno, pagine);
                    biblioteca.addLibro(newLibro,log);
                    IO.println("Libro aggiunto!\n");
                    break;

                case "Nuovo lettore":
                    IO.println("Evento - Arriva un nuovo lettore!");
                    String[] nomi={
                            "Francesco", "Francesca", "Leonardo", "Marco",
                            "Mario", "Maria", "Alessio", "Alessia", "Alessandro",
                            "Alessandra", "Matteo", "Pietro", "Paolo", "Paola"
                    };
                    String nome=nomi[random.nextInt(0, nomi.length)];
                    int eta=random.nextInt(4,100);

                    Lettore newLettore=new Lettore(nome, eta);
                    listaLettori.add(newLettore);
                    log.AggiungiLog(oggi+": "+nome+" ora fa parte della biblioteca");
                    break;
            }

            int scelta;
            do {
                scelta=menu();
                switch (scelta) {
                    case 0:
                        IO.println("Arrivederci!");
                        esci=true;
                        break;
                    case 1:
                        oggi=oggi.plusDays(1);
                        break;
                    case 2:
                        IO.println(biblioteca.toString());
                        break;
                    case 3:
                        if (log.toString().isBlank()) {
                            IO.println("Nessun log registrato!\n");
                        }
                        else IO.println(log.toString());
                        break;
                    case 4:
                        Statistiche(biblioteca,listaLettori,log);
                        break;
                    default:
                        IO.println("Qualcosa è andato storto!\n");
                        break;
                }
            } while (scelta>1);
        }
    }

    int menu() {
        IO.println("\u001B[35m1 - Passa al giorno successivo\u001B[0m");
        IO.println("\u001B[35m2 - Visualizza libri\u001B[0m");
        IO.println("\u001B[35m3 - Visualizza i log\u001B[0m");
        IO.println("\u001B[35m4 - Visualizza Statistiche\u001B[0m");
        IO.println("\u001B[35m0 - Esci\u001B[0m");
        while (true) {
            int scelta = -1;
            boolean continua=false;
            while (!continua) {
            try {
                scelta=Integer.parseInt(IO.readln("Cosa scegli? "));
                continua=true;
            }catch (NumberFormatException IAE) {
                    IO.println(IAE.getMessage());}
            }
            if (scelta<0 || scelta>4) IO.print("Scelta non valida! ");
            else return scelta;
        }
    }

    void Statistiche(Biblioteca biblioteca, ArrayList<Lettore> listalettori, Log log){

        Map<String, Boolean> statolibri = biblioteca.getLibriprestati();
        ArrayList<Libro> libri = biblioteca.getListaLibri();
        if (libri.isEmpty()) {
            IO.println("Non ci sono ancora libri!");
            return;
        }

        int prestati=0;
        int disponibili=0;

        for (String stato: statolibri.keySet()){
                if(statolibri.get(stato)){
                    prestati+=1;
                }else{
                    disponibili+=1;
                }
        }

        Map<String, Integer> dizionarioGenere = new HashMap<>(Map.of(
                "thriller",0,
                "giallo",0,
                "horror",0,
                "fantasy",0,
                "scifi",0,
                "romanzo",0,
                "commedia",0,
                "storico",0,
                "romance",0
        ));
        String max="";
        int i=0;
        int NumeroPagineTotali=0;
        ArrayList<Integer> AnniDiPublicazione = new ArrayList<>();
        for (Libro libro: libri){
            GenereLibro genere = libro.getGenere();
            int copie = dizionarioGenere.get(genere.name());
            copie+=1;
            dizionarioGenere.put(genere.name(), copie);

            if(i==0 || dizionarioGenere.get(genere.name())>dizionarioGenere.get(max)){
                max=genere.name();
            }

            AnniDiPublicazione.add(libro.getAnno());
            NumeroPagineTotali+=libro.getnPagine();
            i+=1;
        }
        float NumeroPagineMedio=(float) NumeroPagineTotali/(prestati+disponibili);
        int recente=Collections.max(AnniDiPublicazione);
        int antico=Collections.min(AnniDiPublicazione);
        float PercentualePrestati=(float) prestati/(prestati+disponibili)*100;

        int NumeroLettori = listalettori.size();

        String LettoreConPiùLibriInPrestito="";
        int NumeroLettoreConPiùLibriInPrestito=0;

        int EtaLettorePiùAnziano=0;
        int EtaLettorePiùGiovane=1000;

        String LettorePiùAnziano="";
        String LettorePiùGiovane="";

        int SommaEta=0;
        for(Lettore l: listalettori ){
            Map<Libro,Integer> libriInPrestito=l.getLibri();

            if (libriInPrestito.size()>NumeroLettoreConPiùLibriInPrestito){
                NumeroLettoreConPiùLibriInPrestito=libriInPrestito.size();
                LettoreConPiùLibriInPrestito=l.getNome();
            }

            if (l.getEta()>EtaLettorePiùAnziano){
                EtaLettorePiùAnziano=l.getEta();
                LettorePiùAnziano=l.getNome();
            }

            if(l.getEta()<EtaLettorePiùGiovane){
                EtaLettorePiùGiovane=l.getEta();
                LettorePiùGiovane=l.getNome();
            }
            SommaEta+=l.getEta();
        }

        float EtaMedia=(float) SommaEta/NumeroLettori;
        float RapportoLettoriLibriMedio=(float) prestati/NumeroLettori;

        int NumeroLogTotali=log.getLog().size();
        int NumeroLogAggiunti=0;
        int NumeroLogPresiInPrestito=0;
        int NumeroLogRestituiti=0;
        int NumeroLogNuovoLettore=0;
        for (String IndiceLog:log.getLog()){
            if (IndiceLog.contains("aggiunto")){
                NumeroLogAggiunti +=1;
            } else if (IndiceLog.contains("prestito")) {
                NumeroLogPresiInPrestito+=1;

            }else if(IndiceLog.contains("arrivato")){
                NumeroLogNuovoLettore+=1;
            }else{
                NumeroLogRestituiti+=1;
            }
        }
        IO.println("\u001B[33mLibri totali: "+(prestati+disponibili)+"\u001B[0m");
        IO.println("\u001B[33mLibri prestati: "+prestati+"\u001B[0m");
        IO.println("\u001B[33mLibri disponibili: "+disponibili+"\u001B[0m");
        IO.println("\u001B[33mPercentuale libri in prestito: "+PercentualePrestati+"\u001B[0m");
        IO.println("\u001B[33mGenere più presente: "+ max + "("+dizionarioGenere.get(max)+")"+"\u001B[0m");
        IO.println("\u001B[33mPubblicazione più vecchia: "+antico+"\u001B[0m");
        IO.println("\u001B[33mPubblicazione più recente: "+recente+"\u001B[0m");
        IO.println("\u001B[33mNumero di pagine medio: "+NumeroPagineMedio+"\u001B[0m");

        IO.println("\u001B[36mNumero lettori presenti: "+NumeroLettori+"\u001B[0m");
        IO.println("\u001B[36mIl lettore con più libri in prestito è: "+LettoreConPiùLibriInPrestito+" ("+NumeroLettoreConPiùLibriInPrestito+")"+"\u001B[0m");
        IO.println("\u001B[36mLettore più anziano: "+ LettorePiùAnziano +" ("+EtaLettorePiùAnziano+" anni)"+"\u001B[0m");
        IO.println("\u001B[36mLettore più giovane: "+ LettorePiùGiovane +" ("+EtaLettorePiùGiovane+" anni)"+"\u001B[0m");
        IO.println("\u001B[36mEtà media dei lettori "+EtaMedia+"\u001B[0m");
        IO.println("\u001B[36mNumero medio di libri in prestito per lettore: "+RapportoLettoriLibriMedio+"\u001B[0m");

        IO.println("\u001B[35mNumero log totali: "+NumeroLogTotali+"\u001B[0m");
        IO.println("\u001B[35mNumero log di aggiunta: "+NumeroLogAggiunti+"\u001B[0m");
        IO.println("\u001B[35mNumero log di prestito: "+NumeroLogPresiInPrestito+"\u001B[0m");
        IO.println("\u001B[35mNumero log di restituzione: "+NumeroLogRestituiti+"\u001B[0m");
        IO.println("\u001B[35mNumero log di nuovi lettori: "+NumeroLogNuovoLettore+"\u001B[0m");
    }
}
