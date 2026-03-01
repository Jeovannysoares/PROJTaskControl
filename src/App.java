import java.util.ArrayList;
import java.util.List;
import Model.Tarefa;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        List<Tarefa> tarefas = new ArrayList<Tarefa>();
        
        //String criada para atribuir valor a escolha do usuário e funcionamento do sistema
        String[] opcoes = {"Adicionar tarefa", "Listar Tarefas", "Marcar Status da Tarefa", "Excluir Tarefa", "Sair"};

        //Interação do menu do sistema com o usuário para prosseguir com a ação desejada
        int escolha = 0;
        while (escolha != 4) {
        escolha = JOptionPane.showOptionDialog(null, "O que deseja fazer?",
        null, 0, 0, null, opcoes, opcoes[0]);    
        
        switch (escolha) {
            
            //Opção escolhida que chamará o método de cadastrar tarefa
            case 0:
                Tarefa nova = cadastrarTarefa();
                if (nova != null) {
                    tarefas.add(nova);
                }
                break;

            //Opção escolhida que chamará o método de listar tarefas    
            case 1:
                listarTarefas(tarefas);
                break;
        
            //Opção escolhida que chamará o método de atualizar status de uma tarefa desejada    
            case 2:
                atualizarStatus(tarefas);
                break;
        
            //Opção escolhida que chamará o método de excluir a tarefa desejada    
            case 3:
                excluirTarefa(tarefas);
                break;
        
            //Opção escolhida para encerrar o sistema    
            case 4:
                JOptionPane.showMessageDialog(null, "Encerrando o sistema!");
                break;
        
            //Em caso do usuário clicar para fechar o sistema, o sistema entende como a escolha de encerrar o sistema    
            case -1:
                escolha = 4;
                break;
        
            default:
                break;
        }
        }
    }

    //Método com a função de cadastrar uma tarefa
    public static Tarefa cadastrarTarefa(){
        String nome = JOptionPane.showInputDialog("Nomeie a tarefa: ");
        
        if (nome == null || nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Esse campo não pode está vazio!");
            return null;
        }

        String[] opcoes = {"Pendente", "Concluída"};
        int escolha = JOptionPane.showOptionDialog(null, "Selecione o status dessa tarefa",
         null, 0, 0, null, opcoes, opcoes[0]);
         
        if (escolha == -1) {
            return null;
        }

        String status = opcoes[escolha];

        return new Tarefa(nome, status);
    }

    //Método com a função de listar todas as tarefas já cadastradas e seus respectivos status
    public static void listarTarefas(List<Tarefa>tarefas){

        if (tarefas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma tarefa cadastrada!");
            return;
        }

        String texto = "Lista de tarefas:\n\n";
        for (int i = 0; i < tarefas.size(); i++){
            texto += (i + 1) + " - " + tarefas.get(i) + "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }
    
    //Método com a função de atualizar o status da tarefa
    public static void atualizarStatus(List<Tarefa>tarefas){
        if (tarefas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma tarefa cadastrada!");
            return;
        }

        String texto = "Escolha o número da tarefa que deseja atualizar o status: \n\n";

        for(int i = 0; i < tarefas.size(); i++){
            texto += (i + 1) + " - " + tarefas.get(i) + "\n";
        }

        int indice;

        try{
            indice = Integer.parseInt(JOptionPane.showInputDialog(texto)) -1;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Digite um valor válido!");
            return;
        }

        if (indice < 0 || indice >= tarefas.size()) {
            JOptionPane.showMessageDialog(null, "Número inválido!");
            return;
        }
        
        String[] opcoes = {"Pendente", "Concluída"};

        int novoStatus = JOptionPane.showOptionDialog(null, "Selecione o status dessa tarefa",
         null, 0, 0, null, opcoes, opcoes[0]);

         tarefas.get(indice).setStatus(opcoes[novoStatus]);

         JOptionPane.showMessageDialog(null, "Status atualizado com sucesso!");
    }

    //Método com a função de excluir uma tarefa
    public static void excluirTarefa(List<Tarefa>tarefas){
        if (tarefas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma tarefa cadastrada!");
            return;
        }

        String texto = "Escolha o número da tarefa que deseja excluir: \n\n";

        for(int i = 0; i < tarefas.size(); i++){
            texto += (i + 1) + " - " + tarefas.get(i) + "\n";
        }

        int indice;

        try{
            indice = Integer.parseInt(JOptionPane.showInputDialog(texto)) -1;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Digite um valor válido!");
            return;
        }

        if (indice < 0 || indice >= tarefas.size()) {
            JOptionPane.showMessageDialog(null, "Número inválido!");
            return;
        }
        
        int confirmacao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir essa tarefa?",
         "Confirmar", JOptionPane.YES_NO_CANCEL_OPTION);

         if (confirmacao != JOptionPane.YES_OPTION) {
            return;
         }
        
         tarefas.remove(indice);

         JOptionPane.showMessageDialog(null, "Tarefa removida com sucesso!");
    }
}
