public class Cafeteira {

    private String ingredientes;
    private int quantidade;

    public Cafeteira(){}

    public Cafeteira(String ingredientes, int quantidade){
        this.ingredientes = ingredientes;
        this.quantidade = quantidade;
    }

    public String getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    

}