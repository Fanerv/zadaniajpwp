package Zadania;

public class Zad4 {
    public static void main(String[] args) {
        Runnable malyTask = () -> {
            System.out.println("Pracuje: " + Thread.currentThread().getName());
        };

        // TODO: Zastąp ten kod używając ExecutorService (np. z 4 wątkami)
        for (int i = 0; i < 100; i++) {
            new Thread(malyTask).start();
        }
    }
}
/*
Zadanie 4: Masowe zatrudnienie
Cel: Zastąpienie tworzenia ręcznego wątków pulą wątków (ExecutorService).
Opis: Mamy 100 małych zadań. Tworzenie 100 nowych wątków zżera pamięć.
Zadanie: Usuń pętlę tworzącą 100 obiektów Thread. Zamiast tego utwórz stałą pulę wątków (FixedThreadPool)
wielkości 4 i wyślij do niej zadania używając metody submit(). Pamiętaj o zamknięciu puli na końcu!
 */