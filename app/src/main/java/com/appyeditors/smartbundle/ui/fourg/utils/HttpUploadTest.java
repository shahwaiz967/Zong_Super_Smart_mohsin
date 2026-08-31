package com.appyeditors.smartbundle.ui.fourg.utils;

import java.io.DataOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpUploadTest extends Thread {

    public String fileURL = "";
    static long uploadedByte = 0;
    double uploadElapsedTime = 0;
    boolean finished = false;
    double finalUploadRate = 0.0;
    long startTime;
    int timeout = 8; // 8s max upload test

    public HttpUploadTest(String fileURL) {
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

    public boolean isFinished() {
        return finished;
    }

    public double getInstantUploadRate() {
        if (uploadedByte > 0 && startTime > 0) {
            long now = System.currentTimeMillis();
            double elapsed = Math.max((now - startTime) / 1000.0, 0.1);
            double rate = ((uploadedByte * 8.0) / (1000.0 * 1000.0)) / elapsed;
            return round(rate, 2);
        } else {
            return 0.0;
        }
    }

    public double getFinalUploadRate() {
        return round(finalUploadRate, 2);
    }

    @Override
    public void run() {
        uploadedByte = 0;
        startTime = System.currentTimeMillis();

        String uploadUrl = "https://speed.cloudflare.com/__up";
        if (fileURL != null && !fileURL.isEmpty() && fileURL.startsWith("http")) {
            uploadUrl = fileURL;
        }

        try {
            URL url = new URL(uploadUrl);
            byte[] buffer = new byte[32768]; // 32KB buffer chunks
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(8000);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
            conn.setRequestProperty("Content-Type", "application/octet-stream");

            DataOutputStream dos = new DataOutputStream(conn.getOutputStream());

            while (true) {
                dos.write(buffer, 0, buffer.length);
                dos.flush();
                uploadedByte += buffer.length;

                long now = System.currentTimeMillis();
                uploadElapsedTime = (now - startTime) / 1000.0;
                if (uploadElapsedTime >= timeout || uploadedByte > 10_000_000) {
                    break;
                }
            }

            dos.close();
            conn.disconnect();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        long now = System.currentTimeMillis();
        uploadElapsedTime = Math.max((now - startTime) / 1000.0, 0.1);
        finalUploadRate = ((uploadedByte * 8.0) / (1000.0 * 1000.0)) / uploadElapsedTime;
        finished = true;
    }
}
