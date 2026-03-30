package com.tplink.libtpmediaother.database.model;

import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import com.google.gson.Gson;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;
import z70.q;

/* JADX INFO: compiled from: KasaModeSettingInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f70004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f70005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f70006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f70007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<b> f70008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f70009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f70010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f70011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f70012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f70013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f70014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f70015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f70016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f70017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Integer f70018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Integer f70019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<a> f70020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f70021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f70022s;

    /* JADX INFO: compiled from: KasaModeSettingInfo.java */
    public static class a implements PropertyConverter<List<a>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f70023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f70024b;

        a() {
        }

        public DayOfWeek a() {
            return DayOfWeek.fromId(this.f70023a);
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(List<a> list) {
            if (list == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<a> it = list.iterator();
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
        public List<a> convertToEntityProperty(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            String[] strArrSplit = str.split("，");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                arrayList.add((a) new Gson().l(str2, a.class));
            }
            return arrayList;
        }

        public String toString() {
            return "DayOfWeek{id='" + this.f70023a + "', description='" + this.f70024b + "'}";
        }

        public a(DayOfWeek dayOfWeek) {
            this.f70023a = dayOfWeek.getId();
            this.f70024b = dayOfWeek.getDescription();
        }
    }

    /* JADX INFO: compiled from: KasaModeSettingInfo.java */
    public static class b implements PropertyConverter<List<b>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z3.c("x")
        private int[] f70025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z3.c("y")
        private int[] f70026b;

        public DetectArea a() {
            return new DetectArea(this.f70025a, this.f70026b);
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(List<b> list) {
            if (list == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<b> it = list.iterator();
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
        public List<b> convertToEntityProperty(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            String[] strArrSplit = str.split("，");
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                arrayList.add((b) new Gson().l(str2, b.class));
            }
            return arrayList;
        }

        public String toString() {
            return "DetectArea{xCoordinates='" + this.f70025a + "', yCoordinates='" + this.f70026b + "'}";
        }
    }

    public d(String str, boolean z11, boolean z12, int i11, List<b> list, boolean z13, boolean z14, boolean z15, String str2, boolean z16, boolean z17, boolean z18, boolean z19, String str3, Integer num, Integer num2, List<a> list2, boolean z21, boolean z22) {
        this.f70004a = "";
        this.f70007d = 8;
        this.f70008e = new ArrayList();
        this.f70011h = false;
        this.f70012i = "high";
        this.f70017n = "always";
        this.f70018o = 540;
        this.f70019p = Integer.valueOf(PointerIconCompat.TYPE_GRAB);
        b();
        this.f70004a = str;
        this.f70005b = z11;
        this.f70006c = z12;
        this.f70007d = i11;
        this.f70008e = list;
        this.f70009f = z13;
        this.f70010g = z14;
        this.f70011h = z15;
        this.f70012i = str2;
        this.f70013j = z16;
        this.f70014k = z17;
        this.f70015l = z18;
        this.f70016m = z19;
        this.f70017n = str3;
        this.f70018o = num;
        this.f70019p = num2;
        this.f70020q = list2;
        this.f70021r = z21;
        this.f70022s = z22;
    }

    public static d a(String str, boolean z11) {
        d dVar = new d();
        dVar.f70004a = str;
        dVar.f70005b = z11;
        boolean z12 = !z11;
        dVar.f70006c = z12;
        dVar.f70009f = z12;
        dVar.f70010g = z12;
        dVar.f70013j = z12;
        dVar.f70014k = z12;
        dVar.f70015l = z12;
        dVar.f70016m = z12;
        return dVar;
    }

    private List<a> b() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 <= 7; i11++) {
            arrayList.add(DayOfWeek.fromId(i11));
        }
        return q.a(arrayList);
    }

    public boolean A() {
        return this.f70013j;
    }

    public void B(boolean z11) {
        this.f70016m = z11;
    }

    public void C(boolean z11) {
        this.f70021r = z11;
    }

    public void D(boolean z11) {
        this.f70011h = z11;
    }

    public void E(boolean z11) {
        this.f70014k = z11;
    }

    public void F(List<b> list) {
        this.f70008e = list;
    }

    public void G(String str) {
        this.f70004a = str;
    }

    public void H(boolean z11) {
        this.f70015l = z11;
    }

    public void I(boolean z11) {
        this.f70005b = z11;
    }

    public void J(boolean z11) {
        this.f70006c = z11;
    }

    public void K(int i11) {
        this.f70007d = i11;
    }

    public void L(boolean z11) {
        this.f70022s = z11;
    }

    public void M(List<a> list) {
        this.f70020q = list;
    }

    public void N(Integer num) {
        this.f70019p = num;
    }

    public void O(String str) {
        this.f70017n = str;
    }

    public void P(Integer num) {
        this.f70018o = num;
    }

    public void Q(boolean z11) {
        this.f70009f = z11;
    }

    public void R(boolean z11) {
        this.f70013j = z11;
    }

    public void S(boolean z11) {
        this.f70010g = z11;
    }

    public void T(String str) {
        this.f70012i = str;
    }

    public boolean c() {
        return this.f70016m;
    }

    public boolean d() {
        return this.f70021r;
    }

    public boolean e() {
        return this.f70011h;
    }

    public boolean f() {
        return this.f70014k;
    }

    public List<b> g() {
        return this.f70008e;
    }

    public String h() {
        return this.f70004a;
    }

    public boolean i() {
        return this.f70015l;
    }

    public boolean j() {
        return this.f70005b;
    }

    public boolean k() {
        return this.f70006c;
    }

    public int l() {
        return this.f70007d;
    }

    public boolean m() {
        return this.f70022s;
    }

    public List<a> n() {
        return this.f70020q;
    }

    public Integer o() {
        return this.f70019p;
    }

    public String p() {
        return this.f70017n;
    }

    public Integer q() {
        return this.f70018o;
    }

    public boolean r() {
        return this.f70009f;
    }

    public boolean s() {
        return this.f70013j;
    }

    public boolean t() {
        return this.f70010g;
    }

    public String u() {
        return this.f70012i;
    }

    public boolean v() {
        return this.f70016m;
    }

    public boolean w() {
        return this.f70014k;
    }

    public boolean x() {
        return this.f70006c;
    }

    public boolean y() {
        return this.f70022s;
    }

    public boolean z() {
        return this.f70009f;
    }

    public d() {
        this.f70004a = "";
        this.f70007d = 8;
        this.f70008e = new ArrayList();
        this.f70011h = false;
        this.f70012i = "high";
        this.f70017n = "always";
        this.f70018o = 540;
        this.f70019p = Integer.valueOf(PointerIconCompat.TYPE_GRAB);
        this.f70020q = b();
        this.f70021r = false;
        this.f70022s = false;
    }
}
