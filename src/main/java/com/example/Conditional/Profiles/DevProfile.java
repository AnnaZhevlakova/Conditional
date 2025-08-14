package com.example.Conditional.Profiles;

import com.example.Conditional.Interfaces.SystemProfile;

public class DevProfile implements SystemProfile {
    @Override
    public String getProfile() {
        return "Current profile is dev";
    }
}
