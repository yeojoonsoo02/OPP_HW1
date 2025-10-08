// hashCode() 재정의 버전
import java.util.*;

public class A12_EqualsHash {
    public static void main(String[] args) {
        User_WithHash u1 = new User_WithHash(1, "Alice");
        User_WithHash u2 = new User_WithHash(2, "Bob");
        User_WithHash u3 = new User_WithHash(1, "Charlie");
        User_WithHash u4 = new User_WithHash(3, "Dana");
        User_WithHash u5 = new User_WithHash(1, "Eve");

        Set<User_WithHash> set = new HashSet<>();
        set.add(u1); set.add(u2); set.add(u3); set.add(u4); set.add(u5);
        System.out.println("[Set size] equals+hashCode: " + set.size());
        System.out.println("Set contains new id=1? " + set.contains(new User_WithHash(1, "X"))); 

        Map<User_WithHash, String> map = new HashMap<>();
        map.put(u1, "value-u1");
        map.put(u2, "value-u2");
        map.put(u3, "value-u3");
        map.put(u4, "value-u4");
        map.put(u5, "value-u5"); 
        System.out.println("[Map size] equals+hashCode: " + map.size());
        System.out.println("Get with new id=1 key: " + map.get(new User_WithHash(1, "Y")));
    }
}

class User_WithHash {
    private final int id;
    private final String name;

    public User_WithHash(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User_WithHash other)) return false;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() { return "User(" + id + "," + name + ")"; }
}

// hashCode 재정의 X 
/*
import java.util.*;

public class A12_EqualsHash {
    public static void main(String[] args) {

        User_NoHash u1 = new User_NoHash(1, "Alice");
        User_NoHash u2 = new User_NoHash(2, "Bob");
        User_NoHash u3 = new User_NoHash(1, "Charlie");
        User_NoHash u4 = new User_NoHash(3, "Dana");
        User_NoHash u5 = new User_NoHash(1, "Eve"); 

        Set<User_NoHash> set = new HashSet<>();
        set.add(u1);
        set.add(u2);
        set.add(u3);
        set.add(u4);
        set.add(u5);
        System.out.println("[Set size] equals만 재정의: " + set.size());
        System.out.println("Set contains new id=1? " + set.contains(new User_NoHash(1, "X")));

        Map<User_NoHash, String> map = new HashMap<>();
        map.put(u1, "value-u1");
        map.put(u2, "value-u2");
        map.put(u3, "value-u3"); 
        map.put(u4, "value-u4");
        map.put(u5, "value-u5");
        System.out.println("[Map size] equals만 재정의: " + map.size());
        System.out.println("Get with new id=1 key: " + map.get(new User_NoHash(1, "Y")));
    }
}

class User_NoHash {
    private final int id;
    private final String name;

    public User_NoHash(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User_NoHash other)) return false;
        return this.id == other.id;
    }

    @Override
    public String toString() { return "User(" + id + "," + name + ")"; }
}



 */