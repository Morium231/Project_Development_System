import java.util.List;

public class Developer implements CompanyComponent {
    private final String name;
    private final String projectCode;

    public Developer(String name, String projectCode) {
        this.name = name;
        this.projectCode = projectCode;
    }

    @Override
    public String getName() { return name; }

    @Override
    public String getProjectCode() { return projectCode; }

    @Override
    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Role: Developer");
        System.out.println("Current Project: " + projectCode);
    }

    @Override
    public void showHierarchy(String indent) {
        System.out.println(indent + "- " + name);  // No project code — exactly as assignment
    }

    @Override public void add(CompanyComponent c) { }
    @Override public void remove(CompanyComponent c) { }
    @Override public List<CompanyComponent> getChildren() { return List.of(); }
}