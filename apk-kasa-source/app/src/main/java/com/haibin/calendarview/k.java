package com.haibin.calendarview;

import android.content.Context;

/* JADX INFO: compiled from: TrunkBranchAnnals.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f9447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f9448b;

    public static void a(Context context) {
        if (f9447a != null) {
            return;
        }
        f9447a = context.getResources().getStringArray(f.trunk_string_array);
        f9448b = context.getResources().getStringArray(f.branch_string_array);
    }
}
