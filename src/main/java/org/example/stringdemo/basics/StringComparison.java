package org.example.stringdemo.basics;

public class StringComparison {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println(" ".repeat(6) + "🔤 ДЕМОНСТРАЦІЯ: Порівняння String об'єктів");
        System.out.println("=".repeat(60));

        demonstrateEquality();
        demonstrateStringPoolBehavior();
        demonstrateRuntimeVsCompileTime();
    }

    /**
     * Reference equality vs Object equality
     */
    private static void demonstrateEquality() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println(" ".repeat(6) + "⚖️ Reference Equality (==) vs Object Equality (equals)");
        System.out.println("-".repeat(60));

        String literal1 = "test 1";                             // pool
        String literal2 = "test 1";                             // pool (same object)
        String constructor1 = new String("test 1");     // heap (new object)
        String constructor2 = new String("test 1");     // heap (another new object)
        String compiled = "test " + "1";                        // compile-time → pool

        // ✅ Правильний runtime concatenation (створює нові об'єкти)
        String part1 = "test ";
        String part2 = "1";
        String runtime1 = part1 + part2;               // runtime → heap (new object)
        String runtime2 = part1 + part2;               // runtime → heap (another new object)

        System.out.println("\n📝 Як створювалися рядки:");
        System.out.println("literal1 = \"test 1\"                    // → String Pool");
        System.out.println("literal2 = \"test 1\"                    // → String Pool (same object)");
        System.out.println("constructor1 = new String(\"test 1\")    // → Heap (new object)");
        System.out.println("constructor2 = new String(\"test 1\")    // → Heap (another new object)");
        System.out.println("compiled = \"test \" + \"1\"               // → Compile-time → Pool");
        System.out.println("String part1 = \"test \"; part2 = \"1\";");
        System.out.println("runtime1 = part1 + part2                // → Runtime → Heap (new object)");
        System.out.println("runtime2 = part1 + part2                // → Runtime → Heap (another new object)");

        System.out.println("\n🔍 Reference equality (== порівнює посилання):");
        System.out.println("Pool: той самий об'єкт -> literal1 == literal2: " + (literal1 == literal2));
        System.out.println("Heap: різні об'єкти -> constructor1 == constructor2: " + (constructor1 == constructor2));
        System.out.println("Pool vs Heap: різні об'єкти -> literal1 == constructor1: " + (literal1 == constructor1));
        System.out.println("Pool: той самий об'єкт (compile-time optimization) -> literal1 == compiled: " + (literal1 == compiled));
        System.out.println("Pool vs Heap: різні об'єкти -> literal1 == runtime1: " + (literal1 == runtime1));
        System.out.println("Heap: різні об'єкти при кожному runtime concatenation -> runtime1 == runtime2: " + (runtime1 == runtime2));

        System.out.println("\n✅ Object equality (.equals() порівнює вміст):");
        System.out.println("Вміст однаковий -> literal1.equals(constructor1): " + literal1.equals(constructor1));
        System.out.println("Вміст однаковий -> literal1.equals(runtime1): " + literal1.equals(runtime1));
        System.out.println("Вміст однаковий -> constructor1.equals(constructor2): " + constructor1.equals(constructor2));
        System.out.println("Вміст однаковий -> runtime1.equals(runtime2): " + runtime1.equals(runtime2));

        System.out.println("\n💡 Ключові правила:");
        System.out.println("   ✅ Використовуйте .equals() для порівняння ВМІСТУ рядків");
        System.out.println("   ⚠️  == порівнює ПОСИЛАННЯ на об'єкти (рідко потрібно)");
        System.out.println("   🏊 String Pool економить пам'ять для literals та compile-time constants");
        System.out.println("   🔄 Runtime concatenation завжди створює нові об'єкти");
    }

    /**
     * Детальна демонстрація String Pool поведінки
     */
    private static void demonstrateStringPoolBehavior() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println(" ".repeat(6) + "🏊 String Pool поведінка");
        System.out.println("-".repeat(60));

        // Literals автоматично в pool
        String s1 = "Java";
        String s2 = "Java";
        String s3 = "Java";

        System.out.println("\n📍 String literals (автоматично в Pool):");
        System.out.println("String s1 = \"Java\";");
        System.out.println("String s2 = \"Java\";");
        System.out.println("String s3 = \"Java\";");
        System.out.println("Pool: використовується той самий об'єкт -> s1 == s2: " + (s1 == s2));
        System.out.println("Pool: всі посилаються на один об'єкт -> s2 == s3: " + (s2 == s3));
        System.out.println("System.identityHashCode(s1): " + System.identityHashCode(s1));
        System.out.println("System.identityHashCode(s2): " + System.identityHashCode(s2));
        System.out.println("System.identityHashCode(s3): " + System.identityHashCode(s3));
        System.out.println("s1.hashCode() == s2.hashCode() == s3.hashCode(): " + s1.hashCode() + " == " + s2.hashCode() + " == " + s3.hashCode());

        // Manual interning
        String dynamic = new StringBuilder("Ja").append("va").toString();
        String interned = dynamic.intern();

        System.out.println("\n🔄 Manual interning:");
        System.out.println("String dynamic = new StringBuilder(\"Ja\").append(\"va\").toString();");
        System.out.println("String interned = dynamic.intern();");
        System.out.println("Різні об'єкти -> dynamic == s1: " + (dynamic == s1));
        System.out.println("intern() повертає об'єкт з Pool -> interned == s1: " + (interned == s1));
        System.out.println("Вміст однаковий -> dynamic.equals(s1): " + dynamic.equals(s1));
    }

    /**
     * Compile-time vs Runtime concatenation
     */
    private static void demonstrateRuntimeVsCompileTime() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println(" ".repeat(6) + "⏰ Compile-time vs Runtime Concatenation");
        System.out.println("-".repeat(60));

        // Compile-time concatenation (optimized to pool)
        String compileTime1 = "Hello" + " " + "World";
        String compileTime2 = "Hello World";

        System.out.println("\n🔧 Compile-time concatenation (оптимізується в Pool):");
        System.out.println("String compileTime1 = \"Hello\" + \" \" + \"World\";  // Компілятор → \"Hello World\"");
        System.out.println("String compileTime2 = \"Hello World\";");
        System.out.println("compileTime1 == compileTime2: " + (compileTime1 == compileTime2) +
                " ← Компілятор оптимізує в один об'єкт");

        // Runtime concatenation (creates new objects)
        String hello = "Hello";
        String space = " ";
        String world = "World";
        String runtime1 = hello + space + world;
        String runtime2 = hello + space + world;

        System.out.println("\n⚡ Runtime concatenation (створює нові об'єкти):");
        System.out.println("String hello = \"Hello\"; space = \" \"; world = \"World\";");
        System.out.println("String runtime1 = hello + space + world;");
        System.out.println("String runtime2 = hello + space + world;");
        System.out.println("runtime1 == runtime2: " + (runtime1 == runtime2) +
                " ← Кожна операція створює новий об'єкт");
        System.out.println("runtime1.equals(runtime2): " + runtime1.equals(runtime2) +
                " ← Вміст однаковий");
        System.out.println("runtime1 == compileTime1: " + (runtime1 == compileTime1) +
                " ← Runtime vs Pool об'єкти");

        // StringBuilder приклад
        StringBuilder sb1 = new StringBuilder("Hello").append(" ").append("World");
        StringBuilder sb2 = new StringBuilder("Hello").append(" ").append("World");
        String fromSb1 = sb1.toString();
        String fromSb2 = sb2.toString();

        System.out.println("\n🔨 StringBuilder.toString() (завжди створює нові об'єкти):");
        System.out.println("String fromSb1 = new StringBuilder(\"Hello\").append(\" \").append(\"World\").toString();");
        System.out.println("String fromSb2 = new StringBuilder(\"Hello\").append(\" \").append(\"World\").toString();");
        System.out.println("fromSb1 == fromSb2: " + (fromSb1 == fromSb2) +
                " ← toString() завжди створює новий об'єкт");
        System.out.println("fromSb1.equals(fromSb2): " + fromSb1.equals(fromSb2) +
                " ← Вміст однаковий");

        System.out.println("\n📚 Підсумок String Pool правил:");
        System.out.println("   🏊 В Pool потрапляють:");
        System.out.println("      • String literals: \"Hello\"");
        System.out.println("      • Compile-time constants: \"Hel\" + \"lo\"");
        System.out.println("      • Результат String.intern()");
        System.out.println("   🆕 Нові об'єкти створюють:");
        System.out.println("      • new String(...)");
        System.out.println("      • Runtime concatenation: variable1 + variable2");
        System.out.println("      • StringBuilder.toString()");
        System.out.println("      • String методи: substring(), replace(), etc.");
    }
}
