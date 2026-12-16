import java.util.Arrays;
import java.util.Scanner;

public class WorkC {
    public static void main(String[] args) {
        //Tapşırıq 9: 10 elementli int[] üçün: cəm, orta, max, min, cüt elementlərin sayı və
        //ortadan böyük elementləri çap edin. Arrays.sort istifadə etməyin
        Scanner scanner = new Scanner(System.in);

        int[] ededler = new int[10];
        System.out.println("10 eded daxil edin! ");

        int cem = 0;
        double orta = 0;

        int cutEdedSayi = 0;


        for (int i = 0; i < ededler.length; i++) {
            System.out.print((i + 1) + "-ci ededi daxil edin: ");
            ededler[i] = scanner.nextInt();

            cem += ededler[i];
        }

        orta = (double) cem / ededler.length;


        int max = ededler[0];
        int min = ededler[0];

        for (int i = 0; i < ededler.length; i++) {

            if (ededler[i] > max) {
                max = ededler[i];

            }
            if (ededler[i] < min) {
                min = ededler[i];

            }
         }
        System.out.println("\n10 elementli massivin cemi = " + cem);
        System.out.println("10 elemntli massivin ededi ortasi: " + cem + " / " + ededler.length + " = " + orta);
        System.out.println("Elementlerin max`i = " + max);
        System.out.println("Minimumu = " + min);


        System.out.print("Cut elementler: ");
        for (int i = 0; i < ededler.length; i++) {
            if (ededler[i] % 2 == 0) {
                cutEdedSayi++;
                System.out.print(ededler[i] + " ");
            }
        }
        System.out.println(", sayi: " + cutEdedSayi);


        System.out.print("Ortadan " + "(" + orta + ")den" + " boyuk elementler: ");
        for (int i = 0; i < ededler.length; i++) {
            if (ededler[i] > orta) {
                System.out.print(ededler[i] + " ");
            }
        }
        System.out.println();


        //• Tapşırıq 10: Massivi yeni massiv yaratmadan tərsinə çevirin (yerində swap). İpucu:
        //dövr length / 2-yə qədər gedir
        int[] eded = {10, 20, 30, 40, 50};

        for (int j = 0; j < eded.length/2; j++) {
            int temp = eded[j];
            eded[j] = eded[eded.length - 1 - j];
            eded[eded.length - 1 - j] = temp;
        }
        System.out.println(Arrays.toString(eded));
        System.out.println();


        //• Tapşırıq 11: Massivdə təkrarlanan elementləri tapın: {3, 7, 3, 9, 7, 1} → 3, 7.
        int[] element = {3, 7, 3, 9, 7, 1};
        int tekrarElement = 0;

        System.out.print("Tekrarlanan elementler: ");
        for (int i = 0; i < element.length; i++) {
            for (int j = i + 1; j < element.length; j++) {
                if (element[i] == element[j]) {
                    tekrarElement++;
                    System.out.print(element[i] + " ");
                    break;

                }
            }
        }
        System.out.println();
        System.out.println("Tekrar elementlerin sayi: " + tekrarElement);
        System.out.println();

        scanner.nextLine();


        //Tapşırıq 12: Cümlədəki sözlərin sayını, ən uzun sözü və hər sözün uzunluğunu çap
        //edin.
        System.out.print("Bir cumle daxil edin: ");
        String cumle = scanner.nextLine();

        String[] sozler = cumle.split(" ");
        String enUzunSoz = "";
        System.out.println("Sozlerin sayi: " + sozler.length);

        for (int i = 0; i < sozler.length; i++) {
            System.out.println(sozler[i] + " - " + sozler[i].length() + " herf");

            if (sozler[i].length() > enUzunSoz.length()) {
                enUzunSoz = sozler[i];
            }
        }
        System.out.println("En uzun soz: " + enUzunSoz);
        System.out.println();


        //• Tapşırıq 13: String-in palindrom olduğunu StringBuilder olmadan, charAt ilə
        //yoxlayın ("Level" → true).
        System.out.println("Bir soz daxil edin: ");
        String palindrom = scanner.nextLine();

        String tersi = "";

        for (int i = palindrom.length() - 1; i >= 0; i--) { //son indexden baslayir, index 0a catana qeder
            tersi += palindrom.charAt(i);
        }

        if (palindrom.equalsIgnoreCase(tersi)) {
            System.out.println(palindrom + " Palindromdur, True");
        } else {
            System.out.println(palindrom + " Palindromdur, False");
        }
        System.out.println();


        // Tapşırıq 14: Mətndəki böyük hərflərin, kiçik hərflərin, rəqəmlərin və boşluqların
        //sayını tapın. İpucu: Character.isUpperCase(ch), Character.isDigit(ch)
        System.out.print("Bir metin daxil edin: ");
        String metin = scanner.nextLine();

        int boyukHerif = 0;
        int kicikHerf = 0;
        int reqem = 0;
        int bosluq = 0;

        for (int i = 0; i < metin.length(); i++) {
            char simvol = metin.charAt(i);

            if (Character.isUpperCase(simvol)) {
                boyukHerif++;
            } else if (Character.isLowerCase(simvol)) {
                kicikHerf++;
            } else if (Character.isDigit(simvol)) {
                reqem++;
            } else if (simvol == ' ') {
                bosluq++;
            }
        }
        System.out.println("Boyuk herflerin sayi: " + boyukHerif);
        System.out.println("Kicik herflerin sayi: " + kicikHerf);
        System.out.println("Reqemlerin sayi: " + reqem);
        System.out.println("Bosluqlarin sayi: " + bosluq);



    }
}
