package com.tplinkra.network;

import com.tplinkra.common.helpers.Config;
import com.tplinkra.common.helpers.ConfigHelper;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.io.IOException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkConfig implements Config {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SDKLogger f73314b = SDKLogger.w(NetworkConfig.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile NetworkConfig f73315c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ConfigHelper f73316a = new ConfigHelper("network-config.properties");

    private NetworkConfig() throws IOException {
    }

    public static NetworkConfig getInstance() {
        if (f73315c == null) {
            synchronized (Config.class) {
                if (f73315c == null) {
                    try {
                        f73315c = new NetworkConfig();
                    } catch (IOException e11) {
                        f73314b.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
                        throw new RuntimeException(e11);
                    }
                }
            }
        }
        return f73315c;
    }

    public int a(String str, int i11) {
        return Utils.h0(str) ? i11 : Utils.K(this.f73316a.getProperty(str), i11);
    }

    @Override // com.tplinkra.common.helpers.Config
    public String getProperty(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        return this.f73316a.getProperty(str);
    }
}
