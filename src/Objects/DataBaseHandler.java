package Objects;
import com.google.gson.*;
import java.io.*;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class DataBaseHandler {
    private static final String PATH = "Products.json";

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void SaveProducts(Product[] products) throws IOException {
        Product[] cleaned = Arrays.stream(products)
                .filter(Objects::nonNull)
                .toArray(size -> new Product[size]);
        try (Writer writer = new FileWriter(PATH)) {
            gson.toJson(cleaned, writer);
        }
    }

    public static Product[] LoadProducts() throws IOException {
        File file = new File(PATH);
        if (!file.exists()) return null;

        try (Reader reader = new FileReader(PATH)) {
            return gson.fromJson(reader, Product[].class);
        }
    }
}
