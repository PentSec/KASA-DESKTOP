package com.tplink.libtapocameraapi.repo;

import android.text.TextUtils;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.CameraAPIRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class CameraAPIRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TPIoTClientManager f65950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TCDeviceRepository f65951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ThingCloudRepository f65952l;

    class a implements df0.l<String, ze0.e> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(String str) throws Exception {
            BaseALIoTDevice baseALIoTDeviceS1 = CameraAPIRepository.this.f65950j.s1(str);
            if (baseALIoTDeviceS1 instanceof ALCameraDevice) {
                ((ALCameraDevice) baseALIoTDeviceS1).setDeviceRemoteOffline();
            }
            CameraAPIRepository.this.f65950j.Y2();
            return ze0.a.e();
        }
    }

    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            CameraAPIRepository.this.f65950j.b3();
            CameraAPIRepository.this.f65950j.a3();
        }
    }

    class c implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f65955a;

        c(String str) {
            this.f65955a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            CameraAPIRepository.this.m(this.f65955a);
            CameraAPIRepository.this.f65950j.O2(this.f65955a);
        }
    }

    class d implements df0.l<String, ze0.t<Boolean>> {

        class a implements df0.l<Throwable, ze0.t<? extends Boolean>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CameraSettingRepository f65958a;

            a(CameraSettingRepository cameraSettingRepository) {
                this.f65958a = cameraSettingRepository;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<? extends Boolean> apply(Throwable th2) throws Exception {
                return this.f65958a.P1();
            }
        }

        class b implements df0.l<String, Boolean> {
            b() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean apply(String str) throws Exception {
                return Boolean.TRUE;
            }
        }

        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(ze0.r rVar) throws Exception {
            rVar.onNext(Boolean.TRUE);
            rVar.onComplete();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(ThingDevice thingDevice, final ze0.r rVar) throws Exception {
            ze0.a aVarL = CameraAPIRepository.this.f65952l.j1(thingDevice.getThingUrl(), thingDevice.getThingName()).l(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.j2
                @Override // df0.a
                public final void run() throws Exception {
                    CameraAPIRepository.d.e(rVar);
                }
            });
            Objects.requireNonNull(rVar);
            aVarL.m(new com.tplink.iot.Utils.iot.f(rVar)).C();
        }

        @Override // df0.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(String str) throws Exception {
            BaseALIoTDevice baseALIoTDeviceS1 = CameraAPIRepository.this.f65950j.s1(str);
            ALCameraDevice aLCameraDevice = baseALIoTDeviceS1 instanceof ALCameraDevice ? (ALCameraDevice) baseALIoTDeviceS1 : null;
            if (aLCameraDevice == null) {
                throw new Exception("AlCameraDevice is not Exist");
            }
            CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(aLCameraDevice.getDeviceIdMD5(), CameraSettingRepository.class);
            if (aLCameraDevice.getThingDevice() == null && aLCameraDevice.getCloudIoTDevice() == null) {
                qb0.a.f(AbstractSmartDevice.reset, "removeCamera--无云数据");
                return ze0.q.n0(cameraSettingRepository.reset(), cameraSettingRepository.P1()).a(new df0.n() { // from class: com.tplink.libtapocameraapi.repo.i2
                    @Override // df0.n
                    public final boolean test(Object obj) {
                        return ((Boolean) obj).booleanValue();
                    }
                }).q();
            }
            qb0.a.f(AbstractSmartDevice.reset, "removeCamera--有云数据");
            if (aLCameraDevice.getThingDevice() != null) {
                final ThingDevice thingDevice = aLCameraDevice.getThingDevice();
                return (TextUtils.isEmpty(thingDevice.getThingUrl()) || TextUtils.isEmpty(thingDevice.getThingName())) ? ze0.q.h0(Boolean.FALSE) : ze0.q.o(new ze0.s() { // from class: com.tplink.libtapocameraapi.repo.h2
                    @Override // ze0.s
                    public final void subscribe(ze0.r rVar) throws Exception {
                        this.f66408a.f(thingDevice, rVar);
                    }
                });
            }
            cameraSettingRepository.reset().L0();
            if (aLCameraDevice.isFirmwareSupportIoTCloud()) {
                cameraSettingRepository.P1().L0();
            }
            return CameraAPIRepository.this.f65951k.U(aLCameraDevice.getAppServerUrl(), aLCameraDevice.getDeviceId(), ((s7.a) CameraAPIRepository.this).f88749b.e().getCloudUserName()).i0(new b()).q0(new a(cameraSettingRepository));
        }
    }

    class e implements df0.a {
        e() {
        }

        @Override // df0.a
        public void run() throws Exception {
            CameraAPIRepository.this.f65950j.b3();
            CameraAPIRepository.this.f65950j.V2();
        }
    }

    class f implements df0.l<Boolean, Boolean> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Boolean bool) throws Exception {
            return Boolean.TRUE;
        }
    }

    class g implements df0.l<ALCameraDevice, ze0.t<Boolean>> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(ALCameraDevice aLCameraDevice) throws Exception {
            return CameraAPIRepository.this.f65950j.m1(aLCameraDevice).J(aLCameraDevice);
        }
    }

    class h implements df0.l<ALCameraDevice, ALCameraDevice> {
        h() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ALCameraDevice apply(ALCameraDevice aLCameraDevice) throws Exception {
            Object obj;
            TDPCameraDevice tdpCameraDevice = aLCameraDevice.getTdpCameraDevice();
            CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
            String strH = ac0.a.h(((s7.a) CameraAPIRepository.this).f88749b.e().getCloudUserName());
            if (tdpCameraDevice == null || TextUtils.isEmpty(tdpCameraDevice.getOwner()) || !strH.equalsIgnoreCase(tdpCameraDevice.getOwner())) {
                throw new Exception("tdpCameraDevice Owner is invalid");
            }
            String strH2 = ac0.a.h(tdpCameraDevice.getDeviceId());
            BaseALIoTDevice baseALIoTDeviceS1 = CameraAPIRepository.this.f65950j.s1(strH2);
            if (baseALIoTDeviceS1 instanceof ALCameraDevice) {
                ALCameraDevice aLCameraDevice2 = (ALCameraDevice) baseALIoTDeviceS1;
                aLCameraDevice2.setTDPDevice(tdpCameraDevice);
                aLCameraDevice2.setCameraAvatarInfo(cameraAvatarInfo);
                obj = baseALIoTDeviceS1;
            } else {
                ALCameraDevice aLCameraDevice3 = new ALCameraDevice(tdpCameraDevice);
                aLCameraDevice3.setCameraAvatarInfo(cameraAvatarInfo);
                CameraAPIRepository.this.f65950j.v2(strH2, aLCameraDevice3);
                obj = aLCameraDevice3;
            }
            ALCameraDevice aLCameraDevice4 = (ALCameraDevice) obj;
            CameraAPIRepository.this.f65950j.p3(aLCameraDevice4);
            return aLCameraDevice4;
        }
    }

    class i implements df0.a {
        i() {
        }

        @Override // df0.a
        public void run() throws Exception {
            CameraAPIRepository.this.f65950j.b3();
            CameraAPIRepository.this.f65950j.V2();
        }
    }

    class j implements df0.l<String, ze0.e> {
        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.e apply(String str) throws Exception {
            return ze0.a.e();
        }
    }

    public CameraAPIRepository(zp.a aVar) {
        super(aVar);
        this.f65950j = (TPIoTClientManager) s7.b.a(aVar, TPIoTClientManager.class);
        this.f65951k = (TCDeviceRepository) s7.b.a(aVar, TCDeviceRepository.class);
        this.f65952l = (ThingCloudRepository) s7.b.a(aVar, ThingCloudRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BaseALIoTDevice baseALIoTDeviceS1 = this.f65950j.s1(str);
        if ((baseALIoTDeviceS1 == null || !baseALIoTDeviceS1.isCameraHub() || baseALIoTDeviceS1.isUserRoleTypeDevice()) ? false : true) {
            qb0.a.f(AbstractSmartDevice.reset, "removeAllChildDevicesOfCameraHubFromMemoryIfNeeded 从内存中移除所有子设备");
            o(Collections.singletonList(str));
        }
    }

    private void o(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        List<BaseALIoTDevice> listV1 = this.f65950j.v1();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listV1) {
            if (baseALIoTDevice.isTapoSubDevice() && list.contains(baseALIoTDevice.getParentDeviceIDMD5())) {
                arrayList.add(baseALIoTDevice.getDeviceIdMD5());
                arrayList2.add(baseALIoTDevice.getDeviceId());
            }
        }
        qb0.a.f("TPIoTClientManager", "removeOwnerAllChildDevicesOfHubsFromMemory SubDevices: \n" + xc0.b.k(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f65950j.O2((String) it.next());
        }
        this.f65952l.c1(arrayList2);
        this.f65950j.b3();
    }

    public ze0.a l(String str) {
        return ze0.q.h0(str).T(new a());
    }

    public ze0.q<Boolean> n(String str) {
        return ze0.q.h0(str).P(new d()).G(new c(str)).B(new b()).R0(jf0.a.c());
    }

    public ze0.a p(String str) {
        return ze0.q.h0(str).R0(jf0.a.c()).T(new j()).l(new i());
    }

    public ze0.q<Boolean> q(ALCameraDevice aLCameraDevice) {
        return ze0.q.h0(aLCameraDevice).i0(new h()).P(new g()).i0(new f()).R0(jf0.a.c()).B(new e());
    }
}
