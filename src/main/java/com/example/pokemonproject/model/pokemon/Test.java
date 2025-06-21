package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.AttackeReturn;

import java.util.Scanner;

public class Test {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("Wähle Pokemon 1: \n1. Bisaflor\n2. Glurak\n3. Turtok\n4. Gengar");
        Pokemon eins;
        AttackeReturn atret = new AttackeReturn();
        switch (scan.nextInt()) {
            case 1:
                eins = new Bisaflor();
                break;
            case 2: 
                eins = new Glurak();
                break;
            case 3:
                eins = new Turtok();
                break;
            case 4:
                eins = new Gengar();
                break;
            default:
                throw new AssertionError();
        }
        System.out.println("Wähle Pokemon 2: \n1. Bisaflor\n2. Glurak\n3. Turtok\n4. Gengar");
        Pokemon zwei;
        switch (scan.nextInt()) {
            case 1:
                zwei = new Bisaflor();
                break;
            case 2: 
                zwei = new Glurak();
                break;
            case 3:
                zwei = new Turtok();
                break;
            case 4:
                zwei = new Gengar();
                break;
            default:
                throw new AssertionError();
        }
        boolean kampf = true;
        int ateins;
        int atzwei;
        boolean schreck;
        while(kampf){
            System.out.println("Pokemon 1 KP: "+eins.getLeben()+" Pokemon 2 KP: "+zwei.getLeben());
            System.out.println("Wähle Attacke Pokemon 1:");
            for(int i = 0;i<4;i++){
                System.out.println(i+": "+eins.getAt()[i].getName()+" Rest AP: "+eins.getAt()[i].getRestAP()+" Typ: "+eins.getAt()[i].getTyp().toString());
            }
            ateins = scan.nextInt();
            System.out.println("Wähle Attacke Pokemon 2:");
            for(int i = 0;i<4;i++){
                System.out.println(i+": "+zwei.getAt()[i].getName()+" Rest AP: "+zwei.getAt()[i].getRestAP()+" Typ: "+zwei.getAt()[i].getTyp().toString());
            }
            atzwei = scan.nextInt();
            //Im richtigen Spiel ist bei gleicher Initiative 50/50
            if(eins.getInit()>=zwei.getInit()){
                        if(eins.getAt()[ateins].use()){
                            atret = eins.getAt()[ateins].attacke(eins,zwei);
                        }else{
                            System.out.println("Keine AP, Pokemon 1");
                        }
                       
                schreck = useAttacke(atret, eins, zwei);
                //
                if(!schreck){
                    
                            if(zwei.getAt()[atzwei].use()){
                            atret = zwei.getAt()[atzwei].attacke(zwei,eins);
                        }else{
                            System.out.println("Keine AP, Pokemon 2");
                        }
                        
                        useAttacke(atret, zwei, eins);
                }else{
                    System.out.println(zwei.getName()+" ist zurückgeschreckt!");
                }
                }else{
                            if(zwei.getAt()[atzwei].use()){
                            atret = zwei.getAt()[atzwei].attacke(zwei,eins);
                        }else{
                            System.out.println("Keine AP, Pokemon 2");
                        }
                        
                schreck = useAttacke(atret, zwei, eins);
                //
                if(!schreck){
                        if(eins.getAt()[ateins].use()){
                            atret = eins.getAt()[ateins].attacke(eins,zwei);
                        }else{
                            System.out.println("Keine AP.");
                        }
                        
                useAttacke(atret, eins, zwei);
            }else{
                System.out.println(eins.getName()+" ist zurückgeschreckt!");
            }
            }
            if(eins.getTod()){
                System.out.println(eins.getName()+" hat keine Leben mehr.");
                kampf = false;
            }else if(zwei.getTod()){
                System.out.println(zwei.getName()+" hat keine Leben mehr.");
                kampf = false;
            }
            System.out.println("");

        }
        System.out.println("Spiel zuende.");
    }
    public static boolean useAttacke(AttackeReturn atret, Pokemon ich, Pokemon du){
        switch (atret.getDaneben()) {
            case Getroffen:
                du.Damage(atret.getGegDmg());
                ich.Damage(atret.getRück());
                du.appBuff(atret.getGegBuff());
                ich.appBuff(atret.getIchBuff());
                du.appStatus(atret.getStatus());
                ich.Heal(atret.getHeil());
                return atret.getSchreck();
            case Paralysiert:
                System.out.println(ich.getName()+" ist paralysiert und kann nicht angreifen.");
                break;
            case Schlaf:
                System.out.println(ich.getName()+" schläft tief und fest.");
                break;
            case Ungenauigkeit:
                System.out.println("Die Attacke von "+ich.getName()+" ging daneben.");
                break;
            case KeineWirkung:
                System.out.println("Die Attacke von "+ich.getName()+" hat keine Wirkung.");
                break;
            default:
                throw new AssertionError();
        }
        return false;
    }


}
