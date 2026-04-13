package Zadania;

public class Zad1 {
    public static void main(String[] args) {
        Runnable myTask = new Runnable() {
            @Override
            public void run() {
                System.out.println("Zadanie działa w wątku: " + Thread.currentThread().getName());
            }
        };

        Thread t1 = new Thread(myTask);
        t1.run(); // TODO: Znajdź i napraw błąd w tej linijce!

        System.out.println("Koniec z wątku: " + Thread.currentThread().getName());
    }
}
/* Zadanie 1: Fałszywy start
Cel: Zrozumienie różnicy między run() a start().
Opis: Poniższy kod miał uruchomić zadanie w tle, aby nie blokować głównego wątku (Main).
Jednak po uruchomieniu, główny wątek czeka, aż zadanie się skończy.
Zadanie: Znajdź błąd w kodzie i spraw, aby zadanie wykonało się w nowym wątku.
Użyj lambdy, aby skrócić zapis.
 */