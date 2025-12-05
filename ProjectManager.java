import java.util.ArrayList;
import java.util.List;

public class ProjectManager implements CompanyComponent {
    private final String name;
    private final String projectCode;
    private final List<CompanyComponent> supervisees = new ArrayList<>();

    public ProjectManager(String name, String projectCode) {
        this.name = name;
        this.projectCode = projectCode;
    }

    @Override public String getName() { return name; }
    @Override public String getProjectCode() { return projectCode; }

    @Override
    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Role: Project Manager");
        System.out.println("Current Project: " + projectCode);
        System.out.println("Number of Supervisees: " + supervisees.size());
    }

    @Override
    public void showHierarchy(String indent) {
        System.out.println(indent + "- " + name + " (" + projectCode + ")");
        for (CompanyComponent child : supervisees) {
            child.showHierarchy(indent + "    ");
        }
    }

    @Override public void add(CompanyComponent c) { supervisees.add(c); }
    @Override public void remove(CompanyComponent c) { supervisees.remove(c); }
    @Override public List<CompanyComponent> getChildren() { return supervisees; }

    public void clearSuperviseesRecursively() {
        for (CompanyComponent child : new ArrayList<>(supervisees)) {
            if (child instanceof ProjectManager) {
                ((ProjectManager) child).clearSuperviseesRecursively();
            }
        }
        supervisees.clear();
    }
}