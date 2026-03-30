package com.tplink.sdk_shim.net;

import android.net.Network;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.transport.URLConnectionProvider;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import x7.l;

/* JADX INFO: loaded from: classes6.dex */
public class KasaHTTPURLConnectionProvider implements URLConnectionProvider<URLConnection> {
    protected static volatile URLConnectionProvider INSTANCE;
    private URL url;
    private static SDKLogger logger = SDKLogger.v(KasaHTTPURLConnectionProvider.class);
    protected static final Object LOCK = new Object();

    public static URLConnectionProvider getInstance() {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new KasaHTTPURLConnectionProvider();
            }
        }
        return INSTANCE;
    }

    public boolean isValid(URLConnection uRLConnection) {
        return true;
    }

    @Override // com.tplinkra.network.transport.URLConnectionProvider
    public void setURL(URL url) {
        this.url = url;
    }

    @Override // com.tplinkra.network.transport.URLConnectionProvider
    public URLConnection getUrlConnection() {
        logger.k("getUrlConnection");
        Network networkU = l.x().u();
        if (networkU != null) {
            try {
                return networkU.openConnection(this.url);
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        try {
            return this.url.openConnection();
        } catch (IOException e12) {
            e12.printStackTrace();
            return null;
        }
    }
}
