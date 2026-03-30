package com.tplink.iot.devicefeature.matter.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.devicefeature.matter.utils.MatterUiUtilsKt;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterStartCommissionResult;
import com.tplinkra.db.android.model.Device;
import i10.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import qq.a;
import qq.e;
import qq.h;
import ze0.q;

/* JADX INFO: compiled from: MatterSetupCodeViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u000fB\u001b\u0012\u0006\u00103\u001a\u000202\u0012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b4\u00105J\t\u0010\u0004\u001a\u00020\u0003H\u0096\u0001J\t\u0010\u0005\u001a\u00020\u0003H\u0096\u0001J\u0011\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0001J\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0096\u0001R\u0018\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00128\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00128\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016R$\u0010 \u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u001d0\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00128\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0016R$\u0010$\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u001d0\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR$\u0010&\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u001d0\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010\u001fR\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010,\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0011\u0010.\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b-\u0010)R\u0011\u00101\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00066"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/viewmodel/MatterSetupCodeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lqq/h;", "Lpf0/j;", "d", "f", "", "fabricIndex", "m", "", "restart", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterStartCommissionResult;", "i", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "a", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "mBaseDeviceContext", "Landroidx/lifecycle/LiveData;", "c", "Landroidx/lifecycle/LiveData;", "u", "()Landroidx/lifecycle/LiveData;", "isBound", "w", "isSetupInfoValid", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "commissionedStatusResultLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "e", "()Landroidx/lifecycle/MutableLiveData;", "getCommissionedStatusRequestEvent", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "matterSetupInfoLiveData", "k", "setupInfoRequestEvent", "j", "startCommissionRequestEvent", "", "s", "()Ljava/lang/String;", Device.DEVICE_MODEL, "t", Device.DEVICE_NAME, "r", "deviceMac", "q", "()I", "deviceImage", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterSetupCodeViewModel extends AndroidViewModel implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPBaseDeviceContext<?> mBaseDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ h f39482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isBound;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSetupInfoValid;

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterSetupCodeViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/viewmodel/MatterSetupCodeViewModel$a;", "", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "baseDeviceContext", "Lqq/h;", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h b(TPBaseDeviceContext<?> baseDeviceContext) {
            return baseDeviceContext instanceof ThingContext ? new e((ThingContext) baseDeviceContext) : new a();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatterSetupCodeViewModel(Application application, TPBaseDeviceContext<?> mBaseDeviceContext) {
        super(application);
        j.h(application, "application");
        j.h(mBaseDeviceContext, "mBaseDeviceContext");
        this.mBaseDeviceContext = mBaseDeviceContext;
        this.f39482b = INSTANCE.b(mBaseDeviceContext);
        LiveData<Boolean> map = Transformations.map(c(), new Function() { // from class: qq.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return MatterSetupCodeViewModel.v((MatterCommissionedStatusResult) obj);
            }
        });
        j.g(map, "map(commissionedStatusRe…?.isBound() == true\n    }");
        this.isBound = map;
        LiveData<Boolean> map2 = Transformations.map(a(), new Function() { // from class: qq.g
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return MatterSetupCodeViewModel.y((MatterSetupInfo) obj);
            }
        });
        j.g(map2, "map(matterSetupInfoLiveD…?.isValid() == true\n    }");
        this.isSetupInfoValid = map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean v(MatterCommissionedStatusResult matterCommissionedStatusResult) {
        boolean z11 = false;
        if (matterCommissionedStatusResult != null && com.tplink.libtapoiotapi.iotcomponent.matter.j.b(matterCommissionedStatusResult)) {
            z11 = true;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean y(MatterSetupInfo matterSetupInfo) {
        boolean z11 = false;
        if (matterSetupInfo != null && com.tplink.libtapoiotapi.iotcomponent.matter.j.c(matterSetupInfo)) {
            z11 = true;
        }
        return Boolean.valueOf(z11);
    }

    @Override // qq.h
    public LiveData<MatterSetupInfo> a() {
        return this.f39482b.a();
    }

    @Override // qq.h
    public LiveData<MatterCommissionedStatusResult> c() {
        return this.f39482b.c();
    }

    @Override // qq.h
    public void d() {
        this.f39482b.d();
    }

    @Override // qq.h
    public MutableLiveData<p20.a<Integer>> e() {
        return this.f39482b.e();
    }

    @Override // qq.h
    public void f() {
        this.f39482b.f();
    }

    @Override // qq.h
    public q<MatterStartCommissionResult> i(boolean restart) {
        return this.f39482b.i(restart);
    }

    @Override // qq.h
    public MutableLiveData<p20.a<Integer>> j() {
        return this.f39482b.j();
    }

    @Override // qq.h
    public MutableLiveData<p20.a<Integer>> k() {
        return this.f39482b.k();
    }

    @Override // qq.h
    public void m(int i11) {
        this.f39482b.m(i11);
    }

    public final int q() {
        ITapoIoTUiProvider iTapoIoTUiProvider = b.f77678b;
        BaseALIoTDevice ioTDevice = this.mBaseDeviceContext.getIoTDevice();
        String deviceType = ioTDevice != null ? ioTDevice.getDeviceType() : null;
        BaseALIoTDevice ioTDevice2 = this.mBaseDeviceContext.getIoTDevice();
        return iTapoIoTUiProvider.T(deviceType, ioTDevice2 != null ? ioTDevice2.getDeviceModel() : null);
    }

    public final String r() {
        Application application = getApplication();
        Object[] objArr = new Object[1];
        BaseALIoTDevice ioTDevice = this.mBaseDeviceContext.getIoTDevice();
        objArr[0] = com.tplink.iot.Utils.iot.q.b(ioTDevice != null ? ioTDevice.getDeviceMac() : null);
        String string = application.getString(R.string.mac_prefix, objArr);
        j.g(string, "getApplication<Applicati…Device?.deviceMac),\n    )");
        return string;
    }

    public final String s() {
        BaseALIoTDevice ioTDevice = this.mBaseDeviceContext.getIoTDevice();
        String deviceModel = ioTDevice != null ? ioTDevice.getDeviceModel() : null;
        if (deviceModel == null) {
            deviceModel = "";
        }
        return "Kasa " + deviceModel;
    }

    public final String t() {
        Application application = getApplication();
        j.g(application, "getApplication()");
        return MatterUiUtilsKt.i(application, this.mBaseDeviceContext.getIoTDevice());
    }

    public final LiveData<Boolean> u() {
        return this.isBound;
    }

    public final LiveData<Boolean> w() {
        return this.isSetupInfoValid;
    }
}
