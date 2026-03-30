package com.tplink.libbaseui.base.utils;

import android.text.TextUtils;
import com.tplink.cloud.bean.push.params.UnsubscribeMsgParams;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IACMsgFilter.java */
/* JADX INFO: loaded from: classes6.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f64260a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j70.d f64261b = new a();

    /* JADX INFO: compiled from: IACMsgFilter.java */
    class a implements j70.d {
        a() {
        }

        @Override // j70.d
        public boolean a(k70.d dVar) {
            return dVar != null && j.f64260a.contains(dVar.a());
        }
    }

    public static void b(List<String> list) {
        List<String> list2 = f64260a;
        list2.clear();
        if (list != null && !list.isEmpty()) {
            list2.addAll(list);
        }
        g(list);
    }

    public static void c() {
        f64260a.clear();
        e70.e.t().h();
        g(null);
    }

    private static List<String> d() {
        String strF = r10.d.H0().f("sp_system_notification_filters_" + w10.c.k(), null);
        if (!TextUtils.isEmpty(strF)) {
            try {
                return xc0.b.e(strF, String.class);
            } catch (Exception unused) {
            }
        }
        return new ArrayList();
    }

    public static void e() {
        e70.e.t().h();
        e70.e.t().k(f64261b);
        b(d());
    }

    public static void f() {
        if (TextUtils.isEmpty(com.tplink.libbaseui.base.core.h.b().e())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!w10.c.L()) {
            arrayList.add("marketPromotion");
        }
        if (!w10.c.J()) {
            arrayList.add(EnumMsgSubscribeType.DEVICE_SHARE.getName());
        }
        if (!w10.c.N()) {
            arrayList.add(EnumMsgSubscribeType.FFS_NEW_DEVICE_FOUND.getName());
        }
        b(arrayList);
        UnsubscribeMsgParams unsubscribeMsgParams = new UnsubscribeMsgParams();
        unsubscribeMsgParams.setMsgTypes(arrayList);
        ((TCMessagePushRepository) s7.b.a(u10.a.g(), TCMessagePushRepository.class)).Z(unsubscribeMsgParams).L0();
    }

    private static void g(List<String> list) {
        r10.d.H0().k("sp_system_notification_filters_" + w10.c.k(), list == null ? null : xc0.b.i(list));
    }
}
