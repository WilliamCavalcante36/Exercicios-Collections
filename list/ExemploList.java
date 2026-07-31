package list;

public class ExemploList {
    public static void main(String[] args) {
        ListaTarefas lista = new ListaTarefas();
        
        lista.adicionarTarefa("Estudar");
        lista.adicionarTarefa("Passar um tempo com a família");
        lista.adicionarTarefa("Fazer exercícios");
        lista.adicionarTarefa("Passear");
    
        System.out.println("Total de tarefas: " 
                + lista.obterNumeroTotalTarefas());
        
        lista.removerTarefa("Passear");
        
        System.out.println("Tarefas:\n" + lista.obterDescricoesTarefas());
            
        System.out.println("Total de tarefas: " 
                + lista.obterNumeroTotalTarefas());
    }     
}


