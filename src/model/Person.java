package src.model;

public abstract class Person {
    public enum Role { ADMIN, EMPLOYEE }

    private int id;
    private String username;
    private String password;
    private String name;
    private final Role role;

    public Person(int id, String username, String password, String name, Role role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.role = role;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole()     { return role; }

    public boolean isAdmin()    { return role == Role.ADMIN; }
}