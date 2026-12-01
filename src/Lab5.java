import java.io.*;
import java.util.*;

class Detail implements Comparable<Detail> {
    private final String name;
    private final String material;
    private final double weight;

    public Detail() {
        this.name = "Невідома деталь";
        this.material = "Сталь";
        this.weight = 0.1;
    }

    public Detail(String name, String material, double weight) {
        this.name = name;
        this.material = material;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public String getMaterial() {
        return material;
    }

    public double getWeight() {
        return weight;
    }

    public String formatRecord() {
        return "Деталь: назва = '" + name + "', матеріал = '" + material + "', маса = " + weight + " кг";
    }

    public void Show() {
        System.out.println(formatRecord());
    }

    @Override
    public int compareTo(Detail other) {
        int cmp = Double.compare(this.weight, other.weight);
        if (cmp != 0) {
            return cmp;
        }
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return formatRecord();
    }
}

class Unit extends Detail {
    private final int detailsCount;
    private final String connectionType;

    public Unit() {
        super();
        this.detailsCount = 2;
        this.connectionType = "Різьбове";
    }

    public Unit(String name, String material, double weight, int detailsCount, String connectionType) {
        super(name, material, weight);
        this.detailsCount = detailsCount;
        this.connectionType = connectionType;
    }

    public int getDetailsCount() {
        return detailsCount;
    }

    public String getConnectionType() {
        return connectionType;
    }

    @Override
    public String formatRecord() {
        return "Вузол: назва = '" + getName() + "', матеріал = '" + getMaterial()
                + "', маса = " + getWeight() + " кг, кількість деталей = " + detailsCount
                + ", тип з'єднання = '" + connectionType + "'";
    }

    @Override
    public void Show() {
        System.out.println(formatRecord());
    }
}

class Mechanism extends Unit {
    private final String driveType;
    private final double power;

    public Mechanism() {
        super();
        this.driveType = "Механічний";
        this.power = 1.5;
    }

    public Mechanism(String name, String material, double weight, int detailsCount,
                     String connectionType, String driveType, double power) {
        super(name, material, weight, detailsCount, connectionType);
        this.driveType = driveType;
        this.power = power;
    }

    public String getDriveType() {
        return driveType;
    }

    public double getPower() {
        return power;
    }

    @Override
    public String formatRecord() {
        return "Механізм: назва = '" + getName() + "', матеріал = '" + getMaterial()
                + "', маса = " + getWeight() + " кг, привід = '" + driveType
                + "', потужність = " + power + " кВт";
    }

    @Override
    public void Show() {
        System.out.println(formatRecord());
    }
}

class Product extends Mechanism {
    private final String serialNumber;
    private final String purpose;

    public Product() {
        super();
        this.serialNumber = "SN-0001";
        this.purpose = "Промислове використання";
    }

    public Product(String name, String material, double weight, int detailsCount,
                   String connectionType, String driveType, double power,
                   String serialNumber, String purpose) {
        super(name, material, weight, detailsCount, connectionType, driveType, power);
        this.serialNumber = serialNumber;
        this.purpose = purpose;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getPurpose() {
        return purpose;
    }

    @Override
    public String formatRecord() {
        return "Виріб: назва = '" + getName() + "', серійний № = '" + serialNumber
                + "', призначення = '" + purpose + "', маса = " + getWeight()
                + " кг, основний матеріал = '" + getMaterial() + "'";
    }

    @Override
    public void Show() {
        System.out.println(formatRecord());
    }
}

class DetailByNameComparator implements Comparator<Detail> {
    @Override
    public int compare(Detail a, Detail b) {
        int byName = a.getName().compareToIgnoreCase(b.getName());
        if (byName != 0) {
            return byName;
        }
        return Double.compare(a.getWeight(), b.getWeight());
    }
}

public class Lab5 {
    private static final String UNITS_FILE = "units.txt";
    private static final String MECHANISMS_FILE = "mechanisms.txt";
    private static final String PRODUCTS_FILE = "products.txt";
    private static final String SORTED_OUTPUT_FILE = "lab5_sorted_records.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n Лабораторна робота №5 (Колекції)");
            System.out.println("1 — Завдання 1 (колекції ArrayList, Comparable, Comparator, файли)");
            System.out.println("2 — Завдання 2, варіант 2 (цифри числа у Stack у зворотному порядку)");
            System.out.println("0 — Вихід");
            System.out.print("Оберіть пункт: ");

