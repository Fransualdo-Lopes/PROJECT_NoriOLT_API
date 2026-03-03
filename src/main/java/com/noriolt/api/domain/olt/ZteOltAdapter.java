package com.noriolt.api.domain.olt;

import com.noriolt.api.entity.Olt;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ZteOltAdapter implements OltAdapter {

    @Override
    public OltVendor getVendor() {
        return OltVendor.ZTE;
    }

    @Override
    public boolean testConnection(Olt olt) {
        return true;
    }

    @Override
    public Map<String, String> getSystemInfo(Olt olt) {
        Map<String, String> info = new HashMap<>();
        info.put("vendor", "ZTE");
        info.put("model", "ZXA10 C600");
        info.put("version", "V9.0.10");
        info.put("uptime", "98 days");

        return info;
    }
}
