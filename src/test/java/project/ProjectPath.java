package project;
import java.io.File;

public class ProjectPath {
    public static void main(String[] args) {
        String projectPath = System.getProperty("user.dir");
        System.out.println("Project Path: " + projectPath);
    }
}
