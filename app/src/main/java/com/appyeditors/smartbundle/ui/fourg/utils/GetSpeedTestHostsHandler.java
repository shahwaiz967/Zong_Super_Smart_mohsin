package com.appyeditors.smartbundle.ui.fourg.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GetSpeedTestHostsHandler extends Thread {

    HashMap<Integer, String> mapKey = new HashMap<>();
    HashMap<Integer, List<String>> mapValue = new HashMap<>();
    double selfLat = 0.0;
    double selfLon = 0.0;
    boolean finished = false;

    public HashMap<Integer, String> getMapKey() {
        return mapKey;
    }

    public HashMap<Integer, List<String>> getMapValue() {
        return mapValue;
    }

    public double getSelfLat() {
        return selfLat;
    }

    public double getSelfLon() {
        return selfLon;
    }

    public boolean isFinished() {
        return finished;
    }

    @Override
    public void run() {
        // 1. Try fetching user latitude & longitude
        try {
            URL url = new URL("https://www.speedtest.net/speedtest-config.php");
            HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setConnectTimeout(4000);
            urlConnection.setReadTimeout(4000);
            urlConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
            int code = urlConnection.getResponseCode();

            if (code == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.contains("isp=")) {
                        try {
                            selfLat = Double.parseDouble(line.split("lat=\"")[1].split(" ")[0].replace("\"", ""));
                            selfLon = Double.parseDouble(line.split("lon=\"")[1].split(" ")[0].replace("\"", ""));
                        } catch (Exception e) {
                            selfLat = 30.3753;
                            selfLon = 69.3451;
                        }
                        break;
                    }
                }
                br.close();
            }
        } catch (Exception ex) {
            selfLat = 30.3753;
            selfLon = 69.3451;
        }

        // 2. Try fetching Ookla speedtest servers list
        int count = 0;
        try {
            URL url = new URL("https://www.speedtest.net/speedtest-servers-static.php");
            HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setConnectTimeout(5000);
            urlConnection.setReadTimeout(5000);
            urlConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
            int code = urlConnection.getResponseCode();

            if (code == 200) {
                BufferedReader br = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.contains("<server url")) {
                        try {
                            String uploadAddress = line.split("server url=\"")[1].split("\"")[0];
                            String lat = line.split("lat=\"")[1].split("\"")[0];
                            String lon = line.split("lon=\"")[1].split("\"")[0];
                            String name = line.split("name=\"")[1].split("\"")[0];
                            String country = line.split("country=\"")[1].split("\"")[0];
                            String cc = line.split("cc=\"")[1].split("\"")[0];
                            String sponsor = line.split("sponsor=\"")[1].split("\"")[0];
                            String host = line.split("host=\"")[1].split("\"")[0];
                            List<String> ls = Arrays.asList(lat, lon, name, country, cc, sponsor, host);
                            mapKey.put(count, uploadAddress);
                            mapValue.put(count, ls);
                            count++;
                        } catch (Exception ignored) { }
                    }
                }
                br.close();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // 3. Fallback Servers if mapKey is empty
        if (mapKey.isEmpty()) {
            mapKey.put(0, "https://speed.cloudflare.com/");
            mapValue.put(0, Arrays.asList("30.37", "69.34", "Cloudflare Server", "Global", "US", "Cloudflare", "speed.cloudflare.com"));

            mapKey.put(1, "https://speedtest.tele2.net/");
            mapValue.put(1, Arrays.asList("52.37", "4.89", "Tele2 Server", "Netherlands", "NL", "Tele2", "speedtest.tele2.net"));

            mapKey.put(2, "https://proof.ovh.net/");
            mapValue.put(2, Arrays.asList("50.62", "3.05", "OVH Telecom", "France", "FR", "OVH", "proof.ovh.net"));
        }

        finished = true;
    }
}
