import java.io.File;

public class Repository {
    static String folderPath;

    public static void init(String folder) {
    folderPath = folder;

    // create the main folder first
    File mainFolder = new File(folder);
    mainFolder.mkdir();

    // then create .myvcs inside it
    File myvcs = new File(folder + "/.myvcs");
    myvcs.mkdir();

    // create commits folder inside .myvcs
    File commits = new File(folder + "/.myvcs/commits");
    commits.mkdir();

    // create staging.txt inside .myvcs
    File staging = new File(folder + "/.myvcs/staging.txt");
    try {
        staging.createNewFile();
        System.out.println("✓ Repository initialized for " + folder);
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
}