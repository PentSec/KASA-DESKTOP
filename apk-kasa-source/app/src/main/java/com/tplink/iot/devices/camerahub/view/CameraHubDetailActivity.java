package com.tplink.iot.devices.camerahub.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.TransitionDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.Observable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.databinding.ActivityCameraHubDetailBinding;
import com.tplink.iot.databinding.LayoutCameraHubDetailBottomBinding;
import com.tplink.iot.databinding.LayoutCameraHubDetailContentBinding;
import com.tplink.iot.devicecommon.feature.DeviceFavoriteFeature;
import com.tplink.iot.devicecommon.feature.DeviceShareFeature;
import com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSettingActivity;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel;
import com.tplink.iot.devices.featuredactions.view.FeaturedActionHostActivity;
import com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.view.iothub.CameraHubSubDevicePlaybacksGuideActivity;
import com.tplink.iot.view.iothub.HubAddChildDeviceActivity;
import com.tplink.iot.view.iothub.HubChildDeviceListActivity;
import com.tplink.iot.view.iothub.HubEventLogActivity;
import com.tplink.iot.view.ipcamera.cloudconnect.CameraCloudConnectActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.ChildCamAndHubStoreManageActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.yinglan.scrolllayout.ScrollLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ze0.q;

/* JADX INFO: compiled from: CameraHubDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ^2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00011B\u0007¢\u0006\u0004\b\\\u0010]J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0014J\b\u0010\u0012\u001a\u00020\u0007H\u0014J\b\u0010\u0013\u001a\u00020\u0007H\u0002J\u0012\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0007H\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0002J\b\u0010\u0019\u001a\u00020\u0007H\u0002J\b\u0010\u001a\u001a\u00020\u0007H\u0002J\b\u0010\u001b\u001a\u00020\u0007H\u0002J\u0018\u0010\u001f\u001a\u00020\u00072\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002J\b\u0010 \u001a\u00020\u0007H\u0002J\b\u0010!\u001a\u00020\u0007H\u0002J\b\u0010\"\u001a\u00020\u0007H\u0002J\b\u0010#\u001a\u00020\u0007H\u0002J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020\u0007H\u0002J\b\u0010(\u001a\u00020\u0007H\u0002J\b\u0010)\u001a\u00020\u0007H\u0002J\b\u0010*\u001a\u00020\u0007H\u0002J\b\u0010+\u001a\u00020\u0007H\u0002J\b\u0010,\u001a\u00020\u0007H\u0002J\b\u0010-\u001a\u00020\u0007H\u0002J\b\u0010.\u001a\u00020\u0007H\u0002J\b\u0010/\u001a\u00020\u0007H\u0002R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00102\u001a\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00070K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u00102\u001a\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u00102\u001a\u0004\bY\u0010Z¨\u0006_"}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/CameraHubDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityCameraHubDetailBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "", "getLayoutId", "Lpf0/j;", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "identifier", "r7", "loadData", "onResume", "onPause", "Lh", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "sirenStatusResult", "Kh", "Yh", "Mh", "Sh", "Gh", "Hh", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "allChildDeviceList", "Jh", "ci", "li", "ki", "mi", "", "resume", "Zh", "ai", "ji", "ei", "fi", "Ih", "Rh", "Qh", "Xh", "Wh", "Lcom/tplink/iot/databinding/LayoutCameraHubDetailContentBinding;", "a", "Lpf0/f;", "Dh", "()Lcom/tplink/iot/databinding/LayoutCameraHubDetailContentBinding;", "mContentBinding", "Lcom/tplink/iot/databinding/LayoutCameraHubDetailBottomBinding;", "b", "Bh", "()Lcom/tplink/iot/databinding/LayoutCameraHubDetailBottomBinding;", "mBottomBinding", "Landroid/widget/ImageView;", "c", "Ah", "()Landroid/widget/ImageView;", "ivPullUpDown", "Lcom/yinglan/scrolllayout/ScrollLayout;", "d", "Fh", "()Lcom/yinglan/scrolllayout/ScrollLayout;", "scrollDownLayout", "e", "Z", "mIsBgTransition", "f", "I", "mBgTransitionDuration", "Lkotlin/Function0;", "g", "Lyf0/a;", "mTransitionRunnable", "Lcom/tplink/iot/devices/iothub/view/HubConnectedDevicesBubbleLayout;", "i", "Ch", "()Lcom/tplink/iot/devices/iothub/view/HubConnectedDevicesBubbleLayout;", "mConnectedDevicesBubbleLayout", "k", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "Lcom/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel;", "o", "Eh", "()Lcom/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel;", "mViewModel", "<init>", "()V", "q", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubDetailActivity extends IoTMVVMBaseActivity<ActivityCameraHubDetailBinding> implements View.OnClickListener, MultiFeaturesGridView.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsBgTransition;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f39652p = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mContentBinding = kotlin.b.b(new yf0.a<LayoutCameraHubDetailContentBinding>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$mContentBinding$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LayoutCameraHubDetailContentBinding invoke() {
            LayoutCameraHubDetailContentBinding layoutCameraHubDetailContentBinding = this.this$0.getMBinding().f26044d;
            kotlin.jvm.internal.j.g(layoutCameraHubDetailContentBinding, "mBinding.detailContent");
            return layoutCameraHubDetailContentBinding;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBottomBinding = kotlin.b.b(new yf0.a<LayoutCameraHubDetailBottomBinding>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$mBottomBinding$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LayoutCameraHubDetailBottomBinding invoke() {
            LayoutCameraHubDetailBottomBinding layoutCameraHubDetailBottomBinding = this.this$0.getMBinding().f26043c;
            kotlin.jvm.internal.j.g(layoutCameraHubDetailBottomBinding, "mBinding.detailBottom");
            return layoutCameraHubDetailBottomBinding;
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f ivPullUpDown = kotlin.b.b(new yf0.a<ImageView>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$ivPullUpDown$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ImageView invoke() {
            return this.this$0.getMBinding().f26043c.f36884o;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f scrollDownLayout = kotlin.b.b(new yf0.a<ScrollLayout>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$scrollDownLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ScrollLayout invoke() {
            return this.this$0.getMBinding().f26054s;
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int mBgTransitionDuration = 600;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<pf0.j> mTransitionRunnable = new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$mTransitionRunnable$1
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

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mConnectedDevicesBubbleLayout = kotlin.b.b(new yf0.a<HubConnectedDevicesBubbleLayout>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$mConnectedDevicesBubbleLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final HubConnectedDevicesBubbleLayout invoke() {
            return new HubConnectedDevicesBubbleLayout(this.this$0);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraHubDetailActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/CameraHubDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "FEATURE_CONNECTED_DEVICES", "I", "FEATURE_FEATURED_ACTION", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) CameraHubDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: CameraHubDetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<SirenStatusResult, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, CameraHubDetailActivity.class, "handleSirenStatusResult", "handleSirenStatusResult(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(SirenStatusResult sirenStatusResult) {
            invoke2(sirenStatusResult);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(SirenStatusResult sirenStatusResult) {
            ((CameraHubDetailActivity) this.receiver).Kh(sirenStatusResult);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$subscribeToViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: CameraHubDetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements yf0.l<List<? extends BaseALIoTDevice>, pf0.j> {
        AnonymousClass4(Object obj) {
            super(1, obj, CameraHubDetailActivity.class, "handleAllChildDeviceList", "handleAllChildDeviceList(Ljava/util/List;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends BaseALIoTDevice> list) {
            ((CameraHubDetailActivity) this.receiver).Jh(list);
        }
    }

    public CameraHubDetailActivity() {
        final yf0.a aVar = null;
        this.mViewModel = new ViewModelLazy(kotlin.jvm.internal.m.b(CameraHubDetailViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                kotlin.jvm.internal.j.g(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$mViewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                CameraHubDetailActivity cameraHubDetailActivity = this.this$0;
                return new CameraViewModelFactory(cameraHubDetailActivity, cameraHubDetailActivity.getMDeviceIdMD5());
            }
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                yf0.a aVar2 = aVar;
                if (aVar2 != null && (creationExtras = (CreationExtras) aVar2.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.j.g(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView Ah() {
        return (ImageView) this.ivPullUpDown.getValue();
    }

    private final LayoutCameraHubDetailBottomBinding Bh() {
        return (LayoutCameraHubDetailBottomBinding) this.mBottomBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HubConnectedDevicesBubbleLayout Ch() {
        return (HubConnectedDevicesBubbleLayout) this.mConnectedDevicesBubbleLayout.getValue();
    }

    private final LayoutCameraHubDetailContentBinding Dh() {
        return (LayoutCameraHubDetailContentBinding) this.mContentBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CameraHubDetailViewModel Eh() {
        return (CameraHubDetailViewModel) this.mViewModel.getValue();
    }

    private final ScrollLayout Fh() {
        return (ScrollLayout) this.scrollDownLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gh() {
        HubAddChildDeviceActivity.wh(this, getMDeviceIdMD5(), true, false);
    }

    private final void Hh() {
        gotoActivityByDeviceIdMD5(HubChildDeviceListActivity.class, getMDeviceIdMD5());
    }

    private final void Ih() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice == null) {
            return;
        }
        String str = "https://www.tapo.com/app/#/faqList2?categoryType=" + getString(R.string.hub_param) + kt.d.a();
        String string = getString(R.string.iot_hubs);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_hubs)");
        HelpAndFeedbackActivity.kh(this, str, string, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), EnumFeedbackCategory.HUB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jh(List<? extends BaseALIoTDevice> list) {
        boolean z11 = false;
        final String strValueOf = String.valueOf(list != null ? list.size() : 0);
        Bh().f36885p.e(101, new yf0.l<MultiFeaturesGridView.FeatureData, MultiFeaturesGridView.FeatureData>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$handleAllChildDeviceList$1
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
        if ((list2 == null || list2.isEmpty()) && !Eh().getIsUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            ci();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Kh(SirenStatusResult sirenStatusResult) {
        if (sirenStatusResult == null) {
            return;
        }
        Eh().getIsSirenOn().set(sirenStatusResult.isSirenOn());
    }

    private final void Lh() {
        List<MultiFeaturesGridView.FeatureData> listN = r.n(new MultiFeaturesGridView.FeatureData(R.mipmap.explore_smart_actions, R.string.smart_scene_recommend, 100, null, 8, null), new MultiFeaturesGridView.FeatureData(R.mipmap.connected_device, R.string.hub_paired_devices, 101, null, 8, null));
        int size = listN.size();
        MultiFeaturesGridView multiFeaturesGridView = Bh().f36885p;
        multiFeaturesGridView.f(size);
        multiFeaturesGridView.setFeatureData(listN);
        multiFeaturesGridView.setOnFeatureItemClickListener(this);
    }

    private final void Mh() {
        boolean z11 = !Eh().getIsSirenOn().get();
        h0.a(this, 200L);
        if (z11) {
            com.tplink.libbaseui.base.utils.k.a(this, getMBinding().f26050o, R.drawable.bg_detail_off, R.mipmap.plug_detail_bg_on, this.mBgTransitionDuration);
            this.mIsBgTransition = true;
            ImageView imageView = getMBinding().f26050o;
            final yf0.a<pf0.j> aVar = this.mTransitionRunnable;
            imageView.removeCallbacks(new Runnable() { // from class: com.tplink.iot.devices.camerahub.view.e
                @Override // java.lang.Runnable
                public final void run() {
                    CameraHubDetailActivity.Nh(aVar);
                }
            });
            ImageView imageView2 = getMBinding().f26050o;
            final yf0.a<pf0.j> aVar2 = this.mTransitionRunnable;
            imageView2.postDelayed(new Runnable() { // from class: com.tplink.iot.devices.camerahub.view.f
                @Override // java.lang.Runnable
                public final void run() {
                    CameraHubDetailActivity.Oh(aVar2);
                }
            }, this.mBgTransitionDuration);
            Dh().f36894a.c();
        } else {
            this.mIsBgTransition = false;
            ImageView imageView3 = getMBinding().f26050o;
            final yf0.a<pf0.j> aVar3 = this.mTransitionRunnable;
            imageView3.removeCallbacks(new Runnable() { // from class: com.tplink.iot.devices.camerahub.view.g
                @Override // java.lang.Runnable
                public final void run() {
                    CameraHubDetailActivity.Ph(aVar3);
                }
            });
            getMBinding().f26050o.setBackgroundResource(R.drawable.bg_detail_off);
            Dh().f36894a.d();
        }
        Eh().C0(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    private final void Qh() {
        gotoActivityByDeviceIdMD5(HubEventLogActivity.class, getMDeviceIdMD5());
    }

    private final void Rh() {
        gotoActivityByDeviceIdMD5(CameraHubSirenSettingActivity.class, getMDeviceIdMD5());
    }

    private final void Sh() {
        if (Eh().getIsUserRoleTypeDevice()) {
            Hh();
            return;
        }
        List<BaseALIoTDevice> value = Eh().Q().getValue();
        if (!(value == null || value.isEmpty())) {
            Hh();
            return;
        }
        q<Boolean> qVarO0 = Eh().J().o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$performClickConnectedDevices$1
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
        q<Boolean> qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.iot.devices.camerahub.view.h
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubDetailActivity.Uh(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$performClickConnectedDevices$2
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
                    this.this$0.Gh();
                } else {
                    CameraHubDetailActivity cameraHubDetailActivity = this.this$0;
                    FirmwareUpdateNewIpcActivity.ih(cameraHubDetailActivity, cameraHubDetailActivity.getMDeviceIdMD5(), false);
                }
            }
        };
        q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.view.i
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubDetailActivity.Vh(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity$performClickConnectedDevices$3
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
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devices.camerahub.view.j
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubDetailActivity.Th(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Wh() {
        String raw = SdCardStatus.FORMATTING.getRaw();
        SdCardStatus sdCardStatusF0 = Eh().f0();
        if (kotlin.jvm.internal.j.c(raw, sdCardStatusF0 != null ? sdCardStatusF0.getRaw() : null)) {
            com.tplink.iot.Utils.extension.l.A(this, R.string.device_setting_formatting, null, 2, null);
        } else {
            if (TextUtils.isEmpty(Eh().g0().get())) {
                return;
            }
            Intent intent = new Intent(this, (Class<?>) CameraHubSubDevicePlaybacksGuideActivity.class);
            intent.putExtra("device_id_md5", getMDeviceIdMD5());
            startActivity(intent);
        }
    }

    private final void Xh() {
        String raw = SdCardStatus.FORMATTING.getRaw();
        SdCardStatus sdCardStatusF0 = Eh().f0();
        if (kotlin.jvm.internal.j.c(raw, sdCardStatusF0 != null ? sdCardStatusF0.getRaw() : null)) {
            com.tplink.iot.Utils.extension.l.A(this, R.string.device_setting_formatting, null, 2, null);
        } else {
            if (TextUtils.isEmpty(Eh().g0().get())) {
                return;
            }
            Intent intent = new Intent(this, (Class<?>) ChildCamAndHubStoreManageActivity.class);
            intent.putExtra("device_id_md5", getMDeviceIdMD5());
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Yh() {
        mi();
        li();
        ki();
    }

    private final void Zh(boolean z11) {
        LottieAnimationView it = Dh().f36900g;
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

    private final void ai() {
        int iA = com.tplink.libbaseui.base.utils.e.a(this, 50.0f) + com.tplink.iot.view.quicksetup.base.j.E(this);
        View view = Bh().f36889v;
        kotlin.jvm.internal.j.g(view, "mBottomBinding.viewWhiteStub");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = iA;
        view.setLayoutParams(layoutParams);
        final ScrollLayout scrollLayoutFh = Fh();
        scrollLayoutFh.setMinOffset(iA);
        Ah().post(new Runnable() { // from class: com.tplink.iot.devices.camerahub.view.k
            @Override // java.lang.Runnable
            public final void run() {
                CameraHubDetailActivity.bi(this.f39669a, scrollLayoutFh);
            }
        });
        scrollLayoutFh.setOnScrollChangedListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(CameraHubDetailActivity this$0, ScrollLayout this_run) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        int measuredHeight = this$0.getMBinding().getRoot().getMeasuredHeight() - this$0.Fh().getScreenHeight();
        int measuredHeight2 = this$0.Ah().getMeasuredHeight();
        int firstRowHeight = this$0.Bh().f36885p.getFirstRowHeight();
        if (measuredHeight2 <= 0 || firstRowHeight <= 0) {
            return;
        }
        this_run.setMaxOffset((measuredHeight2 + firstRowHeight) - measuredHeight);
        this_run.setToOpen();
    }

    private final void ci() {
        Bh().f36885p.post(new Runnable() { // from class: com.tplink.iot.devices.camerahub.view.b
            @Override // java.lang.Runnable
            public final void run() {
                CameraHubDetailActivity.di(this.f39660a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(CameraHubDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        View viewC = this$0.Bh().f36885p.c(101);
        View viewFindViewById = viewC != null ? viewC.findViewById(R.id.iv_feature_icon) : null;
        if (viewC == null || viewFindViewById == null) {
            return;
        }
        this$0.Ch().s(viewC, viewFindViewById);
    }

    private final void ei() {
        if (Eh().getIsUserRoleTypeDevice()) {
            CardView cardView = getMBinding().f26042b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardUserDevice");
            cardView.setVisibility(0);
        } else {
            CardView cardView2 = getMBinding().f26042b;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardUserDevice");
            cardView2.setVisibility(8);
            fi();
        }
    }

    private final void fi() {
        CardView cardView = getMBinding().f26041a;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        cardView.setVisibility(Eh().s0() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ji() {
        ScrollLayout scrollLayoutFh = Fh();
        if (scrollLayoutFh.getCurrentStatus() == ScrollLayout.Status.OPENED) {
            scrollLayoutFh.m();
        } else if (scrollLayoutFh.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
            scrollLayoutFh.o();
        }
    }

    private final void ki() {
        if (!Eh().getIsSirenOn().get()) {
            getMBinding().f26050o.setBackgroundResource(R.drawable.bg_detail_off);
        } else {
            if ((getMBinding().f26050o.getBackground() instanceof TransitionDrawable) && this.mIsBgTransition) {
                return;
            }
            getMBinding().f26050o.setBackgroundResource(R.mipmap.plug_detail_bg_on);
        }
    }

    private final void li() {
        if (Eh().getIsSirenOn().get()) {
            return;
        }
        Dh().f36894a.d();
    }

    private final void mi() {
        if (!Eh().getIsSirenOn().get()) {
            Dh().f36900g.h();
            return;
        }
        LottieAnimationView updateSirenLottieAnimationView$lambda$12 = Dh().f36900g;
        kotlin.jvm.internal.j.g(updateSirenLottieAnimationView$lambda$12, "updateSirenLottieAnimationView$lambda$12");
        if ((updateSirenLottieAnimationView$lambda$12.getVisibility() == 0) && updateSirenLottieAnimationView$lambda$12.n()) {
            return;
        }
        updateSirenLottieAnimationView$lambda$12.setProgress(0.0f);
        updateSirenLottieAnimationView$lambda$12.setVisibility(0);
        updateSirenLottieAnimationView$lambda$12.q();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39652p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39652p;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_camera_hub_detail;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f26053r);
        ai();
        ei();
        Dh().f36894a.setIsAutoStop(true);
        Yh();
        Lh();
        DeviceFavoriteFeature.INSTANCE.a(this, getMDeviceIdMD5(), true, Bh().f36877c, Bh().f36886q, this);
        DeviceShareFeature.INSTANCE.a(this, getMDeviceIdMD5(), Bh().f36888s, Bh().f36880f);
        Ch().q(Eh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
        Ch().p(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity.initView.1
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
                CameraHubDetailActivity.this.Ch().i();
                CameraHubDetailActivity.this.r7(101);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        Eh().T();
        Eh().p0();
        Eh().i0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_pull_up_down) {
            ji();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            gotoActivityByDeviceIdMD5(CameraHubSettingsActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only) {
            CameraCloudConnectActivity.jh(this, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_siren_switcher) {
            Mh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_alarm_type) {
            Rh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_child_device) {
            Sh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_alarm_log) {
            Qh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sdcard) {
            Xh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_playback) {
            Wh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_faq_feedback) {
            Ih();
            uo.i.F();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Dh().f36894a.d();
        Zh(false);
        Eh().L();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Zh(true);
        Eh().j0();
        Eh().d0();
    }

    @Override // com.tplink.iot.widget.viewgroup.MultiFeaturesGridView.e
    public void r7(int i11) {
        if (i11 == 100) {
            FeaturedActionHostActivity.INSTANCE.a(this, getMDeviceIdMD5(), EnumDeviceType.TAPO_HUB.getDeviceType(), Eh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
        } else {
            if (i11 != 101) {
                return;
            }
            Sh();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        ActivityCameraHubDetailBinding mBinding = getMBinding();
        mBinding.e(this);
        mBinding.d(Eh());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LocalControlRefreshTimer.INSTANCE.a(this, Eh().getRefreshHelper(), 10);
        LiveData<BaseALIoTDevice> liveDataP = Eh().P();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity.subscribeToViewModel.1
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
                CameraHubDetailActivity.this.mBaseALIoTDevice = baseALIoTDevice;
            }
        };
        liveDataP.observe(this, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubDetailActivity.gi(lVar, obj);
            }
        });
        LiveData<SirenStatusResult> liveDataL0 = Eh().l0();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        liveDataL0.observe(this, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubDetailActivity.hi(anonymousClass2, obj);
            }
        });
        Eh().getIsSirenOn().addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity.subscribeToViewModel.3
            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public void onPropertyChanged(Observable observable, int i11) {
                qb0.a.q("CameraHub", "sirenStatusResult: " + CameraHubDetailActivity.this.Eh().getIsSirenOn().get());
                CameraHubDetailActivity.this.Yh();
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataQ = Eh().Q();
        final AnonymousClass4 anonymousClass4 = new AnonymousClass4(this);
        liveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.devices.camerahub.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubDetailActivity.ii(anonymousClass4, obj);
            }
        });
    }

    /* JADX INFO: compiled from: CameraHubDetailActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/devices/camerahub/view/CameraHubDetailActivity$b", "Lcom/yinglan/scrolllayout/ScrollLayout$f;", "", "currentProgress", "Lpf0/j;", "b", "Lcom/yinglan/scrolllayout/ScrollLayout$Status;", "currentStatus", "a", "", "top", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ScrollLayout.f {
        b() {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status currentStatus) {
            kotlin.jvm.internal.j.h(currentStatus, "currentStatus");
            if (currentStatus == ScrollLayout.Status.OPENED) {
                CameraHubDetailActivity.this.Ah().setImageResource(R.mipmap.ic_pull_up);
            } else if (currentStatus == ScrollLayout.Status.CLOSED) {
                CameraHubDetailActivity.this.Ah().setImageResource(R.mipmap.ic_pull_down);
            }
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void b(float f11) {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void c(int i11) {
        }
    }
}
