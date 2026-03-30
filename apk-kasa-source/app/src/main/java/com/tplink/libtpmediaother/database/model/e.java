package com.tplink.libtpmediaother.database.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.gson.Gson;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

/* JADX INFO: compiled from: ModeSettingInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private String E;
    private String F;
    private int G;
    private ArrayList<a> H;
    private String I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;
    private List<C0418e> X;
    private List<d> Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f70027a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f70028a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f70029b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f70030b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f70031c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f70032c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f70033d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private List<C0418e> f70034d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f70035e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private b f70036e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f70037f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private List<c> f70038f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f70039g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private b f70040g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f70041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f70042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f70043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f70044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f70045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f70046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f70047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f70048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f70049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f70050q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f70051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f70052s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f70053t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f70054u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f70055v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f70056w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f70057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f70058y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f70059z;

    /* JADX INFO: compiled from: ModeSettingInfo.java */
    public static class a implements PropertyConverter<ArrayList<a>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f70060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f70061b;

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(ArrayList<a> arrayList) {
            if (arrayList == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                sb2.append(new Gson().u(it.next()));
                sb2.append("，");
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ArrayList<a> convertToEntityProperty(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList<>();
            }
            String[] strArrSplit = str.split("，");
            ArrayList<a> arrayList = new ArrayList<>();
            for (String str2 : strArrSplit) {
                arrayList.add((a) new Gson().l(str2, a.class));
            }
            return arrayList;
        }

        public String c() {
            return this.f70061b;
        }

        public String d() {
            return this.f70060a;
        }

        public void e(String str) {
            this.f70061b = str;
        }

        public void f(String str) {
            this.f70060a = str;
        }
    }

    /* JADX INFO: compiled from: ModeSettingInfo.java */
    public static class b implements PropertyConverter<b, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f70062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f70063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f70064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f70065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f70066e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f70067f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f70068g;

        public b() {
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(b bVar) {
            return bVar == null ? "" : new Gson().u(bVar);
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b convertToEntityProperty(String str) {
            return TextUtils.isEmpty(str) ? new b() : (b) new Gson().l(str, b.class);
        }

        public String c() {
            return this.f70066e;
        }

        public String d() {
            return this.f70062a;
        }

        public String e() {
            return this.f70067f;
        }

        public String f() {
            return this.f70068g;
        }

        public String g() {
            return this.f70065d;
        }

        public String h() {
            return this.f70063b;
        }

        public String i() {
            return this.f70064c;
        }

        public String toString() {
            return "ArmScheduleInfo{monday='" + this.f70062a + "', tuesday='" + this.f70063b + "', wednesday='" + this.f70064c + "', thursday='" + this.f70065d + "', friday='" + this.f70066e + "', saturday='" + this.f70067f + "', sunday='" + this.f70068g + "'}";
        }

        public b(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f70062a = str;
            this.f70063b = str2;
            this.f70064c = str3;
            this.f70065d = str4;
            this.f70066e = str5;
            this.f70067f = str6;
            this.f70068g = str7;
        }

        public b(boolean z11) {
            if (z11) {
                this.f70062a = "[\"0000-2400\"]";
                this.f70063b = "[\"0000-2400\"]";
                this.f70064c = "[\"0000-2400\"]";
                this.f70065d = "[\"0000-2400\"]";
                this.f70066e = "[\"0000-2400\"]";
                this.f70067f = "[\"0000-2400\"]";
                this.f70068g = "[\"0000-2400\"]";
            }
        }
    }

    /* JADX INFO: compiled from: ModeSettingInfo.java */
    public static class c implements PropertyConverter<List<c>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f70069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f70070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f70071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f70072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f70073e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f70074f;

        public c() {
        }

        public LineCrossingDetectionRegion a() {
            return new LineCrossingDetectionRegion(this.f70069a, this.f70070b, this.f70071c, this.f70072d, this.f70073e, this.f70074f);
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(List<c> list) {
            if (list == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                sb2.append(new Gson().u(it.next()));
                sb2.append("，");
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<c> convertToEntityProperty(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            String[] strArrSplit = str.split("，");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                arrayList.add((c) new Gson().l(str2, c.class));
            }
            return arrayList;
        }

        public String toString() {
            return "LineCrossingDetectionRegion{point1X='" + this.f70069a + "', point1Y='" + this.f70070b + "', point2X='" + this.f70071c + "', point2Y='" + this.f70072d + "', sensitivity='" + this.f70073e + "', direction='" + this.f70074f + "'}";
        }

        public c(LineCrossingDetectionRegion lineCrossingDetectionRegion) {
            this.f70069a = lineCrossingDetectionRegion.getPoint1X();
            this.f70070b = lineCrossingDetectionRegion.getPoint1Y();
            this.f70071c = lineCrossingDetectionRegion.getPoint2X();
            this.f70072d = lineCrossingDetectionRegion.getPoint2Y();
            this.f70074f = lineCrossingDetectionRegion.getDirection();
            this.f70073e = lineCrossingDetectionRegion.getSensitivity();
        }
    }

    /* JADX INFO: compiled from: ModeSettingInfo.java */
    public static class d implements PropertyConverter<List<d>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f70075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f70076b;

        public d() {
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(List<d> list) {
            if (list == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<d> it = list.iterator();
            while (it.hasNext()) {
                sb2.append(new Gson().u(it.next()));
                sb2.append("，");
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<d> convertToEntityProperty(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            String[] strArrSplit = str.split("，");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                arrayList.add((d) new Gson().l(str2, d.class));
            }
            return arrayList;
        }

        public String c() {
            return this.f70076b;
        }

        public String d() {
            return this.f70075a;
        }

        public d(String str, String str2) {
            this.f70075a = str;
            this.f70076b = str2;
        }
    }

    /* JADX INFO: renamed from: com.tplink.libtpmediaother.database.model.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ModeSettingInfo.java */
    public static class C0418e implements PropertyConverter<List<C0418e>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f70077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f70078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f70080d;

        public C0418e() {
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(List<C0418e> list) {
            if (list == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<C0418e> it = list.iterator();
            while (it.hasNext()) {
                sb2.append(new Gson().u(it.next()));
                sb2.append("，");
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<C0418e> convertToEntityProperty(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            String[] strArrSplit = str.split("，");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                arrayList.add((C0418e) new Gson().l(str2, C0418e.class));
            }
            return arrayList;
        }

        public int c() {
            return this.f70080d;
        }

        public int d() {
            return this.f70079c;
        }

        public int e() {
            return this.f70077a;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof C0418e)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            C0418e c0418e = (C0418e) obj;
            return c0418e.f70077a == this.f70077a && c0418e.f70078b == this.f70078b && c0418e.f70079c == this.f70079c && c0418e.f70080d == this.f70080d;
        }

        public int f() {
            return this.f70078b;
        }

        public void g(int i11) {
            this.f70080d = i11;
        }

        public void h(int i11) {
            this.f70079c = i11;
        }

        public int hashCode() {
            return (((((this.f70077a * 31) + this.f70078b) * 31) + this.f70079c) * 31) + this.f70080d;
        }

        public void i(int i11) {
            this.f70077a = i11;
        }

        public void j(int i11) {
            this.f70078b = i11;
        }

        @NonNull
        public String toString() {
            return "Region(x:" + this.f70077a + ",y:" + this.f70078b + ",w:" + this.f70079c + ",h:" + this.f70080d + ")";
        }

        public C0418e(int i11, int i12, int i13, int i14) {
            this.f70077a = i11;
            this.f70078b = i12;
            this.f70079c = i13;
            this.f70080d = i14;
        }
    }

    public e() {
        this.f70027a = "";
        this.f70052s = 60;
        this.f70053t = 80;
        this.f70054u = 80;
        this.f70055v = 80;
        this.f70056w = 80;
        this.f70057x = 60;
        this.f70058y = 80;
        this.f70059z = 80;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = "0";
        this.F = "normal";
        this.G = -1;
        this.I = "flicker";
        this.J = 5;
        this.K = 0;
        this.L = 0;
        this.M = 23;
        this.N = 59;
        this.O = BR.liveTagVisible;
        this.S = 9;
        this.T = 0;
        this.U = 17;
        this.V = 0;
        this.W = BR.liveTagVisible;
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = false;
        this.f70028a0 = false;
        this.f70030b0 = false;
        this.f70032c0 = "low";
        this.f70034d0 = new ArrayList();
        this.f70036e0 = new b(true);
        this.f70038f0 = new ArrayList();
        this.f70040g0 = new b(true);
    }

    public static e a(String str, boolean z11) {
        e eVar = new e();
        eVar.K0(str);
        eVar.S0(z11);
        boolean z12 = !z11;
        eVar.f70031c = z12;
        eVar.f70033d = z12;
        eVar.f70035e = z12;
        eVar.f70039g = z12;
        eVar.A = z12;
        eVar.X.add(new C0418e(0, 0, 10000, 10000));
        eVar.P = z12;
        eVar.f70051r = z12 ? 100 : 50;
        eVar.Z = z12;
        eVar.f70034d0.add(new C0418e(0, 0, 10000, 10000));
        eVar.f70050q = z12;
        eVar.f70028a0 = z12;
        return eVar;
    }

    public boolean A() {
        return this.f70048o;
    }

    public void A0(int i11) {
        this.L = i11;
    }

    public boolean B() {
        return this.f70045l;
    }

    public void B0(ArrayList<a> arrayList) {
        this.H = arrayList;
    }

    public int C() {
        return this.f70055v;
    }

    public void C0(b bVar) {
        this.f70036e0 = bVar;
    }

    public boolean D() {
        return this.f70049p;
    }

    public void D0(boolean z11) {
        this.f70028a0 = z11;
    }

    public int E() {
        return this.f70059z;
    }

    public void E0(List<C0418e> list) {
        if (list == null) {
            list = new ArrayList<>();
            list.add(new C0418e(0, 0, 10000, 10000));
        }
        this.f70034d0 = list;
    }

    public boolean F() {
        return this.f70039g;
    }

    public void F0(boolean z11) {
        this.f70037f = z11;
    }

    public boolean G() {
        return this.f70035e;
    }

    public void G0(int i11) {
        this.f70051r = i11;
    }

    public boolean H() {
        return this.f70029b;
    }

    public void H0(boolean z11) {
        this.f70043j = z11;
    }

    public b I() {
        if (this.f70040g0 == null) {
            this.f70040g0 = new b(true);
        }
        return this.f70040g0;
    }

    public void I0(int i11) {
        this.f70053t = i11;
    }

    public boolean J() {
        return this.f70030b0;
    }

    public void J0(boolean z11) {
        this.f70033d = z11;
    }

    public List<c> K() {
        if (this.f70038f0 == null) {
            this.f70038f0 = new ArrayList();
        }
        return this.f70038f0;
    }

    public void K0(String str) {
        this.f70027a = str;
    }

    public boolean L() {
        return this.f70044k;
    }

    public void L0(boolean z11) {
        this.f70048o = z11;
    }

    public int M() {
        return this.f70054u;
    }

    public void M0(boolean z11) {
        this.f70045l = z11;
    }

    public boolean N() {
        return this.f70033d;
    }

    public void N0(int i11) {
        this.f70055v = i11;
    }

    public int O() {
        return this.W;
    }

    public void O0(boolean z11) {
        this.f70049p = z11;
    }

    public int P() {
        return this.U;
    }

    public void P0(int i11) {
        this.f70059z = i11;
    }

    public int Q() {
        return this.V;
    }

    public void Q0(boolean z11) {
        this.f70039g = z11;
    }

    public boolean R() {
        return this.P;
    }

    public void R0(boolean z11) {
        this.f70035e = z11;
    }

    public boolean S() {
        return this.Q;
    }

    public void S0(boolean z11) {
        this.f70029b = z11;
    }

    public boolean T() {
        return this.R;
    }

    public void T0(b bVar) {
        this.f70040g0 = bVar;
    }

    public int U() {
        return this.S;
    }

    public void U0(boolean z11) {
        this.f70030b0 = z11;
    }

    public int V() {
        return this.T;
    }

    public void V0(List<c> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f70038f0 = list;
    }

    public boolean W() {
        return this.f70031c;
    }

    public void W0(boolean z11) {
        this.f70044k = z11;
    }

    public boolean X() {
        return this.f70050q;
    }

    public void X0(int i11) {
        this.f70054u = i11;
    }

    public boolean Y() {
        return this.f70042i;
    }

    public void Y0(int i11) {
        this.W = i11;
    }

    public int Z() {
        return this.f70052s;
    }

    public void Z0(int i11) {
        this.U = i11;
    }

    public List<d> a0() {
        List<d> list = this.Y;
        return list == null ? new ArrayList() : list;
    }

    public void a1(int i11) {
        this.V = i11;
    }

    public int b() {
        return this.O;
    }

    public List<C0418e> b0() {
        if (this.f70029b && this.X.isEmpty()) {
            this.X.add(new C0418e(0, 0, 10000, 10000));
        }
        return this.X;
    }

    public void b1(boolean z11) {
        this.P = z11;
    }

    public boolean c() {
        return this.f70046m;
    }

    public boolean c0() {
        return this.D;
    }

    public void c1(boolean z11) {
        this.Q = z11;
    }

    public int d() {
        return this.f70056w;
    }

    public int d0() {
        return this.f70058y;
    }

    public void d1(boolean z11) {
        this.R = z11;
    }

    public int e() {
        return this.G;
    }

    public boolean e0() {
        return this.Z;
    }

    public void e1(int i11) {
        this.S = i11;
    }

    public boolean f() {
        return this.A;
    }

    public String f0() {
        if (this.f70032c0 == null) {
            this.f70032c0 = "low";
        }
        return this.f70032c0;
    }

    public void f1(int i11) {
        this.T = i11;
    }

    public int g() {
        return this.M;
    }

    public boolean g0() {
        return this.f70041h;
    }

    public void g1(boolean z11) {
        this.f70031c = z11;
    }

    public int h() {
        return this.N;
    }

    public boolean h0() {
        return this.f70047n;
    }

    public void h1(boolean z11) {
        this.f70050q = z11;
    }

    public boolean i() {
        return this.C;
    }

    public int i0() {
        return this.f70057x;
    }

    public void i1(boolean z11) {
        this.f70042i = z11;
    }

    public String j() {
        return this.I;
    }

    public boolean j0() {
        return this.f70028a0;
    }

    public void j1(int i11) {
        this.f70052s = i11;
    }

    public int k() {
        return this.J;
    }

    public boolean k0() {
        return this.f70030b0;
    }

    public void k1(List<d> list) {
        this.Y = list;
    }

    public boolean l() {
        return this.B;
    }

    public boolean l0() {
        return this.Z;
    }

    public void l1(List<C0418e> list) {
        if (list == null) {
            this.X = new ArrayList();
        } else {
            this.X = list;
        }
    }

    public String m() {
        return this.E;
    }

    public void m0(int i11) {
        this.O = i11;
    }

    public void m1(boolean z11) {
        this.D = z11;
    }

    public String n() {
        return this.F;
    }

    public void n0(boolean z11) {
        this.f70046m = z11;
    }

    public void n1(int i11) {
        this.f70058y = i11;
    }

    public int o() {
        return this.K;
    }

    public void o0(int i11) {
        this.f70056w = i11;
    }

    public void o1(boolean z11) {
        this.Z = z11;
    }

    public int p() {
        return this.L;
    }

    public void p0(int i11) {
        this.G = i11;
    }

    public void p1(String str) {
        this.f70032c0 = str;
    }

    public ArrayList<a> q() {
        ArrayList<a> arrayList = this.H;
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    public void q0(boolean z11) {
        this.A = z11;
    }

    public void q1(boolean z11) {
        this.f70041h = z11;
    }

    public b r() {
        if (this.f70036e0 == null) {
            this.f70036e0 = new b(true);
        }
        return this.f70036e0;
    }

    public void r0(int i11) {
        this.M = i11;
    }

    public void r1(boolean z11) {
        this.f70047n = z11;
    }

    public boolean s() {
        return this.f70028a0;
    }

    public void s0(int i11) {
        this.N = i11;
    }

    public void s1(int i11) {
        this.f70057x = i11;
    }

    public List<C0418e> t() {
        if (this.f70034d0 == null) {
            this.f70034d0 = new ArrayList();
        }
        if (this.f70034d0.isEmpty()) {
            this.f70034d0.add(new C0418e(0, 0, 10000, 10000));
        }
        return this.f70034d0;
    }

    public void t0(boolean z11) {
        this.C = z11;
    }

    public boolean u() {
        return this.f70037f;
    }

    public void u0(String str) {
        this.I = str;
    }

    public int v() {
        return this.f70051r;
    }

    public void v0(int i11) {
        this.J = i11;
    }

    public boolean w() {
        return this.f70043j;
    }

    public void w0(boolean z11) {
        this.B = z11;
    }

    public int x() {
        return this.f70053t;
    }

    public void x0(String str) {
        this.E = str;
    }

    public boolean y() {
        return this.f70033d;
    }

    public void y0(String str) {
        this.F = str;
    }

    public String z() {
        return this.f70027a;
    }

    public void z0(int i11) {
        this.K = i11;
    }

    public e(String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z28, boolean z29, boolean z31, boolean z32, String str2, String str3, int i21, ArrayList<a> arrayList, String str4, int i22, int i23, int i24, int i25, int i26, int i27, boolean z33, boolean z34, boolean z35, int i28, int i29, int i31, int i32, int i33, List<C0418e> list, List<d> list2, boolean z36, boolean z37, boolean z38, String str5, List<C0418e> list3, b bVar, List<c> list4, b bVar2) {
        this.f70027a = "";
        this.f70052s = 60;
        this.f70053t = 80;
        this.f70054u = 80;
        this.f70055v = 80;
        this.f70056w = 80;
        this.f70057x = 60;
        this.f70058y = 80;
        this.f70059z = 80;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = "0";
        this.F = "normal";
        this.G = -1;
        this.I = "flicker";
        this.J = 5;
        this.K = 0;
        this.L = 0;
        this.M = 23;
        this.N = 59;
        this.O = BR.liveTagVisible;
        this.S = 9;
        this.T = 0;
        this.U = 17;
        this.V = 0;
        this.W = BR.liveTagVisible;
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = false;
        this.f70028a0 = false;
        this.f70030b0 = false;
        this.f70032c0 = "low";
        this.f70034d0 = new ArrayList();
        this.f70036e0 = new b(true);
        this.f70038f0 = new ArrayList();
        new b(true);
        this.f70027a = str;
        this.f70029b = z11;
        this.f70031c = z12;
        this.f70033d = z13;
        this.f70035e = z14;
        this.f70037f = z15;
        this.f70039g = z16;
        this.f70041h = z17;
        this.f70042i = z18;
        this.f70043j = z19;
        this.f70044k = z21;
        this.f70045l = z22;
        this.f70046m = z23;
        this.f70047n = z24;
        this.f70048o = z25;
        this.f70049p = z26;
        this.f70050q = z27;
        this.f70051r = i11;
        this.f70052s = i12;
        this.f70053t = i13;
        this.f70054u = i14;
        this.f70055v = i15;
        this.f70056w = i16;
        this.f70057x = i17;
        this.f70058y = i18;
        this.f70059z = i19;
        this.A = z28;
        this.B = z29;
        this.C = z31;
        this.D = z32;
        this.E = str2;
        this.F = str3;
        this.G = i21;
        this.H = arrayList;
        this.I = str4;
        this.J = i22;
        this.K = i23;
        this.L = i24;
        this.M = i25;
        this.N = i26;
        this.O = i27;
        this.P = z33;
        this.Q = z34;
        this.R = z35;
        this.S = i28;
        this.T = i29;
        this.U = i31;
        this.V = i32;
        this.W = i33;
        this.X = list;
        this.Y = list2;
        this.Z = z36;
        this.f70028a0 = z37;
        this.f70030b0 = z38;
        this.f70032c0 = str5;
        this.f70034d0 = list3;
        this.f70036e0 = bVar;
        this.f70038f0 = list4;
        this.f70040g0 = bVar2;
    }
}
