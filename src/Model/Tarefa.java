package Model;

public class Tarefa {

    private String nome;
    private String status;

    public Tarefa(String nome, String status){
        //if(nome == null || nome.trim().isEmpty()){
        //throw new IllegalArgumentException("Nome da tarefa não pode ser vazio.");
        //}
        this.nome = nome;
        this.status = status;
    }

    public String getNome(){
        return nome;
    }

    public String getStatus(){
        return status;
    }

    public void setStatus(String status){
        this.status = status;
    }

    @Override
    public String toString(){
        return nome + " | Status: " + status;
    }

}
