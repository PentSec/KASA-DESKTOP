package com.tplink.common;

import android.content.Context;
import android.text.format.DateFormat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: TimeUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/common/k;", "", "Landroid/content/Context;", "context", "", "time", "", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f10552a = new k();

    private k() {
    }

    public final String a(Context context, int time) {
        boolean z11;
        kotlin.jvm.internal.j.h(context, "context");
        boolean zIs24HourFormat = DateFormat.is24HourFormat(context);
        if (time >= 1440) {
            time -= 1440;
        }
        if (time < 720 || zIs24HourFormat) {
            z11 = false;
        } else {
            time -= 720;
            z11 = true;
        }
        int i11 = time / 60;
        if (!zIs24HourFormat && i11 == 0) {
            i11 = 12;
        }
        p pVar = p.f81172a;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Integer.valueOf(time % 60)}, 2));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        if (zIs24HourFormat) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(' ');
        sb2.append(z11 ? "PM" : "AM");
        return sb2.toString();
    }
}
