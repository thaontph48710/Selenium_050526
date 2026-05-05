package com.helpers;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SystemHelper {

    //SystemHelper đặt trong package helpers để lưu các hàm xử lý bổ trợ cho các class khác.
    // Lấy đường dẫn thư mục hiện tại của dự án
    public static String getCurrentDir() {
        String current = System.getProperty("user.dir") + File.separator;
        return current;
    }

    public static String getDateTimeNow() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formtted = now.format(formatter)
                .replace(" ", "_")
                .replace(":", "_")
                .replace("-", "_");
        return formtted;
    }
}
