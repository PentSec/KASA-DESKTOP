package com.tplink.hellotp.util;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class ConsentUrlHelper {

    public enum UserConsentType {
        TOU,
        TOS,
        PP
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22956a;

        static {
            int[] iArr = new int[UserConsentType.values().length];
            f22956a = iArr;
            try {
                iArr[UserConsentType.TOU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22956a[UserConsentType.TOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22956a[UserConsentType.PP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static String a(Context context, UserConsentType userConsentType) {
        int i11 = a.f22956a[userConsentType.ordinal()];
        if (i11 == 1) {
            com.tplink.libbaseui.base.core.m.j();
            return "https://privacy.tp-link.com/app/kasa/tou";
        }
        if (i11 == 2) {
            com.tplink.libbaseui.base.core.m.j();
            return "https://privacy.tp-link.com/others/Kasa/sa";
        }
        if (i11 != 3) {
            return "";
        }
        com.tplink.libbaseui.base.core.m.j();
        return "https://privacy.tp-link.com/app/Kasa/privacy";
    }
}
