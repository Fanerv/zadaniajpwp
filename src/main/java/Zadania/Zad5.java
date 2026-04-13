package Zadania;

import java.util.List;
import java.util.ArrayList;

public class Zad5 {
    public static void main(String[] args) throws InterruptedException {
        // TODO: Zmień implementację ArrayList na bezpieczną dla wątków!
        List<Integer> lista = new ArrayList<>();

        Runnable zadanie = () -> {
            for (int i = 0; i < 100; i++) {
                lista.add(1);
            }
        };

        Thread[] watki = new Thread[100];
        for (int i = 0; i < 100; i++) {
            watki[i] = new Thread(zadanie);
            watki[i].start();
        }

        for (Thread t : watki) t.join();

        System.out.println("Oczekiwano: 10000");
        System.out.println("Rozmiar listy: " + lista.size());
    }
}
/*
Zadanie 5: Dziurawy worek
Cel: Użycie bezpiecznych kolekcji z java.util.concurrent.
Opis: 100 wątków próbuje zapisać swoje dane do zwykłej, nieodpornej na wątki listy.
Efekt? Niektóre dane zostaną nadpisane.
Zadanie: Zmień jedną linijkę kodu – zastąp ArrayList odpowiednią kolekcją współbieżną,
która rozwiązuje ten problem. Zobacz, czy po zmianie rozmiar listy wynosi równe 10000.
 */