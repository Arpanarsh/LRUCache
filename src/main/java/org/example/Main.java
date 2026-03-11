package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


                LRUCache cache = new LRUCache(2);

                cache.put(1,10);
                cache.put(2,20);

                System.out.println(cache.get(1));

                cache.put(3,30);

                System.out.println(cache.get(2));



    }
}