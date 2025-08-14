package org.example.stringdemo.basics;

public class StringCreation {

    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println(" ".repeat(15) + "🔤 ДЕМОНСТРАЦІЯ: Створення String об'єктів");
        System.out.println("=".repeat(70));

        demonstrateBasicCreation();
        demonstrateCreationFromArrays();
        demonstrateCreationFromOtherSources();
        demonstrateStringPoolBasics();
    }

    /**
     * Основні способи створення String
     */
    private static void demonstrateBasicCreation() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println(" ".repeat(15) + "📝 Основні способи створення String");
        System.out.println("-".repeat(70));

        // 1. String literal - найпоширеніший спосіб
        System.out.println("\n1️⃣ String literal (рекомендований спосіб):");
        System.out.println("   Автоматично зберігається в String Pool       String greeting = \"Hello World\";");
        String greeting = "Hello World";
        System.out.println("   Результат: '" + greeting + "'");

        // 2. Через конструктор
        System.out.println("\n2️⃣ Через конструктор (рідко використовується):");
        System.out.println("   Створює новий об'єкт в heap                   String copyGreeting = new String(\"Hello World\");");
        String copyGreeting = new String("Hello World");
        System.out.println("   Результат: '" + copyGreeting + "'");
        System.out.println("   Чи той самий об'єкт? (greeting == copyGreeting) " + (greeting == copyGreeting) + " (НІ, різні об'єкти)");

        // 3. Порожній рядок
        System.out.println("\n3️⃣ Порожній рядок:");
        System.out.println("   Literal спосіб                                String empty1 = \"\";");
        String empty1 = "";
        System.out.println("   Через конструктор                             String empty2 = new String();");
        String empty2 = new String();
        System.out.println("   Результат empty1: '" + empty1 + "' (довжина: " + empty1.length() + ")");
        System.out.println("   Результат empty2: '" + empty2 + "' (довжина: " + empty2.length() + ")");
    }

    /**
     * Створення з масивів символів
     */
    private static void demonstrateCreationFromArrays() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println(" ".repeat(15) + "🔤 Створення з масивів символів");
        System.out.println("-".repeat(70));

        // Створення з масиву символів
        System.out.println("\n1️⃣ З повного масиву символів:");
        System.out.println("   Масив символів                                 char[] chars = {'J', 'a', 'v', 'a', ' ', '2', '1'};");
        char[] chars = {'J', 'a', 'v', 'a', ' ', '2', '1'};
        System.out.println("   Створення String                               String fromChars = new String(chars);");
        String fromChars = new String(chars);
        System.out.println("   Результат: '" + fromChars + "'");

        // Створення з частини масиву
        System.out.println("\n2️⃣ З частини масиву символів:");
        System.out.println("   Беремо перші 4 символи                        String fromSubArray = new String(chars, 0, 4);");
        String fromSubArray = new String(chars, 0, 4);
        System.out.println("   Результат: '" + fromSubArray + "'");

        // Створення з повторюваного символу
        System.out.println("\n3️⃣ З повторюваного символу:");
        System.out.println("   Заповнюємо масив одним символом               char[] stars = new char[5];");
        char[] stars = new char[5];
        System.out.println("                                                 java.util.Arrays.fill(stars, '*');");
        java.util.Arrays.fill(stars, '*');
        System.out.println("   Створюємо String                              String starString = new String(stars);");
        String starString = new String(stars);
        System.out.println("   Результат: '" + starString + "'");
    }

    /**
     * Створення з інших джерел
     */
    private static void demonstrateCreationFromOtherSources() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println(" ".repeat(15) + "💾 Створення з інших джерел");
        System.out.println("-".repeat(70));

        // З byte масиву
        System.out.println("\n1️⃣ З byte масиву (важливо для encoding):");
        System.out.println("   Створюємо byte масив                          String original = \"Привіт 🎉\";");
        String original = "Привіт 🎉";
        System.out.println("                                                 byte[] bytes = original.getBytes();");
        byte[] bytes = original.getBytes();
        System.out.println("   Відновлюємо String                            String fromBytes = new String(bytes);");
        String fromBytes = new String(bytes);
        System.out.println("   Оригінал:  '" + original + "'");
        System.out.println("   Результат: '" + fromBytes + "'");

        // З StringBuilder
        System.out.println("\n2️⃣ З StringBuilder (для динамічного створення):");
        System.out.println("   Створюємо StringBuilder                       StringBuilder sb = new StringBuilder();");
        StringBuilder sb = new StringBuilder();
        System.out.println("   Додаємо частини                               sb.append(\"Java\").append(\" \").append(\"21\");");
        sb.append("Java").append(" ").append("21");
        System.out.println("   Конвертуємо в String                          String fromSb = sb.toString();");
        String fromSb = sb.toString();
        System.out.println("   Результат: '" + fromSb + "'");

        // З числа
        System.out.println("\n3️⃣ З числових значень:");
        System.out.println("   Перетворення int в String                     int number = 42;");
        int number = 42;
        System.out.println("                                                 String numberStr = String.valueOf(number);");
        String numberStr = String.valueOf(number);
        System.out.println("   Результат: '" + numberStr + "'");

        System.out.println("   Перетворення double в String                  double price = 19.99;");
        double price = 19.99;
        System.out.println("                                                 String priceStr = String.valueOf(price);");
        String priceStr = String.valueOf(price);
        System.out.println("   Результат: '" + priceStr + "'");
    }

    /**
     * Основи String Pool
     */
    private static void demonstrateStringPoolBasics() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println(" ".repeat(15) + "🏊 Основи String Pool");
        System.out.println("-".repeat(70));

        System.out.println("\n1️⃣ Literals зберігаються в Pool:");
        System.out.println("   Перший literal                                String str1 = \"Java\";");
        String str1 = "Java";
        System.out.println("   Другий такий самий literal                    String str2 = \"Java\";");
        String str2 = "Java";
        System.out.println("   Третій такий самий literal                    String str3 = \"Java\";");
        String str3 = "Java";
        System.out.println("   Чи посилаються на той самий об'єкт? " + (str1 == str2) + " (ТАК, з Pool)");
        System.out.println("   Перевірка str2 == str3: " + (str2 == str3) + " (ТАК, з Pool)");

        System.out.println("\n2️⃣ new String() створює новий об'єкт:");
        System.out.println("   Через конструктор                             String newStr = new String(\"Java\");");
        String newStr = new String("Java");
        System.out.println("   Порівняння з Pool об'єктом: " + (str1 == newStr) + " (НІ, різні об'єкти)");
        System.out.println("   Але вміст однаковий: " + str1.equals(newStr) + " (ТАК, вміст ідентичний)");

        System.out.println("\n3️⃣ Compile-time константи теж в Pool:");
        System.out.println("   Compile-time concatenation                    String combined = \"Ja\" + \"va\";");
        String combined = "Ja" + "va";
        System.out.println("   Порівняння з Pool об'єктом: " + (str1 == combined) + " (ТАК, оптимізація компілятора)");

        System.out.println("\n💡 Практичні висновки:");
        System.out.println("   ✅ Використовуйте String literals для звичайних рядків");
        System.out.println("   ✅ new String() тільки коли потрібен окремий об'єкт");
        System.out.println("   ✅ String.valueOf() для конвертації з інших типів");
        System.out.println("   ✅ StringBuilder для динамічного створення");
        System.out.println("   ⚠️  Пам'ятайте про String Pool при порівнянні через ==");
    }
}