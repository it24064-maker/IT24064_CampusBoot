package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@Controller
public class TailorController {

    @GetMapping("/")
    public String home() {
        return "calculator";
    }

    @PostMapping("/api/calculate")
    @ResponseBody
    public Map<String, String> calculate(@RequestBody Map<String, Object> data) {
        String type = data.get("garmentType").toString();
        double L = Double.parseDouble(data.get("length").toString());
        double C = Double.parseDouble(data.get("chest").toString());
        double S = Double.parseDouble(data.get("sleeve").toString());
        double W = Double.parseDouble(data.get("width").toString());

        double totalInches = 0;
        String nameBn = "";

        if (type.equals("SHIRT")) {
            nameBn = "শার্ট";
            totalInches = (W >= 54) ? (L + S + 12) : ((L * 2) + S + 12);
        } else if (type.equals("BLOUSE")) {
            nameBn = "ব্লাউজ";
            totalInches = (C > 38 || W <= 36) ? ((L * 2) + S + 6) : (L + S + 8);
        } else if (type.equals("KAMEEZ")) {
            nameBn = "কামিজ";
            totalInches = (W >= 54) ? (L + S + 10) : ((L * 2) + S + 8);
        } else if (type.equals("PANJABI")) {
            nameBn = "পাঞ্জাবি";
            totalInches = (W >= 54) ? (L + S + 15) : ((L * 2) + S + 15);
        }

        double yards = totalInches / 36.0;
        double meters = totalInches / 39.37;

        int fullYards = (int) yards;
        int gira = (int) Math.round((yards - fullYards) * 16);
        if (gira == 16) { fullYards++; gira = 0; }

        Map<String, String> response = new HashMap<>();
        response.put("garment", nameBn);
        response.put("tailorFormat", fullYards + " গজ " + gira + " গিরা");
        response.put("yards", String.format("%.2f গজ", yards));
        response.put("meters", String.format("%.2f মিটার", meters));

        return response;
    }
}