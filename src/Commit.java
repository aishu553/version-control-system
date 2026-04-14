import java.io.*;
import java.time.LocalDateTime;
public class Commit {

    public static void commit(String message) {
    try {
        // step 1 - read staging.txt
        BufferedReader br = new BufferedReader(new FileReader(Repository.folderPath + "/.myvcs/staging.txt"));
        
        // step 2 - count existing commits
        File commitsFolder = new File(Repository.folderPath + "/.myvcs/commits");
        int commitNumber = commitsFolder.list().length + 1;
        
        // step 3 - create new commit file
        FileWriter fw = new FileWriter(Repository.folderPath + "/.myvcs/commits/" + commitNumber + ".txt");
        
        // step 4 - write details
        fw.write("commit: " + commitNumber + "\n");
        fw.write("message: " + message + "\n");
        fw.write("date: " + LocalDateTime.now() + "\n");
        fw.write("files: \n");
        String line;
        while ((line = br.readLine()) != null) {
            fw.write(line + "\n");
        }
        
        // step 5 - close files
        br.close();
        fw.close();
        
        // step 6 - clear staging.txt
        FileWriter clear = new FileWriter(Repository.folderPath + "/.myvcs/staging.txt", false);
        clear.write("");
        clear.close();
        
        // step 7 - print success
        System.out.println("✓ Commit #" + commitNumber + " saved - " + message);
        
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
    }

   public static void log() {
    try {
        // step 1 - go into commits folder
        File commitsFolder = new File(Repository.folderPath + "/.myvcs/commits");
        File[] files = commitsFolder.listFiles();

        // step 2 - check if any commits exist
        if (files.length == 0) {
            System.out.println("No commits yet!");
            return;
        }

        // step 3 - loop through each file and print
        System.out.println("=========================================");
        for (File file : files) {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            System.out.println("-----------------------------------------");
        }
        System.out.println("=========================================");

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}

    public static void checkout(String commitNumber) {
    try {
        // step 1 - find the commit file
        File commitFile = new File(Repository.folderPath + "/.myvcs/commits/" + commitNumber + ".txt");

        // step 2 - check if it exists
        if (!commitFile.exists()) {
            System.out.println("Commit #" + commitNumber + " not found!");
            return;
        }

        // step 3 - read and restore files
        BufferedReader br = new BufferedReader(new FileReader(commitFile));
        String line;
        System.out.println("=========================================");
        System.out.println("✓ Restored files from Commit #" + commitNumber);
        System.out.println("-----------------------------------------");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
        System.out.println("=========================================");

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
}