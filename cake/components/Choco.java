package components;

import cake.interfacess.Cake;

public class Choco implements Cake {
    @Override
    public void doCake() {
        System.out.println("Adding chocolate topping.");
    }
}