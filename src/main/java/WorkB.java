import java.util.Scanner;

public class WorkB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // • Tapşırıq 1: İstifadəçidən N alın, 1-dən N-ə qədər ədədlərin cəmini və hasilini
        //(faktorial) tapın
        System.out.print("Bir eded daxil edin: ");
        int N_eded = scanner.nextInt();

        int cem = 0;
        int hasil = 1;

        for (int i = 1; i <= N_eded; i++) {
            cem += i;

            hasil *= i;
        }
        System.out.println("1 den " + N_eded + "-e qeder ededlerin cemi: " +  cem);
        System.out.println("1 den " + N_eded + "-e qeder olan ededlerin hasili: " + hasil);
        System.out.println();

        //Tapşırıq 2: 1-dən 50-yə qədər 3-ə və ya 5-ə bölünən ədədləri çap edin və sayını
        //tapın
        int say = 0;
        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                System.out.print(i + " ");
                say++;
            }
        }
        System.out.print("\nEdedlerin sayi " + say);
        System.out.println();

        // Tapşırıq 3: İstifadəçidən tam ədəd alın, while ilə onun rəqəmlərinin cəmini tapın
        //(4821 → 15) və ədədi tərsinə çevirin (4821 → 1284)
        System.out.println("Tam eded daxil edin: ");
        int tamEded = scanner.nextInt();
        int daxilEdilenEded = tamEded;

        int sum = 0;
        int ters = 0;

        while (tamEded > 0) {
            int reqem = tamEded % 10;
            sum += reqem;

            ters = ters * 10 + reqem;
            tamEded /= 10;
        }
        System.out.println(daxilEdilenEded + "-in, cemi = " + sum);
        System.out.println(daxilEdilenEded + "-in, tersi = " + ters);
        System.out.println();


        //• Tapşırıq 4: Daxil edilən ədədin sadə (prime) olub-olmadığını yoxlayın
        System.out.print("Eded daxil edin: ");
        int number = scanner.nextInt();

        int sadeEded = 0;
        if (number > 1) {
            for (int i = 2; i < number; i++) {
                if (number % i == 0){
                    sadeEded++;
                }
            }
        }
        if (number > 1 && sadeEded == 0) {
            System.out.println(number + " - Sade ededdir");
        } else {
            System.out.println(number + " - Murekkeb ededdir");
        }
        System.out.println();


        //• Tapşırıq 5: Fibonacci ardıcıllığının ilk N elementini çap edin: 0 1 1 2 3 5 8 13 ...
        System.out.print("Bir eded daxil edin: ");
        int element = scanner.nextInt();

        int ilkElement = 0;
        int ikinciElement = 1;

        System.out.println("Ilk " + element + " elementin Fibonacii ardicilligi: ");
        for (int i = 0; i < element; i++) {
            System.out.print(ilkElement + " ");

            int novbetiElement = ilkElement + ikinciElement;
            ilkElement = ikinciElement;
            ikinciElement = novbetiElement;

        }
        System.out.println("\n");



        //Tapşırıq 6: Gizli ədəd oyunu: proqramda int secret = 37; olsun. İstifadəçi tapana
        //qədər ədəd daxil etsin, proqram “Böyükdür” / “Kiçikdir” desin. Sonda cəhd sayını çap
        //edin.


        int secret = 37;
        int cehtSayi = 0;
        int num;

        do {
            System.out.print("Gizli ededi tap\nEded daxil et: ");
            num = scanner.nextInt();
            cehtSayi++;

            if (num == secret) {
                System.out.println("Gizli eded tapildi🥳\nOyunu qazandiniz, tebrikler!");

            } else if (num == 35 || num == 36 || num == 38 || num == 39) {
                System.out.println("Gizli edede cox yaxinlasdiniz!! ");

            } else if (num > secret) {
                System.out.println("Gizli ededden boyukdur! Kicik eded daxil edin");

            }  else {
                System.out.println("Gizli ededden kicikdir! Boyuk eded daxil edin");

            }
        } while (num != secret);
        System.out.println(cehtSayi + " defe cehd edildi!");
        System.out.println("\n");



        //• Tapşırıq 7: İç-içə dövrlə 1-dən 9-a qədər tam vurma cədvəlini çap edin.
        for (int j = 1; j <= 10; j++) {
            for (int i = 1; i <= 10; i++) {
                System.out.print( i + " * " + j + " = " + (i * j ) + "\t\t");

            }
            System.out.println();
        }
        System.out.println("\n");


        //• Tapşırıq 8: İstifadəçidən N alın və N sətirlik tərs üçbucaq çap edin (birinci sətirdə N
        //ulduz)
        System.out.print("Ucbucagin setir sayini daxil edin: ");
        int n = scanner.nextInt();
        for (int l = n; l >= 1; l--) {
            for (int e = 1; e <= l; e++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
