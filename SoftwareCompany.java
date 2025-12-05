import java.util.ArrayList;
import java.util.List;

public class SoftwareCompany implements CompanyComponent {
    private final String name;
    private final List<CompanyComponent> managers = new ArrayList<>();

    public SoftwareCompany(String name) {
        this.name = name;
    }

    @Override public String getName() { return name; }
    @Override public String getProjectCode() { return ""; }

    public List<CompanyComponent> getManagers() { return managers; }

    @Override
    public void showDetails() {
        System.out.println("Company Name: " + name);
        System.out.println("Total Running Projects: " + managers.size());
    }

    @Override
    public void showHierarchy(String indent) {
        System.out.println(indent + "- " + name);
        for (CompanyComponent mgr : managers) {
            mgr.showHierarchy(indent + "    ");
        }
    }

    @Override public void add(CompanyComponent c) { managers.add(c); }
    @Override public void remove(CompanyComponent c) { managers.remove(c); }
    @Override public List<CompanyComponent> getChildren() { return managers; }

    public void clearAllRecursively() {
        for (CompanyComponent mgr : new ArrayList<>(managers)) {
            if (mgr instanceof ProjectManager) {
                ((ProjectManager) mgr).clearSuperviseesRecursively();
            }
        }
        managers.clear();
    }
}