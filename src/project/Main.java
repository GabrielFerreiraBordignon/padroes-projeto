import project.facede.Facade;
import project.singleton.SingletonEager;
import project.singleton.SingletonLazy;
import project.singleton.SingletonLazyHolder;
import project.strategy.*;

void main() {

    //SINGLETON

    SingletonLazy lazy = SingletonLazy.getInstancia();
    System.out.println(lazy);
    lazy = SingletonLazy.getInstancia();
    System.out.println(lazy);

    SingletonEager eager = SingletonEager.getInstancia();
    System.out.println(eager);
    eager = SingletonEager.getInstancia();
    System.out.println(eager);

    SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
    System.out.println(lazyHolder);
    lazyHolder = SingletonLazyHolder.getInstancia();
    System.out.println(lazyHolder);

    //STRATEGY

    Comportamento normal = new ComportamentoNormal();
    Comportamento defensivo = new ComportamentoDefensivo();
    Comportamento agressivo = new ComportamentoAgressivo();

    Robo robo = new Robo();
    robo.setStrategy(normal);
    robo.mover();
    robo.setStrategy(agressivo);
    robo.mover();
    robo.setStrategy(defensivo);
    robo.mover();

    //FACADE

    Facade facade = new Facade();
    facade.migrarCliente("Venilton", "334422123");
}
