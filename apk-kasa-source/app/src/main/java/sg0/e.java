package sg0;

import androidx.databinding.library.baseAdapters.BR;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import sk0.p;
import sk0.q;
import sk0.t;

/* JADX INFO: compiled from: BeansAccessBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f88948j = t.j(d.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class<?> f88949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b[] f88950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final i f88951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f88952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f88953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f88954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f88955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final HashMap<Class<?>, Method> f88956h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Class<? extends Exception> f88957i = NoSuchFieldException.class;

    public e(Class<?> cls, b[] bVarArr, i iVar) {
        this.f88949a = cls;
        this.f88950b = bVarArr;
        this.f88951c = iVar;
        String name = cls.getName();
        this.f88952d = name;
        if (name.startsWith("java.")) {
            this.f88953e = "net.minidev.asm." + name + "AccAccess";
        } else {
            this.f88953e = name.concat("AccAccess");
        }
        this.f88954f = this.f88953e.replace('.', '/');
        this.f88955g = name.replace('.', '/');
    }

    private void d(q qVar, int i11, int i12, p pVar) {
        qVar.E(21, i11);
        if (i12 == 0) {
            qVar.m(BR.onTimeChangedListener, pVar);
            return;
        }
        if (i12 == 1) {
            qVar.i(4);
            qVar.m(BR.playbackViewModel, pVar);
            return;
        }
        if (i12 == 2) {
            qVar.i(5);
            qVar.m(BR.playbackViewModel, pVar);
            return;
        }
        if (i12 == 3) {
            qVar.i(6);
            qVar.m(BR.playbackViewModel, pVar);
            return;
        }
        if (i12 == 4) {
            qVar.i(7);
            qVar.m(BR.playbackViewModel, pVar);
        } else if (i12 == 5) {
            qVar.i(8);
            qVar.m(BR.playbackViewModel, pVar);
        } else {
            if (i12 < 6) {
                throw new RuntimeException("non supported negative values");
            }
            qVar.k(16, i12);
            qVar.m(BR.playbackViewModel, pVar);
        }
    }

    private void e(q qVar, b bVar) {
        qVar.E(25, 1);
        qVar.D(BR.speedTagValue, this.f88955g);
        qVar.E(25, 3);
        t tVarO = t.o(bVar.c());
        Class<?> clsC = bVar.c();
        String strJ = t.j(clsC);
        Method method = this.f88956h.get(clsC);
        if (method != null) {
            qVar.u(BR.showDivider, t.j(method.getDeclaringClass()), method.getName(), t.k(method));
        } else if (bVar.d()) {
            p pVar = new p();
            qVar.m(BR.subGViewModel, pVar);
            qVar.E(25, 3);
            qVar.u(BR.settingEnabled, "java/lang/Object", "toString", "()Ljava/lang/String;");
            qVar.u(BR.showDivider, strJ, "valueOf", "(Ljava/lang/String;)L" + strJ + ";");
            qVar.E(58, 3);
            qVar.n(pVar);
            qVar.g(3, 0, null, 0, null);
            qVar.E(25, 1);
            qVar.D(BR.speedTagValue, this.f88955g);
            qVar.E(25, 3);
            qVar.D(BR.speedTagValue, strJ);
        } else if (clsC.equals(String.class)) {
            p pVar2 = new p();
            qVar.m(BR.subGViewModel, pVar2);
            qVar.E(25, 3);
            qVar.u(BR.settingEnabled, "java/lang/Object", "toString", "()Ljava/lang/String;");
            qVar.E(58, 3);
            qVar.n(pVar2);
            qVar.g(3, 0, null, 0, null);
            qVar.E(25, 1);
            qVar.D(BR.speedTagValue, this.f88955g);
            qVar.E(25, 3);
            qVar.D(BR.speedTagValue, strJ);
        } else {
            qVar.D(BR.speedTagValue, strJ);
        }
        if (bVar.e()) {
            qVar.f(BR.setting, this.f88955g, bVar.b(), tVarO.g());
        } else {
            qVar.u(BR.settingEnabled, this.f88955g, bVar.f88938b.getName(), t.k(bVar.f88938b));
        }
        qVar.i(BR.scheduleDays);
    }

    private void f(q qVar, Class<?> cls) {
        String strJ = t.j(cls);
        qVar.D(BR.smartInfo, strJ);
        qVar.i(89);
        qVar.o("mapping " + this.f88952d + " failed to map field:");
        qVar.E(21, 2);
        qVar.u(BR.showDivider, "java/lang/Integer", "toString", "(I)Ljava/lang/String;");
        qVar.u(BR.settingEnabled, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;");
        qVar.u(BR.settingVM, strJ, "<init>", "(Ljava/lang/String;)V");
        qVar.i(BR.speedTagLiveData);
    }

    private void g(q qVar, Class<?> cls) {
        String strJ = t.j(cls);
        qVar.D(BR.smartInfo, strJ);
        qVar.i(89);
        qVar.o("mapping " + this.f88952d + " failed to map field:");
        qVar.E(25, 2);
        qVar.u(BR.settingEnabled, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;");
        qVar.u(BR.settingVM, strJ, "<init>", "(Ljava/lang/String;)V");
        qVar.i(BR.speedTagLiveData);
    }

    public void a(Class<?> cls) {
        if (cls == null) {
            return;
        }
        for (Method method : cls.getMethods()) {
            if ((method.getModifiers() & 8) != 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(Object.class)) {
                    Class<?> returnType = method.getReturnType();
                    if (!returnType.equals(Void.TYPE)) {
                        this.f88956h.put(returnType, method);
                    }
                }
            }
        }
    }

    public void b(Iterable<Class<?>> iterable) {
        if (iterable == null) {
            return;
        }
        Iterator<Class<?>> it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public Class<?> c() {
        char c11;
        int i11;
        int i12;
        int i13 = 1;
        sk0.g gVar = new sk0.g(1);
        boolean z11 = this.f88950b.length > 10;
        gVar.a(50, 33, this.f88954f, "Lnet/minidev/asm/BeansAccess<L" + this.f88955g + ";>;", f88948j, null);
        q qVarG = gVar.g(1, "<init>", "()V", null, null);
        qVarG.d();
        qVarG.E(25, 0);
        qVarG.u(BR.settingVM, f88948j, "<init>", "()V");
        qVarG.i(BR.scheduleDays);
        qVarG.t(1, 1);
        qVarG.e();
        q qVarG2 = gVar.g(1, "set", "(Ljava/lang/Object;ILjava/lang/Object;)V", null, null);
        qVarG2.d();
        b[] bVarArr = this.f88950b;
        if (bVarArr.length != 0) {
            if (bVarArr.length > 14) {
                qVarG2.E(21, 2);
                p[] pVarArrF = a.f(this.f88950b.length);
                p pVar = new p();
                qVarG2.z(0, pVarArrF.length - 1, pVar, pVarArrF);
                b[] bVarArr2 = this.f88950b;
                int length = bVarArr2.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length) {
                    b bVar = bVarArr2[i14];
                    int i16 = i15 + 1;
                    qVarG2.n(pVarArrF[i15]);
                    if (bVar.h()) {
                        e(qVarG2, bVar);
                    } else {
                        qVarG2.i(BR.scheduleDays);
                    }
                    i14++;
                    i15 = i16;
                }
                qVarG2.n(pVar);
            } else {
                p[] pVarArrF2 = a.f(bVarArr.length);
                int i17 = 0;
                for (b bVar2 : this.f88950b) {
                    d(qVarG2, 2, i17, pVarArrF2[i17]);
                    e(qVarG2, bVar2);
                    qVarG2.n(pVarArrF2[i17]);
                    qVarG2.g(3, 0, null, 0, null);
                    i17++;
                }
            }
        }
        Class<? extends Exception> cls = this.f88957i;
        if (cls != null) {
            f(qVarG2, cls);
        } else {
            qVarG2.i(BR.scheduleDays);
        }
        qVarG2.t(0, 0);
        qVarG2.e();
        q qVarG3 = gVar.g(1, "get", "(Ljava/lang/Object;I)Ljava/lang/Object;", null, null);
        qVarG3.d();
        b[] bVarArr3 = this.f88950b;
        int length2 = bVarArr3.length;
        int i18 = BR.speedTagValue;
        int i19 = BR.robotSetupViewModel;
        if (length2 == 0) {
            qVarG3.g(3, 0, null, 0, null);
        } else if (bVarArr3.length > 14) {
            qVarG3.E(21, 2);
            p[] pVarArrF3 = a.f(this.f88950b.length);
            p pVar2 = new p();
            qVarG3.z(0, pVarArrF3.length - 1, pVar2, pVarArrF3);
            b[] bVarArr4 = this.f88950b;
            int length3 = bVarArr4.length;
            int i21 = 0;
            int i22 = 0;
            while (i21 < length3) {
                b bVar3 = bVarArr4[i21];
                int i23 = i22 + 1;
                qVarG3.n(pVarArrF3[i22]);
                qVarG3.g(3, 0, null, 0, null);
                if (bVar3.f()) {
                    qVarG3.E(25, i13);
                    qVarG3.D(i18, this.f88955g);
                    t tVarO = t.o(bVar3.c());
                    if (bVar3.e()) {
                        qVarG3.f(180, this.f88955g, bVar3.b(), tVarO.g());
                    } else {
                        qVarG3.u(BR.settingEnabled, this.f88955g, bVar3.f88939c.getName(), t.k(bVar3.f88939c));
                    }
                    a.a(qVarG3, tVarO);
                    qVarG3.i(BR.robotSetupViewModel);
                } else {
                    qVarG3.i(i13);
                    qVarG3.i(i19);
                }
                i21++;
                i22 = i23;
                i19 = BR.robotSetupViewModel;
                i18 = BR.speedTagValue;
                i13 = 1;
            }
            qVarG3.n(pVar2);
            qVarG3.g(3, 0, null, 0, null);
        } else {
            p[] pVarArrF4 = a.f(bVarArr3.length);
            int i24 = 0;
            for (b bVar4 : this.f88950b) {
                d(qVarG3, 2, i24, pVarArrF4[i24]);
                qVarG3.E(25, 1);
                qVarG3.D(BR.speedTagValue, this.f88955g);
                t tVarO2 = t.o(bVar4.c());
                if (bVar4.e()) {
                    qVarG3.f(180, this.f88955g, bVar4.b(), tVarO2.g());
                } else {
                    Method method = bVar4.f88939c;
                    if (method == null) {
                        throw new RuntimeException("no Getter for field " + bVar4.b() + " in class " + this.f88952d);
                    }
                    qVarG3.u(BR.settingEnabled, this.f88955g, bVar4.f88939c.getName(), t.k(method));
                }
                a.a(qVarG3, tVarO2);
                qVarG3.i(BR.robotSetupViewModel);
                qVarG3.n(pVarArrF4[i24]);
                qVarG3.g(3, 0, null, 0, null);
                i24++;
            }
        }
        Class<? extends Exception> cls2 = this.f88957i;
        if (cls2 != null) {
            f(qVarG3, cls2);
            i11 = 0;
            c11 = 176;
        } else {
            qVarG3.i(1);
            c11 = 176;
            qVarG3.i(BR.robotSetupViewModel);
            i11 = 0;
        }
        qVarG3.t(i11, i11);
        qVarG3.e();
        if (!z11) {
            q qVarG4 = gVar.g(1, "set", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V", null, null);
            qVarG4.d();
            p[] pVarArrF5 = a.f(this.f88950b.length);
            b[] bVarArr5 = this.f88950b;
            int length4 = bVarArr5.length;
            int i25 = 0;
            int i26 = 0;
            while (i25 < length4) {
                b bVar5 = bVarArr5[i25];
                qVarG4.E(25, 2);
                qVarG4.o(bVar5.f88943g);
                qVarG4.u(BR.settingEnabled, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                qVarG4.m(BR.onLongClickListener, pVarArrF5[i26]);
                e(qVarG4, bVar5);
                qVarG4.n(pVarArrF5[i26]);
                qVarG4.g(3, 0, null, 0, null);
                i26++;
                i25++;
                bVarArr5 = bVarArr5;
            }
            Class<? extends Exception> cls3 = this.f88957i;
            if (cls3 != null) {
                g(qVarG4, cls3);
            } else {
                qVarG4.i(BR.scheduleDays);
            }
            qVarG4.t(0, 0);
            qVarG4.e();
        }
        if (!z11) {
            q qVarG5 = gVar.g(1, "get", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", null, null);
            qVarG5.d();
            p[] pVarArrF6 = a.f(this.f88950b.length);
            b[] bVarArr6 = this.f88950b;
            int length5 = bVarArr6.length;
            int i27 = 0;
            int i28 = 0;
            while (i27 < length5) {
                b bVar6 = bVarArr6[i27];
                qVarG5.E(25, 2);
                qVarG5.o(bVar6.f88943g);
                qVarG5.u(BR.settingEnabled, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                b[] bVarArr7 = bVarArr6;
                qVarG5.m(BR.onLongClickListener, pVarArrF6[i28]);
                qVarG5.E(25, 1);
                qVarG5.D(BR.speedTagValue, this.f88955g);
                t tVarO3 = t.o(bVar6.c());
                if (bVar6.e()) {
                    i12 = length5;
                    qVarG5.f(180, this.f88955g, bVar6.b(), tVarO3.g());
                } else {
                    i12 = length5;
                    qVarG5.u(BR.settingEnabled, this.f88955g, bVar6.f88939c.getName(), t.k(bVar6.f88939c));
                }
                a.a(qVarG5, tVarO3);
                qVarG5.i(BR.robotSetupViewModel);
                qVarG5.n(pVarArrF6[i28]);
                qVarG5.g(3, 0, null, 0, null);
                i28++;
                i27++;
                bVarArr6 = bVarArr7;
                length5 = i12;
            }
            Class<? extends Exception> cls4 = this.f88957i;
            if (cls4 != null) {
                g(qVarG5, cls4);
            } else {
                qVarG5.i(1);
                qVarG5.i(BR.robotSetupViewModel);
            }
            qVarG5.t(0, 0);
            qVarG5.e();
        }
        q qVarG6 = gVar.g(1, "newInstance", "()Ljava/lang/Object;", null, null);
        qVarG6.d();
        qVarG6.D(BR.smartInfo, this.f88955g);
        qVarG6.i(89);
        qVarG6.u(BR.settingVM, this.f88955g, "<init>", "()V");
        qVarG6.i(BR.robotSetupViewModel);
        qVarG6.t(2, 1);
        qVarG6.e();
        gVar.d();
        return this.f88951c.a(this.f88953e, gVar.O());
    }
}
