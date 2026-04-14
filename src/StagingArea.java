import java.io.FileWriter;

public class StagingArea {

    public static void add(String filename) {
        try {
            // step 1 - open staging.txt in append mode
            FileWriter fw = new FileWriter(Repository.folderPath + "/.myvcs/staging.txt", true);
            // step 2 - write the filename into it
            fw.write(filename + "\n");
            // step 3 - close the file
            fw.close();
            // step 4 - print success
            System.out.println("✓ " + filename + " staged.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}