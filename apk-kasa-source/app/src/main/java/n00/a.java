package n00;

import android.content.Context;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: RtlSupportUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004\u001a\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Landroid/content/Context;", "context", "", "d", "", "ltrTime", "b", "rtlTime", "a", "utcOffset", "c", "libbaseui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final String a(String rtlTime) {
        j.h(rtlTime, "rtlTime");
        List listL0 = StringsKt__StringsKt.l0(rtlTime, new char[]{':', ' ', '-'}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        StringBuilder sb2 = new StringBuilder();
        if (arrayList.size() != 6) {
            if (arrayList.size() != 3) {
                return rtlTime;
            }
            sb2.append("" + ((Number) arrayList.get(0)).intValue() + '-');
            if (((Number) arrayList.get(1)).intValue() < 10) {
                sb2.append('0');
            }
            sb2.append("" + ((Number) arrayList.get(1)).intValue() + '-');
            if (((Number) arrayList.get(2)).intValue() < 10) {
                sb2.append('0');
            }
            sb2.append("" + ((Number) arrayList.get(2)).intValue());
            String string = sb2.toString();
            j.g(string, "strBuilder.toString()");
            return string;
        }
        sb2.append("" + ((Number) arrayList.get(0)).intValue() + '-');
        if (((Number) arrayList.get(1)).intValue() < 10) {
            sb2.append('0');
        }
        sb2.append("" + ((Number) arrayList.get(1)).intValue() + '-');
        if (((Number) arrayList.get(2)).intValue() < 10) {
            sb2.append('0');
        }
        sb2.append("" + ((Number) arrayList.get(2)).intValue() + ' ');
        if (((Number) arrayList.get(3)).intValue() < 10) {
            sb2.append('0');
        }
        sb2.append("" + ((Number) arrayList.get(3)).intValue() + ':');
        if (((Number) arrayList.get(4)).intValue() < 10) {
            sb2.append('0');
        }
        sb2.append("" + ((Number) arrayList.get(4)).intValue() + ':');
        if (((Number) arrayList.get(5)).intValue() < 10) {
            sb2.append('0');
        }
        sb2.append("" + ((Number) arrayList.get(5)).intValue());
        String string2 = sb2.toString();
        j.g(string2, "strBuilder.toString()");
        return string2;
    }

    public static final String b(String ltrTime) {
        j.h(ltrTime, "ltrTime");
        List listL0 = StringsKt__StringsKt.l0(ltrTime, new char[]{':'}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        Formatter formatter = new Formatter();
        if (arrayList.size() == 3) {
            formatter.format("%02d:%02d:%02d", arrayList.get(0), arrayList.get(1), arrayList.get(2));
            String string = formatter.toString();
            j.g(string, "fmt.toString()");
            return string;
        }
        if (arrayList.size() != 2) {
            return ltrTime;
        }
        formatter.format("%02d:%02d", arrayList.get(0), arrayList.get(1));
        String string2 = formatter.toString();
        j.g(string2, "fmt.toString()");
        return string2;
    }

    public static final String c(String utcOffset) {
        j.h(utcOffset, "utcOffset");
        if (t.C(utcOffset, "GMT-", false, 2, null)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("GMT-");
            String strSubstring = utcOffset.substring(4);
            j.g(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb2.append(b(strSubstring));
            return sb2.toString();
        }
        if (t.C(utcOffset, "GMT+", false, 2, null)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("GMT+");
            String strSubstring2 = utcOffset.substring(4);
            j.g(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb3.append(b(strSubstring2));
            return sb3.toString();
        }
        if (t.C(utcOffset, "UTC-", false, 2, null)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("UTC-");
            String strSubstring3 = utcOffset.substring(4);
            j.g(strSubstring3, "this as java.lang.String).substring(startIndex)");
            sb4.append(b(strSubstring3));
            return sb4.toString();
        }
        if (!t.C(utcOffset, "UTC+", false, 2, null)) {
            return utcOffset;
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("UTC+");
        String strSubstring4 = utcOffset.substring(4);
        j.g(strSubstring4, "this as java.lang.String).substring(startIndex)");
        sb5.append(b(strSubstring4));
        return sb5.toString();
    }

    public static final boolean d(Context context) {
        return context != null && context.getResources().getConfiguration().getLayoutDirection() == 1;
    }
}
