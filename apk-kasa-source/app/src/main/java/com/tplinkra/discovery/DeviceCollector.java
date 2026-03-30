package com.tplinkra.discovery;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.DiscoveryType;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface DeviceCollector {
    void b(List<DeviceContext> list, String str, DiscoveryType discoveryType);

    void c(String str, DiscoveryType discoveryType);

    void d(String str, DiscoveryType discoveryType);

    void e(DeviceContext deviceContext, List<DeviceContext> list, String str, DiscoveryType discoveryType);

    void f(DeviceContext deviceContext);
}
