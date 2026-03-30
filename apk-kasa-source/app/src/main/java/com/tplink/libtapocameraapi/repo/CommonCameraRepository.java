package com.tplink.libtapocameraapi.repo;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.gson.Gson;
import com.tplink.cloud.bean.device.result.DeviceConfigInfoListResult;
import com.tplink.cloud.bean.device.result.DeviceConfigInfoResult;
import com.tplink.cloud.bean.webservice.result.DeviceAvatarResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.result.ThingComponentResult;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbasenetwork.utils.DeviceOfflineReasonException;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.enumerate.EnumDeviceStatus;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.base.CameraThingBaseRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.bean.CameraBasicInfo;
import com.tplink.libtapocameranetwork.bean.CameraDeviceFeatureCache;
import com.tplink.libtapocameranetwork.bean.DeviceAvatarFeatureInfo;
import com.tplink.libtapocameranetwork.bean.DeviceFeatureInfo;
import com.tplink.libtapocameranetwork.common.CameraErrorCode;
import com.tplink.libtapocameranetwork.model.AESEncryptKey;
import com.tplink.libtapocameranetwork.model.Account;
import com.tplink.libtapocameranetwork.model.AlarmMultiInfo;
import com.tplink.libtapocameranetwork.model.AudioAlgoInfo;
import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.BatteryCamMultiInfo;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.BindStatus;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.HomePageDeviceInfo;
import com.tplink.libtapocameranetwork.model.LastAlarmInfo;
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.P2PSharePwd;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtapocameranetwork.model.UpnpCommStatus;
import com.tplink.libtapocameranetwork.model.UpnpMultiInfo;
import com.tplink.libtapocameranetwork.model.UpnpPsk;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubModel;
import com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceComponent;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceComponentList;
import com.tplink.libtapocameranetwork.model.camerahub.GenericChildDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.PageParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class CommonCameraRepository extends CameraThingBaseRepository {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r10.d f65978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TCDeviceRepository f65979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FirmwareManager f65980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.reactivex.disposables.a f65981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f65982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f65983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private io.reactivex.subjects.c<o20.a<DeviceConfigInfoListResult>> f65984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n7.b f65985n;

    class a implements df0.n<Response<BindStatus>> {
        a() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Response<BindStatus> response) throws Exception {
            return Method.CHANGE_ADMIN_PASSWORD.getValue().equals(response.getMethod());
        }
    }

    class b implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f65987a;

        b(ALCameraDevice aLCameraDevice) {
            this.f65987a = aLCameraDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            CommonCameraRepository.this.d1(this.f65987a).R0(jf0.a.c()).L0();
            CommonCameraRepository.this.k2(this.f65987a);
        }
    }

    class c implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f65989a;

        class a implements df0.g<Throwable> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                ALCameraDevice aLCameraDevice = c.this.f65989a;
                if (aLCameraDevice == null || !aLCameraDevice.isSupportKeepAliveTTL()) {
                    CommonCameraRepository.this.n2();
                    CommonCameraRepository.this.l2();
                    ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mClientManager.b3();
                } else {
                    CommonCameraRepository.this.a2();
                    if (c.this.f65989a.getCloudTTL() <= 0) {
                        ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mClientManager.b3();
                    }
                }
                qz.d.d("CommonCameraRepository#refreshComponentInfoAndDeviceInfo", th2, ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext);
            }
        }

        class b implements df0.g<Boolean> {
            b() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) throws Exception {
                c cVar = c.this;
                CommonCameraRepository.this.c2(cVar.f65989a);
                CommonCameraRepository.this.o2(false);
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mClientManager.b3();
                ALCameraDevice ioTDevice = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getIoTDevice();
                if (ioTDevice != null) {
                    CommonCameraRepository.this.W0(ioTDevice.getSoftwareVersion());
                    CommonCameraRepository.this.U1(ioTDevice.getSoftwareVersion(), ioTDevice.getCameraComponent());
                    CommonCameraRepository.this.R1(ioTDevice.getCameraComponent());
                    CommonCameraRepository.this.T1();
                }
                if (CommonCameraRepository.this.n1()) {
                    CommonCameraRepository.this.f1(ioTDevice).L0();
                }
                CommonCameraRepository.this.X1();
                CommonCameraRepository.this.syncChildDeviceInfoAndComponentListByLocal();
                qz.d.e("CommonCameraRepository#refreshComponentInfoAndDeviceInfo", ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext);
            }
        }

        /* JADX INFO: renamed from: com.tplink.libtapocameraapi.repo.CommonCameraRepository$c$c, reason: collision with other inner class name */
        class C0407c implements df0.g<Boolean> {
            C0407c() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) throws Exception {
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mClientManager.b3();
            }
        }

        c(ALCameraDevice aLCameraDevice) {
            this.f65989a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? CommonCameraRepository.this.getDeviceInfo().G(new b()).E(new a()) : CommonCameraRepository.this.syncComponentInfoAndDeviceInfo().G(new C0407c());
        }
    }

    class d implements df0.g<CameraComponent> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CameraComponent cameraComponent) throws Exception {
            ALCameraDevice cameraDevice = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getCameraDevice();
            if (cameraDevice != null) {
                cameraDevice.setCameraComponent(cameraComponent);
            }
        }
    }

    class e implements df0.g<Throwable> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            th2.getLocalizedMessage();
        }
    }

    class f implements df0.l<Boolean, ze0.t<Boolean>> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return CommonCameraRepository.this.W1().t0(Boolean.TRUE);
        }
    }

    class g implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f65997a;

        g(ALCameraDevice aLCameraDevice) {
            this.f65997a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return (this.f65997a.getBasicInfo() == null || !this.f65997a.getBasicInfo().isFfs()) ? ze0.q.h0(Boolean.TRUE) : CommonCameraRepository.this.f2();
        }
    }

    class h implements df0.l<Response<AlarmMultiInfo>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f65999a;

        h(ALCameraDevice aLCameraDevice) {
            this.f65999a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Response<AlarmMultiInfo> response) throws Exception {
            AlarmMultiInfo result = response.getResult();
            BasicInfo deviceInfo = result.getDeviceInfo();
            LastAlarmInfo lastAlarmInfo = result.getLastAlarmInfo();
            SirenStatusResult cameraHubSirenStatus = result.getCameraHubSirenStatus();
            if (deviceInfo != null) {
                this.f65999a.setBasicInfo(deviceInfo);
            }
            if (lastAlarmInfo != null) {
                this.f65999a.setLastAlarmInfo(lastAlarmInfo);
            }
            if (this.f65999a.getCameraComponent() != null && this.f65999a.getCameraComponent().isSupportUpnp()) {
                this.f65999a.setUpnpInfo(result.getUpnpInfo());
                this.f65999a.setUpnpCommStatus(result.getUpnpCommStatus());
                this.f65999a.setUpnpStatus(result.getUpnpStatus());
                this.f65999a.setPubIp(result.getPubIp());
                this.f65999a.setUpnpPsk(result.getUpnpPsk());
            }
            if (cameraHubSirenStatus != null) {
                this.f65999a.setCameraHubSirenStatus(cameraHubSirenStatus);
            }
            return Boolean.TRUE;
        }
    }

    class i implements df0.l<DeviceConfigInfoResult, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f66001a;

        i(ALCameraDevice aLCameraDevice) {
            this.f66001a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(DeviceConfigInfoResult deviceConfigInfoResult) throws Exception {
            return Boolean.valueOf(CommonCameraRepository.this.l1(this.f66001a, deviceConfigInfoResult));
        }
    }

    class j implements df0.l<DeviceConfigInfoListResult, ze0.t<DeviceConfigInfoResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f66003a;

        j(ALCameraDevice aLCameraDevice) {
            this.f66003a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<DeviceConfigInfoResult> apply(DeviceConfigInfoListResult deviceConfigInfoListResult) throws Exception {
            List<DeviceConfigInfoResult> deviceConfigInfo = deviceConfigInfoListResult.getDeviceConfigInfo();
            if (deviceConfigInfo.isEmpty()) {
                return ze0.q.L(new Exception("DeviceConfigInfo is Empty"));
            }
            DeviceConfigInfoResult deviceConfigInfoResult = deviceConfigInfo.get(0);
            return deviceConfigInfoResult.getDeviceId().equals(this.f66003a.getDeviceId()) ? ze0.q.h0(deviceConfigInfoResult) : ze0.q.L(new Exception("DeviceConfigInfo Not fit"));
        }
    }

    class k implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f66005a;

        k(ALCameraDevice aLCameraDevice) {
            this.f66005a = aLCameraDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (this.f66005a.isSupportKeepAliveTTL()) {
                CommonCameraRepository.this.a2();
            } else {
                CommonCameraRepository.this.n2();
                CommonCameraRepository.this.l2();
            }
            qz.d.d("CommonCameraRepository#syncComponentInfoAndDeviceInfo", th2, ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext);
        }
    }

    class l implements df0.l<ALCameraDevice, ze0.t<DeviceConfigInfoListResult>> {

        class a implements df0.l<o20.a<DeviceConfigInfoListResult>, ze0.t<DeviceConfigInfoListResult>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ze0.t<DeviceConfigInfoListResult> apply(o20.a<DeviceConfigInfoListResult> aVar) throws Exception {
                return aVar.a() != null ? ze0.q.h0(aVar.a()) : ze0.q.L(aVar.b());
            }
        }

        class b implements df0.g<Throwable> {
            b() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                CommonCameraRepository.this.f65984m.onNext(new o20.a(th2));
            }
        }

        class c implements df0.g<DeviceConfigInfoListResult> {
            c() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(DeviceConfigInfoListResult deviceConfigInfoListResult) throws Exception {
                CommonCameraRepository.this.f65984m.onNext(new o20.a(deviceConfigInfoListResult));
            }
        }

        l() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<DeviceConfigInfoListResult> apply(ALCameraDevice aLCameraDevice) throws Exception {
            if (CommonCameraRepository.this.f65983l > 0 && Math.abs(System.currentTimeMillis() - CommonCameraRepository.this.f65983l) < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                return CommonCameraRepository.this.f65984m.W0(1L).P(new a()).c1(15L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
            }
            CommonCameraRepository.this.f65983l = System.currentTimeMillis();
            return CommonCameraRepository.this.f65979h.B(Collections.singletonList(aLCameraDevice.getDeviceId())).G(new c()).E(new b());
        }
    }

    class m implements df0.n<ALCameraDevice> {
        m() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(ALCameraDevice aLCameraDevice) throws Exception {
            return aLCameraDevice.isRemoteOnline() && !aLCameraDevice.isLocalOnly();
        }
    }

    class n implements df0.g<Boolean> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getIoTDevice() == null || ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getIoTDevice().getThingDevice() == null) {
                if (((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getCameraDevice() != null && !((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getCameraDevice().isFirmwareSupportIoTCloud() && ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getCameraDevice().getCloudCameraDevice() != null) {
                    CommonCameraRepository.this.t().u7().k(t20.m.o()).R0(jf0.a.c()).L0();
                } else {
                    CommonCameraRepository.this.t().u7().k(t20.m.o()).R0(jf0.a.c()).L0();
                    CommonCameraRepository.this.t().f9(((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getCameraDevice() != null ? ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getCameraDevice().getCameraComponent() : null).k(t20.m.o()).R0(jf0.a.c()).L0();
                }
            }
        }
    }

    class o implements df0.g<CameraComponent> {
        o() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CameraComponent cameraComponent) throws Exception {
            CameraBasicInfo localIoTDevice;
            ALCameraDevice ioTDevice = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext).getIoTDevice();
            if (ioTDevice == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null) {
                return;
            }
            CommonCameraRepository.this.updateLatestIoTDeviceCache(localIoTDevice.getSoftwareVer(), cameraComponent.getComponentList());
        }
    }

    class p implements df0.n<Throwable> {
        p() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            return th2 instanceof CameraException;
        }
    }

    class q implements df0.l<Response<HomePageDeviceInfo>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f66015a;

        q(ALCameraDevice aLCameraDevice) {
            this.f66015a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Response<HomePageDeviceInfo> response) throws Exception {
            HomePageDeviceInfo result = response.getResult();
            BasicInfo deviceInfo = result.getDeviceInfo();
            LastAlarmInfo lastAlarmInfo = result.getLastAlarmInfo();
            CameraComponent componentInfo = result.getComponentInfo();
            if (deviceInfo != null) {
                this.f66015a.setBasicInfo(deviceInfo);
            }
            if (lastAlarmInfo != null) {
                this.f66015a.setLastAlarmInfo(lastAlarmInfo);
            }
            if (componentInfo != null) {
                this.f66015a.setCameraComponent(componentInfo);
            }
            if (componentInfo != null) {
                CommonCameraRepository.this.updateLatestIoTDeviceCache(this.f66015a.getSoftwareVersion(), componentInfo.getComponentList());
                CommonCameraRepository.this.U1(this.f66015a.getSoftwareVersion(), componentInfo);
                CommonCameraRepository.this.R1(componentInfo);
                CommonCameraRepository.this.T1();
                CommonCameraRepository.this.X1();
            }
            CommonCameraRepository.this.d1(this.f66015a).R0(jf0.a.c()).L0();
            CommonCameraRepository.this.k2(this.f66015a);
            return Boolean.TRUE;
        }
    }

    class r implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f66017a;

        r(ALCameraDevice aLCameraDevice) {
            this.f66017a = aLCameraDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (this.f66017a.getDeviceState() != EnumIoTDeviceState.ONLINE || CommonCameraRepository.this.n1()) {
                CommonCameraRepository.this.f1(this.f66017a).R0(jf0.a.c()).L0();
            }
            CommonCameraRepository.this.c2(this.f66017a);
            CommonCameraRepository.this.o2(false);
            CommonCameraRepository.this.d1(this.f66017a).R0(jf0.a.c()).L0();
            CommonCameraRepository.this.k2(this.f66017a);
            CommonCameraRepository.this.syncChildDeviceInfoAndComponentListByLocal();
            qz.d.e("CommonCameraRepository#syncComponentInfoAndDeviceInfo", ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) CommonCameraRepository.this).mThingContext);
        }
    }

    class s implements df0.l<Boolean, ze0.t<Boolean>> {
        s() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return CommonCameraRepository.this.Y1().t0(Boolean.TRUE);
        }
    }

    class t implements df0.l<Boolean, ze0.t<Boolean>> {
        t() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return CommonCameraRepository.this.W1().t0(Boolean.TRUE);
        }
    }

    class u implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f66021a;

        u(ALCameraDevice aLCameraDevice) {
            this.f66021a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            return (this.f66021a.getBasicInfo() == null || !this.f66021a.getBasicInfo().isFfs()) ? ze0.q.h0(Boolean.TRUE) : CommonCameraRepository.this.f2();
        }
    }

    class v implements df0.n<Throwable> {
        v() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            return th2 instanceof CameraException;
        }
    }

    class w implements df0.l<Response<HomePageDeviceInfo>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALCameraDevice f66024a;

        w(ALCameraDevice aLCameraDevice) {
            this.f66024a = aLCameraDevice;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Response<HomePageDeviceInfo> response) throws Exception {
            HomePageDeviceInfo result = response.getResult();
            BasicInfo deviceInfo = result.getDeviceInfo();
            LastAlarmInfo lastAlarmInfo = result.getLastAlarmInfo();
            CameraComponent componentInfo = result.getComponentInfo();
            SirenStatusResult cameraHubSirenStatus = result.getCameraHubSirenStatus();
            if (deviceInfo != null) {
                this.f66024a.setBasicInfo(deviceInfo);
            }
            if (lastAlarmInfo != null) {
                this.f66024a.setLastAlarmInfo(lastAlarmInfo);
            }
            if (componentInfo != null) {
                this.f66024a.setCameraComponent(componentInfo);
            }
            if (cameraHubSirenStatus != null) {
                this.f66024a.setCameraHubSirenStatus(cameraHubSirenStatus);
            }
            if (componentInfo != null) {
                CommonCameraRepository.this.updateLatestIoTDeviceCache(this.f66024a.getSoftwareVersion(), componentInfo.getComponentList());
                CommonCameraRepository.this.U1(this.f66024a.getSoftwareVersion(), componentInfo);
                CommonCameraRepository.this.R1(componentInfo);
                CommonCameraRepository.this.T1();
                CommonCameraRepository.this.X1();
            }
            return Boolean.TRUE;
        }
    }

    class x implements df0.n<Throwable> {
        x() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            return true;
        }
    }

    class y implements df0.l<Response<BindStatus>, Boolean> {
        y() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Response<BindStatus> response) throws Exception {
            return Boolean.valueOf(response.isSuccess());
        }
    }

    public CommonCameraRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f65978g = r10.d.H0();
        this.f65981j = new io.reactivex.disposables.a();
        this.f65982k = false;
        this.f65985n = tPCameraDeviceContext.getTcAccountContext();
        this.f65979h = (TCDeviceRepository) s7.b.c(tPCameraDeviceContext.getTcAccountContext()).a(TCDeviceRepository.class);
        this.f65980i = (FirmwareManager) s7.b.a(((TPCameraDeviceContext) this.mThingContext).getAccountContext(), FirmwareManager.class);
        this.f65984m = io.reactivex.subjects.a.x1().v1();
        this.f65983l = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(VolumeRepository volumeRepository) throws Exception {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        AudioAlgoInfo audioAlgoInfoG = volumeRepository.G();
        if (cameraDevice == null || audioAlgoInfoG == null) {
            return;
        }
        cameraDevice.setSpeakerAlgo(audioAlgoInfoG.getSpeakerAlgo());
        cameraDevice.setMicrophoneAlgo(audioAlgoInfoG.getMicrophoneAlgo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(BatteryCamMultiInfo batteryCamMultiInfo) throws Exception {
        CameraBasicInfo basicInfo = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null ? ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getBasicInfo() : null;
        if (basicInfo != null) {
            BatteryStatus batteryStatus = batteryCamMultiInfo.getBatteryStatus();
            if (batteryStatus != null) {
                basicInfo.setLowBattery(batteryStatus.getLowBattery());
            }
            BatteryPowerSave batteryPowerSave = batteryCamMultiInfo.getBatteryPowerSave();
            if (batteryPowerSave != null) {
                basicInfo.setPowerSaveMode(batteryPowerSave.getEnabled());
                basicInfo.setPowerSaveStatus(batteryPowerSave.getCurStatus());
            }
        }
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C1() throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D1(LiveVideoRepository liveVideoRepository) throws Exception {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice != null) {
            cameraDevice.setSupportChangeHLQ(liveVideoRepository.X());
            cameraDevice.setViewRatio(liveVideoRepository.R().getValue());
            this.mClientManager.b3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean E1(P2PSharePwd p2PSharePwd) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean F1(UpnpMultiInfo upnpMultiInfo) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G1(String str, Response response) throws Exception {
        ALCameraDevice cameraDevice;
        if (!response.isSuccess() || (cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice()) == null || cameraDevice.getBasicInfo() == null) {
            return;
        }
        cameraDevice.getBasicInfo().setAvatar(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean H1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I1(List list) throws Exception {
        this.mClientManager.V3(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5(), list, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J1(Throwable th2) throws Exception {
        this.mClientManager.V3(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5(), null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(io.reactivex.disposables.b bVar) throws Exception {
        if (isThingCloudSupported()) {
            checkAndSubscribeTopic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L1(CameraComponent cameraComponent) throws Exception {
        if (((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null) {
            ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().setCameraComponent(cameraComponent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M1(io.reactivex.disposables.b bVar) throws Exception {
        if (isThingCloudSupported()) {
            checkAndSubscribeTopic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ byte[] N1(String str) throws Exception {
        return U0(BitmapFactory.decodeStream(new FileInputStream(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t O1(ALCameraDevice aLCameraDevice, byte[] bArr) throws Exception {
        return this.f65979h.Z(aLCameraDevice.getDeviceId(), "image/png", bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P1(ALCameraDevice aLCameraDevice, String str, String str2, DeviceAvatarResult deviceAvatarResult) throws Exception {
        t2(aLCameraDevice, str, str2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q1(ALCameraDevice aLCameraDevice, boolean z11, String str, String str2) throws Exception {
        CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
        if (cameraAvatarInfo == null) {
            cameraAvatarInfo = new CameraAvatarInfo();
            aLCameraDevice.setCameraAvatarInfo(cameraAvatarInfo);
        }
        cameraAvatarInfo.setAvatarDefault(Boolean.valueOf(z11));
        cameraAvatarInfo.setAvatarRemoteUrl(str);
        cameraAvatarInfo.setAvatarName(str2);
        cameraAvatarInfo.setAvatarNameModified(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R1(CameraComponent cameraComponent) {
        if (cameraComponent == null || !cameraComponent.isSupportAudioV3()) {
            return;
        }
        final VolumeRepository volumeRepository = (VolumeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, VolumeRepository.class);
        volumeRepository.W().A(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.o5
            @Override // df0.a
            public final void run() throws Exception {
                this.f66547a.A1(volumeRepository);
            }
        }).L0();
    }

    private void S1(@Nullable ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice == null) {
            return;
        }
        if ((aLCameraDevice.getCameraComponent() != null && aLCameraDevice.getCameraComponent().isBatCamera()) && isHttpTMPAvailable()) {
            t().F2().g().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f66614a.B1((BatteryCamMultiInfo) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T1() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice == null) {
            return;
        }
        if (cameraDevice.getCameraComponent() != null && cameraDevice.getCameraComponent().isSupportFloodLight()) {
            ((FloodLightSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, FloodLightSettingRepository.class)).p2().B(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.m5
                @Override // df0.a
                public final void run() throws Exception {
                    this.f66514a.C1();
                }
            }).L0();
        }
    }

    private byte[] U0(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        try {
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            qb0.a.e(e11.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U1(String str, CameraComponent cameraComponent) {
        if (cameraComponent == null || !cameraComponent.isSupportVideoUpperV2()) {
            return;
        }
        final LiveVideoRepository liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, LiveVideoRepository.class);
        liveVideoRepository.P(str).A(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.j5
            @Override // df0.a
            public final void run() throws Exception {
                this.f66451a.D1(liveVideoRepository);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public CameraComponent V0(@Nullable ThingComponentResult thingComponentResult) {
        List<ThingComponent> componentList;
        if (thingComponentResult == null || (componentList = thingComponentResult.getComponentList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ThingComponent thingComponent : componentList) {
            arrayList.add(new ComponentBean(thingComponent.getId(), thingComponent.getVerCode()));
        }
        return new CameraComponent(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void W0(String str) {
        CameraDeviceFeatureCache cameraDeviceFeatureCache = (CameraDeviceFeatureCache) xc0.b.b(this.f65978g.m0(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5()), CameraDeviceFeatureCache.class);
        if (str != null) {
            if (cameraDeviceFeatureCache == null || !str.equals(cameraDeviceFeatureCache.getFirmwareVersion())) {
                g2().M0(new o());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> W1() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        CameraComponent cameraComponent = cameraDevice.getCameraComponent();
        return (cameraDevice.isUserRoleTypeDevice() && cameraDevice.getP2PSharePwd() == null) ? (cameraComponent == null || !cameraComponent.hasComponent(ComponentType.DEVICE_SHARE)) ? ze0.q.h0(Boolean.FALSE) : h1().i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.v4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CommonCameraRepository.E1((P2PSharePwd) obj);
            }
        }) : ze0.q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.tplink.libtapoiotnetwork.common.ALIoTDevice] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.tplink.libbasenetwork.base.BaseALIoTDevice, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.tplink.libtapocameranetwork.bean.ALCameraDevice] */
    @NonNull
    public List<BaseALIoTDevice> X0(@Nullable List<com.google.gson.j> list, @Nullable List<ChildDeviceComponent> list2) {
        LocalIoTBaseDevice localIoTDevice;
        ?? aLIoTDevice;
        HashMap map = new HashMap();
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        for (com.google.gson.j jVar : list) {
            if (CameraHubModel.isChildCameraType(jVar)) {
                ChildBasicInfo childBasicInfoTransformIntoChildBasicInfo = CameraHubModel.transformIntoChildBasicInfo(jVar);
                aLIoTDevice = new ALCameraDevice();
                aLIoTDevice.setBasicInfo(childBasicInfoTransformIntoChildBasicInfo);
            } else {
                aLIoTDevice = new ALIoTDevice(h20.a.b(jVar));
            }
            map.put(aLIoTDevice.getDeviceId(), aLIoTDevice);
        }
        if (list2 != null && !list2.isEmpty()) {
            for (ChildDeviceComponent childDeviceComponent : list2) {
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) map.get(childDeviceComponent.getDeviceId());
                if (baseALIoTDevice instanceof ALCameraDevice) {
                    CameraBasicInfo localIoTDevice2 = ((ALCameraDevice) baseALIoTDevice).getLocalIoTDevice();
                    if (localIoTDevice2 != null) {
                        localIoTDevice2.setCameraComponent(childDeviceComponent.transformIntoCameraComponent());
                    }
                } else if ((baseALIoTDevice instanceof ALIoTDevice) && (localIoTDevice = ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice()) != null) {
                    localIoTDevice.setComponents(h20.a.a(childDeviceComponent));
                }
            }
        }
        return new ArrayList(map.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X1() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().hasComponent(ComponentType.LEN_MASK)) {
            return;
        }
        ((LensMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5(), LensMaskRepository.class)).d0(true).t0(Boolean.FALSE).L0();
    }

    private ze0.q<Boolean> Y0() {
        return Z0(null).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.h5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66413a.p1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.i5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66433a.q1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> Y1() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        CameraComponent cameraComponent = cameraDevice.getCameraComponent();
        return (cameraComponent == null || !cameraComponent.isSupportUpnp()) ? ze0.q.h0(Boolean.FALSE) : j1().i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.x4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CommonCameraRepository.F1((UpnpMultiInfo) obj);
            }
        });
    }

    private ze0.q<Boolean> Z0(Account account) {
        ALCameraDevice cameraDevice = getIoTDeviceContext().getCameraDevice();
        return cameraDevice == null ? ze0.q.h0(Boolean.FALSE) : cameraDevice.isRemoteOnly() ? ze0.q.h0(Boolean.TRUE) : this.f65982k ? ze0.q.h0(Boolean.TRUE) : t().m7(account).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k5
            @Override // df0.l
            public final Object apply(Object obj) {
                return CommonCameraRepository.r1((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a2() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice != null) {
            if (cameraDevice.getCloudTTL() > 0) {
                cameraDevice.setCloudTTL(cameraDevice.getCloudTTL() - 1);
            } else {
                n2();
                l2();
            }
            qz.d.h("CommonCameraRepository#reduceCloudTTL", this.mThingContext);
        }
    }

    private ze0.q<List<ChildDeviceComponent>> c1() {
        final PageParams pageParams = new PageParams(0);
        final ArrayList arrayList = new ArrayList();
        return t().I2().g(pageParams).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.z4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CommonCameraRepository.t1(arrayList, pageParams, (Response) obj);
            }
        }).B0(new u4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c2(@Nullable ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice == null) {
            return;
        }
        aLCameraDevice.setHasOnline(true);
        aLCameraDevice.setCloudTTL(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> d1(ALCameraDevice aLCameraDevice) {
        return (!aLCameraDevice.isFirmwareSupportIoTCloud() || m1(aLCameraDevice)) ? e1(aLCameraDevice).B(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.w4
            @Override // df0.a
            public final void run() throws Exception {
                this.f66689a.v1();
            }
        }) : ze0.q.h0(Boolean.TRUE);
    }

    private ze0.q<Boolean> e1(ALCameraDevice aLCameraDevice) {
        return ze0.q.h0(aLCameraDevice).N(new m()).P(new l()).P(new j(aLCameraDevice)).i0(new i(aLCameraDevice)).t0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> f1(ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice != null && aLCameraDevice.getCameraComponent() != null && aLCameraDevice.getCameraComponent().isSupportFirmware()) {
            this.f65980i.x(aLCameraDevice.getDeviceIdMD5());
        }
        return ze0.q.h0(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<Boolean> f2() {
        if (!((TPCameraDeviceContext) this.mThingContext).isOwner()) {
            return ze0.q.L(new Exception("user cannot setup for FFS"));
        }
        TCAccountBean tCAccountBeanE = ((TPCameraDeviceContext) this.mThingContext).getAccountContext().e();
        Account account = new Account(tCAccountBeanE.getCloudUserName(), tCAccountBeanE.getPassword(), false);
        String recordSchedules = ScheduleParser.formatRecordSchedules(Collections.singletonList(new Schedule(0, 0, 24, 0, 2)));
        return t().d9(account, ((TPCameraDeviceContext) this.mThingContext).getAccountContext().e().getCloudUserName() + "_" + qz.e.a(((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getDeviceMac()), a30.a.f91b, a30.a.f92c, new RecordPlanInfo(OptionSwitch.ON.toString(), recordSchedules, recordSchedules, recordSchedules, recordSchedules, recordSchedules, recordSchedules, recordSchedules)).N(new a()).i0(new y()).A0(2L, new x());
    }

    private byte[] g1(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        String[] strArr = new String[16];
        int i11 = 0;
        while (i11 < 32) {
            int i12 = i11 + 2;
            strArr[i11 / 2] = str.substring(i11, i12);
            i11 = i12;
        }
        byte[] bArr = new byte[16];
        for (int i13 = 0; i13 < 16; i13++) {
            bArr[i13] = (byte) Integer.valueOf(strArr[i13], 16).intValue();
        }
        return bArr;
    }

    private ze0.q<CameraComponent> g2() {
        return t().M2().H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66492a.K1((io.reactivex.disposables.b) obj);
            }
        }).k(t20.m.i()).R0(jf0.a.c()).G(new d());
    }

    private ze0.q<List<com.google.gson.j>> getAllChildDeviceList() {
        final PageParams pageParams = new PageParams(0);
        final ArrayList arrayList = new ArrayList();
        return t().I2().i(pageParams).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.t4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CommonCameraRepository.u1(arrayList, pageParams, (Response) obj);
            }
        }).B0(new u4());
    }

    private ze0.q<P2PSharePwd> h1() {
        return t().I3().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.n5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66532a.x1((P2PSharePwd) obj);
            }
        });
    }

    private ze0.q<CameraComponent> h2() {
        ALCameraDevice ioTDevice = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice();
        return (ioTDevice == null || ioTDevice.getCameraComponent() == null) ? this.f66223b.o0(((TPCameraDeviceContext) this.mThingContext).getThingUrl(), ((TPCameraDeviceContext) this.mThingContext).getThingName()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.n4
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66531a.V0((ThingComponentResult) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66731a.L1((CameraComponent) obj);
            }
        }) : ze0.q.K();
    }

    private ze0.q<Boolean> i2(ALCameraDevice aLCameraDevice) {
        return t().j3(aLCameraDevice.getDeviceType()).H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.o4
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66546a.M1((io.reactivex.disposables.b) obj);
            }
        }).i0(new w(aLCameraDevice)).A0(1L, new v()).P(new u(aLCameraDevice)).P(new t()).P(new s()).G(new r(aLCameraDevice)).E(new k(aLCameraDevice)).t0(Boolean.FALSE);
    }

    private ze0.q<UpnpMultiInfo> j1() {
        return t().l4().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.g5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66390a.y1((UpnpMultiInfo) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k2(@Nullable ALCameraDevice aLCameraDevice) {
        CameraBasicInfo basicInfo;
        if (aLCameraDevice == null || aLCameraDevice.isUserRoleTypeDevice() || (basicInfo = aLCameraDevice.getBasicInfo()) == null || basicInfo.getNeedSyncSha1Password() == null) {
            return;
        }
        int iIntValue = basicInfo.getNeedSyncSha1Password().intValue();
        qb0.a.q("CommonCameraRepo", "syncSha1PasswordIfNeeded need: " + iIntValue + " deviceId: " + aLCameraDevice.getDeviceId());
        if (iIntValue == 1) {
            String password = u10.a.g().e().getPassword();
            if (TextUtils.isEmpty(password)) {
                return;
            }
            String strI = ac0.a.i(password);
            t().S8(strI).R0(jf0.a.c()).z0(1L).L0();
            qb0.a.q("CommonCameraRepo", "syncSha1Password password: " + password + " Sha1Password: " + strI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l1(ALCameraDevice aLCameraDevice, DeviceConfigInfoResult deviceConfigInfoResult) {
        DeviceFeatureInfo deviceFeatureInfo = (DeviceFeatureInfo) new Gson().l(deviceConfigInfoResult.getFeatureInfo(), DeviceFeatureInfo.class);
        if (deviceFeatureInfo == null) {
            u2(aLCameraDevice);
            return true;
        }
        CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
        DeviceAvatarFeatureInfo deviceAvatarFeatureInfo = deviceFeatureInfo.getDeviceAvatarFeatureInfo();
        if (deviceAvatarFeatureInfo != null && cameraAvatarInfo != null && o1(deviceAvatarFeatureInfo, new DeviceAvatarFeatureInfo(cameraAvatarInfo.getAvatarDefault(), cameraAvatarInfo.getAvatarName()))) {
            p2(aLCameraDevice, cameraAvatarInfo, deviceFeatureInfo, deviceConfigInfoResult.getAvatarUrl());
        } else if (cameraAvatarInfo == null || !org.apache.commons.lang.b.d(cameraAvatarInfo.getAvatarNameModified())) {
            if ((cameraAvatarInfo != null && org.apache.commons.lang.b.c(cameraAvatarInfo.getAvatarNameModified())) || cameraAvatarInfo == null || TextUtils.isEmpty(cameraAvatarInfo.getAvatarRemoteUrl()) || TextUtils.isEmpty(cameraAvatarInfo.getAvatarName())) {
                p2(aLCameraDevice, cameraAvatarInfo, deviceFeatureInfo, deviceConfigInfoResult.getAvatarUrl());
            }
        } else if (org.apache.commons.lang.b.d(cameraAvatarInfo.getAvatarDefault())) {
            s2(aLCameraDevice, cameraAvatarInfo.getAvatarName());
        } else {
            r2(aLCameraDevice, cameraAvatarInfo.getAvatarName(), cameraAvatarInfo.getAvatarRemoteUrl());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l2() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice == null || !cameraDevice.isCameraHub() || cameraDevice.isUserRoleTypeDevice()) {
            return;
        }
        qb0.a.f("CommonCameraRepo", "updateChildDevicesStateOffline Hub deviceId: " + cameraDevice.getDeviceId());
        this.mClientManager.I3(cameraDevice.getDeviceIdMD5());
    }

    private boolean m1(ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice == null || aLCameraDevice.getBasicInfo() == null || !aLCameraDevice.isFirmwareSupportIoTCloud()) {
            return false;
        }
        CameraBasicInfo basicInfo = aLCameraDevice.getBasicInfo();
        return TextUtils.isEmpty(basicInfo.getAvatar()) || "room".equals(basicInfo.getAvatar());
    }

    private ze0.q<Boolean> m2(@NonNull ALCameraDevice aLCameraDevice) {
        return t().r3(aLCameraDevice.getCameraComponent()).i0(new h(aLCameraDevice)).P(new g(aLCameraDevice)).P(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n1() {
        return ((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5() == null || this.f65980i.y(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5()) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n2() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice != null) {
            cameraDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
            qz.d.i("CommonCameraRepository#updateDeviceStateOffline", cameraDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o2(boolean z11) {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice != null) {
            if (cameraDevice.isSubDevice()) {
                boolean zIsChildOnline = cameraDevice.isChildOnline();
                qb0.a.q("CommonCameraRepo", "Camera updateDeviceStateOnline subDevice " + cameraDevice.getDeviceName() + " online: " + zIsChildOnline);
                if (zIsChildOnline) {
                    cameraDevice.setDeviceState(EnumIoTDeviceState.ONLINE);
                } else {
                    cameraDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
                }
            } else {
                cameraDevice.setDeviceState(EnumIoTDeviceState.ONLINE);
            }
            qz.d.i("CommonCameraRepository#updateDeviceStateOnline--FromCloudStatus" + z11, cameraDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(Boolean bool) throws Exception {
        this.f65982k = bool.booleanValue();
    }

    private void p2(ALCameraDevice aLCameraDevice, CameraAvatarInfo cameraAvatarInfo, DeviceFeatureInfo deviceFeatureInfo, String str) {
        deviceFeatureInfo.setLastUpdateTimestamp(Long.valueOf(System.currentTimeMillis()));
        DeviceAvatarFeatureInfo deviceAvatarFeatureInfo = deviceFeatureInfo.getDeviceAvatarFeatureInfo();
        if (deviceAvatarFeatureInfo != null) {
            if (cameraAvatarInfo == null) {
                cameraAvatarInfo = new CameraAvatarInfo();
            }
            cameraAvatarInfo.setAvatarDefault(deviceAvatarFeatureInfo.isDefaultAvatarName());
            cameraAvatarInfo.setAvatarName(deviceAvatarFeatureInfo.getAvatarName());
            cameraAvatarInfo.setAvatarRemoteUrl(str);
            cameraAvatarInfo.setAvatarNameModified(Boolean.FALSE);
            aLCameraDevice.setCameraAvatarInfo(cameraAvatarInfo);
        }
        if (!m1(aLCameraDevice) || TextUtils.isEmpty(cameraAvatarInfo.getAvatarName())) {
            return;
        }
        d2(cameraAvatarInfo.getAvatarName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(Throwable th2) throws Exception {
        if (th2 instanceof CameraException) {
            if (CameraErrorCode.SESSION_EXPIRED.isEqual(((CameraException) th2).getErrorCode())) {
                this.f65982k = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean r1(String str) throws Exception {
        return Boolean.TRUE;
    }

    private void r2(ALCameraDevice aLCameraDevice, String str, String str2) {
        if (aLCameraDevice.isRemoteOnline()) {
            q2(aLCameraDevice, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Pair s1(AESEncryptKey aESEncryptKey) throws Exception {
        byte[] bArrG1 = g1(aESEncryptKey.getAes_key());
        byte[] bArrG12 = g1(aESEncryptKey.getAes_iv());
        if (bArrG1 != null && bArrG12 != null) {
            return new Pair(bArrG1, bArrG12);
        }
        throw new Exception("error on constructAES, key:" + aESEncryptKey);
    }

    private void s2(ALCameraDevice aLCameraDevice, String str) {
        if (aLCameraDevice.isRemoteOnline()) {
            t2(aLCameraDevice, str, null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncChildDeviceInfoAndComponentListByLocal() {
        if (((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null && ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().isCameraHub()) {
            if (((TPCameraDeviceContext) this.mThingContext).getIoTDevice().isOnline() && ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getTdpCameraDevice() != null) {
                ze0.q.m1(getAllChildDeviceList().R0(jf0.a.c()), c1().R0(jf0.a.c()), new df0.c() { // from class: com.tplink.libtapocameraapi.repo.p4
                    @Override // df0.c
                    public final Object apply(Object obj, Object obj2) {
                        return this.f66560a.X0((List) obj, (List) obj2);
                    }
                }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q4
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f66577a.I1((List) obj);
                    }
                }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.r4
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f66593a.J1((Throwable) obj);
                    }
                }).L0();
            } else {
                this.mClientManager.V3(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5(), null, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List t1(List list, PageParams pageParams, Response response) throws Exception {
        ChildDeviceComponentList childDeviceComponentList = (ChildDeviceComponentList) response.getResult();
        if (childDeviceComponentList == null) {
            return list;
        }
        int sum = childDeviceComponentList.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        List<ChildDeviceComponent> childComponentList = childDeviceComponentList.getChildComponentList();
        if (childComponentList != null && !childComponentList.isEmpty()) {
            list.addAll(childComponentList);
        }
        if (list.size() >= sum) {
            return list;
        }
        pageParams.setStartIndex(list.size());
        throw g80.u.b();
    }

    private void t2(final ALCameraDevice aLCameraDevice, final String str, final String str2, final boolean z11) {
        String deviceId = aLCameraDevice.getDeviceId();
        String cloudUserName = getIoTDeviceContext().getTcAccountContext().e().getCloudUserName();
        String token = getIoTDeviceContext().getTcAccountContext().e().getToken();
        DeviceFeatureInfo deviceFeatureInfo = new DeviceFeatureInfo();
        deviceFeatureInfo.setLastUpdateTimestamp(Long.valueOf(System.currentTimeMillis()));
        deviceFeatureInfo.setDeviceAvatarFeatureInfo(new DeviceAvatarFeatureInfo(Boolean.valueOf(z11), str));
        this.f65981j.c(this.f65979h.a0(cloudUserName, deviceId, JsonUtils.h(deviceFeatureInfo), token).G(jf0.a.c()).E(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.b5
            @Override // df0.a
            public final void run() throws Exception {
                CommonCameraRepository.Q1(aLCameraDevice, z11, str2, str);
            }
        }, new bb.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List u1(List list, PageParams pageParams, Response response) throws Exception {
        GenericChildDeviceList genericChildDeviceList = (GenericChildDeviceList) response.getResult();
        if (genericChildDeviceList == null) {
            return list;
        }
        int sum = genericChildDeviceList.getSum();
        if (sum == 0) {
            return new ArrayList();
        }
        List<com.google.gson.j> childDeviceList = genericChildDeviceList.getChildDeviceList();
        if (childDeviceList != null && !childDeviceList.isEmpty()) {
            list.addAll(childDeviceList);
        }
        if (list.size() >= sum) {
            return list;
        }
        pageParams.setStartIndex(list.size());
        throw g80.u.b();
    }

    private void u2(ALCameraDevice aLCameraDevice) {
        CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
        if (cameraAvatarInfo == null || !org.apache.commons.lang.b.d(cameraAvatarInfo.getAvatarNameModified())) {
            return;
        }
        if (org.apache.commons.lang.b.d(cameraAvatarInfo.getAvatarDefault())) {
            s2(aLCameraDevice, cameraAvatarInfo.getAvatarName());
        } else {
            r2(aLCameraDevice, cameraAvatarInfo.getAvatarName(), cameraAvatarInfo.getAvatarRemoteUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLatestIoTDeviceCache(String str, List<ComponentBean> list) {
        this.f65978g.P1(((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5(), xc0.b.i(new CameraDeviceFeatureCache(str, list)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1() throws Exception {
        this.mClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(io.reactivex.disposables.b bVar) throws Exception {
        if (isThingCloudSupported()) {
            checkAndSubscribeTopic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1(P2PSharePwd p2PSharePwd) throws Exception {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice != null) {
            cameraDevice.setP2PSharePwd(p2PSharePwd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1(UpnpMultiInfo upnpMultiInfo) throws Exception {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice != null) {
            cameraDevice.setUpnpInfo(upnpMultiInfo.getUpnpInfo());
            cameraDevice.setUpnpCommStatus(upnpMultiInfo.getUpnpCommStatus());
            cameraDevice.setUpnpStatus(upnpMultiInfo.getUpnpStatus());
            cameraDevice.setPubIp(upnpMultiInfo.getPubIp());
            cameraDevice.setUpnpPsk(upnpMultiInfo.getUpnpPsk());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(UpnpPsk upnpPsk) throws Exception {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice != null) {
            cameraDevice.setUpnpPsk(upnpPsk);
        }
    }

    public ze0.q<CameraComponent> V1() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        return (cameraDevice == null || cameraDevice.getCameraComponent() == null) ? g2() : ze0.q.h0(cameraDevice.getCameraComponent());
    }

    public boolean Z1(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public void a1() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        if (cameraDevice == null) {
            return;
        }
        cameraDevice.setP2PSharePwd(null);
        CameraComponent cameraComponent = cameraDevice.getCameraComponent();
        if (cameraDevice.isUserRoleTypeDevice() && cameraComponent != null && cameraComponent.hasComponent(ComponentType.DEVICE_SHARE)) {
            h1().R0(jf0.a.c()).o0(bf0.a.a()).L0();
        }
    }

    public ze0.q<Pair<byte[], byte[]>> b1() {
        return t().q2().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.p5
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66561a.s1((AESEncryptKey) obj);
            }
        });
    }

    public void b2() {
        this.f65983l = 0L;
    }

    public void d2(final String str) {
        t().P7(str).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.f5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66370a.G1(str, (Response) obj);
            }
        }).L0();
    }

    public ze0.q<Boolean> e2(UpnpCommStatus upnpCommStatus) {
        ALCameraDevice cameraDevice = getIoTDeviceContext().getCameraDevice();
        if (cameraDevice != null) {
            cameraDevice.setUpnpCommStatus(upnpCommStatus);
        }
        return t().X8(upnpCommStatus).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.a5
            @Override // df0.l
            public final Object apply(Object obj) {
                return CommonCameraRepository.H1((Response) obj);
            }
        });
    }

    public ze0.q<Boolean> getDeviceInfo() {
        ALCameraDevice cameraDevice = getIoTDeviceContext().getCameraDevice();
        return cameraDevice == null ? ze0.q.h0(Boolean.FALSE) : m2(cameraDevice).H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.r5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66594a.w1((io.reactivex.disposables.b) obj);
            }
        }).G(new b(cameraDevice));
    }

    @Override // com.tplink.libtapocameraapi.repo.base.CameraThingBaseRepository, k20.a.InterfaceC0575a
    public void h(Map<String, Object> map) {
        super.h(map);
        if (map != null) {
            if (map.containsKey("dayNightMode")) {
                Object obj = map.get("dayNightMode");
                if (obj instanceof String) {
                    ((LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, LiveVideoRepository.class)).O().postValue(NightMode.fromShadow((String) obj));
                }
            }
            if (map.containsKey("lensMask")) {
                Object obj2 = map.get("lensMask");
                if (obj2 instanceof String) {
                    ((LensMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, LensMaskRepository.class)).h0(OptionSwitch.isOn((String) obj2));
                }
            }
            if (map.containsKey("batteryRemainingPercent")) {
                Object obj3 = map.get("batteryRemainingPercent");
                if (obj3 instanceof Number) {
                    ((BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, BatterySettingRepository.class)).r0(((Number) obj3).intValue());
                }
            }
            if (map.containsKey("powerSaveStatus")) {
                Object obj4 = map.get("powerSaveStatus");
                if (obj4 instanceof String) {
                    String str = (String) obj4;
                    BatterySettingRepository batterySettingRepository = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, BatterySettingRepository.class);
                    CameraBasicInfo basicInfo = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null ? ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getBasicInfo() : null;
                    batterySettingRepository.C0(str);
                    if (basicInfo != null) {
                        basicInfo.setPowerSaveStatus(str);
                    }
                }
            }
            if (map.containsKey("powerSaveMode")) {
                Object obj5 = map.get("powerSaveMode");
                if (obj5 instanceof String) {
                    String str2 = (String) obj5;
                    BatterySettingRepository batterySettingRepository2 = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, BatterySettingRepository.class);
                    CameraBasicInfo basicInfo2 = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null ? ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getBasicInfo() : null;
                    batterySettingRepository2.B0(str2);
                    if (basicInfo2 != null) {
                        basicInfo2.setPowerSaveMode(str2);
                    }
                }
            }
            if (map.containsKey("in_alarm")) {
                Object obj6 = map.get("in_alarm");
                boolean z11 = (obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue();
                ALCameraDevice ioTDevice = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice();
                if (ioTDevice != null && ioTDevice.isCameraHub()) {
                    ((CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, CameraHubSettingRepository.class)).A1(z11);
                }
            }
            if (map.containsKey("antiTheftStatus")) {
                Object obj7 = map.get("antiTheftStatus");
                if (obj7 instanceof String) {
                    String str3 = (String) obj7;
                    ((AntiTheftRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) this.mThingContext, AntiTheftRepository.class)).Q(str3);
                    CameraBasicInfo basicInfo3 = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null ? ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().getBasicInfo() : null;
                    if (basicInfo3 != null) {
                        basicInfo3.setAntiTheftStatus(Integer.valueOf(OptionSwitch.isOn(str3) ? 1 : 0));
                    }
                }
            }
            if (map.containsKey("ringCall")) {
                Object obj8 = map.get("ringCall");
                if (obj8 instanceof String) {
                    T t11 = this.mThingContext;
                    if (t11 != 0) {
                        TextUtils.isEmpty(((TPCameraDeviceContext) t11).getDeviceIdMD5());
                    }
                }
            }
        }
        this.mClientManager.b3();
    }

    public void i1(String str, CameraComponent cameraComponent) {
        U1(str, cameraComponent);
        R1(cameraComponent);
        S1(((TPCameraDeviceContext) this.mThingContext).getIoTDevice());
        X1();
    }

    public ze0.q<Boolean> j2() {
        ALCameraDevice cameraDevice = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice();
        return cameraDevice == null ? ze0.q.h0(Boolean.FALSE) : t().j3(cameraDevice.getDeviceType()).i0(new q(cameraDevice)).A0(1L, new p()).t0(Boolean.FALSE);
    }

    public ze0.q<UpnpPsk> k1() {
        return t().m4().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q5
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66578a.z1((UpnpPsk) obj);
            }
        }).E(new e());
    }

    public ze0.q<Boolean> loginDevice() {
        return Y0();
    }

    public boolean o1(DeviceAvatarFeatureInfo deviceAvatarFeatureInfo, DeviceAvatarFeatureInfo deviceAvatarFeatureInfo2) {
        if (deviceAvatarFeatureInfo == null && deviceAvatarFeatureInfo2 == null) {
            return true;
        }
        return deviceAvatarFeatureInfo != null && deviceAvatarFeatureInfo2 != null && Z1(deviceAvatarFeatureInfo.getAvatarName(), deviceAvatarFeatureInfo2.getAvatarName()) && Z1(deviceAvatarFeatureInfo.isDefaultAvatarName(), deviceAvatarFeatureInfo2.isDefaultAvatarName());
    }

    @Override // com.tplink.libtapocameraapi.repo.base.CameraThingBaseRepository, com.tplink.libtapocameraapi.repo.base.CameraBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    public void onCleared() {
        super.onCleared();
        this.f65981j.dispose();
    }

    public void q2(final ALCameraDevice aLCameraDevice, final String str, final String str2) {
        if (this.f65979h.N()) {
            this.f65981j.c(ze0.q.h0(str2).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.c5
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f66243a.N1((String) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.d5
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f66326a.O1(aLCameraDevice, (byte[]) obj);
                }
            }).R0(jf0.a.c()).N0(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.e5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f66344a.P1(aLCameraDevice, str, str2, (DeviceAvatarResult) obj);
                }
            }, new bb.d()));
        }
    }

    public ze0.q<Boolean> refreshComponentInfoAndDeviceInfo() {
        BaseALIoTDevice baseALIoTDeviceS1;
        qb0.a.q("CommonCameraRepo", "refreshComponentInfoAndDeviceInfo");
        ALCameraDevice ioTDevice = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice != null && ioTDevice.isSubDevice()) {
            String parentDeviceIDMD5 = ioTDevice.getParentDeviceIDMD5();
            if (!TextUtils.isEmpty(parentDeviceIDMD5) && (baseALIoTDeviceS1 = this.mClientManager.s1(parentDeviceIDMD5)) != null && TextUtils.equals(ioTDevice.getFamilyId(), baseALIoTDeviceS1.getFamilyId())) {
                qb0.a.q("CommonCameraRepo", "refreshComponentInfoAndDeviceInfo: has parent device. Skip. " + ioTDevice.getDeviceId());
                return ze0.q.h0(Boolean.TRUE);
            }
        }
        return ze0.q.h0(Boolean.valueOf(((TPCameraDeviceContext) this.mThingContext).getIoTDevice() != null && ((TPCameraDeviceContext) this.mThingContext).getIoTDevice().isOnline())).P(new c(ioTDevice)).t0(Boolean.FALSE);
    }

    public ze0.q<Boolean> refreshDeviceInfo() {
        return refreshComponentInfoAndDeviceInfo();
    }

    public ze0.q<Boolean> reset() {
        return ze0.q.h0(Boolean.TRUE).G(new n());
    }

    public ze0.q<Boolean> syncComponentInfoAndDeviceInfo() {
        qb0.a.q("CommonCameraRepo", "syncComponentInfoAndDeviceInfo " + t());
        ALCameraDevice cameraDevice = getIoTDeviceContext().getCameraDevice();
        if (cameraDevice == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        if (cameraDevice.isSupportKeepAliveTTL()) {
            ThingDevice thingDevice = cameraDevice.getThingDevice();
            TCDeviceBean cloudCameraDevice = cameraDevice.getCloudCameraDevice();
            if (thingDevice != null) {
                ThingInfo thingInfo = thingDevice.getThingInfo();
                if (thingInfo != null) {
                    if (thingInfo.getStatus() == 1) {
                        if (cameraDevice.isHasOnline() && cameraDevice.isKeepAlive()) {
                            o2(true);
                        }
                        return i2(cameraDevice);
                    }
                    n2();
                    l2();
                    h2().L0();
                    qz.d.d("CommonCameraRepository#syncComponentInfoAndDeviceInfo", new DeviceOfflineReasonException("非本地设备，ThingInfo.status=0，直接判为离线。"), this.mThingContext);
                    return ze0.q.h0(Boolean.FALSE);
                }
            } else if (cloudCameraDevice != null && cloudCameraDevice.isSameRegion()) {
                if (cloudCameraDevice.getStatus() == EnumDeviceStatus.STATUS_ONLINE) {
                    if (cameraDevice.isHasOnline() && cameraDevice.isKeepAlive()) {
                        o2(true);
                    }
                    return i2(cameraDevice);
                }
                n2();
                l2();
                qz.d.d("CommonCameraRepository#syncComponentInfoAndDeviceInfo", new DeviceOfflineReasonException("非本地设备，TCDeviceBean.status=0，直接判为离线。"), this.mThingContext);
                return ze0.q.h0(Boolean.FALSE);
            }
        }
        return i2(cameraDevice);
    }

    public ze0.a syncDeviceAccount() {
        t().q7();
        return ze0.a.e();
    }
}
