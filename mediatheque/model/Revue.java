package mediatheque.model;

public class Revue extends Document {
    private int numero;
    private String periodicite;

    public Revue(int code, String titre, int anneePublication, boolean disponible, int numero, String periodicite){
        super(code, titre, anneePublication, disponible);
        setNumero(numero);
        setPeriodicite(periodicite);
    }

    public int getNumero(){
        return numero;
    }

    public void setNumero(int numero){
        if(numero > 0){
            this.numero=numero;
        }
        else{
            System.out.println("ERROR : please enter a valid number ");
        }
    }

    public String getPeriodicite(){
        return periodicite;
    }

    public void setPeriodicite(String periodicite){
        if(periodicite != null && !periodicite.isEmpty()){
            this.periodicite=periodicite;
        }
        else{
            System.out.println("ERROR : please enter a valid periodicity ");
        }
    }

    public void displayRevue(){
        displayDocument();
        System.out.println("Numero: " + numero);
        System.out.println("Periodicite: " + periodicite);
    }
    
}
