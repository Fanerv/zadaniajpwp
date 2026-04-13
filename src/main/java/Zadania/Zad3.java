package Zadania;

public class Zad3 {
    static final Object KONTO_A = new Object();
    static final Object KONTO_B = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (KONTO_A) {
                System.out.println("T1: Mam Konto A, czekam na Konto B...");
                synchronized (KONTO_B) { System.out.println("T1: Przelew gotowy!"); }
            }
        });

        Thread t2 = new Thread(() -> {
            // TODO: Zmień kolejność uzyskiwania blokad, aby uniknąć zakleszczenia
            synchronized (KONTO_B) {
                System.out.println("T2: Mam Konto B, czekam na Konto A...");
                synchronized (KONTO_A) { System.out.println("T2: Przelew gotowy!"); }
            }
        });

        t1.start(); t2.start();
    }
}
/*
Zadanie 3: Klasyczny Deadlock
Cel: Zobaczenie zakleszczenia na własne oczy i jego prosta naprawa.
Opis: Ten kod udaje przelewy bankowe. Wątek 1 blokuje Konto A, potem B. Wątek 2 blokuje Konto B,
 potem A. Program się zawiesza.
Zadanie: Uruchom kod (zobaczysz, że nigdy nie wypisze "Koniec"). Napraw go modyfikując tylko blok kodu Wątku 2
(zadbaj o taką samą kolejność blokowania monitorów w obu wątkach).
 */