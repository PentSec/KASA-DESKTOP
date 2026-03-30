package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: FloodLightScheduleStatusViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b?\u0010@J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R(\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u0010 R(\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\b2\u0010 \"\u0004\b3\u0010&R\u0018\u00107\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109¨\u0006A"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightScheduleStatusViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "z", "y", "", "u", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "a", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "setDeviceContext", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "deviceContext", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "b", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "mRepository", "", "c", "I", "getHAS_SET_LOCATION_INFO", "()I", "HAS_SET_LOCATION_INFO", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "v", "()Landroidx/lifecycle/MutableLiveData;", "isLightScheduleEnabled", "Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "e", "t", "setFloodLightConfig", "(Landroidx/lifecycle/MutableLiveData;)V", "floodLightConfig", "Landroidx/databinding/ObservableBoolean;", "f", "Landroidx/databinding/ObservableBoolean;", "w", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "g", "s", "errorMessage", "i", "getSetFloodLightOnTimeSuccess", "setSetFloodLightOnTimeSuccess", "setFloodLightOnTimeSuccess", "k", "Ljava/lang/String;", "mDeviceRegion", "o", "Z", "mIs24HoursFormat", "p", "mHasSetLocationInfo", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightScheduleStatusViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TPCameraDeviceContext deviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FloodLightSettingRepository mRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int HAS_SET_LOCATION_INFO;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isLightScheduleEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<FloodLightConfig> floodLightConfig;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> errorMessage;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> setFloodLightOnTimeSuccess;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mDeviceRegion;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mIs24HoursFormat;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mHasSetLocationInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightScheduleStatusViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarB = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, FloodLightSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarB, "create(deviceContext, Fl…ngRepository::class.java)");
        this.mRepository = (FloodLightSettingRepository) bVarB;
        this.HAS_SET_LOCATION_INFO = 1;
        this.isLightScheduleEnabled = new MutableLiveData<>();
        this.floodLightConfig = new MutableLiveData<>();
        this.isLoading = new ObservableBoolean();
        this.errorMessage = new MutableLiveData<>();
        this.setFloodLightOnTimeSuccess = new MutableLiveData<>();
        this.mIs24HoursFormat = com.tplink.libbaseui.base.utils.y.u(application);
        if (this.deviceContext.getIoTDevice() != null) {
            ALCameraDevice ioTDevice = this.deviceContext.getIoTDevice();
            this.mDeviceRegion = ioTDevice != null ? ioTDevice.getDeviceRegion() : null;
            Integer hasSetLocationInfo = this.deviceContext.getIoTDevice().getHasSetLocationInfo();
            this.mHasSetLocationInfo = hasSetLocationInfo != null && hasSetLocationInfo.intValue() == 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void C(FloodLightScheduleStatusViewModel this$0, String enabled, Ref$ObjectRef fLConfig) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(enabled, "$enabled");
        kotlin.jvm.internal.j.h(fLConfig, "$fLConfig");
        MutableLiveData<Boolean> mutableLiveData = this$0.isLightScheduleEnabled;
        Switch r12 = Switch.ON;
        mutableLiveData.postValue(Boolean.valueOf(kotlin.jvm.internal.j.c(enabled, r12.getValue())));
        if (kotlin.jvm.internal.j.c(enabled, r12.getValue())) {
            this$0.floodLightConfig.postValue(fLConfig.element);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(FloodLightScheduleStatusViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.tplink.libtapocameranetwork.model.FloodLightConfig] */
    public final void A(final String enabled) {
        kotlin.jvm.internal.j.h(enabled, "enabled");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        FloodLightConfig mFloodLightConfigCache = this.mRepository.getMFloodLightConfigCache();
        ref$ObjectRef.element = mFloodLightConfigCache.copy((1791 & 1) != 0 ? mFloodLightConfigCache.intensityLevel : null, (1791 & 2) != 0 ? mFloodLightConfigCache.manualDuration : null, (1791 & 4) != 0 ? mFloodLightConfigCache.triggerDuration : null, (1791 & 8) != 0 ? mFloodLightConfigCache.armingScheduleMode : null, (1791 & 16) != 0 ? mFloodLightConfigCache.autoOffEnabled : null, (1791 & 32) != 0 ? mFloodLightConfigCache.lightScheduleEnabled : enabled, (1791 & 64) != 0 ? mFloodLightConfigCache.sunriseOffset : null, (1791 & 128) != 0 ? mFloodLightConfigCache.sunsetOffset : null, (1791 & 256) != 0 ? mFloodLightConfigCache.imgDetRriEnabled : null, (1791 & 512) != 0 ? mFloodLightConfigCache.startTime : null, (1791 & 1024) != 0 ? mFloodLightConfigCache.endTime : null);
        final Boolean value = this.isLightScheduleEnabled.getValue();
        ze0.a aVarE2 = this.mRepository.E2((FloodLightConfig) ref$ObjectRef.element);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightScheduleStatusViewModel$setLightScheduleEnable$1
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
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.a aVarL = aVarE2.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.v0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightScheduleStatusViewModel.B(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.w0
            @Override // df0.a
            public final void run() {
                FloodLightScheduleStatusViewModel.C(this.f61116a, enabled, ref$ObjectRef);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightScheduleStatusViewModel$setLightScheduleEnable$3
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
                this.this$0.v().postValue(value);
                this.this$0.s().postValue(this.this$0.getApplication().getString(R.string.general_failed));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.x0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightScheduleStatusViewModel.D(lVar2, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.y0
            @Override // df0.a
            public final void run() {
                FloodLightScheduleStatusViewModel.E(this.f61123a);
            }
        }).C();
    }

    public final MutableLiveData<String> s() {
        return this.errorMessage;
    }

    public final MutableLiveData<FloodLightConfig> t() {
        return this.floodLightConfig;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getMHasSetLocationInfo() {
        return this.mHasSetLocationInfo;
    }

    public final MutableLiveData<Boolean> v() {
        return this.isLightScheduleEnabled;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    public final void y() {
        this.floodLightConfig.postValue(this.mRepository.getMFloodLightConfigCache());
        this.isLightScheduleEnabled.postValue(Boolean.valueOf(kotlin.jvm.internal.j.c(this.mRepository.l2(), Switch.ON.getValue())));
    }

    public final void z() {
        Integer hasSetLocationInfo = this.deviceContext.getIoTDevice().getHasSetLocationInfo();
        this.mHasSetLocationInfo = hasSetLocationInfo != null && hasSetLocationInfo.intValue() == this.HAS_SET_LOCATION_INFO;
    }
}
