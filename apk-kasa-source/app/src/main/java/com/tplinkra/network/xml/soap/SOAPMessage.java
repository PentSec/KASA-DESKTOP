package com.tplinkra.network.xml.soap;

import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class SOAPMessage {
    public static String a(String str) {
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?><Envelope xmlns=\"http://schemas.xmlsoap.org/soap/envelope/\"><Body>" + str.replace("\n", "").replace("\r", "") + "</Body></Envelope>";
    }

    public static String b(String str) {
        if (str.indexOf("<Body>") == -1) {
            return null;
        }
        return str.substring(str.indexOf("<Body>") + 6, str.indexOf("</Body>"));
    }

    public static String c(String str) {
        if (str.indexOf("<faultstring>") == -1) {
            return null;
        }
        return str.substring(str.indexOf("<faultstring>") + 13, str.indexOf("</faultstring>"));
    }
}
