import java.util.*;

public class Main {

    // ==================== ЗАДАНИЕ 1: COLLECTIONS ====================
    public static void task1() {
        System.out.println("========== ЗАДАНИЕ 1: COLLECTIONS ==========");

        // a) Создайте массив из N случайных чисел от 0 до 100
        int N = 15;
        int[] array = new int[N];
        Random random = new Random();

        System.out.println("\na) Исходный массив:");
        for (int i = 0; i < N; i++) {
            array[i] = random.nextInt(101);
            System.out.print(array[i] + " ");
        }
        System.out.println();

        // b) На основе массива создайте список List
        List<Integer> list = new ArrayList<>();
        for (int num : array) {
            list.add(num);
        }
        System.out.println("\nb) Список из массива: " + list);

        // c) Отсортируйте список по возрастанию
        List<Integer> ascending = new ArrayList<>(list);
        Collections.sort(ascending);
        System.out.println("\nc) Отсортировано по возрастанию: " + ascending);

        // d) Отсортируйте список в обратном порядке
        List<Integer> descending = new ArrayList<>(list);
        Collections.sort(descending, Collections.reverseOrder());
        System.out.println("\nd) Отсортировано по убыванию: " + descending);

        // e) Перемешайте список
        List<Integer> shuffled = new ArrayList<>(list);
        Collections.shuffle(shuffled);
        System.out.println("\ne) Перемешанный список: " + shuffled);

        // f) Выполните циклический сдвиг на 1 элемент
        List<Integer> shifted = new ArrayList<>(list);
        Collections.rotate(shifted, 1);
        System.out.println("\nf) Сдвинутый на 1 элемент: " + shifted);

        // g) Оставьте в списке только уникальные элементы
        Set<Integer> unique = new LinkedHashSet<>(list);
        System.out.println("\ng) Только уникальные элементы: " + unique);

        // h) Оставьте в списке только дублирующиеся элементы
        Set<Integer> duplicates = new HashSet<>();
        Set<Integer> seen = new HashSet<>();
        for (int num : list) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        System.out.println("\nh) Только дублирующиеся элементы: " + duplicates);

        // i) Из списка получите массив
        Integer[] resultArray = list.toArray(new Integer[0]);
        System.out.println("\ni) Массив из списка: " + Arrays.toString(resultArray));

        // j) Посчитайте количество вхождений каждого числа
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : list) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }
        System.out.println("\nj) Частота вхождений каждого числа:");
        frequency.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .forEach(e -> System.out.println("   " + e.getKey() + " встречается " + e.getValue() + " раз"));
    }

    // ==================== ЗАДАНИЕ 2: PRIMES GENERATOR ====================
    static class PrimesGenerator {
        private List<Integer> primes;

        public PrimesGenerator(int N) {
            this.primes = new ArrayList<>();
            generatePrimes(N);
        }

        private void generatePrimes(int N) {
            int count = 0;
            int num = 2;
            while (count < N) {
                if (isPrime(num)) {
                    primes.add(num);
                    count++;
                }
                num++;
            }
        }

        private boolean isPrime(int n) {
            if (n < 2) return false;
            if (n == 2) return true;
            if (n % 2 == 0) return false;
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0) return false;
            }
            return true;
        }

        public Iterator<Integer> iterator() {
            return primes.iterator();
        }

        public Iterator<Integer> reverseIterator() {
            return new Iterator<Integer>() {
                private int index = primes.size() - 1;

                @Override
                public boolean hasNext() {
                    return index >= 0;
                }

                @Override
                public Integer next() {
                    return primes.get(index--);
                }
            };
        }
    }

    public static void task2() {
        System.out.println("\n========== ЗАДАНИЕ 2: PRIMES GENERATOR ==========");
        int N = 10;
        PrimesGenerator generator = new PrimesGenerator(N);

        System.out.println("\nПервые " + N + " простых чисел (прямой порядок):");
        Iterator<Integer> forward = generator.iterator();
        while (forward.hasNext()) {
            System.out.print(forward.next() + " ");
        }
        System.out.println();

        System.out.println("\nПервые " + N + " простых чисел (обратный порядок):");
        Iterator<Integer> reverse = generator.reverseIterator();
        while (reverse.hasNext()) {
            System.out.print(reverse.next() + " ");
        }
        System.out.println();
    }

    // ==================== ЗАДАНИЕ 3: HUMAN И SETS ====================
    static class Human implements Comparable<Human> {
        private String name;
        private String lastName;
        private int age;

        public Human(String name, String lastName, int age) {
            this.name = name;
            this.lastName = lastName;
            this.age = age;
        }

        public String getName() { return name; }
        public String getLastName() { return lastName; }
        public int getAge() { return age; }

        @Override
        public int compareTo(Human other) {
            return this.name.compareTo(other.name);
        }

        @Override
        public String toString() {
            return String.format("%s %s (%d)", name, lastName, age);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Human human = (Human) o;
            return age == human.age && Objects.equals(name, human.name) && Objects.equals(lastName, human.lastName);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, lastName, age);
        }
    }

    static class HumanComparatorByLastName implements Comparator<Human> {
        @Override
        public int compare(Human h1, Human h2) {
            return h1.getLastName().compareTo(h2.getLastName());
        }
    }

    public static void task3() {
        System.out.println("\n========== ЗАДАНИЕ 3: HUMAN И SETS ==========");

        List<Human> humans = new ArrayList<>();
        humans.add(new Human("Ivan", "Petrov", 25));
        humans.add(new Human("Maria", "Ivanova", 30));
        humans.add(new Human("Sergei", "Sokolov", 28));
        humans.add(new Human("Anna", "Novikova", 22));
        humans.add(new Human("Ivan", "Petrov", 25));

        System.out.println("\na) HashSet (порядок непредсказуем):");
        Set<Human> hashSet = new HashSet<>(humans);
        hashSet.forEach(System.out::println);
        System.out.println("Комментарий: HashSet не гарантирует порядок, удаляет дубликаты.");

        System.out.println("\nb) LinkedHashSet (порядок вставки):");
        Set<Human> linkedHashSet = new LinkedHashSet<>(humans);
        linkedHashSet.forEach(System.out::println);
        System.out.println("Комментарий: LinkedHashSet сохраняет порядок добавления.");

        System.out.println("\nc) TreeSet (отсортирован по имени):");
        Set<Human> treeSet = new TreeSet<>(humans);
        treeSet.forEach(System.out::println);
        System.out.println("Комментарий: TreeSet сортирует по compareTo() - по имени.");

        System.out.println("\nd) TreeSet с компаратором по фамилии:");
        Set<Human> treeSetByLastName = new TreeSet<>(new HumanComparatorByLastName());
        treeSetByLastName.addAll(humans);
        treeSetByLastName.forEach(System.out::println);
        System.out.println("Комментарий: TreeSet сортирует по компаратору - по фамилии.");

        System.out.println("\ne) TreeSet с компаратором по возрасту:");
        Set<Human> treeSetByAge = new TreeSet<>((h1, h2) -> Integer.compare(h1.getAge(), h2.getAge()));
        treeSetByAge.addAll(humans);
        treeSetByAge.forEach(System.out::println);
        System.out.println("Комментарий: TreeSet сортирует по возрасту.");

        System.out.println("\nf) Различия:");
        System.out.println("HashSet - быстрый поиск, нет порядка");
        System.out.println("LinkedHashSet - порядок вставки сохраняется");
        System.out.println("TreeSet - отсортированный, медленнее чем HashSet");
    }

    // ==================== ЗАДАНИЕ 4: WORD FREQUENCY ====================
    public static void task4() {
        System.out.println("\n========== ЗАДАНИЕ 4: WORD FREQUENCY ==========");

        String text = "The quick brown fox jumps over the lazy dog. The dog was brown and the fox was quick.";

        System.out.println("\nИсходный текст:");
        System.out.println(text);

        String cleanText = text.toLowerCase().replaceAll("[^a-z\\s]", "");
        String[] words = cleanText.split("\\s+");

        Map<String, Integer> wordFrequency = new HashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
            }
        }

        System.out.println("\nЧастота встречаемости слов:");
        wordFrequency.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .forEach(e -> System.out.println("   \"" + e.getKey() + "\" - " + e.getValue() + " раз"));

        System.out.println("\nВсего уникальных слов: " + wordFrequency.size());
    }

    // ==================== ЗАДАНИЕ 5: SWAP MAP ====================
    public static <K, V> Map<V, K> swapMapKeysValues(Map<K, V> originalMap) {
        Map<V, K> swappedMap = new HashMap<>();
        for (Map.Entry<K, V> entry : originalMap.entrySet()) {
            swappedMap.put(entry.getValue(), entry.getKey());
        }
        return swappedMap;
    }

    public static void task5() {
        System.out.println("\n========== ЗАДАНИЕ 5: SWAP MAP KEYS VALUES ==========");

        Map<String, Integer> originalMap = new HashMap<>();
        originalMap.put("Alice", 25);
        originalMap.put("Bob", 30);
        originalMap.put("Charlie", 35);
        originalMap.put("Diana", 28);

        System.out.println("\nИсходная Map (Имя -> Возраст):");
        originalMap.forEach((name, age) -> System.out.println("   " + name + " -> " + age));

        Map<Integer, String> swappedMap = swapMapKeysValues(originalMap);

        System.out.println("\nОбратная Map (Возраст -> Имя):");
        swappedMap.forEach((age, name) -> System.out.println("   " + age + " -> " + name));

        System.out.println("\n--- Дополнительный пример (язык -> код) ---");
        Map<String, String> languageMap = new HashMap<>();
        languageMap.put("Russian", "RU");
        languageMap.put("English", "EN");
        languageMap.put("German", "DE");
        languageMap.put("French", "FR");

        System.out.println("\nИсходная Map:");
        languageMap.forEach((lang, code) -> System.out.println("   " + lang + " -> " + code));

        Map<String, String> reversedLanguageMap = swapMapKeysValues(languageMap);

        System.out.println("\nОбратная Map:");
        reversedLanguageMap.forEach((code, lang) -> System.out.println("   " + code + " -> " + lang));
    }

    // ==================== ГЛАВНЫЙ МЕТОД ====================
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
;
    }
}