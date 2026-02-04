package project.strategy;

public class ComportamentoAgressivo implements Comportamento{

    @Override
    public void mover(){
        System.out.println("Movendo-se de modo muito agressivo");
    };
}
