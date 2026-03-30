package com.tplink.iot.Utils.extension;

import android.content.Context;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeFormatUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a(\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u001a\u001e\u0010\t\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Ljava/util/Date;", "Landroid/content/Context;", "context", "Ljava/util/TimeZone;", "timeZone", "Ljava/util/Locale;", AuthenticationConstants.FACET_LOCALE, "", "a", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class v {
    public static final String a(Date date, Context context, TimeZone timeZone, Locale locale) {
        kotlin.jvm.internal.j.h(date, "<this>");
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        kotlin.jvm.internal.j.h(locale, "locale");
        return e00.a.r(date, context == null ? false : com.tplink.libbaseui.base.utils.y.u(context) ? "H:mm:ss" : "h:mm:ss a", timeZone, locale);
    }

    public static /* synthetic */ String b(Date date, Context context, TimeZone timeZone, Locale locale, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            timeZone = TimeZone.getDefault();
            kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        }
        if ((i11 & 4) != 0) {
            locale = Locale.getDefault();
            kotlin.jvm.internal.j.g(locale, "getDefault()");
        }
        return a(date, context, timeZone, locale);
    }

    public static final String c(Date date, TimeZone timeZone, Locale locale) {
        kotlin.jvm.internal.j.h(date, "<this>");
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        kotlin.jvm.internal.j.h(locale, "locale");
        return e00.a.r(date, "MMM dd, yyyy", timeZone, locale);
    }

    public static /* synthetic */ String d(Date date, TimeZone timeZone, Locale locale, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            timeZone = TimeZone.getDefault();
            kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        }
        if ((i11 & 2) != 0) {
            locale = Locale.getDefault();
            kotlin.jvm.internal.j.g(locale, "getDefault()");
        }
        return c(date, timeZone, locale);
    }
}
