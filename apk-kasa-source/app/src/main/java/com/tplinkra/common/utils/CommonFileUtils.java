package com.tplinkra.common.utils;

import ch0.c;
import ch0.d;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.File;
import java.net.URL;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.joda.time.format.a;
import org.joda.time.format.b;

/* JADX INFO: loaded from: classes7.dex */
public class CommonFileUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f72514a = a.e("MM.dd.yyyy-HH.mm.ss");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f72515b = "%s_%s_%s.json";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f72516c = "%s_%s.json";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f72517d = a.e("yyyy");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f72518e = a.e("yyyy.MM");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f72519f = a.e("yyyy.MM.dd");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f72520g = a.e("yyyy.MM.dd-HH");

    public static boolean a(String str) {
        if (Utils.h0(str)) {
            return false;
        }
        String strTrim = str.trim();
        return !b(strTrim) && strTrim.startsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR);
    }

    public static boolean b(String str) {
        if (Utils.h0(str)) {
            return false;
        }
        String strTrim = str.trim();
        return strTrim.startsWith(SSLClient.HTTP_PREFIX) || strTrim.startsWith(SSLClient.HTTPS_PREFIX);
    }

    public static String c(String str) {
        try {
            return a(str) ? c.r(new File(str)) : b(str) ? d.l(new URL(str)) : str;
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
