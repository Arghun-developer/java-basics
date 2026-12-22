import java.util.ArrayList;
import java.util.List;
import java.util.SequencedCollection;

public class JavaLists {
    List<String> ReferredList() {
        List<String> original = new ArrayList<>(List.of("Java", "AI"));
        List<String> referred = original;

        referred.add("Python");

        System.out.println("Original list: " + original);
        System.out.println("Referred list: " + referred);

        return original;
    }

    void CopyList() {
        List<String> original = ReferredList();
        List<String> copied = new ArrayList<>(original);
        copied.add("C++");
        System.out.println("Original list after ReferredList: " + original);
        System.out.println( "Copied list: " + copied);
    }

    void main() {
        CopyList();
    }
}
