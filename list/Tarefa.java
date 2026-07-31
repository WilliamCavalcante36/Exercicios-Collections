package list;
public class Tarefa {
    private String desc;
   
    public Tarefa(String desc) {
        this.desc = desc;
       }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
    
    public int numTotTarefas(){
        return desc.length();
    }

    @Override
    public String toString() {
        return desc ;
    }
    
    
    
}
