package com.tplink.libtpmediastatistics.utils;

/* JADX INFO: loaded from: classes6.dex */
public class StatisticsRemoteServerInfoUtils {
    public static final String STAT_HOST = "analytics.tplinkcloud.com";
    public static final String STAT_HOST_BETA = "analytics-beta.tplinkcloud.com";

    public static String getStatServerName(String appServerName) {
        return (appServerName == null || !appServerName.endsWith("beta.tplinkcloud.com")) ? STAT_HOST : STAT_HOST_BETA;
    }
}
