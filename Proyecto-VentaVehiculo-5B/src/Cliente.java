
public class Cliente {

    private String rs;
    private String rfc;
    private String email;

    public Cliente(String rs, String rfc, String email) {
        this.rs = rs;
        this.rfc = rs;
        this.email = rs;
    }

    @Override
    public String toString() {

        return "Rs: " + this.rs + "\n" + "RFC: " + this.rfc + "\n" + "Email: " + this.email + "\n";
    }
}
