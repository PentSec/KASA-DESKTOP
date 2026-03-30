package com.samskivert.mustache;

import com.samskivert.mustache.MustacheException;
import com.samskivert.mustache.e;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: Mustache.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final u f10292a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final l f10293b = new b();

    /* JADX INFO: compiled from: Mustache.java */
    class a implements u {
        a() {
        }

        @Override // com.samskivert.mustache.d.u
        public Reader a(String str) {
            throw new UnsupportedOperationException("Template loading not configured");
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    class b implements l {
        b() {
        }

        @Override // com.samskivert.mustache.d.l
        public String a(Object obj) {
            return String.valueOf(obj);
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final f f10294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final boolean f10295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final List<e.f> f10296c = new ArrayList();

        /* JADX INFO: compiled from: Mustache.java */
        class a extends c {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f10297d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f10298e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ c f10299f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar, boolean z11, String str, int i11, c cVar) {
                super(fVar, z11);
                this.f10297d = str;
                this.f10298e = i11;
                this.f10299f = cVar;
            }

            @Override // com.samskivert.mustache.d.c
            protected c a(String str, int i11) {
                c.g(this.f10297d, str, i11);
                this.f10299f.f10296c.add(new s(this.f10294a, str, super.e(), this.f10298e));
                return this.f10299f;
            }

            @Override // com.samskivert.mustache.d.c
            public e.f[] e() {
                throw new MustacheParseException("Section missing close tag '" + this.f10297d + "'", this.f10298e);
            }
        }

        /* JADX INFO: compiled from: Mustache.java */
        class b extends c {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f10301d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f10302e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ c f10303f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(f fVar, boolean z11, String str, int i11, c cVar) {
                super(fVar, z11);
                this.f10301d = str;
                this.f10302e = i11;
                this.f10303f = cVar;
            }

            @Override // com.samskivert.mustache.d.c
            protected c a(String str, int i11) {
                c.g(this.f10301d, str, i11);
                this.f10303f.f10296c.add(new n(this.f10294a, str, super.e(), this.f10302e));
                return this.f10303f;
            }

            @Override // com.samskivert.mustache.d.c
            public e.f[] e() {
                throw new MustacheParseException("Inverted section missing close tag '" + this.f10301d + "'", this.f10302e);
            }
        }

        public c(f fVar, boolean z11) {
            this.f10294a = fVar;
            this.f10295b = z11;
        }

        protected static void f(String str, int i11) {
            if (str.indexOf(10) == -1 && str.indexOf(13) == -1) {
                return;
            }
            throw new MustacheParseException("Invalid tag name: contains newline '" + str + "'", i11);
        }

        protected static void g(String str, String str2, int i11) {
            if (str.equals(str2)) {
                return;
            }
            throw new MustacheParseException("Section close tag with mismatched open tag '" + str2 + "' != '" + str + "'", i11);
        }

        protected c a(String str, int i11) {
            throw new MustacheParseException("Section close tag with no open tag '" + str + "'", i11);
        }

        public void b() {
            this.f10296c.add(new j());
        }

        public c c(StringBuilder sb2, int i11) {
            String strTrim = sb2.toString().trim();
            String strTrim2 = strTrim.substring(1).trim();
            sb2.setLength(0);
            char cCharAt = strTrim.charAt(0);
            if (cCharAt == '!') {
                this.f10296c.add(new j());
                return this;
            }
            if (cCharAt == '#') {
                f(strTrim, i11);
                return new a(this.f10294a, false, strTrim2, i11, this);
            }
            if (cCharAt == '&') {
                f(strTrim, i11);
                this.f10296c.add(new w(strTrim2, i11, this.f10294a.f10312g, com.samskivert.mustache.c.f10290b));
                return this;
            }
            if (cCharAt == '/') {
                f(strTrim, i11);
                return a(strTrim2, i11);
            }
            if (cCharAt == '>') {
                this.f10296c.add(new m(this.f10294a, strTrim2));
                return this;
            }
            if (cCharAt == '^') {
                f(strTrim, i11);
                return new b(this.f10294a, false, strTrim2, i11, this);
            }
            f(strTrim, i11);
            List<e.f> list = this.f10296c;
            f fVar = this.f10294a;
            list.add(new w(strTrim, i11, fVar.f10312g, fVar.f10313h));
            return this;
        }

        public void d(StringBuilder sb2) {
            if (sb2.length() > 0) {
                this.f10296c.add(new t(sb2.toString(), this.f10296c.isEmpty() && this.f10295b));
                sb2.setLength(0);
            }
        }

        public e.f[] e() {
            List<e.f> list = this.f10296c;
            return (e.f[]) list.toArray(new e.f[list.size()]);
        }
    }

    /* JADX INFO: renamed from: com.samskivert.mustache.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Mustache.java */
    protected static abstract class AbstractC0189d extends q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final e.f[] f10305c;

        protected AbstractC0189d(String str, e.f[] fVarArr, int i11) {
            super(str, i11);
            this.f10305c = d.d(fVarArr, false);
        }

        protected void c(com.samskivert.mustache.e eVar, e.c cVar, Writer writer) {
            for (e.f fVar : this.f10305c) {
                fVar.a(eVar, cVar, writer);
            }
        }

        public boolean d() {
            e.f[] fVarArr = this.f10305c;
            if (fVarArr.length != 0) {
                e.f fVar = fVarArr[0];
                if (fVar instanceof t) {
                    return ((t) fVar).d();
                }
            }
            return false;
        }

        public boolean e() {
            e.f[] fVarArr = this.f10305c;
            int length = fVarArr.length - 1;
            if (fVarArr.length == 0) {
                return false;
            }
            e.f fVar = fVarArr[length];
            if (fVar instanceof t) {
                return ((t) fVar).e();
            }
            return false;
        }

        public void f() {
            e.f[] fVarArr = this.f10305c;
            fVarArr[0] = ((t) fVarArr[0]).f();
        }

        public void g() {
            e.f[] fVarArr = this.f10305c;
            int length = fVarArr.length - 1;
            fVarArr[length] = ((t) fVarArr[length]).g();
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface e {
        Iterator<?> a(Object obj);

        <K, V> Map<K, V> b();

        v c(Object obj, String str);
    }

    /* JADX INFO: compiled from: Mustache.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f10306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f10308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f10310e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f10311f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final l f10312g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final i f10313h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final u f10314i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final e f10315j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final h f10316k;

        protected f(boolean z11, boolean z12, String str, boolean z13, boolean z14, boolean z15, l lVar, i iVar, u uVar, e eVar, h hVar) {
            this.f10306a = z11;
            this.f10307b = z12;
            this.f10308c = str;
            this.f10309d = z13;
            this.f10310e = z14;
            this.f10311f = z15;
            this.f10312g = lVar;
            this.f10313h = iVar;
            this.f10314i = uVar;
            this.f10315j = eVar;
            this.f10316k = hVar;
        }

        public com.samskivert.mustache.e a(Reader reader) {
            return d.a(reader, this);
        }

        public com.samskivert.mustache.e b(String str) {
            return a(new StringReader(str));
        }

        public String c(String str) {
            String str2 = this.f10308c;
            if (str2 == null) {
                return null;
            }
            return str2.replace("{{name}}", str);
        }

        public boolean d(Object obj) {
            return (this.f10310e && "".equals(this.f10312g.a(obj))) || (this.f10311f && (obj instanceof Number) && ((Number) obj).longValue() == 0);
        }

        public com.samskivert.mustache.e e(String str) throws MustacheException {
            Reader readerA = null;
            try {
                try {
                    readerA = this.f10314i.a(str);
                    com.samskivert.mustache.e eVarA = a(readerA);
                    if (readerA != null) {
                        try {
                            readerA.close();
                        } catch (IOException e11) {
                            throw new RuntimeException(e11);
                        }
                    }
                    return eVarA;
                } catch (Throwable th2) {
                    if (readerA != null) {
                        try {
                            readerA.close();
                        } catch (IOException e12) {
                            throw new RuntimeException(e12);
                        }
                    }
                    throw th2;
                }
            } catch (Exception e13) {
                if (e13 instanceof RuntimeException) {
                    throw ((RuntimeException) e13);
                }
                throw new MustacheException("Unable to load template: " + str, e13);
            }
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface g {
        Object get(String str) throws Exception;
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f10317a = '{';

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public char f10318b = '}';

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public char f10319c = '{';

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f10320d = '}';

        protected h() {
        }

        private static String b(String str) {
            return "Invalid delimiter configuration '" + str + "'. Must be of the form {{=1 2=}} or {{=12 34=}} where 1, 2, 3 and 4 are delimiter chars.";
        }

        h a() {
            h hVar = new h();
            hVar.f10317a = this.f10317a;
            hVar.f10319c = this.f10319c;
            hVar.f10318b = this.f10318b;
            hVar.f10320d = this.f10320d;
            return hVar;
        }

        public boolean c() {
            return this.f10317a == '{' && this.f10319c == '{' && this.f10318b == '}' && this.f10320d == '}';
        }

        public h d(String str) {
            String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
            if (strArrSplit.length != 2) {
                throw new MustacheException(b(str));
            }
            int length = strArrSplit[0].length();
            if (length == 1) {
                this.f10317a = strArrSplit[0].charAt(0);
                this.f10319c = (char) 0;
            } else {
                if (length != 2) {
                    throw new MustacheException(b(str));
                }
                this.f10317a = strArrSplit[0].charAt(0);
                this.f10319c = strArrSplit[0].charAt(1);
            }
            int length2 = strArrSplit[1].length();
            if (length2 == 1) {
                this.f10318b = strArrSplit[1].charAt(0);
                this.f10320d = (char) 0;
            } else {
                if (length2 != 2) {
                    throw new MustacheException(b(str));
                }
                this.f10318b = strArrSplit[1].charAt(0);
                this.f10320d = strArrSplit[1].charAt(1);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface i {
        String a(String str);
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface k {
        Object a(Object obj, List<Object> list) throws IOException;
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface l {
        String a(Object obj);
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class m extends e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final f f10321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final String f10322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.samskivert.mustache.e f10323c;

        public m(f fVar, String str) {
            this.f10321a = fVar;
            this.f10322b = str;
        }

        @Override // com.samskivert.mustache.e.f
        public void a(com.samskivert.mustache.e eVar, e.c cVar, Writer writer) {
            c().e(cVar, writer);
        }

        protected com.samskivert.mustache.e c() {
            if (this.f10323c == null) {
                this.f10323c = this.f10321a.e(this.f10322b);
            }
            return this.f10323c;
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class n extends AbstractC0189d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final f f10324d;

        public n(f fVar, String str, e.f[] fVarArr, int i11) {
            super(str, fVarArr, i11);
            this.f10324d = fVar;
        }

        @Override // com.samskivert.mustache.e.f
        public void a(com.samskivert.mustache.e eVar, e.c cVar, Writer writer) {
            Object objH = eVar.h(cVar, this.f10325a, this.f10326b);
            Iterator<?> itA = this.f10324d.f10315j.a(objH);
            if (itA != null) {
                if (itA.hasNext()) {
                    return;
                }
                c(eVar, cVar, writer);
            } else if (objH instanceof Boolean) {
                if (((Boolean) objH).booleanValue()) {
                    return;
                }
                c(eVar, cVar, writer);
            } else if (objH instanceof o) {
                try {
                    ((o) objH).b(eVar.b(this.f10305c, cVar), writer);
                } catch (IOException e11) {
                    throw new MustacheException(e11);
                }
            } else if (this.f10324d.d(objH)) {
                c(eVar, cVar, writer);
            }
        }

        public String toString() {
            return "Inverted(" + this.f10325a + SSLClient.COLON + this.f10326b + "): " + Arrays.toString(this.f10305c);
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface o extends p {
        void b(e.d dVar, Writer writer) throws IOException;
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface p {
        void a(e.d dVar, Writer writer) throws IOException;
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static abstract class q extends e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f10325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f10326b;

        protected q(String str, int i11) {
            this.f10325a = str;
            this.f10326b = i11;
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f10327a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Reader f10329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f10330d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final StringBuilder f10328b = new StringBuilder();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f10331e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f10332f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f10333g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f10334h = -1;

        public r(f fVar) {
            this.f10330d = new c(fVar, true);
            this.f10327a = fVar.f10316k.a();
        }

        protected int a() {
            try {
                return this.f10329c.read();
            } catch (IOException e11) {
                throw new MustacheException(e11);
            }
        }

        public c b(Reader reader) {
            this.f10329c = reader;
            while (true) {
                int iA = a();
                if (iA == -1) {
                    break;
                }
                char c11 = (char) iA;
                this.f10333g++;
                c(c11);
                if (c11 == '\n') {
                    this.f10333g = 0;
                    this.f10332f++;
                }
            }
            int i11 = this.f10331e;
            if (i11 == 1) {
                this.f10328b.append(this.f10327a.f10317a);
            } else if (i11 == 2) {
                d.c(this.f10328b, this.f10327a);
                this.f10328b.append(this.f10327a.f10318b);
            } else if (i11 == 3) {
                d.c(this.f10328b, this.f10327a);
            }
            this.f10330d.d(this.f10328b);
            return this.f10330d;
        }

        protected void c(char c11) {
            int i11 = this.f10331e;
            if (i11 == 0) {
                h hVar = this.f10327a;
                if (c11 != hVar.f10317a) {
                    this.f10328b.append(c11);
                    return;
                }
                this.f10331e = 1;
                this.f10334h = this.f10333g;
                if (hVar.f10319c == 0) {
                    c((char) 0);
                    return;
                }
                return;
            }
            if (i11 == 1) {
                h hVar2 = this.f10327a;
                if (c11 == hVar2.f10319c) {
                    this.f10330d.d(this.f10328b);
                    this.f10331e = 3;
                    return;
                } else {
                    this.f10328b.append(hVar2.f10317a);
                    this.f10331e = 0;
                    c(c11);
                    return;
                }
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                h hVar3 = this.f10327a;
                if (c11 == hVar3.f10318b) {
                    this.f10331e = 2;
                    if (hVar3.f10320d == 0) {
                        c((char) 0);
                        return;
                    }
                    return;
                }
                if (c11 != hVar3.f10317a || this.f10328b.length() <= 0 || this.f10328b.charAt(0) == '!') {
                    this.f10328b.append(c11);
                    return;
                }
                d.c(this.f10328b, this.f10327a);
                this.f10330d.d(this.f10328b);
                this.f10334h = this.f10333g;
                if (this.f10327a.f10319c != 0) {
                    this.f10331e = 1;
                    return;
                } else {
                    this.f10330d.d(this.f10328b);
                    this.f10331e = 3;
                    return;
                }
            }
            h hVar4 = this.f10327a;
            if (c11 != hVar4.f10320d) {
                this.f10328b.append(hVar4.f10318b);
                this.f10331e = 3;
                c(c11);
                return;
            }
            if (this.f10328b.charAt(0) == '=') {
                h hVar5 = this.f10327a;
                StringBuilder sb2 = this.f10328b;
                hVar5.d(sb2.substring(1, sb2.length() - 1));
                this.f10328b.setLength(0);
                this.f10330d.b();
            } else {
                if (this.f10327a.c() && this.f10328b.charAt(0) == this.f10327a.f10317a) {
                    int iA = a();
                    if (iA != 125) {
                        throw new MustacheParseException("Invalid triple-mustache tag: {{" + ((Object) this.f10328b) + "}}" + (iA == -1 ? "" : String.valueOf((char) iA)), this.f10332f);
                    }
                    this.f10328b.replace(0, 1, "&");
                }
                this.f10330d = this.f10330d.c(this.f10328b, this.f10332f);
            }
            this.f10331e = 0;
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class s extends AbstractC0189d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final f f10335d;

        public s(f fVar, String str, e.f[] fVarArr, int i11) {
            super(str, fVarArr, i11);
            this.f10335d = fVar;
        }

        @Override // com.samskivert.mustache.e.f
        public void a(com.samskivert.mustache.e eVar, e.c cVar, Writer writer) {
            Object objH = eVar.h(cVar, this.f10325a, this.f10326b);
            Iterator<?> itA = this.f10335d.f10315j.a(objH);
            if (itA != null) {
                int i11 = 0;
                while (itA.hasNext()) {
                    c(eVar, cVar.b(itA.next(), i11, i11 == 0, true ^ itA.hasNext()), writer);
                    i11++;
                }
                return;
            }
            if (objH instanceof Boolean) {
                if (((Boolean) objH).booleanValue()) {
                    c(eVar, cVar, writer);
                }
            } else if (objH instanceof p) {
                try {
                    ((p) objH).a(eVar.b(this.f10305c, cVar), writer);
                } catch (IOException e11) {
                    throw new MustacheException(e11);
                }
            } else {
                if (this.f10335d.d(objH)) {
                    return;
                }
                c(eVar, cVar.a(objH), writer);
            }
        }

        public String toString() {
            return "Section(" + this.f10325a + SSLClient.COLON + this.f10326b + "): " + Arrays.toString(this.f10305c);
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class t extends e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f10336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f10337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final int f10338c;

        public t(String str, boolean z11) {
            this(str, c(str, true, z11), c(str, false, z11));
        }

        private static int c(String str, boolean z11, boolean z12) {
            int length = str.length();
            if (!z11) {
                length = -1;
            }
            int i11 = z11 ? 1 : -1;
            for (int i12 = z11 ? 0 : length - 1; i12 != length; i12 += i11) {
                char cCharAt = str.charAt(i12);
                if (cCharAt == '\n') {
                    return z11 ? i12 : i12 + 1;
                }
                if (!Character.isWhitespace(cCharAt)) {
                    return -1;
                }
            }
            return (z11 || !z12) ? -1 : 0;
        }

        @Override // com.samskivert.mustache.e.f
        public void a(com.samskivert.mustache.e eVar, e.c cVar, Writer writer) {
            e.f.b(writer, this.f10336a);
        }

        public boolean d() {
            return this.f10337b != -1;
        }

        public boolean e() {
            return this.f10338c != -1;
        }

        public t f() {
            int i11 = this.f10337b;
            if (i11 == -1) {
                return this;
            }
            int i12 = i11 + 1;
            int i13 = this.f10338c;
            return new t(this.f10336a.substring(i12), -1, i13 == -1 ? -1 : i13 - i12);
        }

        public t g() {
            int i11 = this.f10338c;
            return i11 == -1 ? this : new t(this.f10336a.substring(0, i11), this.f10337b, -1);
        }

        public String toString() {
            return "Text(" + this.f10336a.replace("\r", "\\r").replace("\n", "\\n") + ")" + this.f10337b + MqttTopic.TOPIC_LEVEL_SEPARATOR + this.f10338c;
        }

        public t(String str, int i11, int i12) {
            this.f10336a = str;
            this.f10337b = i11;
            this.f10338c = i12;
        }
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface u {
        Reader a(String str) throws Exception;
    }

    /* JADX INFO: compiled from: Mustache.java */
    public interface v {
        Object a(Object obj, String str) throws Exception;
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class w extends q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final l f10339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final i f10340d;

        public w(String str, int i11, l lVar, i iVar) {
            super(str, i11);
            this.f10339c = lVar;
            this.f10340d = iVar;
        }

        @Override // com.samskivert.mustache.e.f
        public void a(com.samskivert.mustache.e eVar, e.c cVar, Writer writer) {
            String str;
            Object objK = eVar.k(cVar, this.f10325a, this.f10326b);
            if (objK != null) {
                e.f.b(writer, this.f10340d.a(this.f10339c.a(objK)));
                return;
            }
            if (com.samskivert.mustache.e.l(this.f10325a)) {
                str = "Resolved '.' to null (which is disallowed), on line " + this.f10326b;
            } else {
                str = "No key, method or field with name '" + this.f10325a + "' on line " + this.f10326b;
            }
            throw new MustacheException.Context(str, this.f10325a, this.f10326b);
        }

        public String toString() {
            return "Var(" + this.f10325a + SSLClient.COLON + this.f10326b + ")";
        }
    }

    protected static com.samskivert.mustache.e a(Reader reader, f fVar) {
        c cVarB = new r(fVar).b(reader);
        return new com.samskivert.mustache.e(d(cVarB.e(), true), fVar, new w6.b());
    }

    public static f b() {
        return new f(false, false, null, false, false, false, f10293b, com.samskivert.mustache.c.f10289a, f10292a, new com.samskivert.mustache.b(), new h());
    }

    protected static void c(StringBuilder sb2, h hVar) {
        sb2.insert(0, hVar.f10317a);
        char c11 = hVar.f10319c;
        if (c11 != 0) {
            sb2.insert(1, c11);
        }
    }

    protected static e.f[] d(e.f[] fVarArr, boolean z11) {
        int length = fVarArr.length;
        int i11 = 0;
        while (i11 < length) {
            e.f fVar = fVarArr[i11];
            e.f fVar2 = i11 > 0 ? fVarArr[i11 - 1] : null;
            e.f fVar3 = i11 < length + (-1) ? fVarArr[i11 + 1] : null;
            t tVar = fVar2 instanceof t ? (t) fVar2 : null;
            t tVar2 = fVar3 instanceof t ? (t) fVar3 : null;
            boolean z12 = true;
            boolean z13 = (fVar2 == null && z11) || (tVar != null && tVar.e());
            if ((fVar3 != null || !z11) && (tVar2 == null || !tVar2.d())) {
                z12 = false;
            }
            if (fVar instanceof AbstractC0189d) {
                AbstractC0189d abstractC0189d = (AbstractC0189d) fVar;
                if (z13 && abstractC0189d.d()) {
                    if (fVar2 != null) {
                        fVarArr[i11 - 1] = tVar.g();
                    }
                    abstractC0189d.f();
                }
                if (z12 && abstractC0189d.e()) {
                    abstractC0189d.g();
                    if (fVar3 != null) {
                        fVarArr[i11 + 1] = tVar2.f();
                    }
                }
            } else if ((fVar instanceof j) && z13 && z12) {
                if (fVar2 != null) {
                    fVarArr[i11 - 1] = tVar.g();
                }
                if (fVar3 != null) {
                    fVarArr[i11 + 1] = tVar2.f();
                }
            }
            i11++;
        }
        return fVarArr;
    }

    /* JADX INFO: compiled from: Mustache.java */
    protected static class j extends e.f {
        protected j() {
        }

        public String toString() {
            return "Faux";
        }

        @Override // com.samskivert.mustache.e.f
        public void a(com.samskivert.mustache.e eVar, e.c cVar, Writer writer) {
        }
    }
}
