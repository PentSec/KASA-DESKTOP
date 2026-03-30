package i6;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import java.text.MessageFormat;

/* JADX INFO: compiled from: FallbackMLog.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final c f77855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f77856f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    g f77857d = new b();

    /* JADX INFO: compiled from: FallbackMLog.java */
    private static final class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f77858a;

        private b() {
            this.f77858a = a.f77855e;
        }

        private void k(c cVar, String str, String str2, String str3, Object[] objArr, Throwable th2) {
            System.err.println(l(cVar, str, str2, str3, objArr, th2));
        }

        private String l(c cVar, String str, String str2, String str3, Object[] objArr, Throwable th2) {
            boolean z11 = (str2 == null || str2.endsWith(")")) ? false : true;
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append(cVar.b());
            stringBuffer.append(' ');
            if (str != null && str2 != null) {
                stringBuffer.append('[');
                stringBuffer.append(str);
                stringBuffer.append('.');
                stringBuffer.append(str2);
                if (z11) {
                    stringBuffer.append("()");
                }
                stringBuffer.append(']');
            } else if (str != null) {
                stringBuffer.append('[');
                stringBuffer.append(str);
                stringBuffer.append(']');
            } else if (str2 != null) {
                stringBuffer.append('[');
                stringBuffer.append(str2);
                if (z11) {
                    stringBuffer.append("()");
                }
                stringBuffer.append(']');
            }
            if (str3 == null) {
                if (objArr != null) {
                    stringBuffer.append("params: ");
                    int length = objArr.length;
                    for (int i11 = 0; i11 < length; i11++) {
                        if (i11 != 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append(objArr[i11]);
                    }
                }
            } else if (objArr == null) {
                stringBuffer.append(str3);
            } else {
                stringBuffer.append(new MessageFormat(str3).format(objArr));
            }
            if (th2 != null) {
                stringBuffer.append(a.f77856f);
                stringBuffer.append(com.mchange.lang.b.a(th2));
            }
            return stringBuffer.toString();
        }

        @Override // i6.g
        public void a(String str) {
            c cVar = c.f77867l;
            if (f(cVar)) {
                k(cVar, null, null, str, null, null);
            }
        }

        @Override // i6.g
        public void b(String str) {
            c cVar = c.f77863h;
            if (f(cVar)) {
                k(cVar, null, null, str, null, null);
            }
        }

        @Override // i6.g
        public void c(c cVar, String str, String str2, String str3, Object obj) {
            if (f(cVar)) {
                k(cVar, str, str2, str3, new Object[]{obj}, null);
            }
        }

        @Override // i6.g
        public void d(String str) {
            c cVar = c.f77862g;
            if (f(cVar)) {
                k(cVar, null, null, str, null, null);
            }
        }

        @Override // i6.g
        public void e(String str) {
            c cVar = c.f77861f;
            if (f(cVar)) {
                k(cVar, null, null, str, null, null);
            }
        }

        @Override // i6.g
        public synchronized boolean f(c cVar) {
            return cVar.d() >= this.f77858a.d();
        }

        @Override // i6.g
        public void g(c cVar, String str, String str2, String str3, Throwable th2) {
            if (f(cVar)) {
                k(cVar, str, str2, str3, null, th2);
            }
        }

        @Override // i6.g
        public String getName() {
            return RobotCleanConfigParams.TYPE_GLOBAL;
        }

        @Override // i6.g
        public void h(c cVar, String str) {
            if (f(cVar)) {
                k(cVar, null, null, str, null, null);
            }
        }

        @Override // i6.g
        public void i(c cVar, String str, Throwable th2) {
            if (f(cVar)) {
                k(cVar, null, null, str, null, th2);
            }
        }

        @Override // i6.g
        public void info(String str) {
            c cVar = c.f77864i;
            if (f(cVar)) {
                k(cVar, null, null, str, null, null);
            }
        }

        @Override // i6.g
        public void j(String str) {
            c cVar = c.f77866k;
            if (f(cVar)) {
                k(cVar, null, null, str, null, null);
            }
        }
    }

    static {
        String strD = f.d("com.mchange.v2.log.FallbackMLog.DEFAULT_CUTOFF_LEVEL");
        c cVarA = strD != null ? c.a(strD) : null;
        if (cVarA == null) {
            cVarA = c.f77864i;
        }
        f77855e = cVarA;
        f77856f = System.getProperty("line.separator");
    }

    @Override // i6.d
    public g g() {
        return this.f77857d;
    }

    @Override // i6.d
    public g i(String str) {
        return this.f77857d;
    }
}
