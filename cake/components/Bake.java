package components;

import cake.interfacess.Cake;

public class Bake implements Cake {
    @Override
    public void doCake() {
        System.out.println("Cook is preparing the cake.");
    }
}