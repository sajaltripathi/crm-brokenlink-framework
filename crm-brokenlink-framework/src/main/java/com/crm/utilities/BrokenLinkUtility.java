package com.crm.utilities;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.WebElement;

public class BrokenLinkUtility {

    public static void checkLinks(List<WebElement> links) {

        links.parallelStream().forEach(link -> {

            String url = link.getAttribute("href");

            if (url == null || url.isEmpty() ||
                url.startsWith("javascript") ||
                url.startsWith("mailto") ||
                url.startsWith("tel")) {

                System.out.println("Skipping: " + url);
                return;
            }

            try {
                URL linkUrl = new URL(url);
                HttpURLConnection conn = (HttpURLConnection) linkUrl.openConnection();

                conn.setRequestMethod("HEAD");
                conn.setConnectTimeout(5000);
                conn.connect();

                int code = conn.getResponseCode();

                if (code >= 400) {
                    System.out.println("❌ Broken: " + url + " | " + code);
                } else {
                    System.out.println("✅ Valid: " + url + " | " + code);
                }

                conn.disconnect();

            } catch (Exception e) {
                System.out.println("⚠️ Error: " + url);
            }
        });
    }
}