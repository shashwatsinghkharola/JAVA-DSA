

public class Client {
    public static void main(String[] args) {
        HashMap map = new HashMap();
        map.put("A", 12);
        // System.out.println(map.get("A"));
        map.put("B", 124);
        map.put("A", 121);
        map.put("C", 45);
        map.put("D", 100);
        // System.out.println(map.get("A"));

        System.out.println(map.remove("B"));
        System.out.println(map.remove("A"));
        System.out.println(map);

    }
}
