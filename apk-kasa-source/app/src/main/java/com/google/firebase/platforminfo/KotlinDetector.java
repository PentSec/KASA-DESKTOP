package com.google.firebase.platforminfo;

import androidx.annotation.Nullable;
import pf0.d;

/* JADX INFO: loaded from: classes2.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    @Nullable
    public static String detectVersion() {
        try {
            return d.f86516f.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
