import java.util.ArrayList;


public class HomeAssignment {

    public static void main(String[] args) {
        // Я разбил все на методычтобы было удобно проверять
        doTask1();
        System.out.println("----------------");
        doTask2();
        System.out.println("----------------");
        doTask3();
        System.out.println("----------------");
        doTask18();
        System.out.println("----------------");
        doTask19();
        System.out.println("----------------");
        doTask20();

    }
    // 1. Merge unique elements
    public static void doTask1() {
        System.out.println("Task 1:");
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Book 1");
        list1.add("Book 2");
        list1.add("Book 3");

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Book 2");
        list2.add("Book 4");
        list2.add("Book 5");

        // Создаю третий список для результата
        ArrayList<String> result = new ArrayList<>();

        // Сначала добавляем все из первого
        for (int i = 0; i < list1.size(); i++) {
            result.add(list1.get(i));
        }

        // Потом из второгон о проверяем есть ли такое уже
        for (int i = 0; i < list2.size(); i++) {
            String book = list2.get(i);
            if (!result.contains(book)) {
                result.add(book);
            }
        }

        System.out.println(result);
    }
    // 2. Find max element
    public static void doTask2() {
        System.out.println("Task 2:");
        ArrayList<String> movies = new ArrayList<>();
        movies.add("Inception");
        movies.add("The Lord of the Rings");
        movies.add("Matrix");

        String maxStr = "";

        for (String m : movies) {
            if (m.length() > maxStr.length()) {
                maxStr = m;
            }
        }
        System.out.println("Longest: " + maxStr);
    }
    // 3. Count Occurenses
    public static void doTask3() {
        System.out.println("Task 3:");
        ArrayList<String> foods = new ArrayList<>();
        foods.add("Pizza");
        foods.add("Soup");
        foods.add("Pizza");
        foods.add("Pasta");

        int counter = 0;
        for (int i = 0; i < foods.size(); i++) {
            if (foods.get(i).equals("Pizza")) {
                counter++;
            }
        }
        System.out.println("Count: " + counter);
    }
    // 4. Remove All Matching Elements
    public static void doTask4() {
        System.out.println("Task 4:");
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Banana");

        // Удалять из списка в цикле сложно поэтому я создал новый список без бананов
        ArrayList<String> noBananas = new ArrayList<>();

        for (String f : fruits) {
            if (!f.equals("Banana")) {
                noBananas.add(f);
            }
        }
        System.out.println(noBananas);
    }
    // 5. Replace All Elements
    public static void doTask5() {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("White");

        for (int i = 0; i < colors.size(); i++) {
            colors.set(i, "Black");
        }
        System.out.println(colors);
    }
    // 6. Check sublist
    public static void doTask6() {
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Football");
        sports.add("Tennis");
        sports.add("Hockey");

        boolean check = sports.contains("Football") && sports.contains("Tennis");
        System.out.println("Contains sublist: " + check);
    }
    // 7. First index of ELement
    public static void doTask7() {
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("Rose");
        flowers.add("Tulip");
        flowers.add("Rose");

        System.out.println("First: " + flowers.indexOf("Rose"));
        System.out.println("Last: " + flowers.lastIndexOf("Rose"));
    }
    // 8. Remove duplicates
    public static void doTask8() {
        ArrayList<String> animals = new ArrayList<>();
        animals.add("Cat");
        animals.add("Dog");
        animals.add("Cat");

        ArrayList<String> unique = new ArrayList<>();
        for (String a : animals) {
            if (!unique.contains(a)) {
                unique.add(a);
            }
        }
        System.out.println(unique);
    }
    // 9. ArrayList to Array
    public static void doTask9() {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Paris");
        cities.add("London");
        // Превращаем в массив
        String[] arr = new String[cities.size()];
        for(int i=0; i<cities.size(); i++) {
            arr[i] = cities.get(i);
        }
        // просто проверка
        System.out.println(arr[0]);
    }
    // 10. Array to ArrayList
    public static void doTask10() {
        int[] nums = {1, 2, 3, 4, 5};
        ArrayList<Integer> list = new ArrayList<>();

        for (int n : nums) {
            list.add(n);
        }
        System.out.println(list);
    }
    // 11. Common elements
    public static void doTask11() {
        ArrayList<String> c1 = new ArrayList<>();
        c1.add("USA"); c1.add("Canada");

        ArrayList<String> c2 = new ArrayList<>();
        c2.add("Mexico"); c2.add("USA");

        ArrayList<String> common = new ArrayList<>();
        for (String s : c1) {
            if (c2.contains(s)) {
                common.add(s);
            }
        }
        System.out.println("Common: " + common);
    }
    // 12. Remove even length strings
    public static void doTask12() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Bob"); // 3
        names.add("John"); // 4
        names.add("Alice"); // 5

        ArrayList<String> oddNames = new ArrayList<>();
        for (String n : names) {
            if (n.length() % 2 != 0) {
                oddNames.add(n);
            }
        }
        System.out.println(oddNames);
    }
    // 13. Smallest element
    public static void doTask13() {
        ArrayList<String> songs = new ArrayList<>();
        songs.add("Song A");
        songs.add("S"); // короткая
        songs.add("Long song name");

        String minStr = songs.get(0);
        for (String s : songs) {
            if (s.length() < minStr.length()) {
                minStr = s;
            }
        }
        System.out.println(minStr);
    }
    // 14. Replace vowels
    public static void doTask14() {
        ArrayList<String> words = new ArrayList<>();
        words.add("Hello");

        for (int i = 0; i < words.size(); i++) {
            String w = words.get(i);
            // меняем вручную, так проще
            w = w.replace("e", "*").replace("o", "*").replace("a", "*");
            words.set(i, w);
        }
        System.out.println(words);
    }
    // 15. Partition Arraylist
    public static void doTask15() {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10); nums.add(5); nums.add(8);

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int x : nums) {
            if (x % 2 == 0) even.add(x);
            else odd.add(x);
        }
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }

    // 16. Rotate elements
    public static void doTask16() {
        ArrayList<String> days = new ArrayList<>();
        days.add("Mon"); days.add("Tue"); days.add("Wed");

        // просто меняю местами вручную
        String last = days.remove(days.size()-1);
        days.add(0, last); // сдвиг на 1

        String last2 = days.remove(days.size()-1);
        days.add(0, last2); // сдвиг еще раз

        System.out.println(days);
    }
    // 17. Remove nulls values
    public static void doTask17() {
        ArrayList<String> students = new ArrayList<>();
        students.add("Alex");
        students.add(null);
        students.add("Maria");

        while(students.remove(null)) {
            // цикл будет удалять пока есть null
        }
        System.out.println(students);
    }
    // 18. Find second largest elements
    public static void doTask18() {
        ArrayList<String> titles = new ArrayList<>();
        titles.add("A");
        titles.add("BBB");
        titles.add("CC");
    }
    // 19. Replace elements with lengths
    public static void doTask19() {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Kiwi"); // 4
        fruits.add("Apple"); // 5

        // Создам список строк с цифрами
        ArrayList<String> lengths = new ArrayList<>();
        for(String f : fruits) {
            lengths.add("" + f.length());
        }
        System.out.println(lengths);
    }
    // 20. Nested ArrayList
    public static void doTask20() {
        ArrayList<ArrayList<String>> company = new ArrayList<>();

        ArrayList<String> sales = new ArrayList<>();
        sales.add("Manager 1");
        sales.add("Manager 2");

        ArrayList<String> it = new ArrayList<>();
        it.add("Dev 1");
        it.add("Dev 2");

        company.add(sales);
        company.add(it);

        System.out.println(company);
    }
}