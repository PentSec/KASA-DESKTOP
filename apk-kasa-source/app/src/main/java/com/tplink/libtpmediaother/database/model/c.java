package com.tplink.libtpmediaother.database.model;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.tplink.libtapocameranetwork.model.QuickRespCapability;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f69978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f69979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f69980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f69981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f69982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f69983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f69984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f69985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Long f69986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Long f69987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Long f69988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f69989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<b> f69990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f69991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f69992o;

    /* JADX INFO: compiled from: DeviceInfo.java */
    public static class a implements PropertyConverter<a, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f69993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f69994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f69995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f69996d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f69997e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f69998f;

        public a() {
        }

        public QuickRespCapability a() {
            return new QuickRespCapability(this.f69993a, this.f69994b, this.f69995c, this.f69996d, this.f69997e, this.f69998f);
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(a aVar) {
            return new Gson().u(aVar);
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a convertToEntityProperty(String str) {
            return (a) new Gson().l(str, a.class);
        }

        public a(QuickRespCapability quickRespCapability) {
            this.f69993a = quickRespCapability.getUsrDefAudioSupport();
            this.f69994b = quickRespCapability.getStartFileID();
            this.f69995c = quickRespCapability.getAudioType();
            this.f69996d = quickRespCapability.getUsrDefAudioMaxNum();
            this.f69997e = quickRespCapability.getReadAudioOnlyNumber();
            this.f69998f = quickRespCapability.getUsrDefAudioDurationInSecond();
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    public static class b implements PropertyConverter<List<b>, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f69999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f70000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f70001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f70002d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f70003e;

        public b() {
        }

        public QuickRespItem a() {
            return new QuickRespItem(this.f69999a, this.f70000b, this.f70001c, this.f70002d, this.f70003e);
        }

        @Override // org.greenrobot.greendao.converter.PropertyConverter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String convertToDatabaseValue(List<b> list) {
            if (list == null) {
                return "";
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
            return "QuickRespItem{id='" + this.f69999a + "', index='" + this.f70000b + "', name='" + this.f70001c + "', duration='" + this.f70002d + "', isReadOnly='" + this.f70003e + "'}";
        }

        public b(QuickRespItem quickRespItem) {
            this.f69999a = quickRespItem.getId();
            this.f70000b = quickRespItem.getIndex();
            this.f70001c = quickRespItem.getName();
            this.f70002d = quickRespItem.getDuration();
            this.f70003e = quickRespItem.isReadOnly();
        }
    }

    public c(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Integer num, String str5, Long l11, Long l12, Long l13, Boolean bool3, List<b> list, a aVar, String str6) {
        this.f69990m = new ArrayList();
        new a();
        this.f69978a = str;
        this.f69979b = str2;
        this.f69980c = str3;
        this.f69981d = bool;
        this.f69982e = bool2;
        this.f69983f = str4;
        this.f69984g = num;
        this.f69985h = str5;
        this.f69986i = l11;
        this.f69987j = l12;
        this.f69988k = l13;
        this.f69989l = bool3;
        this.f69990m = list;
        this.f69991n = aVar;
        this.f69992o = str6;
    }

    public void A(List<b> list) {
        this.f69990m = list;
    }

    public void B(Integer num) {
        this.f69984g = num;
    }

    public void C(String str) {
        this.f69980c = str;
    }

    public void D(String str) {
        this.f69992o = str;
    }

    public Boolean a() {
        return this.f69989l;
    }

    public String b() {
        return this.f69979b;
    }

    public String c() {
        return this.f69978a;
    }

    public Boolean d() {
        return this.f69981d;
    }

    public Boolean e() {
        return this.f69982e;
    }

    public String f() {
        return this.f69985h;
    }

    public Long g() {
        return this.f69988k;
    }

    public Long h() {
        return this.f69987j;
    }

    public Long i() {
        return this.f69986i;
    }

    public String j() {
        return this.f69983f;
    }

    public a k() {
        return this.f69991n;
    }

    public List<b> l() {
        return this.f69990m;
    }

    public Integer m() {
        return this.f69984g;
    }

    public String n() {
        return this.f69980c;
    }

    public String o() {
        return this.f69992o;
    }

    public void p(Boolean bool) {
        this.f69989l = bool;
    }

    public void q(String str) {
        this.f69979b = str;
    }

    public void r(String str) {
        this.f69978a = str;
    }

    public void s(Boolean bool) {
        this.f69981d = bool;
    }

    public void t(Boolean bool) {
        this.f69982e = bool;
    }

    public void u(String str) {
        this.f69985h = str;
    }

    public void v(Long l11) {
        this.f69988k = l11;
    }

    public void w(Long l11) {
        this.f69987j = l11;
    }

    public void x(Long l11) {
        this.f69986i = l11;
    }

    public void y(String str) {
        this.f69983f = str;
    }

    public void z(a aVar) {
        this.f69991n = aVar;
    }

    public c() {
        this.f69990m = new ArrayList();
        this.f69991n = new a();
    }
}
