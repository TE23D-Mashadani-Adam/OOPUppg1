public class Elever {
    String namn;
    int perNum;
    String email;
    int mobilNum;
    String klass;
    String program;

    public Elever(String namn, int perNum, String email, int mobilNum, String klass, String program) {
        this.namn = namn;
        this.perNum = perNum;
        this.email = email;
        this.mobilNum = mobilNum;
        this.klass = klass;
        this.program = program;
    }

    public void SkrivUt() {
        System.out.println("Namn: " + namn +
                "personnummer: " + perNum +
                "Email: " + email +
                "mobilnummer: " + mobilNum +
                "klass: " + klass +
                "program: " + program);
    }
}
