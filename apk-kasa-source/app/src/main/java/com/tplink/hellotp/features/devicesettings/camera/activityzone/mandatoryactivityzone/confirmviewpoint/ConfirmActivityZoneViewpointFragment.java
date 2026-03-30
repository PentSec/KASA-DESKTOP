package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.confirmviewpoint;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.confirmviewpoint.ConfirmActivityZoneViewpointFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.reviewactivityzone.ReviewActivityZoneFragment;
import com.tplink.hellotp.features.media.snapshotpreview.CameraSnapshotView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import java.util.LinkedHashMap;
import java.util.Map;
import ji.q;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import xk.b;
import ze.a;
import ze.e;

/* JADX INFO: compiled from: ConfirmActivityZoneViewpointFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\t*\u0001/\u0018\u0000 52\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u00016B\u0007¢\u0006\u0004\b3\u00104J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00067"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/confirmviewpoint/ConfirmActivityZoneViewpointFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lze/b;", "Lze/a;", "Lpf0/j;", "Sd", "Landroid/content/Context;", "context", "onAttach", "Od", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "onPause", "n9", "Kf", "", "show", "e", "Lcom/tplinkra/iot/devices/DeviceContext;", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/media/snapshotpreview/CameraSnapshotView;", "k", "Lcom/tplink/hellotp/features/media/snapshotpreview/CameraSnapshotView;", "cameraSnapshotView", "Lxk/a;", "o", "Lxk/a;", "viewDelegate", "Lcom/tplink/hellotp/features/device/camera/livestream/LiveStreamComponentView;", "p", "Lcom/tplink/hellotp/features/device/camera/livestream/LiveStreamComponentView;", "liveStreamComponentView", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "q", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "activityDelegate", "com/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/confirmviewpoint/ConfirmActivityZoneViewpointFragment$b", "r", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/confirmviewpoint/ConfirmActivityZoneViewpointFragment$b;", "mediaRendererListener", "<init>", "()V", "v", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ConfirmActivityZoneViewpointFragment extends AbstractMvpFragment<ze.b, a> implements ze.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f16004w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f16005x;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CameraSnapshotView cameraSnapshotView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private xk.a viewDelegate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private LiveStreamComponentView liveStreamComponentView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b activityDelegate;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f16012s = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final b mediaRendererListener = new b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.confirmviewpoint.ConfirmActivityZoneViewpointFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConfirmActivityZoneViewpointFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/confirmviewpoint/ConfirmActivityZoneViewpointFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/confirmviewpoint/ConfirmActivityZoneViewpointFragment;", "c", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "a", "", "DEFAULT_PRESET_INDEX", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return ConfirmActivityZoneViewpointFragment.f16005x;
        }

        public final String b() {
            return ConfirmActivityZoneViewpointFragment.f16004w;
        }

        public final ConfirmActivityZoneViewpointFragment c(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceContext.getDeviceId());
            ConfirmActivityZoneViewpointFragment confirmActivityZoneViewpointFragment = new ConfirmActivityZoneViewpointFragment();
            confirmActivityZoneViewpointFragment.setArguments(bundle);
            return confirmActivityZoneViewpointFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = ConfirmActivityZoneViewpointFragment.class.getSimpleName();
        f16004w = simpleName;
        f16005x = simpleName + "_EXTRA_DEVICE_ID";
    }

    private final void Sd() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(f16005x) : null;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        DeviceContext deviceContextZ = this.f21517a.c().z(string);
        j.g(deviceContextZ, "app.appManager.getDeviceContext(deviceId)");
        this.deviceContext = deviceContextZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(ConfirmActivityZoneViewpointFragment this$0, View view) {
        j.h(this$0, "this$0");
        String string = this$0.getString(p.patrol_viewpoint_default_name, 1);
        j.g(string, "getString(R.string.patro…me, DEFAULT_PRESET_INDEX)");
        a presenter = this$0.getPresenter();
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        presenter.t3(deviceContext, 1, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(ConfirmActivityZoneViewpointFragment this$0, View view) {
        j.h(this$0, "this$0");
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar = this$0.activityDelegate;
        if (bVar != null) {
            bVar.n4();
        }
    }

    @Override // ze.b
    public void Kf() {
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar;
        if (getView() == null || (bVar = this.activityDelegate) == null) {
            return;
        }
        bVar.D2();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a appConfig = zd0.a.s(getContext());
        j.g(appConfig, "appConfig");
        return new e(appConfig);
    }

    public void _$_clearFindViewByIdCache() {
        this.f16012s.clear();
    }

    @Override // ze.b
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

    @Override // ze.b
    public void n9() {
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b bVar = this.activityDelegate;
        if (bVar != null) {
            ReviewActivityZoneFragment.Companion companion = ReviewActivityZoneFragment.INSTANCE;
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext == null) {
                j.y("deviceContext");
                deviceContext = null;
            }
            bVar.L2(companion.d(deviceContext, 1), companion.c());
        }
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
        View viewInflate = inflater.inflate(u7.j.fragment_confirm_mandatory_viewpoint, container, false);
        Sd();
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
        LiveStreamComponentView liveStreamComponentView = this.liveStreamComponentView;
        DeviceContext deviceContext = null;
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
        DeviceContext deviceContext2 = this.deviceContext;
        if (deviceContext2 == null) {
            j.y("deviceContext");
        } else {
            deviceContext = deviceContext2;
        }
        liveStreamComponentView2.M(deviceContext);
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
        View viewFindViewById2 = view.findViewById(i.live_stream_component_view);
        j.f(viewFindViewById2, "null cannot be cast to non-null type com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView");
        LiveStreamComponentView liveStreamComponentView2 = (LiveStreamComponentView) viewFindViewById2;
        this.liveStreamComponentView = liveStreamComponentView2;
        if (liveStreamComponentView2 == null) {
            j.y("liveStreamComponentView");
        } else {
            liveStreamComponentView = liveStreamComponentView2;
        }
        liveStreamComponentView.setMediaRendererListener(this.mediaRendererListener);
        xk.a aVar = new xk.a(view);
        this.viewDelegate = aVar;
        aVar.d(new b.C0802b().f0(getString(p.mandatory_activity_zone_confirm_viewpoint)).c0(getString(p.mandatory_activity_zone_confirm_viewpoint_desc)).V(getString(p.button_sounds_good)).T(new View.OnClickListener() { // from class: ze.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConfirmActivityZoneViewpointFragment.Wd(this.f93802a, view2);
            }
        }).R(new View.OnClickListener() { // from class: ze.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConfirmActivityZoneViewpointFragment.ce(this.f93803a, view2);
            }
        }).E());
    }

    /* JADX INFO: compiled from: ConfirmActivityZoneViewpointFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/confirmviewpoint/ConfirmActivityZoneViewpointFragment$b", "Lji/q;", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "Lpf0/j;", "r1", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "", "hasDecodingStarted", "Yb", "B1", "switchedToSoftwareDecoder", "f9", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
                CameraSnapshotView cameraSnapshotView = ConfirmActivityZoneViewpointFragment.this.cameraSnapshotView;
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
