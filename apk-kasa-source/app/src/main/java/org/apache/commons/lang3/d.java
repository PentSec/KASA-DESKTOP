package org.apache.commons.lang3;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.Writer;
import jh0.g;
import jh0.h;
import jh0.j;
import jh0.k;
import org.apache.commons.lang3.text.translate.NumericEntityUnescaper;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: StringEscapeUtils.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jh0.b f84753a = new jh0.f(new String[]{SSLClient.DOUBLE_QUOTATION, "\\\""}, new String[]{SSLClient.ESCAPE, "\\\\"}).e(new jh0.f(jh0.d.i())).e(jh0.e.h(32, BR.liveTagVisible));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jh0.b f84754b = new jh0.a(new jh0.f(new String[]{"'", "\\'"}, new String[]{SSLClient.DOUBLE_QUOTATION, "\\\""}, new String[]{SSLClient.ESCAPE, "\\\\"}, new String[]{MqttTopic.TOPIC_LEVEL_SEPARATOR, "\\/"}), new jh0.f(jh0.d.i()), jh0.e.h(32, BR.liveTagVisible));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jh0.b f84755c = new jh0.a(new jh0.f(new String[]{SSLClient.DOUBLE_QUOTATION, "\\\""}, new String[]{SSLClient.ESCAPE, "\\\\"}, new String[]{MqttTopic.TOPIC_LEVEL_SEPARATOR, "\\/"}), new jh0.f(jh0.d.i()), jh0.e.h(32, BR.liveTagVisible));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final jh0.b f84756d = new jh0.a(new jh0.f(jh0.d.c()), new jh0.f(jh0.d.a()));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jh0.b f84757e = new jh0.a(new jh0.f(jh0.d.c()), new jh0.f(jh0.d.a()), new jh0.f(new String[]{"\u0000", ""}, new String[]{"\u0001", ""}, new String[]{"\u0002", ""}, new String[]{"\u0003", ""}, new String[]{"\u0004", ""}, new String[]{"\u0005", ""}, new String[]{"\u0006", ""}, new String[]{"\u0007", ""}, new String[]{"\b", ""}, new String[]{"\u000b", ""}, new String[]{"\f", ""}, new String[]{"\u000e", ""}, new String[]{"\u000f", ""}, new String[]{"\u0010", ""}, new String[]{"\u0011", ""}, new String[]{"\u0012", ""}, new String[]{"\u0013", ""}, new String[]{"\u0014", ""}, new String[]{"\u0015", ""}, new String[]{"\u0016", ""}, new String[]{"\u0017", ""}, new String[]{"\u0018", ""}, new String[]{"\u0019", ""}, new String[]{"\u001a", ""}, new String[]{"\u001b", ""}, new String[]{"\u001c", ""}, new String[]{"\u001d", ""}, new String[]{"\u001e", ""}, new String[]{"\u001f", ""}, new String[]{"\ufffe", ""}, new String[]{"\uffff", ""}), g.g(BR.liveTagVisible, BR.mainViewModel), g.g(BR.maintenanceImgId, BR.playVM), new k());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jh0.b f84758f = new jh0.a(new jh0.f(jh0.d.c()), new jh0.f(jh0.d.a()), new jh0.f(new String[]{"\u0000", ""}, new String[]{"\u000b", "&#11;"}, new String[]{"\f", "&#12;"}, new String[]{"\ufffe", ""}, new String[]{"\uffff", ""}), g.g(1, 8), g.g(14, 31), g.g(BR.liveTagVisible, BR.mainViewModel), g.g(BR.maintenanceImgId, BR.playVM), new k());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final jh0.b f84759g = new jh0.a(new jh0.f(jh0.d.c()), new jh0.f(jh0.d.g()));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final jh0.b f84760h = new jh0.a(new jh0.f(jh0.d.c()), new jh0.f(jh0.d.g()), new jh0.f(jh0.d.e()));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final jh0.b f84761i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final jh0.b f84762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final jh0.b f84763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final jh0.b f84764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final jh0.b f84765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final jh0.b f84766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final jh0.b f84767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final jh0.b f84768p;

    /* JADX INFO: compiled from: StringEscapeUtils.java */
    static class a extends jh0.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f84769b = String.valueOf(StringUtil.DOUBLE_QUOTE);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final char[] f84770c = {StringUtil.COMMA, StringUtil.DOUBLE_QUOTE, StringUtil.CARRIAGE_RETURN, '\n'};

        a() {
        }

        @Override // jh0.b
        public int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
            if (i11 != 0) {
                throw new IllegalStateException("CsvEscaper should never reach the [1] index");
            }
            if (e.b(charSequence.toString(), f84770c)) {
                writer.write(charSequence.toString());
            } else {
                writer.write(34);
                String string = charSequence.toString();
                String str = f84769b;
                writer.write(e.e(string, str, str + str));
                writer.write(34);
            }
            return Character.codePointCount(charSequence, 0, charSequence.length());
        }
    }

    /* JADX INFO: compiled from: StringEscapeUtils.java */
    static class b extends jh0.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f84771b = String.valueOf(StringUtil.DOUBLE_QUOTE);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final char[] f84772c = {StringUtil.COMMA, StringUtil.DOUBLE_QUOTE, StringUtil.CARRIAGE_RETURN, '\n'};

        b() {
        }

        @Override // jh0.b
        public int b(CharSequence charSequence, int i11, Writer writer) throws IOException {
            if (i11 != 0) {
                throw new IllegalStateException("CsvUnescaper should never reach the [1] index");
            }
            if (charSequence.charAt(0) != '\"' || charSequence.charAt(charSequence.length() - 1) != '\"') {
                writer.write(charSequence.toString());
                return Character.codePointCount(charSequence, 0, charSequence.length());
            }
            String string = charSequence.subSequence(1, charSequence.length() - 1).toString();
            if (e.a(string, f84772c)) {
                StringBuilder sb2 = new StringBuilder();
                String str = f84771b;
                sb2.append(str);
                sb2.append(str);
                writer.write(e.e(string, sb2.toString(), str));
            } else {
                writer.write(charSequence.toString());
            }
            return Character.codePointCount(charSequence, 0, charSequence.length());
        }
    }

    static {
        jh0.a aVar = new jh0.a(new h(), new j(), new jh0.f(jh0.d.j()), new jh0.f(new String[]{"\\\\", SSLClient.ESCAPE}, new String[]{"\\\"", SSLClient.DOUBLE_QUOTATION}, new String[]{"\\'", "'"}, new String[]{SSLClient.ESCAPE, ""}));
        f84762j = aVar;
        f84763k = aVar;
        f84764l = aVar;
        f84765m = new jh0.a(new jh0.f(jh0.d.d()), new jh0.f(jh0.d.h()), new NumericEntityUnescaper(new NumericEntityUnescaper.OPTION[0]));
        f84766n = new jh0.a(new jh0.f(jh0.d.d()), new jh0.f(jh0.d.h()), new jh0.f(jh0.d.f()), new NumericEntityUnescaper(new NumericEntityUnescaper.OPTION[0]));
        f84767o = new jh0.a(new jh0.f(jh0.d.d()), new jh0.f(jh0.d.b()), new NumericEntityUnescaper(new NumericEntityUnescaper.OPTION[0]));
        f84768p = new b();
    }

    public static final String a(String str) {
        return f84755c.c(str);
    }
}
