package com.tplinkra.factory.device;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceTypeCapabilities {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SDKLogger f72671e = SDKLogger.v(DeviceTypeCapabilities.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static b f72672f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, DeviceTypeCapability> f72676d = new HashMap();

    private static class b implements Comparator<DeviceTypeCapability> {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(DeviceTypeCapability deviceTypeCapability, DeviceTypeCapability deviceTypeCapability2) {
            if (Utils.h0(deviceTypeCapability.getGroup())) {
                return 1;
            }
            if (Utils.h0(deviceTypeCapability2.getGroup())) {
                return -1;
            }
            return deviceTypeCapability.getGroup().compareToIgnoreCase(deviceTypeCapability2.getGroup());
        }
    }

    public List<DeviceTypeCapability> getCapabilities() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f72676d.values());
        Collections.sort(arrayList, f72672f);
        return arrayList;
    }

    public String getCapabilitiesLocation() {
        return this.f72674b;
    }

    public String getCapabilitiesUrl() {
        return this.f72675c;
    }

    public Set<String> getCapabilityGroups() {
        HashSet hashSet = new HashSet();
        for (DeviceTypeCapability deviceTypeCapability : this.f72676d.values()) {
            if (!Utils.h0(deviceTypeCapability.getGroup())) {
                hashSet.add(deviceTypeCapability.getGroup());
            }
        }
        return hashSet;
    }

    public String getDeviceType() {
        return this.f72673a;
    }

    public void setCapabilitiesLocation(String str) {
        this.f72674b = str;
    }

    public void setCapabilitiesUrl(String str) {
        this.f72675c = str;
    }

    public void setDeviceType(String str) {
        this.f72673a = str;
    }
}
