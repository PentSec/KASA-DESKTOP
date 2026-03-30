package com.tplink.hellotp.tpanalytics;

import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplinkra.legalese.model.ConsentEntry;
import com.tplinkra.legalese.model.UserConsent;
import s30.e;
import x7.i;

/* JADX INFO: compiled from: AnalyticsAgent.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static boolean b(i iVar) {
        ConsentEntry consentEntryC;
        i.u();
        UserConsent userConsentC = rh.b.f(i.e()).c();
        if (userConsentC == null || (consentEntryC = f9.a.c(userConsentC, ElectiveConsentType.ANONYMOUS_ANALYTICS)) == null) {
            return false;
        }
        return f9.a.d(consentEntryC);
    }

    public static void d(i iVar, boolean z11) {
        if (z11) {
            e.p().c();
        } else {
            e.p().b();
        }
    }

    public static void a(b bVar) {
    }

    public static void c(b bVar) {
    }

    public static void e(b bVar) {
    }
}
