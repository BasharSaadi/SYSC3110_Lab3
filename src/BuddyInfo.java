

public class BuddyInfo {

    private String name;
    private String address;
    private String number;

    public BuddyInfo(String name, String address, String number) {
        this.name = name;
        this.address = address;
        this.number = number;
    }

    public static void main(String[] args) {
//        System.out.println("Hello World!");
        BuddyInfo buddy = new BuddyInfo("Bashar", "Carleton University", "613-111-1111");
        System.out.println("Hello " + buddy.name + "!");
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getNumber() {
        return number;
    }
}
