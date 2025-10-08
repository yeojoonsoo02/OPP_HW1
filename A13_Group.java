// Collections.unmodifiableList
import java.util.*;

public class A13_Group {
    public static void main(String[] args) {
        Group_Unmodifiable g = new Group_Unmodifiable(List.of("Kim", "Lee", "Park"));
        System.out.println("[Before] " + g.getMembers());

        try {
            g.getMembers().set(0, "Alice"); 
        } catch (UnsupportedOperationException e) {
            System.out.println("수정 시도 → 예외 발생: " + e.getClass().getSimpleName());
        }

        System.out.println("[After ] " + g.getMembers());
    }
}

class Group_Unmodifiable {
    private final List<String> members;

    public Group_Unmodifiable(List<String> initial) {
        this.members = new ArrayList<>(initial);
    }

    public List<String> getMembers() {
        return Collections.unmodifiableList(members);
    }
}    
/*
// 방어적 복사
import java.util.Arrays;

public class A13_Group {
    public static void main(String[] args) {
        Group_DefensiveCopy g = new Group_DefensiveCopy(new String[]{"Kim", "Lee", "Park"});
        System.out.println("[Before] " + Arrays.toString(g.getMembers()));

        g.getMembers()[0] = "Alice";

        System.out.println("[After ] " + Arrays.toString(g.getMembers()));
    }
}

class Group_DefensiveCopy {
    private String[] members;

    public Group_DefensiveCopy(String[] initial) {
        this.members = Arrays.copyOf(initial, initial.length);
    }

    public String[] getMembers() {
        return Arrays.copyOf(members, members.length);
    }
} 

// 캡슐화 실패
import java.util.Arrays;

public class A13_Group {
    public static void main(String[] args) {
        Group_Exposed g = new Group_Exposed(new String[]{"Kim", "Lee", "Park"});
        System.out.println("[Before] " + Arrays.toString(g.getMembers()));

        g.getMembers()[0] = "Alice";

        System.out.println("[After ] " + Arrays.toString(g.getMembers()));
    }
}

class Group_Exposed {
    private String[] members;

    public Group_Exposed(String[] initial) {
        this.members = initial;
    }

    public String[] getMembers() {
        return members;
    }
}


*/