            String choice = scanner.nextLine().trim();
            if ("1".equals(choice)) {
                runTask1(scanner);
            } else if ("2".equals(choice)) {
                runTask2Variant2(scanner);
            } else if ("0".equals(choice)) {
                System.out.println("Роботу завершено.");
                break;
            } else {
                System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static void ensureSampleFilesExist() throws IOException {
        File uFile = new File(UNITS_FILE);
        if (!uFile.exists()) {
            try (PrintWriter out = new PrintWriter(new FileWriter(uFile))) {
                out.println("Підшипниковий вузол;Сталь;2.4;6;Пресове");
                out.println("Муфтовий вузол;Латунь;1.1;4;Різьбове");
            }
        }

        File mFile = new File(MECHANISMS_FILE);
        if (!mFile.exists()) {
            try (PrintWriter out = new PrintWriter(new FileWriter(mFile))) {
                out.println("Редуктор;Чавун;18.5;24;Болтове;Електричний;3.2");
                out.println("Важільний привід;Сталь;5.6;12;Шарнірне;Механічний;1.1");
            }
        }

        File pFile = new File(PRODUCTS_FILE);
        if (!pFile.exists()) {
            try (PrintWriter out = new PrintWriter(new FileWriter(pFile))) {
                out.println("Токарний верстат;Сталь/Чавун;420.0;350;Зварно-болтове;Електричний;7.5;TV-2026-04;Обробка металів");
                out.println("Прес гідравлічний;Сталь;680.0;210;Зварне;Гідравлічний;11.0;PR-2026-09;Штампування");
            }
        }
    }

    private static ArrayList<Unit> readUnitsFromFile(String fileName) throws IOException {
        ArrayList<Unit> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length >= 5) {
                    String name = parts[0].trim();
                    String material = parts[1].trim();
                    double weight = Double.parseDouble(parts[2].trim().replace(',', '.'));
                    int count = Integer.parseInt(parts[3].trim());
                    String conn = parts[4].trim();
                    list.add(new Unit(name, material, weight, count, conn));
                }
            }
        }
        return list;
    }

    private static ArrayList<Mechanism> readMechanismsFromFile(String fileName) throws IOException {
        ArrayList<Mechanism> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length >= 7) {
                    String name = parts[0].trim();
                    String material = parts[1].trim();
                    double weight = Double.parseDouble(parts[2].trim().replace(',', '.'));
                    int count = Integer.parseInt(parts[3].trim());
                    String conn = parts[4].trim();
                    String drive = parts[5].trim();
                    double power = Double.parseDouble(parts[6].trim().replace(',', '.'));
                    list.add(new Mechanism(name, material, weight, count, conn, drive, power));
                }
            }
        }
        return list;
    }

    private static ArrayList<Product> readProductsFromFile(String fileName) throws IOException {
        ArrayList<Product> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length >= 9) {
                    String name = parts[0].trim();
                    String material = parts[1].trim();
                    double weight = Double.parseDouble(parts[2].trim().replace(',', '.'));
                    int count = Integer.parseInt(parts[3].trim());
                    String conn = parts[4].trim();
                    String drive = parts[5].trim();
                    double power = Double.parseDouble(parts[6].trim().replace(',', '.'));
                    String serial = parts[7].trim();
                    String purpose = parts[8].trim();
                    list.add(new Product(name, material, weight, count, conn, drive, power, serial, purpose));
                }
            }
        }
        return list;
    }

    private static <T extends Detail> void printCollection(String title, List<T> list) {
        System.out.println("\n--- " + title + " ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.print((i + 1) + ". ");
            list.get(i).Show();
        }
    }

    private static Unit inputUnit(Scanner scanner) {
        System.out.println("\nВведіть новий запис для Unit (Вузол):");
        System.out.print("Назва: ");
        String name = scanner.nextLine().trim();
        System.out.print("Матеріал: ");
        String material = scanner.nextLine().trim();
        System.out.print("Маса (кг): ");
        double weight = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        System.out.print("Кількість деталей: ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Тип з'єднання: ");
        String conn = scanner.nextLine().trim();
        return new Unit(name, material, weight, count, conn);
    }

    private static Mechanism inputMechanism(Scanner scanner) {
        System.out.println("\nВведіть новий запис для Mechanism (Механізм):");
        System.out.print("Назва: ");
        String name = scanner.nextLine().trim();
        System.out.print("Матеріал: ");
        String material = scanner.nextLine().trim();
        System.out.print("Маса (кг): ");
        double weight = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        System.out.print("Кількість деталей: ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Тип з'єднання: ");
        String conn = scanner.nextLine().trim();
        System.out.print("Тип приводу: ");
        String drive = scanner.nextLine().trim();
        System.out.print("Потужність (кВт): ");
        double power = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        return new Mechanism(name, material, weight, count, conn, drive, power);
    }

    private static Product inputProduct(Scanner scanner) {
        System.out.println("\nВведіть новий запис для Product (Виріб):");
        System.out.print("Назва: ");
        String name = scanner.nextLine().trim();
        System.out.print("Матеріал: ");
        String material = scanner.nextLine().trim();
        System.out.print("Маса (кг): ");
        double weight = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        System.out.print("Кількість деталей: ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Тип з'єднання: ");
        String conn = scanner.nextLine().trim();
        System.out.print("Тип приводу: ");
        String drive = scanner.nextLine().trim();
        System.out.print("Потужність (кВт): ");
        double power = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        System.out.print("Серійний номер: ");
        String serial = scanner.nextLine().trim();
        System.out.print("Призначення: ");
        String purpose = scanner.nextLine().trim();
        return new Product(name, material, weight, count, conn, drive, power, serial, purpose);
    }

    private static void runTask1(Scanner scanner) {
        try {
            ensureSampleFilesExist();

            ArrayList<Unit> units = readUnitsFromFile(UNITS_FILE);
            ArrayList<Mechanism> mechanisms = readMechanismsFromFile(MECHANISMS_FILE);
            ArrayList<Product> products = readProductsFromFile(PRODUCTS_FILE);

            printCollection("Прочитані записи Unit з файлу " + UNITS_FILE, units);
            printCollection("Прочитані записи Mechanism з файлу " + MECHANISMS_FILE, mechanisms);
            printCollection("Прочитані записи Product з файлу " + PRODUCTS_FILE, products);

            Collections.sort(units);
            Collections.sort(mechanisms);
            Collections.sort(products);

            printCollection("Відсортовані Unit (Comparable — за масою)", units);
            printCollection("Відсортовані Mechanism (Comparable — за масою)", mechanisms);
            printCollection("Відсортовані Product (Comparable — за масою)", products);

            units.add(inputUnit(scanner));
            mechanisms.add(inputMechanism(scanner));
            products.add(inputProduct(scanner));

            Collections.sort(units);
            Collections.sort(mechanisms);
            Collections.sort(products);

            printCollection("Після додавання та повторного сортування: Unit", units);
            printCollection("Після додавання та повторного сортування: Mechanism", mechanisms);
            printCollection("Після додавання та повторного сортування: Product", products);

            ArrayList<Detail> allDetails = new ArrayList<>();
            allDetails.addAll(units);
            allDetails.addAll(mechanisms);
            allDetails.addAll(products);

            Collections.sort(allDetails, new DetailByNameComparator());
            printCollection("Загальний список Detail, відсортований через Comparator (за назвою)", allDetails);

            try (PrintWriter out = new PrintWriter(new FileWriter(SORTED_OUTPUT_FILE))) {
                for (Detail item : allDetails) {
                    out.println(item.formatRecord());
                }
            }
            System.out.println("\nВідсортований список записано у файл: " + SORTED_OUTPUT_FILE);

        } catch (IOException ex) {
            System.out.println("Помилка роботи з файлом: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            System.out.println("Помилка формату числа під час введення: " + ex.getMessage());
        }
    }

    private static void runTask2Variant2(Scanner scanner) {
        System.out.print("\nВведіть ціле число: ");
        String raw = scanner.nextLine().trim();

        String sign = "";
        String digitsPart = raw;
        if (raw.startsWith("-") || raw.startsWith("+")) {
            sign = raw.startsWith("-") ? "-" : "";
            digitsPart = raw.substring(1);
        }

        if (digitsPart.isEmpty() || !digitsPart.matches("\\d+")) {
            System.out.println("Помилка: введено некоректне ціле число.");
            return;
        }

        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < digitsPart.length(); i++) {
            stack.push(digitsPart.charAt(i));
        }

        StringBuilder reversed = new StringBuilder(sign);
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println("Число у зворотному порядку цифр: " + reversed);
    }
}