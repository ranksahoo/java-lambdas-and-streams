import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamMain {

    static List<String> applyFilters(List<String> words) {
      
        return words.stream()
                .filter(word -> word.startsWith("G"))
                .filter(word -> word.length() > 5)
                .collect(Collectors.toList());
    }
    public static void main(String[] args) {
        // Stream API example
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

        // Using stream to filter and print names starting with 'A'
        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);

        // Using stream to map names to their lengths and collect them into a list
        List<Integer> nameLengths = names.stream()
                .map(String::length)
                .collect(Collectors.toList());

        System.out.println("Name lengths: " + nameLengths);

        //Country list
        List<String> countries = Arrays.asList("USA", "Canada", "Mexico", "Brazil", "Argentina",
                "France", "Germany", "Italy", "Spain", "Portugal", "China", "Japan", "India", 
                "Australia", "New Zealand", "South Africa", "Egypt", "Nigeria", "Kenya", "Russia"
        );

        //Without using stream uppercase the country names
         List<String> uppercaseCountries = new ArrayList<>();
        for (String country : countries) {
            uppercaseCountries.add(country.toUpperCase());
        }
        System.out.println("Countries in uppercase: " + uppercaseCountries);

        Collections.sort(uppercaseCountries);
        //Filter list of countries not starting with 'C' and print them
        List<String> countriesNotStartingWithC = new ArrayList<>();
        for (String country : uppercaseCountries) {
            if (!country.startsWith("C")) {
                countriesNotStartingWithC.add(country);
            }
        }
        // for (String country : countriesNotStartingWithC) {
        //         System.out.println(country);
        // }

        // //Using stream uppercase the country names
        // countries.stream()
        //         .map(String::toUpperCase)
        //         .filter(country -> !country.startsWith("C"))
        //         .sorted()
        //         .forEach(System.out::println);

         countries.stream()
                .map(country -> country.toUpperCase())
                .filter(country -> !country.startsWith("C"))
                .sorted()
                .forEach(country -> System.out.println(country));

        Integer[] scores = new Integer[]{85, 92, 78, 90, 88, 95, 80, 70, 75, 82};
        Stream<Integer> scoreStream = Arrays.stream(scores);
        
        List<String> shoppingList = Arrays.asList("Milk", "Eggs", "Bread", "Butter", "Cheese", "Fruits", "Vegetables");
        Stream<String> shoppingStream = shoppingList.stream();

        shoppingStream.sorted()
                .map(String::toUpperCase)
                .filter(item -> item.startsWith("B"))
                .forEach(System.out::println);

        List<String> sortedShoppingList = shoppingList.stream()
                .map(String::toUpperCase)
                .filter(item -> item.startsWith("B"))
                .collect(Collectors.toList());
        System.out.println("Sorted shopping list starting with 'B': " + sortedShoppingList);

        Stream<String> letterStream = Stream.of("A", "B", "C", "D", "E");

        List<String> fruits = Arrays.asList("Apple", "Banana", "Grapes", "Mango", "Orange", "Pineapple", "Strawberry");
        List<String> filteredFruits = applyFilters(fruits);
        System.out.println("Filtered fruits: " + filteredFruits);


        List<String> words =  new ArrayList<>(Arrays.asList("Argentina", "Ghana", "Bangladesh", 
                "New Zealand", "Germany", "Peru", "Zimbabwe", "Guyana"));
        List<String> result = applyFilters(words);
        System.out.println("Filtered words: " + result);
  }
}