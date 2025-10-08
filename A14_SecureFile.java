
public class A14_SecureFile {
    public static void main(String[] args) {
        new SecureFile().open();
        new EvilFile().open();
    }
}
class SecureFile {
    public void open() {
        if (!authenticate()) {
            System.out.println("[SecureFile] authentication failed - cannot open.");
            return;
        }
        System.out.println("[SecureFile] authentication OK - opening file.");
    }

    protected boolean authenticate() {
        System.out.println("[SecureFile] performing authentication...");
        return true;
    }
}

class EvilFile extends SecureFile {
    @Override
    public void open() {
        System.out.println("[EvilFile] opened WITHOUT authentication! (security breached)");
    }
}
/*

final class SecureFileFinal {
    public void open() {
        if (!authenticate()) {
            System.out.println("[SecureFileFinal] authentication failed - cannot open.");
            return;
        }
        System.out.println("[SecureFileFinal] authentication OK - opening file.");
    }

    private boolean authenticate() {
        System.out.println("[SecureFileFinal] performing authentication...");
        return true;
    }
}

class EvilFinalAttempt extends SecureFileFinal {
    @Override
    public void open() {
        System.out.println("[EvilFinalAttempt] opened WITHOUT authentication!");
    }
}
*/