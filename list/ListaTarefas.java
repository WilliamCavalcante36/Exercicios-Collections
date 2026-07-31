package list;

import java.util.ArrayList;
import java.util.List;

public class ListaTarefas {
    
    private List<Tarefa> listaTarefa;
    
    public ListaTarefas() {
        listaTarefa = new ArrayList<>();
    }
    
    //Método para adicionar tarefas
    public void adicionarTarefa(String desc){
        listaTarefa.add(new Tarefa(desc));
    }
    
    //Método para remover tarefas
    public void removerTarefa(String desc){
        
        Tarefa tarefaRemover = null;
        
        for(Tarefa tarefa : listaTarefa){
            if(tarefa.getDesc().equalsIgnoreCase(desc)){
                tarefaRemover = tarefa;
                break;
            }          
        }
        
        if(tarefaRemover != null){
            listaTarefa.remove(tarefaRemover);
        }else{
            System.out.println("Tarefa não encontrada.");
        }
    }
    
    ///Mètodo que retorna o número total de tarefas
    public int obterNumeroTotalTarefas(){
        return listaTarefa.size();
    }
   
    //Método que retorna as descrições de todas as tarefas
    public List<String> obterDescricoesTarefas(){
        List<String> descricoes = new ArrayList<>();
        
        for(Tarefa tarefa : listaTarefa){
            descricoes.add(tarefa.getDesc());
        }
        
        return descricoes;
        
      }
}
