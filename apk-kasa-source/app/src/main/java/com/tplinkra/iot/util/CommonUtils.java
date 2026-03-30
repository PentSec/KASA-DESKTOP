package com.tplinkra.iot.util;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.RegionEndpointConfig;
import com.tplinkra.iot.exceptions.ConfigurationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class CommonUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<String, String> f72974a;

    static {
        b();
    }

    public static <T> T a(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new ConfigurationException(str);
    }

    private static void b() {
        if (Utils.n0(Configuration.getConfig()) || Utils.n0(Configuration.getConfig().getIot()) || Utils.n0(Configuration.getConfig().getIot().getIotCloud()) || Utils.n0(Configuration.getConfig().getIot().getIotCloud().getRegionEndpoints()) || Utils.i0(Configuration.getConfig().getIot().getIotCloud().getRegionEndpoints().getEndpoint())) {
            return;
        }
        f72974a = new HashMap();
        Iterator<RegionEndpointConfig> it = Configuration.getConfig().getIot().getIotCloud().getRegionEndpoints().getEndpoint().iterator();
        while (it.hasNext()) {
            String region = it.next().getRegion();
            f72974a.put(region, region);
        }
    }

    public static List<String> getAllRegions() {
        if (Utils.j0(f72974a)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = f72974a.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
