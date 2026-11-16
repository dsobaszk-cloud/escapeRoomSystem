package model;

import java.util.List;

public class Team {
    private String name;
    private List<Customer> members;

    public Team(String name, List<Customer> members) {
        this.name = name;
        this.members = members;
    }

    public String getName() { return name; }
    public List<Customer> getMembers() { return members; }
}
