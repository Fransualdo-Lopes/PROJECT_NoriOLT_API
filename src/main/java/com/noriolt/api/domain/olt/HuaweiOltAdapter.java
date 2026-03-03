package com.noriolt.api.domain.olt;

import com.noriolt.api.entity.Olt;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class HuaweiOltAdapter implements OltAdapter {

    @Override
    public OltVendor getVendor() {
        return OltVendor.HUAWEI;
    }

    @Override
    public boolean testConnection(Olt olt) {
        // FUTURO:
        // SSH / Telnet / Netconf / API REST
        return true;
    }

    @Override
    public Map<String, String> getSystemInfo(Olt olt) {
        Map<String, String> info = new HashMap<>();
        info.put("vendor", "Huawei");
        info.put("model", "MA5800-X17");
        info.put("version", "V200R019C10");
        info.put("uptime", "120 days");

        return info;
    }
}
