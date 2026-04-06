import cli.CCRMCLI;
public class CCRMMain {
    public static void main(String[] args) {
        // Enable assertions
        ClassLoader.getSystemClassLoader().setDefaultAssertionStatus(true);
        
        CCRMCLI cli = new CCRMCLI();
        cli.start();
    }
}
