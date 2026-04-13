package Zadania;

class Counter {
    int count = 0;
    // TODO: Zabezpiecz tę metodę!
    public void increment() {
        count++;
    }
}

public class Zad2 {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) counter.increment();
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join(); // Czekamy na koniec obu wątków

        System.out.println("Wynik końcowy: " + counter.count);
    }
}
/*
Zadanie 2: Zgubione liczby
Cel: Zrozumienie wyścigów (Race Conditions).
Opis: Dwa wątki dodają do wspólnego licznika 10 000 razy. Wynik na końcu powinien wynosić 20 000. Często tak nie jest.
Zadanie: Uruchom program kilka razy i zaobserwuj wynik. Następnie napraw klasę Zadania.Counter na dwa sposoby:
 Używając słowa synchronized.
 Zmieniając typ count na bezpieczny obiekt (np. z pakietu java.util.concurrent.atomic).
 */