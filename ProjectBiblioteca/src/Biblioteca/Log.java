package Biblioteca;
import java.util.ArrayList;


public class Log {
    private ArrayList<String> logs;

    public Log(){
        logs=new ArrayList<>();
    }
    public ArrayList<String> getLog(){
        return new ArrayList<>(logs);
    }
    public void AggiungiLog(String testo){
        logs.add(testo);
    }

    @Override
    public String toString() {
        String txt = "";
        for (String testo: logs){
            txt += testo + "\n";
        }
        return "\u001B[31m"+txt+"\u001B[0m";
    }
}
