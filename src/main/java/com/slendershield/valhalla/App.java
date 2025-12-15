package com.slendershield.valhalla;

import com.slendershield.valhalla.generator.RuneGenerator;

/**
 * Hello world!
 */
public final class App {
    private App() {
    }

    /**
     * Says hello to the world.
     * 
     * @param args The arguments of the program.
     */
    public static void main(String[] args) {
        RuneGenerator rune = new RuneGenerator("Power", 1.2, "Fire");
        System.out.println("Hello World!" + rune.toString());
    }
}
