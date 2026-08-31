package com.appyeditors.smartbundle.ui.fourg.utils;

import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class HttpDownloadTest extends Thread {

    public String fileURL = "";
    long startTime = 0;
    long endTime = 0;
    double downloadElapsedTime = 0;
    long downloadedByte = 0;
    double finalDownloadRate = 0.0;
    boolean finished = false;
    double instantDownloadRate = 0.0;
    int timeout = 10; // 10s max download test

    public HttpDownloadTest(String fileURL) {
        this.fileURL = fileURL;
    }

    private double round(double value, int places) {
        if (places < 0) return 0.0;
        try {
            BigDecimal bd = new BigDecimal(value);
            bd = bd.setScale(places, RoundingMode.HALF_UP);
            return bd.doubleValue();
        } catch (Exception ex) {
            return 0.0;
        }
    }

    public double getInstantDownloadRate() {
        return instantDownloadRate;
    }

    public void setInstantDownloadRate(long downloadedByte, double elapsedTime) {
        if (downloadedByte > 0 && elapsedTime > 0) {
            // Mbps = (Bytes * 8) / (1000 * 1000) / seconds
            double rate = ((downloadedByte * 8.0) / (1000.0 * 1000.0)) / elapsedTime;
            this.instantDownloadRate = round(rate, 2);
        } else {
            this.instantDownloadRate = 0.0;
        }
    }

    public double getFinalDownloadRate() {
        return round(finalDownloadRate, 2);
    }

    public boolean isFinished() {
        return finished;
    }

    @Override
    public void run() {
        downloadedByte = 0;
        startTime = System.currentTimeMillis();

        List<String> fileUrls = new ArrayList<>();
        if (fileURL != null && fileURL.contains("cloudflare")) {
            fileUrls.add("https://speed.cloudflare.com/__down?bytes=25000000");
        } else if (fileURL != null && fileURL.contains("tele2")) {
            fileUrls.add("https://speedtest.tele2.net/10MB.zip");
        } else if (fileURL != null && fileURL.contains("ovh")) {
            fileUrls.add("https://proof.ovh.net/files/10Mb.dat");
        } else {
            if (fileURL != null && !fileURL.isEmpty()) {
                fileUrls.add(fileURL + "random4000x4000.jpg");
                fileUrls.add(fileURL + "random3000x3000.jpg");
            }
            fileUrls.add("https://speed.cloudflare.com/__down?bytes=25000000");
            fileUrls.add("https://speedtest.tele2.net/10MB.zip");
        }

        outer:
        for (String link : fileUrls) {
            HttpURLConnection conn = null;
            try {
                URL url = new URL(link);
                conn = (HttpURLConnection) url.openConnection();
                conn.setConnectTimeout(6000);
                conn.setReadTimeout(10000);
                conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
                conn.connect();

                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    byte[] buffer = new byte[16384];
                    InputStream inputStream = conn.getInputStream();
                    int len;

                    while ((len = inputStream.read(buffer)) != -1) {
                        downloadedByte += len;
                        endTime = System.currentTimeMillis();
                        downloadElapsedTime = (endTime - startTime) / 1000.0;
                        setInstantDownloadRate(downloadedByte, downloadElapsedTime);

                        if (downloadElapsedTime >= timeout) {
                            inputStream.close();
                            conn.disconnect();
                            break outer;
                        }
                    }
                    inputStream.close();
                    conn.disconnect();
                    if (downloadedByte > 500000) {
                        break outer;
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            } finally {
                if (conn != null) {
                    try { conn.disconnect(); } catch (Exception ignored) { }
                }
            }
        }

        endTime = System.currentTimeMillis();
        downloadElapsedTime = Math.max((endTime - startTime) / 1000.0, 0.1);
        finalDownloadRate = ((downloadedByte * 8.0) / (1000.0 * 1000.0)) / downloadElapsedTime;
        finished = true;
    }
}
