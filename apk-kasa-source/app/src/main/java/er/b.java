package er;

import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.LEColor;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.i0;
import kotlin.collections.s;

/* JADX INFO: compiled from: TemplateFilterRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 \u00022\u00020\u0001:\u0010\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Ler/b;", "", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: er.b$b, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¨\u0006\b"}, d2 = {"Ler/b$b;", "", "", "", "Ler/a;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Map<String, er.a> a() {
            int i11 = 1;
            return i0.g(pf0.h.a("mapSpeed", new h(null, i11, 0 == true ? 1 : 0)), pf0.h.a("minHue", new k(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("maxHue", new i(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("minSat", new l(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("maxSat", new j(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("plusHue", new n(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("minusHue", new m(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("sortHue", new p(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("sortHueDescending", new o(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("avgHue", new a(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("equals", new c(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("lessThan", new g(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("lessEqualsThan", new f(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("greaterThan", new e(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)), pf0.h.a("greaterEqualsThan", new d(0 == true ? 1 : 0, i11, 0 == true ? 1 : 0)));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0012J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Ler/b$a;", "Ler/a;", "", "data", "", "params", "a", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "", "b", "(Ljava/util/List;)Ljava/lang/Integer;", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class a implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public a(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            Object obj = params.get(0);
            return b(obj instanceof List ? (List) obj : null);
        }

        @VisibleForTesting
        public final Integer b(List<LEColor> colors) {
            ArrayList arrayList;
            if (colors != null) {
                List<LEColor> list = colors;
                arrayList = new ArrayList(s.s(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LEColor) it.next()).getH());
                }
            } else {
                arrayList = null;
            }
            if (!(arrayList instanceof List)) {
                arrayList = null;
            }
            if (arrayList != null) {
                return Integer.valueOf((int) CollectionsKt___CollectionsKt.H(arrayList));
            }
            return null;
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ a(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "avgHue" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\"\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0016J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0007R\"\u0010\u0013\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Ler/b$c;", "Ler/a;", "", "input", "", "c", "", "data", "", "params", "a", MotorDirection.LEFT, MotorDirection.RIGHT, "b", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class c implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public c(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        private final boolean c(String input) {
            if (input == null) {
                return false;
            }
            try {
                Integer.parseInt(input);
                return true;
            } catch (NumberFormatException unused) {
                return false;
            }
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Boolean.valueOf(b(params.get(0), params.get(1)));
        }

        @VisibleForTesting
        public final boolean b(Object left, Object right) {
            String string = left != null ? left.toString() : null;
            String string2 = right != null ? right.toString() : null;
            if (c(string) && c(string2)) {
                return kotlin.jvm.internal.j.c(string != null ? Integer.valueOf(Integer.parseInt(string)) : null, string2 != null ? Integer.valueOf(Integer.parseInt(string2)) : null);
            }
            return kotlin.jvm.internal.j.c(string, string2);
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ c(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "equals" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$d;", "Ler/a;", "", "data", "", "params", "a", MotorDirection.LEFT, MotorDirection.RIGHT, "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class d implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public d(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Boolean.valueOf(b(params.get(0), params.get(1)));
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @androidx.annotation.VisibleForTesting
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean b(java.lang.Object r3, java.lang.Object r4) {
            /*
                r2 = this;
                r0 = 0
                r1 = 0
                if (r3 == 0) goto L15
                java.lang.String r3 = r3.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 == 0) goto L15
                int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L13
                goto L16
            L13:
                r3 = move-exception
                goto L36
            L15:
                r3 = r0
            L16:
                if (r4 == 0) goto L26
                java.lang.String r4 = r4.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r4 == 0) goto L26
                int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L13
            L26:
                if (r3 == 0) goto L39
                if (r0 == 0) goto L39
                int r3 = r3.intValue()     // Catch: java.lang.NumberFormatException -> L13
                int r4 = r0.intValue()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 < r4) goto L35
                r1 = 1
            L35:
                return r1
            L36:
                r3.printStackTrace()
            L39:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: er.b.d.b(java.lang.Object, java.lang.Object):boolean");
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ d(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "greaterEqualsThan" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$e;", "Ler/a;", "", "data", "", "params", "a", MotorDirection.LEFT, MotorDirection.RIGHT, "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class e implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public e(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Boolean.valueOf(b(params.get(0), params.get(1)));
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @androidx.annotation.VisibleForTesting
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean b(java.lang.Object r3, java.lang.Object r4) {
            /*
                r2 = this;
                r0 = 0
                r1 = 0
                if (r3 == 0) goto L15
                java.lang.String r3 = r3.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 == 0) goto L15
                int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L13
                goto L16
            L13:
                r3 = move-exception
                goto L36
            L15:
                r3 = r0
            L16:
                if (r4 == 0) goto L26
                java.lang.String r4 = r4.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r4 == 0) goto L26
                int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L13
            L26:
                if (r3 == 0) goto L39
                if (r0 == 0) goto L39
                int r3 = r3.intValue()     // Catch: java.lang.NumberFormatException -> L13
                int r4 = r0.intValue()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 <= r4) goto L35
                r1 = 1
            L35:
                return r1
            L36:
                r3.printStackTrace()
            L39:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: er.b.e.b(java.lang.Object, java.lang.Object):boolean");
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ e(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "greaterThan" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$f;", "Ler/a;", "", "data", "", "params", "a", MotorDirection.LEFT, MotorDirection.RIGHT, "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class f implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public f(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Boolean.valueOf(b(params.get(0), params.get(1)));
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @androidx.annotation.VisibleForTesting
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean b(java.lang.Object r3, java.lang.Object r4) {
            /*
                r2 = this;
                r0 = 0
                r1 = 0
                if (r3 == 0) goto L15
                java.lang.String r3 = r3.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 == 0) goto L15
                int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L13
                goto L16
            L13:
                r3 = move-exception
                goto L36
            L15:
                r3 = r0
            L16:
                if (r4 == 0) goto L26
                java.lang.String r4 = r4.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r4 == 0) goto L26
                int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L13
            L26:
                if (r3 == 0) goto L39
                if (r0 == 0) goto L39
                int r3 = r3.intValue()     // Catch: java.lang.NumberFormatException -> L13
                int r4 = r0.intValue()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 > r4) goto L35
                r1 = 1
            L35:
                return r1
            L36:
                r3.printStackTrace()
            L39:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: er.b.f.b(java.lang.Object, java.lang.Object):boolean");
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ f(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "lessEqualsThan" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$g;", "Ler/a;", "", "data", "", "params", "a", MotorDirection.LEFT, MotorDirection.RIGHT, "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class g implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public g(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Boolean.valueOf(b(params.get(0), params.get(1)));
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @androidx.annotation.VisibleForTesting
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean b(java.lang.Object r3, java.lang.Object r4) {
            /*
                r2 = this;
                r0 = 0
                r1 = 0
                if (r3 == 0) goto L15
                java.lang.String r3 = r3.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 == 0) goto L15
                int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L13
                goto L16
            L13:
                r3 = move-exception
                goto L36
            L15:
                r3 = r0
            L16:
                if (r4 == 0) goto L26
                java.lang.String r4 = r4.toString()     // Catch: java.lang.NumberFormatException -> L13
                if (r4 == 0) goto L26
                int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L13
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L13
            L26:
                if (r3 == 0) goto L39
                if (r0 == 0) goto L39
                int r3 = r3.intValue()     // Catch: java.lang.NumberFormatException -> L13
                int r4 = r0.intValue()     // Catch: java.lang.NumberFormatException -> L13
                if (r3 >= r4) goto L35
                r1 = 1
            L35:
                return r1
            L36:
                r3.printStackTrace()
            L39:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: er.b.g.b(java.lang.Object, java.lang.Object):boolean");
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ g(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "lessThan" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0011J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J \u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0007R\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Ler/b$h;", "Ler/a;", "", "data", "", "params", "a", "", "value", "min", "max", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class h implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public h(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Integer.valueOf(b(Integer.parseInt(params.get(0).toString()), Integer.parseInt(params.get(1).toString()), Integer.parseInt(params.get(2).toString())));
        }

        @VisibleForTesting
        public final int b(int value, int min, int max) {
            return (int) (((max - min) * (value / 100.0f)) + min);
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ h(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "mapSpeed" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0011J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007R\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Ler/b$i;", "Ler/a;", "", "data", "", "params", "a", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class i implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public i(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            Object obj = params.get(0);
            return Integer.valueOf(b(obj instanceof List ? (List) obj : null));
        }

        @VisibleForTesting
        public final int b(List<LEColor> colors) {
            int iMax = Integer.MIN_VALUE;
            if (colors != null) {
                Iterator<LEColor> it = colors.iterator();
                while (it.hasNext()) {
                    Integer h11 = it.next().getH();
                    if (h11 != null) {
                        iMax = Math.max(iMax, h11.intValue());
                    }
                }
            }
            return iMax;
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ i(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "maxHue" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0011J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007R\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Ler/b$j;", "Ler/a;", "", "data", "", "params", "a", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class j implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public j(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            Object obj = params.get(0);
            return Integer.valueOf(b(obj instanceof List ? (List) obj : null));
        }

        @VisibleForTesting
        public final int b(List<LEColor> colors) {
            int iMax = Integer.MIN_VALUE;
            if (colors != null) {
                Iterator<LEColor> it = colors.iterator();
                while (it.hasNext()) {
                    Integer s11 = it.next().getS();
                    if (s11 != null) {
                        iMax = Math.max(iMax, s11.intValue());
                    }
                }
            }
            return iMax;
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ j(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "maxSat" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0011J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007R\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Ler/b$k;", "Ler/a;", "", "data", "", "params", "a", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class k implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public k(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            Object obj = params.get(0);
            return Integer.valueOf(b(obj instanceof List ? (List) obj : null));
        }

        @VisibleForTesting
        public final int b(List<LEColor> colors) {
            int iMin = Integer.MAX_VALUE;
            if (colors != null) {
                Iterator<LEColor> it = colors.iterator();
                while (it.hasNext()) {
                    Integer h11 = it.next().getH();
                    if (h11 != null) {
                        iMin = Math.min(iMin, h11.intValue());
                    }
                }
            }
            return iMin;
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ k(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "minHue" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0011J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007R\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Ler/b$l;", "Ler/a;", "", "data", "", "params", "a", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class l implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public l(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            Object obj = params.get(0);
            return Integer.valueOf(b(obj instanceof List ? (List) obj : null));
        }

        @VisibleForTesting
        public final int b(List<LEColor> colors) {
            int iMin = Integer.MAX_VALUE;
            if (colors != null) {
                Iterator<LEColor> it = colors.iterator();
                while (it.hasNext()) {
                    Integer s11 = it.next().getS();
                    if (s11 != null) {
                        iMin = Math.min(iMin, s11.intValue());
                    }
                }
            }
            return iMin;
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ l(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "minSat" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$m;", "Ler/a;", "", "data", "", "params", "a", "", "value", "amount", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class m implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public m(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Integer.valueOf(b(Integer.parseInt(params.get(0).toString()), Integer.parseInt(params.get(1).toString())));
        }

        @VisibleForTesting
        public final int b(int value, int amount) {
            return Math.max(value - amount, 0);
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ m(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "minusHue" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$n;", "Ler/a;", "", "data", "", "params", "a", "", "value", "amount", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class n implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        public n(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            return Integer.valueOf(b(Integer.parseInt(params.get(0).toString()), Integer.parseInt(params.get(1).toString())));
        }

        @VisibleForTesting
        public final int b(int value, int amount) {
            return Math.min(value + amount, 360);
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ n(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "plusHue" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J \u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$o;", "Ler/a;", "", "data", "", "params", "a", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class o implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return rf0.b.a(((LEColor) t12).getH(), ((LEColor) t11).getH());
            }
        }

        public o(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            Object obj = params.get(0);
            return b(obj instanceof List ? (List) obj : null);
        }

        @VisibleForTesting
        public final List<LEColor> b(List<LEColor> colors) {
            if (colors != null) {
                return CollectionsKt___CollectionsKt.i0(colors, new a());
            }
            return null;
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ o(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "sortHueDescending" : str);
        }
    }

    /* JADX INFO: compiled from: TemplateFilterRegistry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J \u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007R\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ler/b$p;", "Ler/a;", "", "data", "", "params", "a", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "b", "", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    @VisibleForTesting
    public static final class p implements er.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String id;

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return rf0.b.a(((LEColor) t11).getH(), ((LEColor) t12).getH());
            }
        }

        public p(String id2) {
            kotlin.jvm.internal.j.h(id2, "id");
            this.id = id2;
        }

        @Override // com.samskivert.mustache.d.k
        public Object a(Object data, List<Object> params) {
            kotlin.jvm.internal.j.h(params, "params");
            Object obj = params.get(0);
            return b(obj instanceof List ? (List) obj : null);
        }

        @VisibleForTesting
        public final List<LEColor> b(List<LEColor> colors) {
            if (colors != null) {
                return CollectionsKt___CollectionsKt.i0(colors, new a());
            }
            return null;
        }

        @Override // er.a
        public String getId() {
            return this.id;
        }

        public /* synthetic */ p(String str, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? "sortHue" : str);
        }
    }
}
