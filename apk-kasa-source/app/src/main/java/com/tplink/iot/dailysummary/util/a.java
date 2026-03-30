package com.tplink.iot.dailysummary.util;

import android.app.Activity;
import android.content.Context;
import android.text.format.DateUtils;
import androidx.core.app.NotificationCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.dailysummary.network.bean.common.Summary;
import com.tplink.iot.dailysummary.network.bean.common.SummaryImage;
import com.tplink.iot.dailysummary.network.bean.result.SummaryResult;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import eq.SummaryItem;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.s;

/* JADX INFO: compiled from: MethodUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b\u001a\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b\u001a\f\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u00020\u0010\u001a\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002¨\u0006\u0015"}, d2 = {"Landroid/content/Context;", "context", "", "date", "b", "Landroid/app/Activity;", "activity", NotificationCompat.CATEGORY_MESSAGE, "", "long", "Lpf0/j;", "c", "Lcom/tplink/iot/dailysummary/network/bean/result/SummaryResult;", "chooseAllStrategy", "Leq/a;", "f", "Lcom/tplink/iot/dailysummary/network/bean/common/Summary;", "e", "dateStr", "Lcom/tplink/libbaseui/base/widget/calendar/a;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final com.tplink.libbaseui.base.widget.calendar.a a(String dateStr) {
        j.h(dateStr, "dateStr");
        if (dateStr.length() < 10) {
            throw new RuntimeException("datestrToOnedayinfo Exception: dateStr.length < 10");
        }
        int iCharAt = 0;
        int iCharAt2 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            iCharAt2 = (iCharAt2 * 10) + (dateStr.charAt(i11) - '0');
        }
        int iCharAt3 = 0;
        for (int i12 = 5; i12 < 7; i12++) {
            iCharAt3 = (iCharAt3 * 10) + (dateStr.charAt(i12) - '0');
        }
        for (int i13 = 8; i13 < 10; i13++) {
            iCharAt = (iCharAt * 10) + (dateStr.charAt(i13) - '0');
        }
        return new com.tplink.libbaseui.base.widget.calendar.a(iCharAt2, iCharAt3, iCharAt);
    }

    public static final String b(Context context, String date) {
        j.h(context, "context");
        j.h(date, "date");
        if (!new Regex("\\d+-\\d+-\\d+").matches(date)) {
            return "";
        }
        List listM0 = StringsKt__StringsKt.m0(date, new String[]{"-"}, false, 0, 6, null);
        if (listM0.size() != 3) {
            return "";
        }
        Integer numK = s.k((String) listM0.get(0));
        Integer numK2 = s.k((String) listM0.get(1));
        Integer numK3 = s.k((String) listM0.get(2));
        if (numK == null || numK2 == null || numK3 == null) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(numK.intValue(), numK2.intValue() - 1, numK3.intValue());
        String dateTime = DateUtils.formatDateTime(context, calendar.getTimeInMillis(), 524308);
        j.g(dateTime, "formatDateTime(\n        …EAR\n                    )");
        return dateTime;
    }

    public static final void c(Activity activity, String msg, boolean z11) {
        j.h(activity, "activity");
        j.h(msg, "msg");
        TSnackbar.D(TSnackbar.s(activity), msg, z11 ? 0 : -1, wb0.a.a(activity, 10.0f)).O();
    }

    public static /* synthetic */ void d(Activity activity, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        c(activity, str, z11);
    }

    public static final SummaryItem e(Summary summary) {
        j.h(summary, "<this>");
        String date = summary.getDate();
        if (date == null) {
            return null;
        }
        int status = summary.getStatus();
        String uuid = summary.getUuid();
        Integer clipSize = summary.getClipSize();
        if (clipSize == null) {
            clipSize = 0;
        }
        SummaryImage image = summary.getImage();
        String strategy = summary.getStrategy();
        boolean zC = strategy != null ? j.c("basic", strategy) : false;
        boolean zIsEncrypt = summary.isEncrypt();
        Long duration = summary.getDuration();
        if (duration == null) {
            duration = 0L;
        }
        j.g(clipSize, "this.clipSize ?: 0");
        int iIntValue = clipSize.intValue();
        j.g(duration, "this.duration ?: 0");
        return new SummaryItem(date, status, uuid, image, iIntValue, false, false, false, zC, zIsEncrypt, duration.longValue(), BR.visible, null);
    }

    public static final SummaryItem f(SummaryResult summaryResult, boolean z11) {
        List<Summary> summaryList;
        Summary summary;
        j.h(summaryResult, "<this>");
        String date = summaryResult.getDate();
        if (date != null && (summaryList = summaryResult.getSummaryList()) != null && (summary = (Summary) CollectionsKt___CollectionsKt.N(summaryList)) != null) {
            if (!((summary.getStatus() == -6 || summary.getStatus() == -7 || summary.getStatus() == -8) ? false : true)) {
                summary = null;
            }
            if (summary != null) {
                int status = summary.getStatus();
                String uuid = summary.getUuid();
                Integer clipSize = summary.getClipSize();
                if (clipSize == null) {
                    clipSize = 0;
                }
                SummaryImage image = summary.getImage();
                String strategy = summary.getStrategy();
                boolean zC = strategy != null ? j.c("basic", strategy) : z11;
                boolean zIsEncrypt = summary.isEncrypt();
                Long duration = summary.getDuration();
                if (duration == null) {
                    duration = 0L;
                }
                j.g(clipSize, "it.clipSize ?: 0");
                int iIntValue = clipSize.intValue();
                j.g(duration, "it.duration ?: 0");
                return new SummaryItem(date, status, uuid, image, iIntValue, false, false, false, zC, zIsEncrypt, duration.longValue(), BR.visible, null);
            }
        }
        return null;
    }

    public static /* synthetic */ SummaryItem g(SummaryResult summaryResult, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return f(summaryResult, z11);
    }
}
