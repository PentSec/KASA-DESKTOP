package com.tplink.iot.devicefeature.tss.utils;

import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.iot.s;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentExtraInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import df0.g;
import g80.l;
import g80.p;
import g80.w;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: TSSUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u000e2\u0016\u0010\u0011\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00100\u000fJ\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/utils/TSSUtils;", "", "Landroid/content/Context;", "context", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "provisioneeInfo", "", "inLongitude", "inLatitude", "", "tssSSID", "Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", "e", "(Landroid/content/Context;Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "requestEvent", "Lze0/u;", "i", "h", "g", "f", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TSSUtils f39511a = new TSSUtils();

    private TSSUtils() {
    }

    public static final QuickSetupInfoBundle e(Context context, DeviceProvisioneeInfoResult provisioneeInfo, Integer inLongitude, Integer inLatitude, String tssSSID) {
        DeviceLocationInfo deviceLocationInfoI;
        j.h(context, "context");
        j.h(provisioneeInfo, "provisioneeInfo");
        if ((inLongitude == null || inLatitude == null) && (deviceLocationInfoI = m00.c.h().i()) != null) {
            inLongitude = deviceLocationInfoI.getLongitude();
            inLatitude = deviceLocationInfoI.getLatitude();
        }
        String strH = r.h(provisioneeInfo.getDeviceModel());
        QuickSetupInfoBundle quickSetupInfoBundle = new QuickSetupInfoBundle();
        quickSetupInfoBundle.setLongitude(inLongitude);
        quickSetupInfoBundle.setLatitude(inLatitude);
        quickSetupInfoBundle.setDeviceIdMD5(w.a(provisioneeInfo.getDeviceId()));
        quickSetupInfoBundle.setDeviceModel(strH);
        quickSetupInfoBundle.setOnboardingStartTime(System.currentTimeMillis());
        quickSetupInfoBundle.setFromQuickDiscovery(false);
        quickSetupInfoBundle.setFromTSS(true);
        quickSetupInfoBundle.setSsidForTSS(tssSSID);
        QuickSetupComponentResult quickSetupComponentResult = new QuickSetupComponentResult();
        quickSetupComponentResult.setComponentList(kotlin.collections.r.i());
        QuickSetupComponentExtraInfoBean quickSetupComponentExtraInfoBean = new QuickSetupComponentExtraInfoBean();
        quickSetupComponentExtraInfoBean.setDeviceType(provisioneeInfo.getDeviceType());
        quickSetupComponentExtraInfoBean.setDeviceModel(strH);
        quickSetupComponentResult.setExtraInfo(quickSetupComponentExtraInfoBean);
        quickSetupInfoBundle.setComponentResult(quickSetupComponentResult);
        a aVar = a.f39512a;
        qb0.a.q("TSS_Log", "buildQuickSetupInfoBundleForTSS quickSetupInfoBundle: " + l.k(quickSetupInfoBundle));
        return quickSetupInfoBundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t j(final MutableLiveData requestEvent, q it) {
        j.h(requestEvent, "$requestEvent");
        j.h(it, "it");
        q qVarO0 = it.o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.utils.TSSUtils$getScanningEventTransformer$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                requestEvent.postValue(new p20.a<>(1000));
            }
        };
        q qVarB = qVarO0.H(new g() { // from class: com.tplink.iot.devicefeature.tss.utils.d
            @Override // df0.g
            public final void accept(Object obj) {
                TSSUtils.k(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.devicefeature.tss.utils.e
            @Override // df0.a
            public final void run() {
                TSSUtils.l(requestEvent);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.utils.TSSUtils$getScanningEventTransformer$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                requestEvent.postValue(new p20.a<>(1002));
            }
        };
        return qVarB.E(new g() { // from class: com.tplink.iot.devicefeature.tss.utils.f
            @Override // df0.g
            public final void accept(Object obj) {
                TSSUtils.m(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(MutableLiveData requestEvent) {
        j.h(requestEvent, "$requestEvent");
        requestEvent.postValue(new p20.a(1001));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final String f(DeviceProvisioneeInfoResult provisioneeInfo) {
        j.h(provisioneeInfo, "provisioneeInfo");
        return "Tapo " + provisioneeInfo.getDeviceModel();
    }

    @DrawableRes
    public final int g(DeviceProvisioneeInfoResult provisioneeInfo) {
        j.h(provisioneeInfo, "provisioneeInfo");
        return s.a(provisioneeInfo.getDeviceType(), provisioneeInfo.getDeviceModel(), p.a(provisioneeInfo.getDeviceModel()));
    }

    public final String h(DeviceProvisioneeInfoResult provisioneeInfo) {
        j.h(provisioneeInfo, "provisioneeInfo");
        return r.j(provisioneeInfo.getDeviceType(), provisioneeInfo.getDeviceModel());
    }

    public final <T> u<T, T> i(final MutableLiveData<p20.a<Integer>> requestEvent) {
        j.h(requestEvent, "requestEvent");
        return new u() { // from class: com.tplink.iot.devicefeature.tss.utils.c
            @Override // ze0.u
            public final t a(q qVar) {
                return TSSUtils.j(requestEvent, qVar);
            }
        };
    }
}
