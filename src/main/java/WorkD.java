import java.util.Scanner;

public class WorkD {
    public static void main(String[] args) {
        //Tapşırıq 15: String[] emails massivindəki hər email-i matches() ilə yoxlayın,
        //yanlış formatda olanları və onların sayını çap edin
        String[] emails = {
                "leyla@gmail.com",
                "test123@gmail.com",
                "leyla.gmail.com",
                "test@",
                "admin@yahoo.com",
                "hello@gmail"
        };

        int yanlisEmail = 0;
        for (int i = 0; i < emails.length; i++) {
            if (!emails[i].matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                System.out.println("Yanlis email: " + emails[i]);
                yanlisEmail++;
            }
        }
        System.out.println("Yanlis email sayi: " + yanlisEmail);
        System.out.println("\n");



        // Tapşırıq 16: int[] responseTimes (ms) massivi verilib. Orta cavab müddətini, ən
        //yavaş sorğunu və 1000 ms-dən yavaş sorğuların sayını tapın. Yavaş sorğuların payı
        //10%-dən çoxdursa, “PERFORMANCE FAILED” çap edin.
        int[] responseTimes = {200, 550, 1200, 700, 1500, 300, 1100, 600};
        int cem = 0;
        int enYavas = responseTimes[0];
        int yavasSorgu = 0;

        for (int i = 0; i < responseTimes.length; i++) {
            cem += responseTimes[i];

            if (responseTimes[i] > enYavas) {
                enYavas = responseTimes[i];
            }

            if (responseTimes[i] > 1000) {
                yavasSorgu++;
            }
        }
        double orta = (double) cem / responseTimes.length;
        double pay = (double) yavasSorgu / responseTimes.length * 100;

        System.out.println("Orta cavab muddeti: " + orta + " ms");
        System.out.println("En yavas sorgu: " + enYavas + " ms");
        System.out.println("1000 ms-den yavas sorgularin sayi: " + yavasSorgu);
        System.out.println("Yavas sorgularin payi: " + pay + "%");

        if (pay > 10) {
            System.out.println("PERFORMANCE FAILED");
        }
        System.out.println("\n");



        // Tapşırıq 17: Gözlənilən və faktiki menyu massivlərini Arrays.equals olmadan,
        //dövrlə element-element müqayisə edin. Hər fərqi indeksi ilə çap edin
        String[] gozlenilenMenu = {"Home", "Products", "About", "Contact"};
        String[] faktikiMenu = {"Home", "Product", "About", "Login"};

        for (int i = 0; i < gozlenilenMenu.length; i++) {
            if (!gozlenilenMenu[i].equals(faktikiMenu[i])) {
                System.out.println("Ferq index: " + i);
                System.out.println("Gozlenilen: " + gozlenilenMenu[i]);
                System.out.println("Faktiki: " + faktikiMenu[i]);
            }
        }
        System.out.println("\n");


        //• Tapşırıq 18: Səbətdəki qiymətlər String[] {"$19.99", "$5.50", "$1,024.00"}
        //şəklindədir. Hamısını double-a çevirib cəmləyin və UI-da göstərilən "Total:
        //$1,049.49" ilə müqayisə edin.
        String[] qiymetler = {"$19.99", "$5.50", "$1,024.00"};

        double sum = 0;

        for (int i =0; i < qiymetler.length; i++) {
            String temizQiymet = qiymetler[i].replace("$", "").replace(",", "");
            double qiymet = Double.parseDouble(temizQiymet);
            sum += qiymet;
        }
        System.out.println("Hesablanan Total: $" + sum);

        String uiTotal = "Total: $1,049.49";
        double uiQiymet = Double.parseDouble(
                uiTotal.replace("Total: $", "").replace(",", "")
        );

        if (sum == uiQiymet) {
            System.out.println("Total qiymeti dogrudur");
        } else {
            System.out.println("Total qiymeti yanlisdir");
        }
        System.out.println("\n");


        // Tapşırıq 19: Retry məntiqi: int[] responses = {500, 502, 503, 503}; və
        //maxRetries = 3. Hər cəhdi çap edin, sonda nəticəni yazın.

        int[] responses = {500, 502, 503, 503};
        int maxRetries = 3;

        int cehdSayi = 0;

        for (int i = 0; i < maxRetries + 1; i++) {
            cehdSayi++;
            System.out.println(cehdSayi + "-ci cehd: " + responses[i]);

            if (responses[i] >= 200 && responses[i] < 300) {
                System.out.println("Sorgu ugurludur!");
                break;

            } else {
                System.out.println("Sorgu ugursuz oldu!");
            }
        }
        System.out.println("Retry prosesi basa catdi.");
        System.out.println("\n");


        // Tapşırıq 20: do-while + switch ilə mini “Test Manager” menyusu qurun: test əlavə
        //etmək (massivdə 10 yer), bütün testləri göstərmək, testi ada görə axtarmaq, çıxış
        Scanner scanner = new Scanner(System.in);

        String[] testler = new String[10];
        int testSayi = 0;
        int secim;

        do {
            System.out.println("\n===== TEST MANAGER =====");
            System.out.println("1. Test elave et");
            System.out.println("2. Butun testleri goster");
            System.out.println("3. Testi ada gore axtar");
            System.out.println("4. Cixis");
            System.out.print("Seciminizi daxil edin: ");

            secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    if (testSayi < testler.length) {
                        System.out.println("Testin adini daxil edin: ");
                        testler[testSayi] = scanner.nextLine();
                        testSayi++;
                        System.out.println("Test elave edildi!");
                    } else {
                        System.out.println("Test massivi doludur!");
                    }
                }
                case 2 -> {
                    if (testSayi == 0) {
                        System.out.println("Hele test elave edilmeyib.");
                    } else {
                        System.out.println("Testlerin siyahisi:");

                        for (int i = 0; i < testSayi; i++) {
                            System.out.println((i + 1) + ". " + testler[i]);
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Axtardiginiz testin adini daxil edin: ");
                    String axtarilanTest = scanner.nextLine();

                    int i;

                    for (i = 0; i < testSayi; i++) {
                        if (testler[i].equalsIgnoreCase(axtarilanTest)) {
                            break;
                        }
                    }

                    if (i < testSayi) {
                        System.out.println("Test tapildi: " + testler[i]);
                    } else {
                        System.out.println("Test tapilmadi!");
                    }
                }
                case 4 -> System.out.println("Test Manager proqramindan cixilir...");

                default -> System.out.println("Yanlis secim! 1-4 arasinda secin.");
            }
        } while (secim != 4);
        scanner.close();
    }
}
