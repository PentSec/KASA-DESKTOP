package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.reviewactivityzone;

import af.a;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivity;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.reviewactivityzone.ReviewActivityZoneFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.setupcomplete.MandatoryActivityZoneSetupCompleteFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.hellotp.features.media.snapshotpreview.CameraSnapshotView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ji.q;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: ReviewActivityZoneFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\t*\u0001E\u0018\u0000 K2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001LB\u0007¢\u0006\u0004\bI\u0010JJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0016\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\u001a\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0016\u0010 \u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010!\u001a\u00020\u0004H\u0016J\b\u0010\"\u001a\u00020\u0004H\u0016R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006M"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Laf/b;", "Laf/a;", "Lpf0/j;", "je", "me", "xe", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "ve", "le", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "Landroid/content/Context;", "context", "onAttach", "fe", "view", "onViewCreated", "onResume", "onPause", "", "show", "e", "r", "cf", "xa", "Lcom/tplinkra/iot/devices/DeviceContext;", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/media/snapshotpreview/CameraSnapshotView;", "k", "Lcom/tplink/hellotp/features/media/snapshotpreview/CameraSnapshotView;", "cameraSnapshotView", "Lxk/a;", "o", "Lxk/a;", "viewDelegate", "Lcom/tplink/hellotp/features/device/camera/livestream/LiveStreamComponentView;", "p", "Lcom/tplink/hellotp/features/device/camera/livestream/LiveStreamComponentView;", "liveStreamComponentView", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "q", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "viewPortLayout", "Landroid/view/TextureView;", "Landroid/view/TextureView;", "liveTextureView", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "s", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "activityDelegate", "", "v", "Ljava/lang/Integer;", "presetIndex", "w", "Z", "hasEditedActivityZone", "com/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment$b", "x", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment$b;", "mediaRendererListener", "<init>", "()V", "z", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ReviewActivityZoneFragment extends AbstractMvpFragment<af.b, a> implements af.b {
    private static final String A;
    private static final String B;
    private static final String H;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CameraSnapshotView cameraSnapshotView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private xk.a viewDelegate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private LiveStreamComponentView liveStreamComponentView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ViewPortLayout viewPortLayout;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private TextureView liveTextureView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b activityDelegate;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Integer presetIndex;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean hasEditedActivityZone;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f16027y = new LinkedHashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final b mediaRendererListener = new b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.reviewactivityzone.ReviewActivityZoneFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ReviewActivityZoneFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "presetIndex", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment;", "d", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "a", "EXTRA_PRESET_INDEX", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ ReviewActivityZoneFragment e(Companion companion, DeviceContext deviceContext, Integer num, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                num = null;
            }
            return companion.d(deviceContext, num);
        }

        public final String a() {
            return ReviewActivityZoneFragment.B;
        }

        public final String b() {
            return ReviewActivityZoneFragment.H;
        }

        public final String c() {
            return ReviewActivityZoneFragment.A;
        }

        public final ReviewActivityZoneFragment d(DeviceContext deviceContext, Integer presetIndex) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            if (presetIndex != null) {
                bundle.putInt(ReviewActivityZoneFragment.INSTANCE.b(), presetIndex.intValue());
            }
            bundle.putString(a(), deviceContext.getDeviceId());
            ReviewActivityZoneFragment reviewActivityZoneFragment = new ReviewActivityZoneFragment();
            reviewActivityZoneFragment.setArguments(bundle);
            return reviewActivityZoneFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ReviewActivityZoneFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment$c", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ViewTreeObserver.OnPreDrawListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            LiveStreamComponentView liveStreamComponentView = ReviewActivityZoneFragment.this.liveStreamComponentView;
            ViewPortLayout viewPortLayout = null;
            if (liveStreamComponentView == null) {
                j.y("liveStreamComponentView");
                liveStreamComponentView = null;
            }
            liveStreamComponentView.getViewTreeObserver().removeOnPreDrawListener(this);
            ViewPortLayout viewPortLayout2 = ReviewActivityZoneFragment.this.viewPortLayout;
            if (viewPortLayout2 == null) {
                j.y("viewPortLayout");
                viewPortLayout2 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewPortLayout2.getLayoutParams();
            TextureView textureView = ReviewActivityZoneFragment.this.liveTextureView;
            if (textureView == null) {
                j.y("liveTextureView");
                textureView = null;
            }
            if (textureView.getLayoutParams() == null) {
                return true;
            }
            TextureView textureView2 = ReviewActivityZoneFragment.this.liveTextureView;
            if (textureView2 == null) {
                j.y("liveTextureView");
                textureView2 = null;
            }
            layoutParams.height = textureView2.getLayoutParams().height;
            ViewPortLayout viewPortLayout3 = ReviewActivityZoneFragment.this.viewPortLayout;
            if (viewPortLayout3 == null) {
                j.y("viewPortLayout");
            } else {
                viewPortLayout = viewPortLayout3;
            }
            viewPortLayout.setLayoutParams(layoutParams);
            return true;
        }
    }

    static {
        String simpleName = ReviewActivityZoneFragment.class.getSimpleName();
        A = simpleName;
        B = simpleName + "_EXTRA_DEVICE_ID";
        H = simpleName + "_EXTRA_PRESET_INDEX";
    }

    private final void je() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(B) : null;
        if (!TextUtils.isEmpty(string)) {
            DeviceContext deviceContextZ = this.f21517a.c().z(string);
            j.g(deviceContextZ, "app.appManager.getDeviceContext(deviceId)");
            this.deviceContext = deviceContextZ;
        }
        Bundle arguments2 = getArguments();
        this.presetIndex = arguments2 != null ? Integer.valueOf(arguments2.getInt(H)) : null;
    }

    private final DetectArea le() {
        DetectArea detectArea = new DetectArea();
        detectArea.setXCoordinates(xe.c.f92734c);
        detectArea.setYCoordinates(xe.c.f92735d);
        return detectArea;
    }

    private final void me() {
        ViewPortLayout viewPortLayout = this.viewPortLayout;
        DeviceContext deviceContext = null;
        if (viewPortLayout == null) {
            j.y("viewPortLayout");
            viewPortLayout = null;
        }
        if (viewPortLayout.getViewPortCount() != 1) {
            com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar = this.activityDelegate;
            if (bVar != null) {
                MandatoryActivityZoneSetupCompleteFragment.Companion companion = MandatoryActivityZoneSetupCompleteFragment.INSTANCE;
                DeviceContext deviceContext2 = this.deviceContext;
                if (deviceContext2 == null) {
                    j.y("deviceContext");
                } else {
                    deviceContext = deviceContext2;
                }
                String deviceId = deviceContext.getDeviceId();
                j.g(deviceId, "deviceContext.deviceId");
                bVar.L2(companion.c(deviceId), companion.b());
                return;
            }
            return;
        }
        DetectArea[] detectAreaArr = new DetectArea[1];
        ViewPortLayout viewPortLayout2 = this.viewPortLayout;
        if (viewPortLayout2 == null) {
            j.y("viewPortLayout");
            viewPortLayout2 = null;
        }
        RectF contentRect = viewPortLayout2.getContentRect();
        ViewPortLayout viewPortLayout3 = this.viewPortLayout;
        if (viewPortLayout3 == null) {
            j.y("viewPortLayout");
            viewPortLayout3 = null;
        }
        detectAreaArr[0] = xe.c.a(contentRect, viewPortLayout3.getViewPorts().get(0).a());
        List<DetectArea> listN = r.n(detectAreaArr);
        if (!this.hasEditedActivityZone && xe.c.i(listN, true)) {
            ve(listN);
            return;
        }
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar2 = this.activityDelegate;
        if (bVar2 != null) {
            MandatoryActivityZoneSetupCompleteFragment.Companion companion2 = MandatoryActivityZoneSetupCompleteFragment.INSTANCE;
            DeviceContext deviceContext3 = this.deviceContext;
            if (deviceContext3 == null) {
                j.y("deviceContext");
            } else {
                deviceContext = deviceContext3;
            }
            String deviceId2 = deviceContext.getDeviceId();
            j.g(deviceId2, "deviceContext.deviceId");
            bVar2.L2(companion2.c(deviceId2), companion2.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(ReviewActivityZoneFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.xe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(ReviewActivityZoneFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.me();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(ReviewActivityZoneFragment this$0, View view) {
        j.h(this$0, "this$0");
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar = this$0.activityDelegate;
        if (bVar != null) {
            bVar.n4();
        }
    }

    private final void ve(List<DetectArea> list) {
        a presenter = getPresenter();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        presenter.u6(deviceContext, list, this.presetIndex);
    }

    private final void xe() {
        Integer num = this.presetIndex;
        DeviceContext deviceContext = null;
        if (num != null) {
            FragmentActivity activity = getActivity();
            DeviceContext deviceContext2 = this.deviceContext;
            if (deviceContext2 == null) {
                j.y("deviceContext");
            } else {
                deviceContext = deviceContext2;
            }
            KCActivityZoneSettingActivity.Ih(activity, deviceContext, num.intValue(), -1);
        } else {
            FragmentActivity activity2 = getActivity();
            DeviceContext deviceContext3 = this.deviceContext;
            if (deviceContext3 == null) {
                j.y("deviceContext");
            } else {
                deviceContext = deviceContext3;
            }
            KCActivityZoneSettingActivity.Hh(activity2, deviceContext, -1);
        }
        this.hasEditedActivityZone = true;
    }

    public void _$_clearFindViewByIdCache() {
        this.f16027y.clear();
    }

    @Override // af.b
    public void cf() {
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar = this.activityDelegate;
        if (bVar != null) {
            bVar.D2();
        }
    }

    @Override // af.b
    public void e(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                FragmentActivity activity = getActivity();
                j.f(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                ln.b.d((AppCompatActivity) activity, ln.b.f82009a, true);
            } else {
                FragmentActivity activity2 = getActivity();
                j.f(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                ln.b.g((AppCompatActivity) activity2, ln.b.f82009a);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: fe, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new af.f(aVarS);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b) {
            KeyEventDispatcher.Component activity = getActivity();
            j.f(activity, "null cannot be cast to non-null type com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneActivityDelegate");
            this.activityDelegate = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(u7.j.fragment_review_activity_zone, container, false);
        je();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        LiveStreamComponentView liveStreamComponentView = this.liveStreamComponentView;
        if (liveStreamComponentView == null) {
            j.y("liveStreamComponentView");
            liveStreamComponentView = null;
        }
        liveStreamComponentView.E();
        super.onPause();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        a presenter = getPresenter();
        DeviceContext deviceContext = this.deviceContext;
        DeviceContext deviceContext2 = null;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        presenter.d(deviceContext, this.presetIndex);
        LiveStreamComponentView liveStreamComponentView = this.liveStreamComponentView;
        if (liveStreamComponentView == null) {
            j.y("liveStreamComponentView");
            liveStreamComponentView = null;
        }
        liveStreamComponentView.c5(true);
        LiveStreamComponentView liveStreamComponentView2 = this.liveStreamComponentView;
        if (liveStreamComponentView2 == null) {
            j.y("liveStreamComponentView");
            liveStreamComponentView2 = null;
        }
        DeviceContext deviceContext3 = this.deviceContext;
        if (deviceContext3 == null) {
            j.y("deviceContext");
        } else {
            deviceContext2 = deviceContext3;
        }
        liveStreamComponentView2.M(deviceContext2);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.camera_snapshot_view);
        j.f(viewFindViewById, "null cannot be cast to non-null type com.tplink.hellotp.features.media.snapshotpreview.CameraSnapshotView");
        CameraSnapshotView cameraSnapshotView = (CameraSnapshotView) viewFindViewById;
        this.cameraSnapshotView = cameraSnapshotView;
        LiveStreamComponentView liveStreamComponentView = null;
        if (cameraSnapshotView == null) {
            j.y("cameraSnapshotView");
            cameraSnapshotView = null;
        }
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        cameraSnapshotView.c(deviceContext.getDeviceId(), true);
        View viewFindViewById2 = view.findViewById(i.layout_viewport);
        j.g(viewFindViewById2, "view.findViewById(R.id.layout_viewport)");
        this.viewPortLayout = (ViewPortLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(i.live_view);
        j.g(viewFindViewById3, "view.findViewById(R.id.live_view)");
        this.liveTextureView = (TextureView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(i.live_stream_component_view);
        j.f(viewFindViewById4, "null cannot be cast to non-null type com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView");
        LiveStreamComponentView liveStreamComponentView2 = (LiveStreamComponentView) viewFindViewById4;
        this.liveStreamComponentView = liveStreamComponentView2;
        if (liveStreamComponentView2 == null) {
            j.y("liveStreamComponentView");
            liveStreamComponentView2 = null;
        }
        liveStreamComponentView2.setMediaRendererListener(this.mediaRendererListener);
        LiveStreamComponentView liveStreamComponentView3 = this.liveStreamComponentView;
        if (liveStreamComponentView3 == null) {
            j.y("liveStreamComponentView");
        } else {
            liveStreamComponentView = liveStreamComponentView3;
        }
        liveStreamComponentView.getViewTreeObserver().addOnPreDrawListener(new c());
        xk.a aVar = new xk.a(view);
        this.viewDelegate = aVar;
        aVar.d(new b.C0802b().f0(getString(p.mandatory_activity_zone_review_activity_zone)).c0(getString(p.mandatory_activity_zone_review_activity_zone_desc)).V(getString(p.button_sounds_good)).L(getString(p.mandatory_activity_zone_edit_activity_zone)).J(new View.OnClickListener() { // from class: af.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReviewActivityZoneFragment.ne(this.f409a, view2);
            }
        }).T(new View.OnClickListener() { // from class: af.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReviewActivityZoneFragment.pe(this.f410a, view2);
            }
        }).R(new View.OnClickListener() { // from class: af.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReviewActivityZoneFragment.re(this.f411a, view2);
            }
        }).E());
    }

    @Override // af.b
    public void r(List<DetectArea> detectAreaList) {
        j.h(detectAreaList, "detectAreaList");
        ViewPortLayout viewPortLayout = null;
        if (this.hasEditedActivityZone || !xe.c.h(detectAreaList)) {
            ViewPortLayout viewPortLayout2 = this.viewPortLayout;
            if (viewPortLayout2 == null) {
                j.y("viewPortLayout");
                viewPortLayout2 = null;
            }
            RectF contentRect = viewPortLayout2.getContentRect();
            ViewPortLayout viewPortLayout3 = this.viewPortLayout;
            if (viewPortLayout3 == null) {
                j.y("viewPortLayout");
                viewPortLayout3 = null;
            }
            viewPortLayout3.Q();
            Iterator<DetectArea> it = detectAreaList.iterator();
            while (it.hasNext()) {
                List<hf.a> listB = xe.c.b(contentRect, it.next());
                j.g(listB, "convert(contentRect, area)");
                ViewPortLayout viewPortLayout4 = this.viewPortLayout;
                if (viewPortLayout4 == null) {
                    j.y("viewPortLayout");
                    viewPortLayout4 = null;
                }
                viewPortLayout4.b(listB);
            }
        } else {
            ViewPortLayout viewPortLayout5 = this.viewPortLayout;
            if (viewPortLayout5 == null) {
                j.y("viewPortLayout");
                viewPortLayout5 = null;
            }
            viewPortLayout5.Q();
            DetectArea detectAreaLe = le();
            ViewPortLayout viewPortLayout6 = this.viewPortLayout;
            if (viewPortLayout6 == null) {
                j.y("viewPortLayout");
                viewPortLayout6 = null;
            }
            List<hf.a> listB2 = xe.c.b(viewPortLayout6.getContentRect(), detectAreaLe);
            j.g(listB2, "convert(contentRect, detectArea)");
            ViewPortLayout viewPortLayout7 = this.viewPortLayout;
            if (viewPortLayout7 == null) {
                j.y("viewPortLayout");
                viewPortLayout7 = null;
            }
            viewPortLayout7.b(listB2);
        }
        ViewPortLayout viewPortLayout8 = this.viewPortLayout;
        if (viewPortLayout8 == null) {
            j.y("viewPortLayout");
        } else {
            viewPortLayout = viewPortLayout8;
        }
        viewPortLayout.V();
    }

    @Override // af.b
    public void xa() {
        e(false);
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar = this.activityDelegate;
        if (bVar != null) {
            MandatoryActivityZoneSetupCompleteFragment.Companion companion = MandatoryActivityZoneSetupCompleteFragment.INSTANCE;
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext == null) {
                j.y("deviceContext");
                deviceContext = null;
            }
            String deviceId = deviceContext.getDeviceId();
            j.g(deviceId, "deviceContext.deviceId");
            bVar.L2(companion.c(deviceId), companion.b());
        }
    }

    /* JADX INFO: compiled from: ReviewActivityZoneFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/reviewactivityzone/ReviewActivityZoneFragment$b", "Lji/q;", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "Lpf0/j;", "r1", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "", "hasDecodingStarted", "Yb", "B1", "switchedToSoftwareDecoder", "f9", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements q {
        b() {
        }

        @Override // ji.q
        public void B1(MediaStreamResponse response) {
            j.h(response, "response");
        }

        @Override // ji.q
        public void Yb(MediaData mediaData, boolean z11) {
            if (mediaData != null) {
                CameraSnapshotView cameraSnapshotView = ReviewActivityZoneFragment.this.cameraSnapshotView;
                if (cameraSnapshotView == null) {
                    j.y("cameraSnapshotView");
                    cameraSnapshotView = null;
                }
                cameraSnapshotView.setVisibility(4);
            }
        }

        @Override // ji.q
        public void r1(MediaStreamResponse response) {
            j.h(response, "response");
        }

        @Override // ji.q
        public void f9(boolean z11) {
        }
    }
}
