package org.example;

public class Drawer {
    String[] stages;


    public Drawer(){
        stages = new String[8];
        stages[0] = "    -------\n          |\n          |\n          |\n          |\n    ---------";
        stages[1] = "    -------\n     O    |\n          |\n          |\n          |\n    ---------";
        stages[2] = "    -------\n     O    |\n     |    |\n          |\n          |\n    ---------";
        stages[3] = "    -------\n     O    |\n    /|    |\n          |\n          |\n    ---------";
        stages[4] = "    -------\n     O    |\n    /|\\   |\n          |\n          |\n    ---------";
        stages[5] = "    -------\n     O    |\n    /|\\   |\n     |    |\n          |\n    ---------";
        stages[6] = "    -------\n     O    |\n    /|\\   |\n     |    |\n    /     |\n    ---------";
        stages[7] = "    -------\n     O    |\n    /|\\   |\n     |    |\n    / \\   |\n    ---------";
    }

    public String draw(int mistakes){
        return stages[mistakes];
    }

}

//
//        -------
//         O    |
//        /|\   |
//         |    |
//        / \   |
//        ---------