package s3;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f88668a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f88669b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    @Nullable
    public static String a(long position, long length) {
        if (position == 0 && length == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("bytes=");
        sb2.append(position);
        sb2.append("-");
        if (length != -1) {
            sb2.append((position + length) - 1);
        }
        return sb2.toString();
    }

    public static long b(@Nullable String contentLengthHeader, @Nullable String contentRangeHeader) {
        long j11;
        if (TextUtils.isEmpty(contentLengthHeader)) {
            j11 = -1;
        } else {
            try {
                j11 = Long.parseLong(contentLengthHeader);
            } catch (NumberFormatException unused) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(contentLengthHeader).length() + 28);
                sb2.append("Unexpected Content-Length [");
                sb2.append(contentLengthHeader);
                sb2.append("]");
                s.c("HttpUtil", sb2.toString());
                j11 = -1;
            }
        }
        if (TextUtils.isEmpty(contentRangeHeader)) {
            return j11;
        }
        Matcher matcher = f88668a.matcher(contentRangeHeader);
        if (!matcher.matches()) {
            return j11;
        }
        try {
            long j12 = (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(2))) - Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)))) + 1;
            if (j11 < 0) {
                return j12;
            }
            if (j11 == j12) {
                return j11;
            }
            StringBuilder sb3 = new StringBuilder(String.valueOf(contentLengthHeader).length() + 26 + String.valueOf(contentRangeHeader).length());
            sb3.append("Inconsistent headers [");
            sb3.append(contentLengthHeader);
            sb3.append("] [");
            sb3.append(contentRangeHeader);
            sb3.append("]");
            s.h("HttpUtil", sb3.toString());
            return Math.max(j11, j12);
        } catch (NumberFormatException unused2) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(contentRangeHeader).length() + 27);
            sb4.append("Unexpected Content-Range [");
            sb4.append(contentRangeHeader);
            sb4.append("]");
            s.c("HttpUtil", sb4.toString());
            return j11;
        }
    }

    public static long c(@Nullable String contentRangeHeader) {
        if (TextUtils.isEmpty(contentRangeHeader)) {
            return -1L;
        }
        Matcher matcher = f88669b.matcher(contentRangeHeader);
        if (matcher.matches()) {
            return Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
        }
        return -1L;
    }
}
