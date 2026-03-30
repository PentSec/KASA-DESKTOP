package com.tplinkra.network.transport;

import java.net.URL;

/* JADX INFO: loaded from: classes7.dex */
public interface URLConnectionProvider<T> {
    T getUrlConnection();

    void setURL(URL url);
}
