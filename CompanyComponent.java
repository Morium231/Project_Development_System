import java.util.List;

public interface CompanyComponent {
    String getName();
    String getProjectCode();
    void showDetails();
    void showHierarchy(String indent);
    // Composite methods
    void add(CompanyComponent component);
    void remove(CompanyComponent component);
    List<CompanyComponent> getChildren();
}