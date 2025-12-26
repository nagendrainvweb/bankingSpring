package com.avtechky.banking.utils;

import java.io.File;
import java.io.IOException;

public class FileUploadHelper {

    public static String ROOT_UPLOAD_PATH = "vedubook_uploads";
    public static File getUploadFileDir() throws IOException {
            String homeDir = System.getProperty("user.home");
            // Define the upload directory path
            String uploadDirPath = homeDir + File.separator + ROOT_UPLOAD_PATH;

            File uploadDir = new File(uploadDirPath);
            if (!uploadDir.exists()) {
                if (!uploadDir.mkdirs()) {
                    throw new IOException("Failed to create directory: " + uploadDirPath);
                }
            }
            return uploadDir;
    }

    public static String getUploadDirPath() {
        String homeDir = System.getProperty("user.home");
        // Define the upload directory path
        return homeDir + File.separator + ROOT_UPLOAD_PATH;
    }
}
