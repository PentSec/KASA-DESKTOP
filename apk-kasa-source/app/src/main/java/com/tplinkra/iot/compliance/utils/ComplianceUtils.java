package com.tplinkra.iot.compliance.utils;

import com.tplinkra.common.flags.Flags;

/* JADX INFO: loaded from: classes7.dex */
public class ComplianceUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f72813a = "%s/%s/%s";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f72814b = "%s/%s.json";

    public static class Extensions {
    }

    public static String a(String str, String str2, String str3, String str4) {
        return String.format(f72814b, b(str, str2, str3), str4);
    }

    public static String b(String str, String str2, String str3) {
        return String.format(f72813a, str, str2, str3);
    }

    public static boolean c() {
        return Flags.b("compliance.enabled");
    }
}
