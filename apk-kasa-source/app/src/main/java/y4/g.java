package y4;

import com.jayway.jsonpath.InvalidPathException;
import com.jayway.jsonpath.JsonPathException;
import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.PathNotFoundException;
import com.tplink.libtpmediastatistics.SSLClient;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import w4.e;

/* JADX INFO: compiled from: ValueNode.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f93049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f93050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f93051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f93052d = new k();

    /* JADX INFO: compiled from: ValueNode.java */
    public static class b extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Boolean f93053e;

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return Boolean.class;
        }

        public boolean I() {
            return this.f93053e.booleanValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            Boolean bool = this.f93053e;
            Boolean bool2 = ((b) obj).f93053e;
            if (bool != null) {
                if (bool.equals(bool2)) {
                    return true;
                }
            } else if (bool2 == null) {
                return true;
            }
            return false;
        }

        public String toString() {
            return this.f93053e.toString();
        }

        @Override // y4.g
        public boolean u() {
            return true;
        }

        private b(CharSequence charSequence) {
            this.f93053e = Boolean.valueOf(Boolean.parseBoolean(charSequence.toString()));
        }

        @Override // y4.g
        public b a() {
            return this;
        }
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class c extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Class f93054e;

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return Class.class;
        }

        public Class I() {
            return this.f93054e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            Class cls = this.f93054e;
            Class cls2 = ((c) obj).f93054e;
            if (cls != null) {
                if (cls.equals(cls2)) {
                    return true;
                }
            } else if (cls2 == null) {
                return true;
            }
            return false;
        }

        public String toString() {
            return this.f93054e.getName();
        }

        private c(Class cls) {
            this.f93054e = cls;
        }

        @Override // y4.g
        public c b() {
            return this;
        }
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class d extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f93055e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f93056f;

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return aVar.configuration().h().j(P(aVar)) ? List.class : aVar.configuration().h().g(P(aVar)) ? Map.class : aVar.configuration().h().i(P(aVar)) instanceof Number ? Number.class : aVar.configuration().h().i(P(aVar)) instanceof String ? String.class : aVar.configuration().h().i(P(aVar)) instanceof Boolean ? Boolean.class : Void.class;
        }

        public g I(e.a aVar) {
            if (!K(aVar)) {
                return g.f93052d;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<?> it = aVar.configuration().h().f(P(aVar)).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            return new l(arrayList);
        }

        public boolean J(d dVar, e.a aVar) {
            if (this == dVar) {
                return true;
            }
            Object obj = this.f93055e;
            if (obj != null) {
                if (obj.equals(dVar.P(aVar))) {
                    return true;
                }
            } else if (dVar.f93055e == null) {
                return true;
            }
            return false;
        }

        public boolean K(e.a aVar) {
            return aVar.configuration().h().j(P(aVar));
        }

        public boolean M(e.a aVar) {
            return (K(aVar) || N(aVar)) ? aVar.configuration().h().k(P(aVar)) == 0 : !(P(aVar) instanceof String) || ((String) P(aVar)).length() == 0;
        }

        public boolean N(e.a aVar) {
            return aVar.configuration().h().j(P(aVar));
        }

        public int O(e.a aVar) {
            if (K(aVar)) {
                return aVar.configuration().h().k(P(aVar));
            }
            return -1;
        }

        public Object P(e.a aVar) {
            return this.f93056f ? this.f93055e : aVar.configuration().h().parse(this.f93055e.toString());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            Object obj2 = this.f93055e;
            Object obj3 = ((d) obj).f93055e;
            if (obj2 != null) {
                if (obj2.equals(obj3)) {
                    return true;
                }
            } else if (obj3 == null) {
                return true;
            }
            return false;
        }

        public String toString() {
            return this.f93055e.toString();
        }

        @Override // y4.g
        public boolean x() {
            return true;
        }

        private d(CharSequence charSequence) {
            this.f93055e = charSequence.toString();
            this.f93056f = false;
        }

        public d(Object obj) {
            this.f93055e = obj;
            this.f93056f = true;
        }

        @Override // y4.g
        public d c() {
            return this;
        }
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class e extends g {
        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return Void.class;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        public String toString() {
            return "null";
        }

        private e() {
        }
    }

    /* JADX INFO: renamed from: y4.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ValueNode.java */
    public static class C0806g extends g {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Logger f93059i = LoggerFactory.getLogger((Class<?>) C0806g.class);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final x4.e f93060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f93061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f93062g;

        C0806g(CharSequence charSequence, boolean z11, boolean z12) {
            this(d5.d.b(charSequence.toString(), new w4.e[0]), z11, z12);
        }

        @Override // y4.g
        public boolean A() {
            return true;
        }

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return Void.class;
        }

        public C0806g I(boolean z11) {
            return new C0806g(this.f93060e, true, z11);
        }

        public g J(e.a aVar) {
            Object value;
            w4.a aVarA = w4.a.b().b(aVar.configuration().h()).d(Option.REQUIRE_PROPERTIES).a();
            if (K()) {
                try {
                    return this.f93060e.d(aVar.a(), aVar.b(), aVarA).a(false) == f5.c.f75672a ? g.f93051c : g.f93050b;
                } catch (PathNotFoundException unused) {
                    return g.f93051c;
                }
            }
            try {
                if (aVar instanceof d5.f) {
                    value = ((d5.f) aVar).c(this.f93060e);
                } else {
                    value = this.f93060e.d(this.f93060e.b() ? aVar.b() : aVar.a(), aVar.b(), aVar.configuration()).getValue();
                }
                Object objI = aVar.configuration().h().i(value);
                if (objI instanceof Number) {
                    return g.p(objI.toString());
                }
                if (objI instanceof BigDecimal) {
                    return g.p(objI.toString());
                }
                if (objI instanceof String) {
                    return g.t(objI.toString(), false);
                }
                if (objI instanceof Boolean) {
                    return g.k(objI.toString());
                }
                if (objI == null) {
                    return g.f93049a;
                }
                if (aVar.configuration().h().j(objI)) {
                    return g.n(objI);
                }
                if (aVar.configuration().h().g(objI)) {
                    return g.n(objI);
                }
                throw new JsonPathException("Could not convert " + objI.toString() + " to a ValueNode");
            } catch (PathNotFoundException unused2) {
                return g.f93052d;
            }
        }

        public boolean K() {
            return this.f93061f;
        }

        public boolean M() {
            return this.f93062g;
        }

        public String toString() {
            return (!this.f93061f || this.f93062g) ? this.f93060e.toString() : x4.g.a("!", this.f93060e.toString());
        }

        C0806g(x4.e eVar, boolean z11, boolean z12) {
            this.f93060e = eVar;
            this.f93061f = z11;
            this.f93062g = z12;
            f93059i.trace("PathNode {} existsCheck: {}", eVar, Boolean.valueOf(z11));
        }

        @Override // y4.g
        public C0806g f() {
            return this;
        }
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class h extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f93063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Pattern f93064f;

        @Override // y4.g
        public boolean B() {
            return true;
        }

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return Void.TYPE;
        }

        public Pattern I() {
            return this.f93064f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            Pattern pattern = this.f93064f;
            Pattern pattern2 = ((h) obj).f93064f;
            if (pattern != null) {
                if (pattern.equals(pattern2)) {
                    return true;
                }
            } else if (pattern2 == null) {
                return true;
            }
            return false;
        }

        public String toString() {
            String str = (this.f93064f.flags() & 2) == 2 ? "i" : "";
            if (this.f93063e.startsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                return this.f93063e;
            }
            return MqttTopic.TOPIC_LEVEL_SEPARATOR + this.f93063e + MqttTopic.TOPIC_LEVEL_SEPARATOR + str;
        }

        private h(CharSequence charSequence) {
            String string = charSequence.toString();
            int iIndexOf = string.indexOf(47);
            int iLastIndexOf = string.lastIndexOf(47);
            int i11 = string.endsWith("/i") ? 2 : 0;
            String strSubstring = string.substring(iIndexOf + 1, iLastIndexOf);
            this.f93063e = strSubstring;
            this.f93064f = Pattern.compile(strSubstring, i11);
        }

        public h(Pattern pattern) {
            this.f93063e = pattern.pattern();
            this.f93064f = pattern;
        }

        @Override // y4.g
        public h g() {
            return this;
        }
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class i extends g {
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class j extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f93065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f93066f;

        @Override // y4.g
        public boolean C() {
            return true;
        }

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return String.class;
        }

        public boolean I(String str) {
            return J().contains(str);
        }

        public String J() {
            return this.f93065e;
        }

        public int K() {
            return J().length();
        }

        @Override // y4.g
        public f e() {
            try {
                return new f(new BigDecimal(this.f93065e));
            } catch (NumberFormatException unused) {
                return f.f93057f;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j) && !(obj instanceof f)) {
                return false;
            }
            j jVarI = ((g) obj).i();
            String str = this.f93065e;
            String strJ = jVarI.J();
            if (str != null) {
                if (str.equals(strJ)) {
                    return true;
                }
            } else if (strJ == null) {
                return true;
            }
            return false;
        }

        public boolean isEmpty() {
            return J().isEmpty();
        }

        public String toString() {
            String str = this.f93066f ? "'" : SSLClient.DOUBLE_QUOTATION;
            return str + x4.g.b(this.f93065e, true) + str;
        }

        private j(CharSequence charSequence, boolean z11) {
            this.f93066f = true;
            if (charSequence.length() > 1) {
                char cCharAt = charSequence.charAt(0);
                char cCharAt2 = charSequence.charAt(charSequence.length() - 1);
                if (cCharAt == '\'' && cCharAt2 == '\'') {
                    charSequence = charSequence.subSequence(1, charSequence.length() - 1);
                } else if (cCharAt == '\"' && cCharAt2 == '\"') {
                    charSequence = charSequence.subSequence(1, charSequence.length() - 1);
                    this.f93066f = false;
                }
            }
            String string = charSequence.toString();
            this.f93065e = z11 ? x4.g.h(string) : string;
        }

        @Override // y4.g
        public j i() {
            return this;
        }
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class k extends g {
        @Override // y4.g
        public boolean D() {
            return true;
        }

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return Void.class;
        }

        public boolean equals(Object obj) {
            return false;
        }
    }

    static {
        f93049a = new e();
        f93050b = new b("true");
        f93051c = new b("false");
    }

    public static g F(Object obj) {
        if (obj == null) {
            return f93049a;
        }
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj instanceof Class) {
            return l((Class) obj);
        }
        if (z(obj)) {
            return new C0806g((CharSequence) obj.toString(), false, false);
        }
        if (v(obj)) {
            return m(obj.toString());
        }
        if (obj instanceof String) {
            return t(obj.toString(), true);
        }
        if (obj instanceof Character) {
            return t(obj.toString(), false);
        }
        if (obj instanceof Number) {
            return p(obj.toString());
        }
        if (obj instanceof Boolean) {
            return k(obj.toString());
        }
        if (obj instanceof Pattern) {
            return s((Pattern) obj);
        }
        throw new JsonPathException("Could not determine value type");
    }

    public static b k(CharSequence charSequence) {
        return Boolean.parseBoolean(charSequence.toString()) ? f93050b : f93051c;
    }

    public static c l(Class<?> cls) {
        return new c(cls);
    }

    public static d m(CharSequence charSequence) {
        return new d(charSequence);
    }

    public static d n(Object obj) {
        return new d(obj);
    }

    public static e o() {
        return f93049a;
    }

    public static f p(CharSequence charSequence) {
        return new f(charSequence);
    }

    public static C0806g q(CharSequence charSequence, boolean z11, boolean z12) {
        return new C0806g(charSequence, z11, z12);
    }

    public static h r(CharSequence charSequence) {
        return new h(charSequence);
    }

    public static h s(Pattern pattern) {
        return new h(pattern);
    }

    public static j t(CharSequence charSequence, boolean z11) {
        return new j(charSequence, z11);
    }

    private static boolean v(Object obj) {
        if (obj != null && (obj instanceof String)) {
            String strTrim = obj.toString().trim();
            if (strTrim.length() <= 1) {
                return false;
            }
            char cCharAt = strTrim.charAt(0);
            char cCharAt2 = strTrim.charAt(strTrim.length() - 1);
            if ((cCharAt == '[' && cCharAt2 == ']') || (cCharAt == '{' && cCharAt2 == '}')) {
                try {
                    w4.a.d().h().parse(strTrim);
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    private static boolean z(Object obj) {
        if (obj != null && (obj instanceof String)) {
            String strTrim = obj.toString().trim();
            if (strTrim.length() <= 0) {
                return false;
            }
            char cCharAt = strTrim.charAt(0);
            if (cCharAt != '@' && cCharAt != '$') {
                return false;
            }
            try {
                d5.d.b(strTrim, new w4.e[0]);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public boolean A() {
        return false;
    }

    public boolean B() {
        return false;
    }

    public boolean C() {
        return false;
    }

    public boolean D() {
        return false;
    }

    public boolean E() {
        return false;
    }

    public abstract Class<?> H(e.a aVar);

    public b a() {
        throw new InvalidPathException("Expected boolean node");
    }

    public c b() {
        throw new InvalidPathException("Expected class node");
    }

    public d c() {
        throw new InvalidPathException("Expected json node");
    }

    public f e() {
        throw new InvalidPathException("Expected number node");
    }

    public C0806g f() {
        throw new InvalidPathException("Expected path node");
    }

    public h g() {
        throw new InvalidPathException("Expected regexp node");
    }

    public i h() {
        throw new InvalidPathException("Expected predicate node");
    }

    public j i() {
        throw new InvalidPathException("Expected string node");
    }

    public l j() {
        throw new InvalidPathException("Expected value list node");
    }

    public boolean u() {
        return false;
    }

    public boolean x() {
        return false;
    }

    public boolean y() {
        return false;
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class f extends g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static f f93057f = new f((BigDecimal) null);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final BigDecimal f93058e;

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return Number.class;
        }

        public BigDecimal I() {
            return this.f93058e;
        }

        public boolean equals(Object obj) {
            f fVarE;
            if (this == obj) {
                return true;
            }
            return ((obj instanceof f) || (obj instanceof j)) && (fVarE = ((g) obj).e()) != f93057f && this.f93058e.compareTo(fVarE.f93058e) == 0;
        }

        @Override // y4.g
        public j i() {
            return new j(this.f93058e.toString(), false);
        }

        public String toString() {
            return this.f93058e.toString();
        }

        @Override // y4.g
        public boolean y() {
            return true;
        }

        private f(BigDecimal bigDecimal) {
            this.f93058e = bigDecimal;
        }

        private f(CharSequence charSequence) {
            this.f93058e = new BigDecimal(charSequence.toString());
        }

        @Override // y4.g
        public f e() {
            return this;
        }
    }

    /* JADX INFO: compiled from: ValueNode.java */
    public static class l extends g implements Iterable<g> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<g> f93067e = new ArrayList();

        public l(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                this.f93067e.add(g.F(it.next()));
            }
        }

        @Override // y4.g
        public boolean E() {
            return true;
        }

        @Override // y4.g
        public Class<?> H(e.a aVar) {
            return List.class;
        }

        public boolean I(g gVar) {
            return this.f93067e.contains(gVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            if (lVar != null) {
                if (this.f93067e.equals(lVar.f93067e)) {
                    return true;
                }
            } else if (lVar.f93067e == null) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Iterable
        public Iterator<g> iterator() {
            return this.f93067e.iterator();
        }

        public String toString() {
            return "[" + x4.g.d(SSLClient.COMMA, this.f93067e) + "]";
        }

        @Override // y4.g
        public l j() {
            return this;
        }
    }
}
