package com.tplinkra.common.flags;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.SDKConfig;
import com.tplinkra.iot.config.flags.FlagConfig;
import com.tplinkra.iot.config.flags.FlagsConfig;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class Flags {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, FlagConfig> f72336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f72337b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static FlagConfig f72338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static FlagsConfig f72339d;

    private static FlagConfig a(String str) {
        if (!d()) {
            return null;
        }
        FlagConfig flagConfig = f72336a.get(str);
        if (flagConfig != null) {
            if ("flag-not-available".equals(flagConfig.getName())) {
                return null;
            }
            return flagConfig;
        }
        FlagConfig flagConfigB = f72339d.b(str);
        if (flagConfigB == null) {
            flagConfigB = f72338c;
        }
        f72336a.put(str, flagConfigB);
        if ("flag-not-available".equals(flagConfigB.getName())) {
            return null;
        }
        return flagConfigB;
    }

    public static boolean b(String str) {
        return c(str, null);
    }

    public static boolean c(String str, String str2) {
        FlagConfig flagConfigA = a(str);
        if (flagConfigA == null) {
            return false;
        }
        if (flagConfigA.getEnableAt() != null && flagConfigA.getDisableAt() != null) {
            Date date = new Date();
            if (!date.after(flagConfigA.getEnableAt()) || !date.before(flagConfigA.getDisableAt())) {
                return false;
            }
        } else if (flagConfigA.getEnableAt() != null) {
            if (new Date().before(flagConfigA.getEnableAt())) {
                return false;
            }
        } else if (flagConfigA.getDisableAt() != null && new Date().after(flagConfigA.getDisableAt())) {
            return false;
        }
        if (Utils.h0(flagConfigA.getValue()) || Utils.h0(str2)) {
            return true;
        }
        return flagConfigA.getValue().trim().equals(str2.trim());
    }

    private static boolean d() {
        if (f72336a != null) {
            return true;
        }
        FlagsConfig flags = f72339d;
        if (flags == null) {
            SDKConfig config = Configuration.getConfig();
            if (config == null || (flags = config.getFlags()) == null) {
                return false;
            }
            f72339d = flags;
        }
        if (flags.getFlag() == null || flags.getFlag().size() == 0) {
            return false;
        }
        synchronized (f72337b) {
            f72336a = new HashMap(flags.getFlag().size());
            FlagConfig flagConfig = new FlagConfig();
            f72338c = flagConfig;
            flagConfig.setName("flag-not-available");
        }
        return true;
    }
}
