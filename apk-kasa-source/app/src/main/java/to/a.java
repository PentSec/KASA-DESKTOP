package to;

import android.content.Context;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: TimeTextUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002\u001a\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002\u001a\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0002¨\u0006\f"}, d2 = {"Landroid/content/Context;", "context", "", "timeInMinutes", "", "a", "b", "timeInSeconds", "c", "d", "n", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final String a(Context context, int i11) {
        j.h(context, "context");
        if (i11 < 0) {
            return "";
        }
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        StringBuilder sb2 = new StringBuilder();
        if (i12 > 0) {
            String string = context.getString(i12 == 1 ? R.string.common_hour : R.string.common_hours, Integer.valueOf(i12));
            j.g(string, "context.getString(\n     …on_hours, hours\n        )");
            sb2.append(string);
        }
        if (i12 == 0 || i13 > 0) {
            sb2.append(SSLClient.WHITE_SPACE);
            String string2 = context.getString(i13 == 1 ? R.string.time_minute : R.string.time_minutes, Integer.valueOf(i13));
            j.g(string2, "context.getString(\n     …inutes, minutes\n        )");
            sb2.append(string2);
        }
        String string3 = sb2.toString();
        j.g(string3, "text.toString()");
        return StringsKt__StringsKt.F0(string3).toString();
    }

    public static final String b(Context context, int i11) {
        j.h(context, "context");
        if (i11 < 0) {
            return "";
        }
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        StringBuilder sb2 = new StringBuilder();
        if (i12 > 0) {
            String string = context.getString(i12 == 1 ? R.string.common_hr : R.string.plug_time_unit_hrs);
            j.g(string, "context.getString(\n     …g_time_unit_hrs\n        )");
            sb2.append(i12 + ' ' + string);
        }
        if (i12 == 0 || i13 > 0) {
            String string2 = context.getString(R.string.plug_time_unit_min);
            j.g(string2, "context.getString(R.string.plug_time_unit_min)");
            sb2.append(' ' + i13 + ' ' + string2);
        }
        String string3 = sb2.toString();
        j.g(string3, "text.toString()");
        return StringsKt__StringsKt.F0(string3).toString();
    }

    public static final String c(Context context, int i11) {
        j.h(context, "context");
        if (i11 < 0) {
            return "";
        }
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        StringBuilder sb2 = new StringBuilder();
        if (i12 > 0) {
            String string = context.getString(i12 == 1 ? R.string.time_minute : R.string.time_minutes, Integer.valueOf(i12));
            j.g(string, "context.getString(\n     …me_minutes, min\n        )");
            sb2.append(string);
        }
        if (i12 == 0 || i13 > 0) {
            String string2 = context.getString(i13 == 1 ? R.string.time_second : R.string.time_seconds, Integer.valueOf(i13));
            j.g(string2, "context.getString(\n     …me_seconds, sec\n        )");
            sb2.append(' ' + string2);
        }
        String string3 = sb2.toString();
        j.g(string3, "text.toString()");
        return StringsKt__StringsKt.F0(string3).toString();
    }

    public static final String d(Context context, int i11) {
        j.h(context, "context");
        if (i11 < 0) {
            return "";
        }
        return e(i11 / 60) + ':' + e(i11 % 60);
    }

    public static final String e(int i11) {
        if (i11 < 0) {
            return null;
        }
        if (i11 > 9) {
            return String.valueOf(i11);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('0');
        sb2.append(i11);
        return sb2.toString();
    }
}
