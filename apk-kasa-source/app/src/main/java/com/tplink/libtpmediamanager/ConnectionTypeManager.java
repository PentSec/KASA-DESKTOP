package com.tplink.libtpmediamanager;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public enum ConnectionTypeManager {
    INSTANCE;

    private a listener;
    private final AtomicBoolean enabled = new AtomicBoolean(false);
    private final ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

    public interface a {
        void onChange(String deviceIdMD5, int connectType);
    }

    ConnectionTypeManager() {
    }

    public static String TypeToString(int connectionType) {
        return connectionType == 256 ? "Local" : connectionType == 16 ? "P2P" : connectionType == 0 ? "Relay" : connectionType == 17 ? "Upnp" : "";
    }

    public int get(String deviceIDMD5) {
        Integer num;
        if (deviceIDMD5 == null || (num = this.map.get(deviceIDMD5)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public void set(String deviceIDMD5, int connectionType) {
        if (this.enabled.get() && deviceIDMD5 != null) {
            this.map.put(deviceIDMD5, Integer.valueOf(connectionType));
            a aVar = this.listener;
            if (aVar != null) {
                aVar.onChange(deviceIDMD5, connectionType);
            }
        }
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled.get() && !enabled) {
            this.map.clear();
        }
        this.enabled.set(enabled);
    }

    public void setListener(a listener) {
        this.listener = listener;
    }
}
