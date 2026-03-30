package g80;

import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: SdCardUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\u001a\u0016\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000\u001a\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0000\"\u0014\u0010\t\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0004\u0010\b\"\u0014\u0010\f\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\b\"\u0014\u0010\u000e\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\b¨\u0006\u000f"}, d2 = {"", "space1", "space2", "", "b", "space", "", "a", "Ljava/lang/String;", "GB", "MB", "c", "KB", "d", "B", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f76477a = "GB";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f76478b = "MB";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f76479c = "KB";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f76480d = "B";

    public static final double a(String space) {
        double d11;
        double d12;
        kotlin.jvm.internal.j.h(space, "space");
        String str = f76477a;
        if (StringsKt__StringsKt.F(space, str, false, 2, null)) {
            d11 = Double.parseDouble(kotlin.text.t.y(space, str, "", false, 4, null));
            d12 = 1048576;
        } else {
            String str2 = f76478b;
            if (!StringsKt__StringsKt.F(space, str2, false, 2, null)) {
                String str3 = f76479c;
                if (StringsKt__StringsKt.F(space, str3, false, 2, null)) {
                    return Double.parseDouble(kotlin.text.t.y(space, str3, "", false, 4, null));
                }
                String str4 = f76480d;
                if (StringsKt__StringsKt.F(space, str4, false, 2, null)) {
                    return Double.parseDouble(kotlin.text.t.y(space, str4, "", false, 4, null)) / ((double) 1024);
                }
                return 0.0d;
            }
            d11 = Double.parseDouble(kotlin.text.t.y(space, str2, "", false, 4, null));
            d12 = 1024;
        }
        return d11 * d12;
    }

    public static final int b(String space1, String space2) {
        kotlin.jvm.internal.j.h(space1, "space1");
        kotlin.jvm.internal.j.h(space2, "space2");
        double dA = a(space1);
        double dA2 = a(space2);
        if (dA > dA2) {
            return 1;
        }
        return dA == dA2 ? 0 : -1;
    }
}
