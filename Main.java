package com.document360;

import com.document360.tasks.*;

public class Main {

    public static void main(String[] args) throws Exception {

        // 1. GET folders
        GetFolders.execute();

        // 2. CREATE folder
        String createResponse =
                CreateFolder.execute("Assessment-Java-Folder");

        if (!createResponse.contains("\"id\"")) {
            System.out.println("❌ Folder creation failed. Stopping execution.");
            return;
        }

        // 3. Extract folder ID
        String folderId =
                createResponse.split("\"id\":\"")[1].split("\"")[0];

        // 4. UPDATE folder
        UpdateFolder.execute(folderId, "Assessment-Java-Folder-Renamed");

        // 5. DELETE folder
        DeleteFolder.execute(folderId);

        System.out.println("✅ Document360 Assessment COMPLETED SUCCESSFULLY");
    }
}
