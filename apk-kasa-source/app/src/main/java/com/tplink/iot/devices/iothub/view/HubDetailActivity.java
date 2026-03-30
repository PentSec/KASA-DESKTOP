package com.tplink.iot.devices.iothub.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.Observable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.databinding.LayoutHubDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutHubDetailContentExtBinding;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devices.featuredactions.view.FeaturedActionHostActivity;
import com.tplink.iot.devices.iothub.view.alarm.HubAlarmSoundSettingsActivity;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.iothub.HubAddChildDeviceActivity;
import com.tplink.iot.view.iothub.HubChildDeviceListActivity;
import com.tplink.iot.view.iothub.HubEventLogActivity;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.FunctionReferenceImpl;
import uo.o;
import ze0.q;

/* JADX INFO: compiled from: HubDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 C2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005:\u0001DB\u0007¢\u0006\u0004\bA\u0010BJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0018\u0010\u0019\u001a\u00020\u00062\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0006H\u0017J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0014J\b\u0010\u001e\u001a\u00020\u0006H\u0014J\u0012\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020\"H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0016J\u0010\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\rH\u0016J\b\u0010-\u001a\u00020\"H\u0016J\u0010\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.H\u0016R\u0016\u00103\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0006078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006E"}, d2 = {"Lcom/tplink/iot/devices/iothub/view/HubDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutHubDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutHubDetailBottomExtBinding;", "Lcom/tplink/iot/devices/iothub/viewmodel/HubDetailViewModel;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "Lpf0/j;", "qi", "Bi", "vi", "ni", "oi", "ri", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Hi", "zi", "Gi", "Fi", "Ei", "", "resume", "Ai", "", "allChildDeviceList", "pi", "initView", "subscribeToViewModel", "loadData", "onResume", "onPause", "Landroid/view/View;", "v", "onClick", "", "identifier", "r7", "nh", "lh", "", "ph", "qh", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "p", "Z", "mIsBgTransition", "q", "I", "mBgTransitionDuration", "Lkotlin/Function0;", "r", "Lyf0/a;", "mTransitionRunnable", "Lcom/tplink/iot/devices/iothub/view/HubConnectedDevicesBubbleLayout;", "s", "Lpf0/f;", "mi", "()Lcom/tplink/iot/devices/iothub/view/HubConnectedDevicesBubbleLayout;", "mConnectedDevicesBubbleLayout", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubDetailActivity extends IoTDetailBaseActivity<LayoutHubDetailContentExtBinding, LayoutHubDetailBottomExtBinding, HubDetailViewModel> implements MultiFeaturesGridView.e {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mIsBgTransition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mBgTransitionDuration;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<pf0.j> mTransitionRunnable;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mConnectedDevicesBubbleLayout;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f40090v = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.iothub.view.HubDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HubDetailActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/iothub/view/HubDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "FEATURE_CONNECTED_DEVICES", "I", "FEATURE_FEATURED_ACTION", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) HubDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.iothub.view.HubDetailActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: HubDetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements yf0.l<List<? extends BaseALIoTDevice>, pf0.j> {
        AnonymousClass3(Object obj) {
            super(1, obj, HubDetailActivity.class, "handleAllChildDeviceList", "handleAllChildDeviceList(Ljava/util/List;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends BaseALIoTDevice> list) {
            ((HubDetailActivity) this.receiver).pi(list);
        }
    }

    public HubDetailActivity() {
        super(HubDetailViewModel.class);
        this.mBgTransitionDuration = 600;
        this.mTransitionRunnable = new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity$mTransitionRunnable$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.mIsBgTransition = false;
            }
        };
        this.mConnectedDevicesBubbleLayout = kotlin.b.b(new yf0.a<HubConnectedDevicesBubbleLayout>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity$mConnectedDevicesBubbleLayout$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final HubConnectedDevicesBubbleLayout invoke() {
                return new HubConnectedDevicesBubbleLayout(this.this$0);
            }
        });
    }

    private final void Ai(boolean z11) {
        LottieAnimationView it = xh().f37239g;
        if (!z11) {
            it.p();
            return;
        }
        kotlin.jvm.internal.j.g(it, "it");
        if (!(it.getVisibility() == 0) || it.n()) {
            return;
        }
        it.u();
    }

    private final void Bi() {
        wh().f37225b.post(new Runnable() { // from class: com.tplink.iot.devices.iothub.view.k
            @Override // java.lang.Runnable
            public final void run() {
                HubDetailActivity.Ci(this.f40137a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ci(HubDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        View viewC = this$0.wh().f37225b.c(101);
        View viewFindViewById = viewC != null ? viewC.findViewById(R.id.iv_feature_icon) : null;
        if (viewC == null || viewFindViewById == null) {
            return;
        }
        this$0.mi().s(viewC, viewFindViewById);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Di(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Ei() {
        if (!yh().getIsAlarmOn().get()) {
            xh().f37239g.h();
            return;
        }
        LottieAnimationView updateAlarmLottieAnimationView$lambda$12 = xh().f37239g;
        kotlin.jvm.internal.j.g(updateAlarmLottieAnimationView$lambda$12, "updateAlarmLottieAnimationView$lambda$12");
        if ((updateAlarmLottieAnimationView$lambda$12.getVisibility() == 0) && updateAlarmLottieAnimationView$lambda$12.n()) {
            return;
        }
        updateAlarmLottieAnimationView$lambda$12.setProgress(0.0f);
        updateAlarmLottieAnimationView$lambda$12.setVisibility(0);
        updateAlarmLottieAnimationView$lambda$12.q();
    }

    private final void Fi() {
        if (!yh().getIsAlarmOn().get()) {
            uh().f25741r.setBackgroundResource(R.drawable.bg_detail_off);
        } else {
            if ((uh().f25741r.getBackground() instanceof TransitionDrawable) && this.mIsBgTransition) {
                return;
            }
            uh().f25741r.setBackgroundResource(R.mipmap.plug_detail_bg_on);
        }
    }

    private final void Gi() {
        if (yh().getIsAlarmOn().get()) {
            return;
        }
        xh().f37233a.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hi(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        wh().f37225b.setFeatureGridEnabled(100, baseALIoTDevice.isSupportIoTCloud());
        if (baseALIoTDevice instanceof ALIoTDevice) {
            ItemSettingLayout itemSettingLayout = wh().f37224a;
            kotlin.jvm.internal.j.g(itemSettingLayout, "mBottomExtBinding.itemAlarmLog");
            itemSettingLayout.setVisibility(((ALIoTDevice) baseALIoTDevice).isNoCloud() ^ true ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ HubDetailViewModel gi(HubDetailActivity hubDetailActivity) {
        return hubDetailActivity.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HubConnectedDevicesBubbleLayout mi() {
        return (HubConnectedDevicesBubbleLayout) this.mConnectedDevicesBubbleLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ni() {
        HubAddChildDeviceActivity.wh(this, getMDeviceIdMD5(), true, false);
    }

    private final void oi() {
        gotoActivityByDeviceIdMD5(HubChildDeviceListActivity.class, getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pi(List<? extends BaseALIoTDevice> list) {
        boolean z11 = false;
        final String strValueOf = String.valueOf(list != null ? list.size() : 0);
        wh().f37225b.e(101, new yf0.l<MultiFeaturesGridView.FeatureData, MultiFeaturesGridView.FeatureData>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity$handleAllChildDeviceList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final MultiFeaturesGridView.FeatureData invoke(MultiFeaturesGridView.FeatureData it) {
                kotlin.jvm.internal.j.h(it, "it");
                return MultiFeaturesGridView.FeatureData.b(it, 0, 0, 0, strValueOf, 7, null);
            }
        });
        List<? extends BaseALIoTDevice> list2 = list;
        if ((list2 == null || list2.isEmpty()) && !yh().getIsUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            Bi();
        }
    }

    private final void qi() {
        List<MultiFeaturesGridView.FeatureData> listN = r.n(new MultiFeaturesGridView.FeatureData(R.mipmap.explore_smart_actions, R.string.smart_scene_recommend, 100, null, 8, null), new MultiFeaturesGridView.FeatureData(R.mipmap.connected_device, R.string.hub_paired_devices, 101, null, 8, null));
        int size = listN.size();
        MultiFeaturesGridView multiFeaturesGridView = wh().f37225b;
        multiFeaturesGridView.f(size);
        multiFeaturesGridView.setFeatureData(listN);
        multiFeaturesGridView.setOnFeatureItemClickListener(this);
    }

    private final void ri() {
        boolean z11 = !yh().getIsAlarmOn().get();
        h0.a(this, 200L);
        if (z11) {
            o.i(getMDeviceIdMD5());
            com.tplink.libbaseui.base.utils.k.a(this, uh().f25741r, R.drawable.bg_detail_off, R.mipmap.plug_detail_bg_on, this.mBgTransitionDuration);
            this.mIsBgTransition = true;
            ImageView imageView = uh().f25741r;
            final yf0.a<pf0.j> aVar = this.mTransitionRunnable;
            imageView.removeCallbacks(new Runnable() { // from class: com.tplink.iot.devices.iothub.view.b
                @Override // java.lang.Runnable
                public final void run() {
                    HubDetailActivity.ui(aVar);
                }
            });
            ImageView imageView2 = uh().f25741r;
            final yf0.a<pf0.j> aVar2 = this.mTransitionRunnable;
            imageView2.postDelayed(new Runnable() { // from class: com.tplink.iot.devices.iothub.view.c
                @Override // java.lang.Runnable
                public final void run() {
                    HubDetailActivity.si(aVar2);
                }
            }, this.mBgTransitionDuration);
            xh().f37233a.c();
        } else {
            o.j(getMDeviceIdMD5());
            this.mIsBgTransition = false;
            ImageView imageView3 = uh().f25741r;
            final yf0.a<pf0.j> aVar3 = this.mTransitionRunnable;
            imageView3.removeCallbacks(new Runnable() { // from class: com.tplink.iot.devices.iothub.view.d
                @Override // java.lang.Runnable
                public final void run() {
                    HubDetailActivity.ti(aVar3);
                }
            });
            uh().f25741r.setBackgroundResource(R.drawable.bg_detail_off);
            xh().f37233a.d();
        }
        yh().c1(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void si(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ti(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ui(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    private final void vi() {
        o.c(getMDeviceIdMD5());
        if (yh().getIsUserRoleTypeDevice()) {
            oi();
            return;
        }
        List<BaseALIoTDevice> value = yh().S0().getValue();
        if (!(value == null || value.isEmpty())) {
            oi();
            return;
        }
        q<Boolean> qVarO0 = yh().O0().o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity$performClickConnectedDevices$1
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
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        q<Boolean> qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.iot.devices.iothub.view.e
            @Override // df0.g
            public final void accept(Object obj) {
                HubDetailActivity.wi(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity$performClickConnectedDevices$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean needToUpgrade) {
                com.tplink.iot.Utils.extension.l.j();
                kotlin.jvm.internal.j.g(needToUpgrade, "needToUpgrade");
                if (!needToUpgrade.booleanValue()) {
                    this.this$0.ni();
                } else {
                    HubDetailActivity hubDetailActivity = this.this$0;
                    IoTFirmwareUpdateActivity.Jh(hubDetailActivity, hubDetailActivity.getMDeviceIdMD5());
                }
            }
        };
        q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.devices.iothub.view.f
            @Override // df0.g
            public final void accept(Object obj) {
                HubDetailActivity.xi(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity$performClickConnectedDevices$3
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
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devices.iothub.view.g
            @Override // df0.g
            public final void accept(Object obj) {
                HubDetailActivity.yi(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zi() {
        Ei();
        Gi();
        Fi();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView() {
        super.initView();
        uh().f25741r.setBackgroundResource(R.drawable.bg_detail_off);
        LayoutHubDetailContentExtBinding layoutHubDetailContentExtBindingXh = xh();
        layoutHubDetailContentExtBindingXh.f37233a.setIsAutoStop(true);
        layoutHubDetailContentExtBindingXh.f37234b.setOnTouchListener(new kz.b(0.0f, 0L, null, 7, null));
        zi();
        qi();
        mi().q(yh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
        mi().p(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity.initView.2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                HubDetailActivity.this.mi().i();
                HubDetailActivity.this.r7(101);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_hub_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void loadData() {
        yh().X0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return wh().f37225b.getFirstRowHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_hub_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<? extends AppCompatActivity> oh() {
        return HubSettingsActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_alarm_switcher) {
            ri();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_alarm_log) {
            o.d(getMDeviceIdMD5());
            gotoActivityByDeviceIdMD5(HubEventLogActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.layout_alarm_type) {
            gotoActivityByDeviceIdMD5(HubAlarmSoundSettingsActivity.class, getMDeviceIdMD5());
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Ai(false);
        super.onPause();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Ai(true);
        yh().Q0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String ph() {
        String string = getString(R.string.hub_param);
        kotlin.jvm.internal.j.g(string, "getString(R.string.hub_param)");
        return string;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String qh() {
        String string = getString(R.string.iot_hubs);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_hubs)");
        return string;
    }

    @Override // com.tplink.iot.widget.viewgroup.MultiFeaturesGridView.e
    public void r7(int i11) {
        if (i11 != 100) {
            if (i11 != 101) {
                return;
            }
            vi();
        } else {
            BaseALIoTDevice baseALIoTDeviceTh = getMBaseALIoTDevice();
            String deviceModel = baseALIoTDeviceTh != null ? baseALIoTDeviceTh.getDeviceModel() : null;
            if (deviceModel == null) {
                deviceModel = "";
            }
            FeaturedActionHostActivity.INSTANCE.a(this, getMDeviceIdMD5(), EnumDeviceType.TAPO_HUB.getDeviceType(), deviceModel);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return EnumFeedbackCategory.HUB;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<BaseALIoTDevice> liveDataM = yh().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                HubDetailActivity.this.Hi(baseALIoTDevice);
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.devices.iothub.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubDetailActivity.Di(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataV0 = yh().V0();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                HubDetailActivity.gi(HubDetailActivity.this).getIsAlarmOn().set(kotlin.jvm.internal.j.c(bool, Boolean.TRUE));
            }
        };
        liveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.devices.iothub.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubDetailActivity.Qh(lVar2, obj);
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataS0 = yh().S0();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3(this);
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.devices.iothub.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubDetailActivity.subscribeToViewModel$lambda$5(anonymousClass3, obj);
            }
        });
        yh().getIsAlarmOn().addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: com.tplink.iot.devices.iothub.view.HubDetailActivity.subscribeToViewModel.4
            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public void onPropertyChanged(Observable observable, int i11) {
                qb0.a.q("Hub", "alarmStatus: " + HubDetailActivity.gi(HubDetailActivity.this).getIsAlarmOn().get());
                HubDetailActivity.this.zi();
            }
        });
    }
}
