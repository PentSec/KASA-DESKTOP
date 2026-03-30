package k2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: ExtractorUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static void a(boolean expression, @Nullable String message) throws ParserException {
        if (!expression) {
            throw ParserException.createForMalformedContainer(message, null);
        }
    }

    public static boolean b(i input, byte[] output, int offset, int length, boolean allowEndOfInput) throws IOException {
        try {
            return input.h(output, offset, length, allowEndOfInput);
        } catch (EOFException e11) {
            if (allowEndOfInput) {
                return false;
            }
            throw e11;
        }
    }

    public static int c(i input, byte[] target, int offset, int length) throws IOException {
        int i11 = 0;
        while (i11 < length) {
            int iE = input.e(target, offset + i11, length - i11);
            if (iE == -1) {
                break;
            }
            i11 += iE;
        }
        return i11;
    }

    public static boolean d(i input, byte[] output, int offset, int length) throws IOException {
        try {
            input.readFully(output, offset, length);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(i input, int length) throws IOException {
        try {
            input.l(length);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
