package com.tplink.hellotp.features.onboarding;

import android.content.Intent;
import android.os.Bundle;
import com.tplink.hellotp.util.o;
import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: compiled from: OnboardingDataTransferUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static b a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (b) o.b(intent, "EXTRA_ONBOARDING_CONTEXT", c.class, DeviceContextImpl.class);
    }

    public static b b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (b) o.d(bundle, "EXTRA_ONBOARDING_CONTEXT", c.class, DeviceContextImpl.class);
    }

    public static void c(Intent intent, b bVar) {
        o.f(intent, "EXTRA_ONBOARDING_CONTEXT", bVar);
    }

    public static void d(Bundle bundle, b bVar) {
        o.g(bundle, "EXTRA_ONBOARDING_CONTEXT", bVar);
    }
}
