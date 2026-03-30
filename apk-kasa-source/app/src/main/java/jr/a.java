package jr;

import android.text.InputFilter;
import android.text.Spanned;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.util.internal.StringUtil;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.r;
import kotlin.text.t;

/* JADX INFO: compiled from: DecimalDigitsInputFilter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00152\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016R\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Ljr/a;", "Landroid/text/InputFilter;", "", "source", "", "start", "end", "Landroid/text/Spanned;", "dest", "dstart", "dend", "filter", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "a", "Ljava/util/regex/Pattern;", "mPattern", "digitBeforeDot", "digitAfterDot", "<init>", "(II)V", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements InputFilter {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Pattern mPattern;

    /* JADX INFO: renamed from: jr.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: DecimalDigitsInputFilter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Ljr/a$a;", "", "", "text", "", "a", "(Ljava/lang/String;)Ljava/lang/Float;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Float a(String text) {
            String strX;
            if (text == null || (strX = t.x(text, StringUtil.COMMA, '.', false, 4, null)) == null) {
                return null;
            }
            return r.j(strX);
        }

        private Companion() {
        }
    }

    public a(int i11, int i12) {
        this.mPattern = Pattern.compile("^\\d{0," + i11 + "}((\\.\\d{0," + i12 + "})|(\\.)?)$");
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        if (j.c(".", source)) {
            if (dest == null || dest.length() == 0) {
                return "0.";
            }
        }
        if (j.c(SSLClient.COMMA, source)) {
            if (dest == null || dest.length() == 0) {
                return "0,";
            }
        }
        CharSequence charSequence = dest;
        if (dest == null) {
            charSequence = "";
        }
        StringBuilder sb2 = new StringBuilder(charSequence);
        if (j.c("", source)) {
            sb2.replace(dstart, dend, "");
        } else {
            sb2.insert(dstart, source);
        }
        String string = sb2.toString();
        j.g(string, "builder.toString()");
        if (this.mPattern.matcher(t.x(string, StringUtil.COMMA, '.', false, 4, null)).matches()) {
            return null;
        }
        return "";
    }
}
