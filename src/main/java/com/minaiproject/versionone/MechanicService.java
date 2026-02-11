package com.minaiproject.versionone;

import org.springframework.stereotype.Service;

@Service
public class MechanicService {

    public IssueResponse analyze(String description) {

        description = description.toLowerCase();

        int score = 0;

    
        if(description.contains("brake") || 
           description.contains("screech") || 
           description.contains("noise while stopping")) {

            score += 30;

            return new IssueResponse(
                    "Brake Pad Issue",
                    "Brake pads may be worn out. Replace immediately.",
                    "₹2000 - ₹4000",
                    score + "%"
            );
        }

        
        if(description.contains("engine") || 
           description.contains("overheat") || 
           description.contains("temperature high")) {

            score += 40;

            return new IssueResponse(
                    "Engine Overheating",
                    "Check coolant level and radiator condition.",
                    "₹3000 - ₹8000",
                    score + "%"
            );
        }

        
        if(description.contains("battery") || 
           description.contains("not starting") || 
           description.contains("dead battery")) {

            score += 35;

            return new IssueResponse(
                    "Battery Problem",
                    "Battery may be weak. Recharge or replace.",
                    "₹2500 - ₹5000",
                    score + "%"
            );
        }

        
        if(description.contains("tyre") || 
           description.contains("puncture") || 
           description.contains("flat")) {

            score += 25;

            return new IssueResponse(
                    "Tyre Damage",
                    "Check for puncture or air leakage.",
                    "₹500 - ₹2000",
                    score + "%"
            );
        }

        
        if(description.contains("oil") || 
           description.contains("leak") || 
           description.contains("smoke")) {

            score += 30;

            return new IssueResponse(
                    "Oil Leakage",
                    "Inspect engine seals and oil level.",
                    "₹1500 - ₹6000",
                    score + "%"
            );
        }

        return new IssueResponse(
                "Unknown Issue",
                "Please visit nearest mechanic for detailed inspection.",
                "To be diagnosed",
                "20%"
        );
    }
}
