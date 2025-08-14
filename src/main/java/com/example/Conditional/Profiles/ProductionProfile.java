package com.example.Conditional.Profiles;

import com.example.Conditional.Interfaces.SystemProfile;

public class ProductionProfile implements SystemProfile {
    @Override
    public String getProfile() {
        return "Current profile is production";
    }
}
