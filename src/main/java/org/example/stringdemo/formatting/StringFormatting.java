package org.example.stringdemo.formatting;

public class StringFormatting {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("📝 ДЕМОНСТРАЦІЯ: String Formatting підходи");
        System.out.println("=".repeat(60));

        demonstrateSimpleConcatenation();
        demonstrateStringBuilder();
        demonstrateStringFormatter();
        demonstrateTextBlocks();
        demonstrateStringTemplates();
        demonstrateMessageFormat();
        showBestPractices();
    }

    /**
     * 1. Простий + operator - для простих випадків
     */
    private static void demonstrateSimpleConcatenation() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("1️⃣ Простий + operator (для простих випадків):");
        System.out.println("-".repeat(60));

        String name = "John";
        int age = 25;
        double salary = 50000.75;

        // ✅ Простий випадок - OK
        String simple = "Hello, " + name + "!";
        System.out.println("✅ Простий: " + simple);

        // ⚠️ Складніший - стає незручним
        String complex = "Employee " + name + " (age: " + age + ") earns $" + salary + " per year";
        System.out.println("⚠️ Складний: " + complex);

        System.out.println("💡 Використовуйте: тільки для 2-3 простих конкатенацій");
    }

    /**
     * 2. StringBuilder - для динамічного створення
     */
    private static void demonstrateStringBuilder() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("2️⃣ StringBuilder (для динамічного створення):");
        System.out.println("-".repeat(60));

        // Простий приклад
        StringBuilder sb = new StringBuilder();
        sb.append("User: ")
                .append("Alice")
                .append(", Status: ")
                .append("Active");
        System.out.println("✅ Простий: " + sb.toString());

        // Складніший - побудова HTML
        StringBuilder html = new StringBuilder();
        String[] users = {"John", "Jane", "Bob"};
        String[] roles = {"Admin", "User", "Guest"};

        html.append("<table>\n");
        for (int i = 0; i < users.length; i++) {
            html.append("  <tr>")
                    .append("<td>").append(users[i]).append("</td>")
                    .append("<td>").append(roles[i]).append("</td>")
                    .append("</tr>\n");
        }
        html.append("</table>");

        System.out.println("🏗️ HTML таблиця:");
        System.out.println(html.toString());

        System.out.println("💡 Використовуйте: для циклів, умовного додавання, великих рядків");
    }

    /**
     * 3. String.format() - для шаблонів з параметрами
     */
    private static void demonstrateStringFormatter() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("3️⃣ String.format() (для шаблонів з параметрами):");
        System.out.println("-".repeat(60));

        String name = "Alice";
        int age = 30;
        double balance = 1234.56;

        // Простий приклад
        String formatted = String.format("Hello %s, you are %d years old", name, age);
        System.out.println("✅ Простий: " + formatted);

        // Складніший з форматуванням
        String report = String.format(
                "Account Report:\n" +
                        "  Name: %-15s\n" +
                        "  Age: %3d years\n" +
                        "  Balance: $%,.2f\n" +
                        "  Status: %s",
                name, age, balance, balance > 1000 ? "Premium" : "Standard"
        );
        System.out.println("📊 Звіт:");
        System.out.println(report);

        System.out.println("💡 Використовуйте: для форматування чисел, дат, вирівнювання");
    }

    /**
     * 4. Text Blocks (Java 15+) - для багаторядкових шаблонів
     */
    private static void demonstrateTextBlocks() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("4️⃣ Text Blocks (для багаторядкових шаблонів):");
        System.out.println("-".repeat(60));

        String name = "John";
        String email = "john@example.com";
        String product = "Java Course";
        double price = 99.99;

        // Простий приклад
        String simpleJson = """
                {
                    "name": "%s",
                    "email": "%s"
                }
                """.formatted(name, email);
        System.out.println("✅ JSON:");
        System.out.println(simpleJson);

        // Складніший - email template
        String emailTemplate = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Order Confirmation</title>
                </head>
                <body>
                    <h1>Thank you, %s!</h1>
                    <p>Your order has been confirmed:</p>
                    <div style="border: 1px solid #ccc; padding: 10px;">
                        <strong>Product:</strong> %s<br>
                        <strong>Price:</strong> $%.2f<br>
                        <strong>Email:</strong> %s
                    </div>
                    <p>Best regards,<br>Your Store Team</p>
                </body>
                </html>
                """.formatted(name, product, price, email);

        System.out.println("📧 Email template:");
        System.out.println(emailTemplate);

        System.out.println("💡 Використовуйте: для HTML, JSON, SQL, багаторядкових шаблонів");
    }

    /**
     * 5. String Templates (Java 21 Preview) - найсучасніший підхід
     */
    private static void demonstrateStringTemplates() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("\n5️⃣ String Templates (Java 21 Preview) - найсучасніший:");
        System.out.println("-".repeat(60));

        String name = "Alice";
        int age = 28;
        double score = 95.7;

        // Примітка: String Templates поки в preview, тому показую синтаксис
        System.out.println("🚀 Синтаксис (preview feature):");
        System.out.println("STR.\"Hello, \\{name}! Your score is \\{score}%\"");

        // Еквівалент через format
        String equivalent = "Hello, %s! Your score is %.1f%%".formatted(name, score);
        System.out.println("📝 Еквівалент: " + equivalent);

        // Складніший приклад
        System.out.println("\n🏗️ Складний template (синтаксис):");
        System.out.println("""
                STR."
                User Report:
                  Name: \\{name.toUpperCase()}
                  Age: \\{age} (\\{age >= 18 ? "Adult" : "Minor"})
                  Grade: \\{score >= 90 ? "A" : score >= 80 ? "B" : "C"}
                "
                """);

        // Еквівалент
        String complexReport = """
                User Report:
                  Name: %s
                  Age: %d (%s)
                  Grade: %s
                """.formatted(
                name.toUpperCase(),
                age,
                age >= 18 ? "Adult" : "Minor",
                score >= 90 ? "A" : score >= 80 ? "B" : "C"
        );
        System.out.println("📋 Результат:");
        System.out.println(complexReport);

        System.out.println("💡 Використовуйте: коли стане stable (безпечність + швидкість)");
    }

    /**
     * 6. MessageFormat - для інтернаціоналізації
     */
    private static void demonstrateMessageFormat() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println(" MessageFormat (для інтернаціоналізації):");
        System.out.println("-".repeat(60));

        String customerName = "John";
        int itemCount = 3;
        double totalPrice = 157.50;
        java.util.Date orderDate = new java.util.Date();

        // Простий приклад
        String pattern = "Hello {0}, you have {1} items in your cart.";
        String message = java.text.MessageFormat.format(pattern, customerName, itemCount);
        System.out.println("✅ Простий: " + message);

        // Складніший з форматуванням
        String complexPattern = """
                Order Summary for {0}:
                Date: {1,date,short}
                Items: {2,number,integer}
                Total: {3,number,currency}
                Status: {4}
                """;

        String orderSummary = java.text.MessageFormat.format(
                complexPattern,
                customerName,
                orderDate,
                itemCount,
                totalPrice,
                totalPrice > 100 ? "Premium Order" : "Standard Order"
        );

        System.out.println("🌍 Локалізований звіт:");
        System.out.println(orderSummary);

        System.out.println("💡 Використовуйте: для багатомовних додатків");
    }

    /**
     * Рекомендації коли що використовувати
     */
    private static void showBestPractices() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("💡 РЕКОМЕНДАЦІЇ: Коли що використовувати");
        System.out.println("=".repeat(60));

        System.out.println("""
                
                📋 Вибір підходу:
                
                🔸 + operator          → 2-3 прості конкатенації
                                        "Hello " + name + "!"
                
                🔸 StringBuilder       → Цикли, умовне додавання, великі рядки
                                        Динамічна побудова HTML/XML
                
                🔸 String.format()     → Форматування чисел, дат, вирівнювання
                                        Шаблони з параметрами
                
                🔸 Text Blocks         → HTML, JSON, SQL запити
                                        Багаторядкові шаблони
                
                🔸 String Templates    → Майбутнє (Java 21+)
                                        Type-safe, швидкі шаблони
                
                🔸 MessageFormat       → Інтернаціоналізація (i18n)
                                        Багатомовні додатки
                
                ⚡ Performance рейтинг (швидкість):
                1. StringBuilder (найшвидший для багатьох операцій)
                2. String Templates (коли стане stable)
                3. + operator (для простих випадків)
                4. String.format()
                5. Text Blocks .formatted()
                6. MessageFormat (найповільніший, але найгнучкіший)
                """);
    }
}
