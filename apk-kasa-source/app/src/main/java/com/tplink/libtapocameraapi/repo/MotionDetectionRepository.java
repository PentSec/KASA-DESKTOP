package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libiotcloud.bean.SubscribeItemBean;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.MotionDetectConfig;
import com.tplink.libtapocameranetwork.model.MotionDetectRegion;
import com.tplink.libtapocameranetwork.model.MotionDetectionInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MotionDetectionRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n20.h f66079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<Boolean> f66080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ALCameraDevice f66081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TCMessagePushRepository f66082e;

    public MotionDetectionRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66079b = new n20.h();
        this.f66080c = new MutableLiveData<>();
        this.f66081d = tPCameraDeviceContext.getCameraDevice();
        this.f66082e = (TCMessagePushRepository) s7.b.c(tPCameraDeviceContext.getAccountContext()).a(TCMessagePushRepository.class);
    }

    private SubscribeItemBean M(String str) {
        return this.f66082e.y(str);
    }

    private boolean R(String str) {
        SubscribeItemBean subscribeItemBeanM = M(str);
        return subscribeItemBeanM != null && subscribeItemBeanM.isSubscribeCameraMotion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(boolean z11, int i11, Boolean bool) throws Exception {
        n20.h hVar = this.f66079b;
        if (hVar != null) {
            hVar.h(z11);
            this.f66079b.k(i11);
            c0(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean T(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(boolean z11, int i11, Boolean bool, Boolean bool2) throws Exception {
        n20.h hVar = this.f66079b;
        if (hVar != null) {
            hVar.h(z11);
            this.f66079b.k(i11);
            this.f66079b.i(bool);
            c0(z11);
            this.f66080c.postValue(this.f66079b.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean V(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(n20.h hVar) throws Exception {
        this.f66079b = hVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean X(n20.h hVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Y(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(List list, Boolean bool) throws Exception {
        n20.h hVar = this.f66079b;
        if (hVar != null) {
            hVar.j(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t a0(boolean z11, ALCameraDevice aLCameraDevice) throws Exception {
        String deviceId = aLCameraDevice.getDeviceId();
        SubscribeItemBean subscribeItemBean = new SubscribeItemBean(deviceId);
        SubscribeItemBean subscribeItemBeanM = M(deviceId);
        if (subscribeItemBeanM != null) {
            subscribeItemBean.setDeviceSubscribeOffBit(subscribeItemBeanM.getDeviceSubscribeOffBit());
        }
        if (z11) {
            subscribeItemBean.addSubscribeFunc(EnumMsgSubscribeType.CAMERA_MOTION);
        } else {
            subscribeItemBean.removeSubscribeFunc(EnumMsgSubscribeType.CAMERA_MOTION);
        }
        return this.f66082e.Y(deviceId, subscribeItemBean);
    }

    private void c0(boolean z11) {
        if (getIoTDeviceContext() == null || getIoTDeviceContext().getDeviceIdMD5() == null || w10.e.k(getIoTDeviceContext().getDeviceIdMD5()) || !z11) {
            return;
        }
        w10.e.y(getIoTDeviceContext().getDeviceIdMD5(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n20.h d0(@NonNull MotionDetectionInfo motionDetectionInfo) {
        MotionDetectConfig config = motionDetectionInfo.getConfig();
        List<MotionDetectRegion> regions = motionDetectionInfo.getRegions();
        n20.h hVar = new n20.h();
        if (config != null) {
            hVar.h(OptionSwitch.isOn(config.getEnabled()));
            hVar.k(a30.g.e(config.getDigitalSensitivity(), 0));
            hVar.i(org.apache.commons.lang.e.d(config.getEnhanced()) ^ true ? Boolean.valueOf(OptionSwitch.isOn(config.getEnhanced())) : null);
        }
        if (regions != null) {
            ArrayList arrayList = new ArrayList(regions.size());
            for (MotionDetectRegion motionDetectRegion : regions) {
                n20.e eVar = new n20.e();
                eVar.g(a30.g.e(motionDetectRegion.getX(), 0));
                eVar.h(a30.g.e(motionDetectRegion.getY(), 0));
                eVar.f(a30.g.e(motionDetectRegion.getWidth(), 0));
                eVar.e(a30.g.e(motionDetectRegion.getHeight(), 0));
                arrayList.add(eVar);
            }
            hVar.j(arrayList);
        }
        return hVar;
    }

    public ze0.q<Boolean> J(final boolean z11, final int i11) {
        return t().X1(new MotionDetectConfig(i11, z11, null)).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66497a.S(z11, i11, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.m9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MotionDetectionRepository.T((Boolean) obj);
            }
        });
    }

    public ze0.q<Boolean> K(final Boolean bool, Integer num) {
        final boolean zE = this.f66079b.e();
        final int iD = this.f66079b.d();
        return t().X1(new MotionDetectConfig(iD, zE, bool)).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.j9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66456a.U(zE, iD, bool, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MotionDetectionRepository.V((Boolean) obj);
            }
        });
    }

    public MotionDetectRegion L(n20.e eVar) {
        return new MotionDetectRegion(eVar.c(), eVar.d(), eVar.b(), eVar.a());
    }

    public n20.h N() {
        return this.f66079b;
    }

    public boolean O() {
        ALCameraDevice aLCameraDevice = this.f66081d;
        return aLCameraDevice != null && aLCameraDevice.isHasThingOrCloudDevice();
    }

    public boolean P() {
        ALCameraDevice aLCameraDevice = this.f66081d;
        return aLCameraDevice != null && aLCameraDevice.isOnline();
    }

    public boolean Q() {
        ALCameraDevice aLCameraDevice = this.f66081d;
        if (aLCameraDevice != null) {
            return R(aLCameraDevice.getDeviceId());
        }
        return false;
    }

    public ze0.q<Boolean> b0() {
        return t().y3().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.g9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MotionDetectionRepository.d0((MotionDetectionInfo) obj);
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.h9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66416a.W((n20.h) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.i9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MotionDetectionRepository.X((n20.h) obj);
            }
        });
    }

    public ze0.q<Boolean> e0(final List<n20.e> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<n20.e> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(L(it.next()));
        }
        return t().Q1(arrayList).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.n9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66534a.Z(list, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.o9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MotionDetectionRepository.Y((Boolean) obj);
            }
        });
    }

    public void f0(MotionDetectionInfo motionDetectionInfo) {
        this.f66079b = d0(motionDetectionInfo).a();
    }

    public ze0.q<Boolean> g0(final boolean z11) {
        ALCameraDevice aLCameraDevice = this.f66081d;
        return (aLCameraDevice == null || !aLCameraDevice.isRemote()) ? ze0.q.h0(Boolean.FALSE) : ze0.q.h0(this.f66081d).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.f9
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66375a.a0(z11, (ALCameraDevice) obj);
            }
        });
    }

    public void h0(MotionDetectConfig motionDetectConfig) {
        if (motionDetectConfig != null) {
            this.f66079b.h(OptionSwitch.isOn(motionDetectConfig.getEnabled()));
            this.f66079b.k(a30.g.e(motionDetectConfig.getDigitalSensitivity(), 0));
            this.f66079b.i(org.apache.commons.lang.e.d(motionDetectConfig.getEnhanced()) ^ true ? Boolean.valueOf(OptionSwitch.isOn(motionDetectConfig.getEnhanced())) : null);
            this.f66080c.postValue(this.f66079b.b());
        }
    }
}
