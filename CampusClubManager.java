
import java.util.ArrayList;

class Member {

    private String name;
    private String role;

    public Member(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public void showResponsibilities() {
        System.out.println("General Club Member");
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        showResponsibilities();
        System.out.println("-------------------------");
    }
}

class President extends Member {

    public President(String name) {
        super(name, "President");
    }

    @Override
    public void showResponsibilities() {
        System.out.println("Responsibility: Managing the entire club");
    }
}

class Treasurer extends Member {

    public Treasurer(String name) {
        super(name, "Treasurer");
    }

    @Override
    public void showResponsibilities() {
        System.out.println("Responsibility: Managing club finances");
    }
}

class Volunteer extends Member {

    public Volunteer(String name) {
        super(name, "Volunteer");
    }

    @Override
    public void showResponsibilities() {
        System.out.println("Responsibility: Helping in club events");
    }
}

public class CampusClubManager {

    public static void main(String[] args) {

        ArrayList<Member> members = new ArrayList<>();

        members.add(new President("Ayush"));
        members.add(new Treasurer("Rahul"));
        members.add(new Volunteer("Amit"));
        members.add(new Volunteer("Priya"));

        System.out.println("===== CAMPUS CLUB MANAGER =====");

        for (Member member : members) {
            member.display();
        }

        System.out.println("Total Club Members: " + members.size());
    }
}
