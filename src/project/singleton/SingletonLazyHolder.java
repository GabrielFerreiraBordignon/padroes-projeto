package project.singleton;

public class SingletonLazyHolder {

    private static class InstanceHodler {
        public static SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    private SingletonLazyHolder() {
        super();
    }

    public static SingletonLazyHolder getInstancia() {
        return InstanceHodler.instancia;
    }
}
