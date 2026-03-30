package com.tplink.iot.kasadevices.common.feature;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.kasadevicefeature.led.KasaLedStatusActivity;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import fg0.j;
import gh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: KasaLedStatusFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000bB!\b\u0002\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b%\u0010&J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/iot/kasadevices/common/feature/KasaLedStatusFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "ledInfoBean", "Lpf0/j;", "i", "Landroid/content/Context;", "context", "h", "onResume", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "b", "Ljava/lang/String;", "deviceIdMD5", "Landroid/view/View;", "c", "Landroid/view/View;", "itemView", "Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "d", "Lbg0/d;", "f", "()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "mFeatureRepository", "", "e", "Lpf0/f;", "g", "()Z", "mIsSupportLed", "Lgh/a;", "Lgh/a;", "mControlRowViewDelegate", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaLedStatusFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String deviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View itemView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mFeatureRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mIsSupportLed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final gh.a mControlRowViewDelegate;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f42191i = {m.h(new PropertyReference1Impl(KasaLedStatusFeature.class, "mFeatureRepository", "getMFeatureRepository()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.common.feature.KasaLedStatusFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaLedStatusFeature.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/common/feature/KasaLedStatusFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "deviceIdMD5", "Landroid/view/View;", "itemView", "Lcom/tplink/iot/kasadevices/common/feature/KasaLedStatusFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KasaLedStatusFeature a(LifecycleOwner owner, String deviceIdMD5, View itemView) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(itemView, "itemView");
            return new KasaLedStatusFeature(owner, deviceIdMD5, itemView, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/common/feature/KasaLedStatusFeature$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, IoTCommonFeatureRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final IoTCommonFeatureRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IoTCommonFeatureRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    public /* synthetic */ KasaLedStatusFeature(LifecycleOwner lifecycleOwner, String str, View view, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, str, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(KasaLedStatusFeature this$0, LedInfoBean ledInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.i(ledInfoBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(KasaLedStatusFeature this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Context context = view.getContext();
        kotlin.jvm.internal.j.g(context, "it.context");
        this$0.h(context);
    }

    private final IoTCommonFeatureRepository f() {
        return (IoTCommonFeatureRepository) this.mFeatureRepository.getValue(this, f42191i[0]);
    }

    private final boolean g() {
        return ((Boolean) this.mIsSupportLed.getValue()).booleanValue();
    }

    private final void h(Context context) {
        Intent intent = new Intent(context, (Class<?>) KasaLedStatusActivity.class);
        intent.putExtra("device_id_md5", this.deviceIdMD5);
        context.startActivity(intent);
    }

    private final void i(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            View view = this.itemView;
            String string = ledInfoBean.getLocalLedStatus() ? view.getContext().getString(R.string.status_on) : view.getContext().getString(R.string.status_off);
            kotlin.jvm.internal.j.g(string, "if (ledInfoBean.localLed…us_off)\n                }");
            this.mControlRowViewDelegate.x(string);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        qb0.a.q("LedStatusFeature", "onResume");
        if (g()) {
            f().M0().L0();
        }
    }

    private KasaLedStatusFeature(LifecycleOwner lifecycleOwner, String str, View view) {
        this.owner = lifecycleOwner;
        this.deviceIdMD5 = str;
        this.itemView = view;
        ThingContext thingContextM1 = TPIoTClientManager.M1(str);
        kotlin.jvm.internal.j.g(thingContextM1, "getThingContext(deviceIdMD5)");
        this.mFeatureRepository = new b(thingContextM1);
        this.mIsSupportLed = kotlin.b.b(new yf0.a<Boolean>() { // from class: com.tplink.iot.kasadevices.common.feature.KasaLedStatusFeature$mIsSupportLed$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Boolean invoke() {
                return Boolean.valueOf(so.a.m(this.this$0.deviceIdMD5));
            }
        });
        gh.a aVar = new gh.a(view);
        this.mControlRowViewDelegate = aVar;
        lifecycleOwner.getLifecycle().addObserver(this);
        f().O0().observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.common.feature.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaLedStatusFeature.c(this.f42318a, (LedInfoBean) obj);
            }
        });
        gh.b bVarN = new b.C0502b().p(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.common.feature.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaLedStatusFeature.d(this.f42319a, view2);
            }
        }).n();
        yr.b.b(aVar, R.string.led_status_title);
        aVar.a(bVarN);
        view.setVisibility(g() ? 0 : 8);
    }
}
