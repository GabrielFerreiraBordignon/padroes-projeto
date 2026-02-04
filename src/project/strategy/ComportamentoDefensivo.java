package project.strategy;

public class ComportamentoDefensivo implements Comportamento{

    @Override
    public void mover(){
        System.out.println("Movendo-se de modo defensivo");
    };
}
