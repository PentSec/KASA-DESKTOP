package com.tplink.iot.devicefeature.autooff;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplinkra.iot.events.EventConstants;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: AutoOffViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00168\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001bR\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00168\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R'\u00103\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010.0-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R'\u00106\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010.0-8\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00102R\u0013\u00109\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006@"}, d2 = {"Lcom/tplink/iot/devicefeature/autooff/AutoOffViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "u", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "I", "", "delayMin", "H", "G", "w", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "a", "Lbg0/d;", "D", "()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "mComponentProxyRepository", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "b", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "mAutoOffComponentProxy", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "c", "Landroidx/lifecycle/LiveData;", "v", "()Landroidx/lifecycle/LiveData;", "autoOffConfigLiveData", "d", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "autoOffEnabled", "", "e", "z", "autoOffDelayMinText", "f", "y", "autoOffDelayMinHintText", "Landroidx/databinding/ObservableBoolean;", "g", "Landroidx/databinding/ObservableBoolean;", "F", "()Landroidx/databinding/ObservableBoolean;", "isDelayMinVisible", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "i", "Landroidx/lifecycle/MutableLiveData;", "C", "()Landroidx/lifecycle/MutableLiveData;", "getConfigEvent", "k", ExifInterface.LONGITUDE_EAST, "saveEvent", "B", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "cachedAutoOffConfig", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f39307o = {m.h(new PropertyReference1Impl(AutoOffViewModel.class, "mComponentProxyRepository", "getMComponentProxyRepository()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mComponentProxyRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.autooff.a mAutoOffComponentProxy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AutoOffConfig> autoOffConfigLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> autoOffEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> autoOffDelayMinText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> autoOffDelayMinHintText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isDelayMinVisible;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> getConfigEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> saveEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoOffViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mComponentProxyRepository = DelegateUtilsKt.c(iotDeviceContext);
        com.tplink.libtapoiotapi.iotcomponent.autooff.a aVarT = D().t();
        this.mAutoOffComponentProxy = aVarT;
        LiveData<AutoOffConfig> liveDataS = aVarT.s();
        this.autoOffConfigLiveData = liveDataS;
        LiveData<Boolean> map = Transformations.map(liveDataS, new Function() { // from class: com.tplink.iot.devicefeature.autooff.g
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AutoOffViewModel.t(this.f39346a, (AutoOffConfig) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(autoOffConfigLiveDat…ed)\n        enabled\n    }");
        this.autoOffEnabled = map;
        LiveData<String> map2 = Transformations.map(liveDataS, new Function() { // from class: com.tplink.iot.devicefeature.autooff.h
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AutoOffViewModel.s(this.f39347a, (AutoOffConfig) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(autoOffConfigLiveDat…ation(), minutes) }\n    }");
        this.autoOffDelayMinText = map2;
        LiveData<String> map3 = Transformations.map(liveDataS, new Function() { // from class: com.tplink.iot.devicefeature.autooff.i
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AutoOffViewModel.r(this.f39348a, (AutoOffConfig) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(autoOffConfigLiveDat…xt)\n        } ?: \"\"\n    }");
        this.autoOffDelayMinHintText = map3;
        this.isDelayMinVisible = new ObservableBoolean(false);
        this.getConfigEvent = new MutableLiveData<>();
        this.saveEvent = new MutableLiveData<>();
    }

    private final IoTComponentProxyRepository D() {
        return (IoTComponentProxyRepository) this.mComponentProxyRepository.getValue(this, f39307o[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(AutoOffViewModel this$0, AutoOffConfig autoOffConfig) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (autoOffConfig != null) {
            int delayMin = autoOffConfig.getDelayMin();
            Application application = this$0.getApplication();
            kotlin.jvm.internal.j.g(application, "getApplication()");
            String string = this$0.getApplication().getString(R.string.auto_off_delay_hint, to.a.a(application, delayMin));
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s(AutoOffViewModel this$0, AutoOffConfig autoOffConfig) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (autoOffConfig == null) {
            return null;
        }
        int delayMin = autoOffConfig.getDelayMin();
        Application application = this$0.getApplication();
        kotlin.jvm.internal.j.g(application, "getApplication()");
        return to.a.b(application, delayMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean t(AutoOffViewModel this$0, AutoOffConfig autoOffConfig) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = false;
        if (autoOffConfig != null && autoOffConfig.getEnable()) {
            z11 = true;
        }
        this$0.isDelayMinVisible.set(z11);
        return Boolean.valueOf(z11);
    }

    public final LiveData<Boolean> A() {
        return this.autoOffEnabled;
    }

    public final AutoOffConfig B() {
        return this.mAutoOffComponentProxy.i();
    }

    public final MutableLiveData<p20.a<Integer>> C() {
        return this.getConfigEvent;
    }

    public final MutableLiveData<p20.a<Integer>> E() {
        return this.saveEvent;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final ObservableBoolean getIsDelayMinVisible() {
        return this.isDelayMinVisible;
    }

    public final void G(boolean z11, int i11) {
        AutoOffConfig autoOffConfig;
        AutoOffConfig autoOffConfigI = this.mAutoOffComponentProxy.i();
        if (autoOffConfigI == null || (autoOffConfig = autoOffConfigI.copy(z11, i11)) == null) {
            autoOffConfig = new AutoOffConfig(true, 120);
        }
        this.mAutoOffComponentProxy.t(autoOffConfig).f(RxJavaTransformersKt.n(this.saveEvent)).C();
    }

    public final void H(int i11) {
        AutoOffConfig autoOffConfig;
        AutoOffConfig autoOffConfigI = this.mAutoOffComponentProxy.i();
        if (autoOffConfigI == null || (autoOffConfig = AutoOffConfig.copy$default(autoOffConfigI, false, i11, 1, null)) == null) {
            autoOffConfig = new AutoOffConfig(true, i11);
        }
        this.mAutoOffComponentProxy.t(autoOffConfig).f(RxJavaTransformersKt.n(this.saveEvent)).C();
    }

    public final void I(boolean z11) {
        AutoOffConfig autoOffConfig;
        AutoOffConfig autoOffConfigI = this.mAutoOffComponentProxy.i();
        if (autoOffConfigI == null || (autoOffConfig = AutoOffConfig.copy$default(autoOffConfigI, z11, 0, 2, null)) == null) {
            autoOffConfig = new AutoOffConfig(z11, 120);
        }
        this.mAutoOffComponentProxy.t(autoOffConfig).f(RxJavaTransformersKt.n(this.saveEvent)).C();
    }

    public final void u() {
        if (this.autoOffConfigLiveData.getValue() == null) {
            this.mAutoOffComponentProxy.v().k(RxJavaTransformersKt.i(this.getConfigEvent)).L0();
        }
    }

    public final LiveData<AutoOffConfig> v() {
        return this.autoOffConfigLiveData;
    }

    public final int w() {
        AutoOffConfig autoOffConfigI = this.mAutoOffComponentProxy.i();
        if (autoOffConfigI != null) {
            return autoOffConfigI.getDelayMin();
        }
        return 120;
    }

    public final LiveData<String> y() {
        return this.autoOffDelayMinHintText;
    }

    public final LiveData<String> z() {
        return this.autoOffDelayMinText;
    }
}
