package q3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttParserUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f86972a = Pattern.compile("^NOTE([ \t].*)?$");

    @Nullable
    public static Matcher a(d0 input) {
        String strP;
        while (true) {
            String strP2 = input.p();
            if (strP2 == null) {
                return null;
            }
            if (f86972a.matcher(strP2).matches()) {
                do {
                    strP = input.p();
                    if (strP != null) {
                    }
                } while (!strP.isEmpty());
            } else {
                Matcher matcher = f.f86946a.matcher(strP2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(d0 input) {
        String strP = input.p();
        return strP != null && strP.startsWith("WEBVTT");
    }

    public static float c(String s11) throws NumberFormatException {
        if (s11.endsWith("%")) {
            return Float.parseFloat(s11.substring(0, s11.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String timestamp) throws NumberFormatException {
        String[] strArrJ0 = s0.J0(timestamp, "\\.");
        long j11 = 0;
        for (String str : s0.I0(strArrJ0[0], SSLClient.COLON)) {
            j11 = (j11 * 60) + Long.parseLong(str);
        }
        long j12 = j11 * 1000;
        if (strArrJ0.length == 2) {
            j12 += Long.parseLong(strArrJ0[1]);
        }
        return j12 * 1000;
    }

    public static void e(d0 input) throws ParserException {
        int iE = input.e();
        if (b(input)) {
            return;
        }
        input.P(iE);
        String strValueOf = String.valueOf(input.p());
        throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(strValueOf) : new String("Expected WEBVTT. Got "), null);
    }
}
