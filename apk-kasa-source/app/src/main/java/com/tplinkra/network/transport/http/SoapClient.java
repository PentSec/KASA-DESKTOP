package com.tplinkra.network.transport.http;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class SoapClient extends HttpClient {
    public SoapClient(String str, String str2, String str3, String str4) {
        super(str, str2);
        setRequest(str4);
        setContentType("text/xml");
        if (Utils.k0(str3)) {
            b("SOAPAction", str3);
        }
    }
}
