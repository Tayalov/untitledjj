package Facade;

import components.Bake;
import components.Choco;
import components.Vanil;

public class OrderFacade {
    Bake bake = new Bake();
    Vanil vanil = new Vanil();
    Choco choco = new Choco();

    public void makeOrder() {
        bake.doCake();
        vanil.doCake();
        choco.doCake();
    }
}