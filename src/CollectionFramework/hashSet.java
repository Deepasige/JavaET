package CollectionFramework;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class hashSet {
   public static void main(String[] args) {
       HashSet<String> hs=new HashSet<>();

       hs.add("ARun");
       hs.add("deepa");
       hs.add("cell");
       hs.add("bumber");
       hs.add("dumber");
       System.out.println(hs);
hs.remove("ARun");
       System.out.println(hs);
       System.out.println(hs.contains("ARun"));
       LinkedHashSet<String> ls=new LinkedHashSet<>();

       ls.add("ARun");
       ls.add("deepa");
       ls.add("cell");
       ls.add("bumber");
       ls.add("dumber");
       System.out.println(ls);

    }
}
