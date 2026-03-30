package ld0;

import android.content.Context;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: TrvWidgetUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class n {
    public static List<SimpleSectionedRecyclerViewAdapter.c> k(List<BaseALIoTDevice> list, Context context) {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            if (i11 >= list.size()) {
                z11 = false;
                break;
            }
            if (list.get(i11).isTapoProtocolEnergy()) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (z11) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(0, context.getString(zc0.g.iot_thermostats)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(ze0.g gVar) throws Exception {
        gVar.onNext(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(ze0.g gVar, Throwable th2) throws Exception {
        gVar.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(r rVar, Throwable th2) throws Exception {
        rVar.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(r rVar, Throwable th2) throws Exception {
        rVar.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(BaseALIoTDevice baseALIoTDevice, String str, boolean z11, final r rVar, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            rVar.onNext(Boolean.FALSE);
        } else {
            if (!(baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
                rVar.onNext(Boolean.FALSE);
                return;
            }
            q<Boolean> qVarC = hd0.b.c(str, z11);
            Objects.requireNonNull(rVar);
            qVarC.G(new com.tplink.iot.Utils.iot.e(rVar)).E(new df0.g() { // from class: ld0.m
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    n.o(rVar, (Throwable) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(r rVar, Throwable th2) throws Exception {
        rVar.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(final String str, final boolean z11, final r rVar) throws Exception {
        final BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 instanceof ALIoTDevice) {
            TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, TRVRepository.class);
            if (!(baseALIoTDeviceW0.getLocalIoTDevice() instanceof IoTSubDevice)) {
                tRVRepository.syncComponentInfoAndDeviceInfo().G(new df0.g() { // from class: ld0.g
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        n.p(baseALIoTDeviceW0, str, z11, rVar, (Boolean) obj);
                    }
                }).E(new df0.g() { // from class: ld0.h
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        n.q(rVar, (Throwable) obj);
                    }
                }).L0();
                return;
            }
            q<Boolean> qVarC = hd0.b.c(str, z11);
            Objects.requireNonNull(rVar);
            qVarC.G(new com.tplink.iot.Utils.iot.e(rVar)).E(new df0.g() { // from class: ld0.f
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    n.n(rVar, (Throwable) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(BaseALIoTDevice baseALIoTDevice, String str, boolean z11, r rVar, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            rVar.onNext(Boolean.FALSE);
        } else if (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice) {
            w(str, baseALIoTDevice, z11, rVar);
        } else {
            rVar.onNext(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(r rVar, Throwable th2) throws Exception {
        rVar.onNext(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(final String str, final boolean z11, final r rVar) throws Exception {
        final BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 instanceof ALIoTDevice) {
            TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, TRVRepository.class);
            if (baseALIoTDeviceW0.getLocalIoTDevice() instanceof IoTSubDevice) {
                w(str, baseALIoTDeviceW0, z11, rVar);
            } else {
                tRVRepository.syncComponentInfoAndDeviceInfo().G(new df0.g() { // from class: ld0.i
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        n.s(baseALIoTDeviceW0, str, z11, rVar, (Boolean) obj);
                    }
                }).E(new df0.g() { // from class: ld0.j
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        n.t(rVar, (Throwable) obj);
                    }
                }).L0();
            }
        }
    }

    public static List<BaseALIoTDevice> v(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).isTapoProtocolEnergy() && !list.get(i11).isDeviceOffLine()) {
                arrayList2.add(list.get(i11));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (list.get(i12).isTapoProtocolEnergy() && list.get(i12).isDeviceOffLine()) {
                arrayList2.add(list.get(i12));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        return arrayList;
    }

    private static void w(String str, BaseALIoTDevice baseALIoTDevice, boolean z11, final ze0.g<Boolean> gVar) {
        TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, TRVRepository.class);
        IoTSubDevice ioTSubDevice = (IoTSubDevice) baseALIoTDevice.getLocalIoTDevice();
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTargetTemp(Integer.valueOf(z11 ? ioTSubDevice.getTargetTemp() + 1 : ioTSubDevice.getTargetTemp() - 1));
        subDeviceInfoParams.setTempUnit(ioTSubDevice.getTempUnit());
        subDeviceInfoParams.setFrostProtectionOn(Boolean.FALSE);
        tRVRepository.f9(subDeviceInfoParams).l(new df0.a() { // from class: ld0.k
            @Override // df0.a
            public final void run() throws Exception {
                n.l(gVar);
            }
        }).m(new df0.g() { // from class: ld0.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                n.m(gVar, (Throwable) obj);
            }
        }).C();
    }

    public static q<Boolean> x(final String str, final boolean z11) {
        return q.o(new s() { // from class: ld0.d
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                n.r(str, z11, rVar);
            }
        });
    }

    public static q<Boolean> y(final String str, final boolean z11) {
        return q.o(new s() { // from class: ld0.e
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                n.u(str, z11, rVar);
            }
        });
    }
}
