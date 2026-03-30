package com.tplink.iot.kasadevices.tapoplug.view.autooff;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;

/* JADX INFO: compiled from: AutoOffFeatureKasaStyle.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000fB!\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0007R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010)\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/autooff/AutoOffFeatureKasaStyle;", "Landroidx/lifecycle/LifecycleObserver;", "", "visible", "Lpf0/j;", "l", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "autoOffConfig", "k", "Landroid/content/Context;", "context", "i", "f", "onResume", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "mOwner", "", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/widget/trv/ItemSettingLayout2;", "c", "Lcom/tplink/iot/widget/trv/ItemSettingLayout2;", "mSettingItemView", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "d", "Lbg0/d;", "g", "()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "mComponentProxyRepository", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "e", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "mAutoOffComponentProxy", "Lio/reactivex/disposables/b;", "Lio/reactivex/disposables/b;", "mGetDisposable", "h", "()Z", "mIsSupportAutoOff", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;Lcom/tplink/iot/widget/trv/ItemSettingLayout2;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffFeatureKasaStyle implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner mOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ItemSettingLayout2 mSettingItemView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mComponentProxyRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.autooff.a mAutoOffComponentProxy;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mGetDisposable;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f44989i = {m.h(new PropertyReference1Impl(AutoOffFeatureKasaStyle.class, "mComponentProxyRepository", "getMComponentProxyRepository()Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffFeatureKasaStyle$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoOffFeatureKasaStyle.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l<AutoOffConfig, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, AutoOffFeatureKasaStyle.class, "updateItemView", "updateItemView(Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(AutoOffConfig autoOffConfig) {
            invoke2(autoOffConfig);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(AutoOffConfig autoOffConfig) {
            ((AutoOffFeatureKasaStyle) this.receiver).k(autoOffConfig);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffFeatureKasaStyle$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AutoOffFeatureKasaStyle.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/autooff/AutoOffFeatureKasaStyle$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "deviceIdMD5", "Lcom/tplink/iot/widget/trv/ItemSettingLayout2;", "settingItemView", "Lcom/tplink/iot/kasadevices/tapoplug/view/autooff/AutoOffFeatureKasaStyle;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AutoOffFeatureKasaStyle a(LifecycleOwner owner, String deviceIdMD5, ItemSettingLayout2 settingItemView) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            return new AutoOffFeatureKasaStyle(owner, deviceIdMD5, settingItemView);
        }

        private Companion() {
        }
    }

    public AutoOffFeatureKasaStyle(LifecycleOwner mOwner, String mDeviceIdMD5, ItemSettingLayout2 itemSettingLayout2) {
        kotlin.jvm.internal.j.h(mOwner, "mOwner");
        kotlin.jvm.internal.j.h(mDeviceIdMD5, "mDeviceIdMD5");
        this.mOwner = mOwner;
        this.mDeviceIdMD5 = mDeviceIdMD5;
        this.mSettingItemView = itemSettingLayout2;
        ThingContext thingContextM1 = TPIoTClientManager.M1(mDeviceIdMD5);
        kotlin.jvm.internal.j.g(thingContextM1, "getThingContext(mDeviceIdMD5)");
        this.mComponentProxyRepository = DelegateUtilsKt.c(thingContextM1);
        com.tplink.libtapoiotapi.iotcomponent.autooff.a aVarT = g().t();
        this.mAutoOffComponentProxy = aVarT;
        mOwner.getLifecycle().addObserver(this);
        LiveData<AutoOffConfig> liveDataS = aVarT.s();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        liveDataS.observe(mOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoOffFeatureKasaStyle.c(anonymousClass1, obj);
            }
        });
        if (itemSettingLayout2 != null) {
            itemSettingLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.autooff.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AutoOffFeatureKasaStyle.d(this.f45003a, view);
                }
            });
        }
        l(h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(AutoOffFeatureKasaStyle this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f();
        Context context = view.getContext();
        kotlin.jvm.internal.j.g(context, "it.context");
        this$0.i(context);
    }

    private final void f() {
        com.tplink.iot.Utils.extension.m.a(this.mGetDisposable);
        this.mGetDisposable = null;
    }

    private final IoTComponentProxyRepository g() {
        return (IoTComponentProxyRepository) this.mComponentProxyRepository.getValue(this, f44989i[0]);
    }

    private final boolean h() {
        return so.a.h(this.mDeviceIdMD5, EnumIoTComponent.AUTO_OFF);
    }

    private final void i(Context context) {
        Intent intent = new Intent(context, (Class<?>) AutoOffActivityKasaUi.class);
        intent.putExtra("device_id_md5", this.mDeviceIdMD5);
        context.startActivity(intent);
    }

    public static final AutoOffFeatureKasaStyle j(LifecycleOwner lifecycleOwner, String str, ItemSettingLayout2 itemSettingLayout2) {
        return INSTANCE.a(lifecycleOwner, str, itemSettingLayout2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(AutoOffConfig autoOffConfig) {
        ItemSettingLayout2 itemSettingLayout2;
        if (autoOffConfig == null || (itemSettingLayout2 = this.mSettingItemView) == null) {
            return;
        }
        String string = autoOffConfig.getEnable() ? itemSettingLayout2.getContext().getString(R.string.status_on) : itemSettingLayout2.getContext().getString(R.string.status_off);
        kotlin.jvm.internal.j.g(string, "if (autoOffConfig.enable…status_off)\n            }");
        itemSettingLayout2.setRightAnnotationTv(string);
    }

    private final void l(boolean z11) {
        ItemSettingLayout2 itemSettingLayout2 = this.mSettingItemView;
        if (itemSettingLayout2 == null) {
            return;
        }
        itemSettingLayout2.setVisibility(z11 ? 0 : 8);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        boolean zH = h();
        l(zH);
        if (zH) {
            this.mGetDisposable = this.mAutoOffComponentProxy.v().L0();
        }
    }
}
