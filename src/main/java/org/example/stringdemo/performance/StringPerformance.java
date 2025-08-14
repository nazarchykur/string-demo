package org.example.stringdemo.performance;

import java.util.Arrays;
import java.util.stream.IntStream;

public class StringPerformance {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("⚡ ДЕМОНСТРАЦІЯ: String Performance Optimization");
        System.out.println("=".repeat(60));

        demonstrateSimpleConcatenation();
        demonstrateLoopConcatenation();
        demonstrateStringBuilderOptimization();
        demonstrateRealWorldScenario();
    }

    /**
     * Проста конкатенація - коли компілятор оптимізує
     */
    private static void demonstrateSimpleConcatenation() {
        System.out.println("\n🔧 Проста конкатенація (компілятор оптимізує):");

        // Компілятор автоматично використає StringBuilder
        String name = "John";
        int age = 25;
        String result = "Name: " + name + ", Age: " + age;

        System.out.println("✅ Результат: " + result);
        System.out.println("💡 Компілятор автоматично перетворює на StringBuilder");
    }

    /**
     * Конкатенація в циклі - головна проблема
     */
    private static void demonstrateLoopConcatenation() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("🔄 Конкатенація в циклі:");
        System.out.println("-".repeat(60));

        String[] words = {"Java", "Spring", "Boot", "Performance", "Optimization"};

        // ❌ Неефективний підхід
        long start = System.nanoTime();
        String inefficient = "";
        for (String word : words) {
            inefficient += word + " ";  // Створює новий String на кожній ітерації!
        }
        long inefficientTime = System.nanoTime() - start;

        // ✅ Ефективний підхід
        start = System.nanoTime();
        StringBuilder efficient = new StringBuilder();
        for (String word : words) {
            efficient.append(word).append(" ");
        }
        String efficientResult = efficient.toString();
        long efficientTime = System.nanoTime() - start;

        System.out.println("❌ Неефективно з використанням String на кожній ітерації: " + inefficient.trim());
        System.out.println("⏱️  Час: " + inefficientTime + " ns");
        System.out.println();
        System.out.println("✅ Ефективно з використанням StringBuilder: " + efficientResult.trim());
        System.out.println("⏱️  Час: " + efficientTime + " ns");

        if (inefficientTime > efficientTime) {
            double ratio = (double) inefficientTime / efficientTime;
            System.out.println("🚀 StringBuilder швидший у " + String.format("%.1f", ratio) + " разів на такому простому прикладі!");
        }
    }

    /**
     * Оптимізація StringBuilder capacity
     */
    private static void demonstrateStringBuilderOptimization() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("📐 StringBuilder capacity оптимізація:");
        System.out.println("-".repeat(60));

        String[] longWordsPart = {"Programming", "Development", "Architecture", "Performance", "Optimization"};
        String[] longWords = IntStream.range(0, 1000)
                .mapToObj(i -> longWordsPart[i % longWordsPart.length])
                .toArray(String[]::new);

        // Default capacity (16)
        long start = System.nanoTime();
        StringBuilder defaultSb = new StringBuilder();
        for (String word : longWords) {
            defaultSb.append(word).append(" ");
        }
        String defaultResult = defaultSb.toString();
        long defaultTime = System.nanoTime() - start;

        // Pre-calculated capacity
        int sumAllWords = Arrays.stream(longWords)
                .mapToInt(String::length)
                .sum();
        int estimatedLength = sumAllWords + longWords.length;

        start = System.nanoTime();
        StringBuilder optimizedSb = new StringBuilder(estimatedLength);
        for (String word : longWords) {
            optimizedSb.append(word).append(" ");
        }
        String optimizedResult = optimizedSb.toString();
        long optimizedTime = System.nanoTime() - start;

        System.out.println("📏 Default capacity: " + defaultResult.trim());
        System.out.println("⏱️  Час: " + defaultTime + " ns");
        System.out.println();
        System.out.println("🎯 Optimized capacity: " + optimizedResult.trim());
        System.out.println("⏱️  Час: " + optimizedTime + " ns");

        if (defaultTime > optimizedTime) {
            double improvement = (double) defaultTime / optimizedTime;
            System.out.println("📈 Покращення: " + String.format("%.1f", improvement) + "x");
        }
    }

    /**
     * Реальний сценарій - форматування великого JSON
     */
    private static void demonstrateRealWorldScenario() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("🌍 Реальний сценарій - JSON formatting:");
        System.out.println("-".repeat(60));

        // Дані для тестування
        String[] users = {"John", "Jane", "Bob", "Alice", "Charlie"};
        int[] ages = {25, 30, 35, 28, 32};

        // ❌ String concatenation approach
        long start = System.nanoTime();
        String jsonInefficient = "[";
        for (int i = 0; i < users.length; i++) {
            jsonInefficient += "{\"name\":\"" + users[i] + "\",\"age\":" + ages[i] + "}";
            if (i < users.length - 1) jsonInefficient += ",";
        }
        jsonInefficient += "]";
        long inefficientTime = System.nanoTime() - start;

        // ✅ StringBuilder approach
        start = System.nanoTime();
        StringBuilder jsonBuilder = new StringBuilder("[");
        for (int i = 0; i < users.length; i++) {
            jsonBuilder.append("{\"name\":\"")
                    .append(users[i])
                    .append("\",\"age\":")
                    .append(ages[i])
                    .append("}");
            if (i < users.length - 1) jsonBuilder.append(",");
        }
        jsonBuilder.append("]");
        String jsonEfficient = jsonBuilder.toString();
        long efficientTime = System.nanoTime() - start;

        // ✅ Modern Stream approach
        start = System.nanoTime();
        String jsonStream = java.util.stream.IntStream.range(0, users.length)
                .mapToObj(i -> "{\"name\":\"" + users[i] + "\",\"age\":" + ages[i] + "}")
                .collect(java.util.stream.Collectors.joining(",", "[", "]"));
        long streamTime = System.nanoTime() - start;

        System.out.println("📊 Результати:");
        System.out.println("❌ String +=: " + inefficientTime + " ns");
        System.out.println("✅ StringBuilder: " + efficientTime + " ns");
        System.out.println("🌊 Stream API: " + streamTime + " ns");

        System.out.println("\n📄 JSON результат:");
        System.out.println(jsonEfficient);

        System.out.println("\n💡 Висновки:");
        System.out.println("   • Уникайте += в циклах");
        System.out.println("   • Використовуйте StringBuilder для динамічного створення");
        System.out.println("   • Pre-calculate capacity коли можливо");
        System.out.println("   • Stream API для функціонального підходу");
    }
}
