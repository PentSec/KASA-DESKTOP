package m3;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: SsaDialogueFormat.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f82471e;

    private b(int startTimeIndex, int endTimeIndex, int styleIndex, int textIndex, int length) {
        this.f82467a = startTimeIndex;
        this.f82468b = endTimeIndex;
        this.f82469c = styleIndex;
        this.f82470d = textIndex;
        this.f82471e = length;
    }

    @Nullable
    public static b a(String formatLine) {
        com.google.android.exoplayer2.util.a.a(formatLine.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(formatLine.substring(7), SSLClient.COMMA);
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < strArrSplit.length; i15++) {
            String strE = com.google.common.base.a.e(strArrSplit[i15].trim());
            strE.hashCode();
            switch (strE) {
                case "end":
                    i12 = i15;
                    break;
                case "text":
                    i14 = i15;
                    break;
                case "start":
                    i11 = i15;
                    break;
                case "style":
                    i13 = i15;
                    break;
            }
        }
        if (i11 == -1 || i12 == -1 || i14 == -1) {
            return null;
        }
        return new b(i11, i12, i13, i14, strArrSplit.length);
    }
}
