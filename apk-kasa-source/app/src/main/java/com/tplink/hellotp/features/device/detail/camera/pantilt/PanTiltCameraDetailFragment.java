package com.tplink.hellotp.features.device.detail.camera.pantilt;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.livetimestamp.LiveTimestampView;
import com.tplink.hellotp.features.device.detail.camera.pantilt.controlpanel.PanTiltCameraControlPanel;
import com.tplink.hellotp.features.device.detail.camera.pantilt.joystickcontrol.PanTiltControlComponentView;
import com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionItemViewModel;
import com.tplink.hellotp.features.device.detail.camera.pantilt.preset.CameraPresetSelectionView;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.ToolbarPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.events.EventConstants;
import en.a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import yf0.l;
import yn.c;
import ze0.q;

/* JADX INFO: compiled from: PanTiltCameraDetailFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\b*\u0001d\u0018\u0000 j2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u0005:\u0001/B\u0007¢\u0006\u0004\bh\u0010iJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\u001a\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014J\b\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\u0003H\u0016J\b\u0010$\u001a\u00020\bH\u0014J\b\u0010%\u001a\u00020\bH\u0014J\b\u0010&\u001a\u00020\bH\u0014J\b\u0010'\u001a\u00020\bH\u0014J\u0018\u0010*\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0013H\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u000fH\u0016J\u0018\u00102\u001a\u00020\b2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020+H\u0016J\u0010\u00104\u001a\u00020\b2\u0006\u00103\u001a\u00020+H\u0016J\b\u00105\u001a\u00020\bH\u0016J\b\u00106\u001a\u00020\bH\u0016J$\u0010;\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u00020\u00132\b\u0010:\u001a\u0004\u0018\u00010\u001cH\u0016J\u0018\u0010?\u001a\u00020\b2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020+H\u0016J\b\u0010@\u001a\u00020\u0013H\u0016R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010JR\u0016\u0010V\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010JR\u001c\u0010Z\u001a\n W*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010JR\u0018\u0010c\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006k"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/camera/common/AbstractCameraDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/d;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/c;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "Len/a$d;", "Ldc/a;", "ci", "Lpf0/j;", "gi", "pi", "ei", "hi", "ri", "fi", "", HitTask.PushType.MESSAGE, "mi", "ji", "", "updatedPresetId", "ki", "triggeredBy", "oi", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "li", "Xf", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "cg", "onResume", "bi", "gh", "fh", "hh", "xh", "angle", "strength", "onMove", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Q5", "errorMsg", "a", "isRectify", "showMsg", "e7", "isSuccess", "B7", "onDestroy", "onPause", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "position", "v", "W9", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "hasDecodingStarted", "Yb", "Wf", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/controlpanel/PanTiltCameraControlPanel;", "J4", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/controlpanel/PanTiltCameraControlPanel;", "panTiltCameraControlPanel", "Lec/a;", "K4", "Lec/a;", "cameraStatusListener", "L4", "Z", "isInPatrolMode", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionView;", "M4", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionView;", "presetsView", "N4", "I", "currentPresetId", "O4", "isShowingOnPatrolDialog", "P4", "inRectifyMode", "kotlin.jvm.PlatformType", "Q4", "Ljava/lang/String;", "TAG", "Lio/reactivex/disposables/b;", "R4", "Lio/reactivex/disposables/b;", "disposable", "S4", "isShowingMotorRectifyToast", "T4", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/b;", "doneClickListener", "com/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$b", "U4", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$b;", "cameraPresetItemClickListener", "<init>", "()V", "W4", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PanTiltCameraDetailFragment extends AbstractCameraDetailFragment<com.tplink.hellotp.features.device.detail.camera.pantilt.d, com.tplink.hellotp.features.device.detail.camera.pantilt.c> implements com.tplink.hellotp.features.device.detail.camera.pantilt.d, PanTiltControlComponentView.b, a.d {

    /* JADX INFO: renamed from: W4, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: J4, reason: from kotlin metadata */
    private PanTiltCameraControlPanel panTiltCameraControlPanel;

    /* JADX INFO: renamed from: K4, reason: from kotlin metadata */
    private ec.a cameraStatusListener;

    /* JADX INFO: renamed from: L4, reason: from kotlin metadata */
    private boolean isInPatrolMode;

    /* JADX INFO: renamed from: M4, reason: from kotlin metadata */
    private CameraPresetSelectionView presetsView;

    /* JADX INFO: renamed from: O4, reason: from kotlin metadata */
    private boolean isShowingOnPatrolDialog;

    /* JADX INFO: renamed from: P4, reason: from kotlin metadata */
    private boolean inRectifyMode;

    /* JADX INFO: renamed from: R4, reason: from kotlin metadata */
    private io.reactivex.disposables.b disposable;

    /* JADX INFO: renamed from: S4, reason: from kotlin metadata */
    private boolean isShowingMotorRectifyToast;

    /* JADX INFO: renamed from: T4, reason: from kotlin metadata */
    private com.tplink.hellotp.features.device.detail.camera.pantilt.b doneClickListener;
    public Map<Integer, View> V4 = new LinkedHashMap();

    /* JADX INFO: renamed from: N4, reason: from kotlin metadata */
    private int currentPresetId = -1;

    /* JADX INFO: renamed from: Q4, reason: from kotlin metadata */
    private final String TAG = PanTiltCameraDetailFragment.class.getSimpleName();

    /* JADX INFO: renamed from: U4, reason: from kotlin metadata */
    private final b cameraPresetItemClickListener = new b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.pantilt.PanTiltCameraDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PanTiltCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "isWatchLive", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment;", "a", "isOnlyAddViewPort", "b", "", "TIME_OUT_MIN", "J", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PanTiltCameraDetailFragment a(DeviceContext deviceContext, boolean isWatchLive) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            bundle.putBoolean("EXTRA_IS_WATCH_LIVE", isWatchLive);
            PanTiltCameraDetailFragment panTiltCameraDetailFragment = new PanTiltCameraDetailFragment();
            panTiltCameraDetailFragment.setArguments(bundle);
            return panTiltCameraDetailFragment;
        }

        public final PanTiltCameraDetailFragment b(DeviceContext deviceContext, boolean isWatchLive, boolean isOnlyAddViewPort) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            bundle.putBoolean("EXTRA_IS_WATCH_LIVE", isWatchLive);
            bundle.putBoolean("EXTRA_IS_ONLY_ADD_VIEW_PORT", isOnlyAddViewPort);
            PanTiltCameraDetailFragment panTiltCameraDetailFragment = new PanTiltCameraDetailFragment();
            panTiltCameraDetailFragment.setArguments(bundle);
            return panTiltCameraDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PanTiltCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$b", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/a;", "", "position", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements a {
        b() {
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.a
        public boolean a(int position) {
            if (!PanTiltCameraDetailFragment.this.isInPatrolMode && !PanTiltCameraDetailFragment.this.inRectifyMode) {
                return false;
            }
            if (PanTiltCameraDetailFragment.this.inRectifyMode && !PanTiltCameraDetailFragment.this.isShowingMotorRectifyToast) {
                PanTiltCameraDetailFragment panTiltCameraDetailFragment = PanTiltCameraDetailFragment.this;
                String string = panTiltCameraDetailFragment.getString(p.cloud_terrace_correcting_hint);
                j.g(string, "getString(R.string.cloud_terrace_correcting_hint)");
                panTiltCameraDetailFragment.mi(string);
            }
            if (!PanTiltCameraDetailFragment.this.isInPatrolMode) {
                return true;
            }
            PanTiltCameraDetailFragment.this.oi("device_detail_preset");
            return true;
        }
    }

    /* JADX INFO: compiled from: PanTiltCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f13217b;

        d(String str) {
            this.f13217b = str;
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            com.tplink.hellotp.features.device.detail.camera.pantilt.c cVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.c) ((AbstractMvpFragment) PanTiltCameraDetailFragment.this).f22611g;
            DeviceContext deviceContext = ((AbstractCameraDetailFragment) PanTiltCameraDetailFragment.this).A;
            j.g(deviceContext, "deviceContext");
            cVar.c6(deviceContext, false, this.f13217b);
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: PanTiltCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$e", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements c.b {
        e() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: PanTiltCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$f", "Lcom/google/android/material/snackbar/Snackbar$Callback;", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "onDismissed", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends Snackbar.Callback {
        f() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        public void onDismissed(Snackbar snackbar, int i11) {
            super.onDismissed(snackbar, i11);
            PanTiltCameraDetailFragment.this.isShowingOnPatrolDialog = false;
        }
    }

    private final dc.a ci() {
        DeviceContext deviceContext = this.A;
        j.g(deviceContext, "deviceContext");
        return new dc.a(deviceContext, this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(PanTiltCameraDetailFragment this$0, View view) {
        j.h(this$0, "this$0");
        com.tplink.hellotp.features.device.detail.camera.pantilt.b bVar = this$0.doneClickListener;
        if (bVar != null) {
            bVar.W8();
        }
    }

    private final void ei() {
        fc.a.b().e(Boolean.TRUE);
        this.inRectifyMode = true;
    }

    private final void fi() {
        fc.a.b().e(Boolean.FALSE);
        ri();
        this.inRectifyMode = false;
    }

    private final void gi() {
        if (getView() != null) {
            oi("device_detail_joystick");
        }
    }

    private final void hi() {
        io.reactivex.disposables.b bVar = this.disposable;
        if (bVar != null) {
            boolean z11 = false;
            if (bVar != null && !bVar.isDisposed()) {
                z11 = true;
            }
            if (z11) {
                r.a(this.TAG, "refreshing");
                return;
            }
        }
        r.a(this.TAG, "start refresh");
        q<Long> qVarC0 = q.c0(5L, 5L, TimeUnit.SECONDS);
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.PanTiltCameraDetailFragment$queryMotorRectifyState$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                r.a(this.this$0.TAG, "query Motor Rectify state, time = " + l11);
                c cVar = (c) ((AbstractMvpFragment) this.this$0).f22611g;
                if (cVar != null) {
                    DeviceContext deviceContext = ((AbstractCameraDetailFragment) this.this$0).A;
                    j.g(deviceContext, "deviceContext");
                    cVar.X7(deviceContext, false);
                }
            }
        };
        this.disposable = qVarC0.G(new df0.g() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.g
            @Override // df0.g
            public final void accept(Object obj) {
                PanTiltCameraDetailFragment.ii(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ji() {
        if (this.isInPatrolMode) {
            this.f12826r.y(getString(p.kc_detail_on_patrol));
        } else {
            this.f12826r.y(getString(p.kc_detail_live));
        }
    }

    private final void ki(int i11) {
        if (this.currentPresetId != i11) {
            CameraPresetSelectionView cameraPresetSelectionView = this.presetsView;
            boolean z11 = false;
            if (cameraPresetSelectionView != null && cameraPresetSelectionView.U0(i11)) {
                z11 = true;
            }
            if (z11) {
                this.currentPresetId = i11;
                CameraPresetSelectionView cameraPresetSelectionView2 = this.presetsView;
                if (cameraPresetSelectionView2 != null) {
                    AbstractPresetSelectionView.Z(cameraPresetSelectionView2, i11 - 1, null, 2, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mi(String str) {
        View view;
        if (this.isShowingMotorRectifyToast || !Zc() || (view = getView()) == null) {
            return;
        }
        Snackbar.make(view, str, 3000).show();
        this.isShowingMotorRectifyToast = true;
        q<Long> qVarF1 = q.f1(3L, TimeUnit.SECONDS);
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.PanTiltCameraDetailFragment$showShortToast$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.isShowingMotorRectifyToast = false;
            }
        };
        qVarF1.G(new df0.g() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.f
            @Override // df0.g
            public final void accept(Object obj) {
                PanTiltCameraDetailFragment.ni(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oi(String str) {
        if (this.isShowingOnPatrolDialog) {
            return;
        }
        String string = getString(p.kc_detail_stop_patrol_message);
        j.g(string, "getString(R.string.kc_detail_stop_patrol_message)");
        String string2 = getString(p.button_stop);
        j.g(string2, "getString(R.string.button_stop)");
        yn.c cVarK = new yn.c(string, string2, getString(p.button_cancel), u7.j.layout_snackbar_dialog_negative_style).i(new d(str)).j(new e()).k(new f());
        LiveTimestampView liveTimestampTextView = this.f12826r;
        j.g(liveTimestampTextView, "liveTimestampTextView");
        cVarK.c(liveTimestampTextView).g();
        this.isShowingOnPatrolDialog = true;
    }

    private final void pi() {
        r.a(this.TAG, "setMotorRectify start");
        com.tplink.hellotp.features.device.detail.camera.pantilt.c cVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.c) this.f22611g;
        if (cVar != null) {
            DeviceContext deviceContext = this.A;
            j.g(deviceContext, "deviceContext");
            cVar.J3(deviceContext);
        }
        f0.w(requireActivity());
        q<Long> qVarF1 = q.f1(90L, TimeUnit.SECONDS);
        final PanTiltCameraDetailFragment$startMotorRectify$1 panTiltCameraDetailFragment$startMotorRectify$1 = new l<Long, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.PanTiltCameraDetailFragment$startMotorRectify$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                if (f0.o()) {
                    f0.j();
                }
            }
        };
        qVarF1.G(new df0.g() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.e
            @Override // df0.g
            public final void accept(Object obj) {
                PanTiltCameraDetailFragment.qi(panTiltCameraDetailFragment$startMotorRectify$1, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ri() {
        io.reactivex.disposables.b bVar = this.disposable;
        boolean z11 = false;
        if (bVar != null && !bVar.isDisposed()) {
            z11 = true;
        }
        if (z11) {
            r.a(this.TAG, "stop refresh");
            io.reactivex.disposables.b bVar2 = this.disposable;
            if (bVar2 != null) {
                bVar2.dispose();
            }
            this.disposable = null;
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.d
    public void B7(boolean z11) {
        if (f0.o()) {
            f0.j();
        }
        if (!z11) {
            fi();
            String string = getString(p.cloud_terrace_correct_fail);
            j.g(string, "getString(R.string.cloud_terrace_correct_fail)");
            mi(string);
            return;
        }
        ei();
        String string2 = getString(p.cloud_terrace_correcting_hint);
        j.g(string2, "getString(R.string.cloud_terrace_correcting_hint)");
        mi(string2);
        hi();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.d
    public void Q5(boolean z11) {
        CameraPresetSelectionView cameraPresetSelectionView;
        this.isInPatrolMode = z11;
        if (!z11 && (cameraPresetSelectionView = this.presetsView) != null) {
            AbstractPresetSelectionView.G(cameraPresetSelectionView, false, 1, null);
        }
        ji();
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        if (view != null) {
            CameraPresetSelectionView cameraPresetSelectionView = this.presetsView;
            CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModelO = cameraPresetSelectionView != null ? cameraPresetSelectionView.O(i11) : null;
            if (cameraPresetSelectionItemViewModelO != null) {
                cameraPresetSelectionItemViewModelO.getIsEditable();
            }
            CameraPresetSelectionView cameraPresetSelectionView2 = this.presetsView;
            if (cameraPresetSelectionView2 != null) {
                cameraPresetSelectionView2.G0(i11);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    public int Wf() {
        if (zg()) {
            return 0;
        }
        int[] iArr = new int[2];
        PanTiltControlComponentView panTiltControlComponentView = (PanTiltControlComponentView) _$_findCachedViewById(u7.i.control_joystick);
        if (panTiltControlComponentView != null) {
            panTiltControlComponentView.getLocationOnScreen(iArr);
        }
        return iArr[0];
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    public int Xf() {
        return u7.j.fragment_pan_tilt_camera_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, ji.q
    public void Yb(MediaData mediaData, boolean z11) {
        boolean zBooleanValue;
        j.h(mediaData, "mediaData");
        super.Yb(mediaData, z11);
        Boolean tracking = mediaData.getTracking();
        if (tracking != null) {
            tracking.booleanValue();
            Boolean tracking2 = mediaData.getTracking();
            j.g(tracking2, "mediaData.tracking");
            zBooleanValue = tracking2.booleanValue();
            DeviceState deviceState = this.A.getDeviceState();
            CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
            if (cameraDeviceState != null) {
                cameraDeviceState.setMotionTrackingOn(Boolean.valueOf(zBooleanValue));
            }
        } else {
            zBooleanValue = false;
        }
        Boolean patrolOn = mediaData.getPatrolOn();
        if (patrolOn != null) {
            patrolOn.booleanValue();
            Boolean patrolOn2 = mediaData.getPatrolOn();
            j.g(patrolOn2, "mediaData.patrolOn");
            this.isInPatrolMode = patrolOn2.booleanValue();
            DeviceState deviceState2 = this.A.getDeviceState();
            CameraDeviceState cameraDeviceState2 = deviceState2 instanceof CameraDeviceState ? (CameraDeviceState) deviceState2 : null;
            if (cameraDeviceState2 != null) {
                cameraDeviceState2.setPatrolModeOn(Boolean.valueOf(this.isInPatrolMode));
            }
            ji();
            if (zBooleanValue) {
                CameraPresetSelectionView cameraPresetSelectionView = this.presetsView;
                if (cameraPresetSelectionView != null) {
                    AbstractPresetSelectionView.G(cameraPresetSelectionView, false, 1, null);
                    return;
                }
                return;
            }
            Integer currentPresetId = mediaData.getCurrentPresetId();
            if (currentPresetId != null) {
                j.g(currentPresetId, "currentPresetId");
                currentPresetId.intValue();
                Integer updatedPresetId = mediaData.getCurrentPresetId();
                j.g(updatedPresetId, "updatedPresetId");
                ki(updatedPresetId.intValue());
            }
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.V4.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.V4;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.d
    public void a(String errorMsg) {
        j.h(errorMsg, "errorMsg");
        View view = getView();
        if (view != null) {
            Snackbar.make(view, errorMsg, -1).show();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    /* JADX INFO: renamed from: bi, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.camera.pantilt.c i1() {
        com.tplink.hellotp.features.kasacare.d dVar = (com.tplink.hellotp.features.kasacare.d) this.f21517a.h().get(com.tplink.hellotp.features.kasacare.d.class);
        zd0.a aVarT = zd0.a.t(this.f21517a);
        com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository = (com.tplink.hellotp.data.cvr.cvrstatus.a) this.f21517a.h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class);
        com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor = (com.tplink.hellotp.domain.cameracloudservice.a) this.f21517a.h().get(com.tplink.hellotp.domain.cameracloudservice.a.class);
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a checkActivityZoneSetupInteractor = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a.class);
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f mandatoryActivityZoneSetupPersistence = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class);
        com.tplink.hellotp.domain.device.authentication.a setDeviceLocalPasswordInteractor = (com.tplink.hellotp.domain.device.authentication.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.authentication.a.class);
        p8.a credentialCheckInteractor = (p8.a) this.f21517a.h().get(p8.a.class);
        AppManager appManagerC = this.f21517a.c();
        j.g(cameraCVRStatusRepository, "cameraCVRStatusRepository");
        com.tplink.hellotp.features.kasacare.featurechecker.a kasaCareFeatureChecker = this.W;
        j.g(kasaCareFeatureChecker, "kasaCareFeatureChecker");
        j.g(queryCameraCloudServiceInteractor, "queryCameraCloudServiceInteractor");
        j.g(checkActivityZoneSetupInteractor, "checkActivityZoneSetupInteractor");
        j.g(mandatoryActivityZoneSetupPersistence, "mandatoryActivityZoneSetupPersistence");
        j.g(setDeviceLocalPasswordInteractor, "setDeviceLocalPasswordInteractor");
        j.g(credentialCheckInteractor, "credentialCheckInteractor");
        return new i(appManagerC, aVarT, dVar, cameraCVRStatusRepository, kasaCareFeatureChecker, queryCameraCloudServiceInteractor, checkActivityZoneSetupInteractor, mandatoryActivityZoneSetupPersistence, setDeviceLocalPasswordInteractor, credentialCheckInteractor);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void cg(View view) {
        SlidingSelectorTabLayout slidingSelectorTabLayout;
        j.h(view, "view");
        super.cg(view);
        if (this.H) {
            PanTiltCameraControlPanel panTiltCameraControlPanel = this.panTiltCameraControlPanel;
            if (panTiltCameraControlPanel != null && (slidingSelectorTabLayout = (SlidingSelectorTabLayout) panTiltCameraControlPanel.findViewById(u7.i.layout_sliding_selector_tab)) != null) {
                slidingSelectorTabLayout.setVisibility(8);
            }
            ToolbarPlus toolbarPlus = (ToolbarPlus) view.findViewById(u7.i.toolbar);
            if (toolbarPlus != null) {
                toolbarPlus.setNavigationIcon((Drawable) null);
            }
            TextViewPlus textViewPlus = toolbarPlus != null ? (TextViewPlus) toolbarPlus.findViewById(u7.i.tv_done) : null;
            if (textViewPlus != null) {
                textViewPlus.setVisibility(0);
                textViewPlus.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.pantilt.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PanTiltCameraDetailFragment.di(this.f13234a, view2);
                    }
                });
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.d
    public void e7(boolean z11, boolean z12) {
        if (!z11) {
            fi();
            return;
        }
        if (z12) {
            String string = getString(p.cloud_terrace_correcting_hint);
            j.g(string, "getString(R.string.cloud_terrace_correcting_hint)");
            mi(string);
            hi();
        }
        ei();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void fh() {
        super.fh();
        ec.a aVar = this.cameraStatusListener;
        if (aVar != null) {
            aVar.p(false);
        }
        CameraPresetSelectionView cameraPresetSelectionView = this.presetsView;
        if (cameraPresetSelectionView != null) {
            cameraPresetSelectionView.Y0(false);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void gh() {
        super.gh();
        ec.a aVar = this.cameraStatusListener;
        if (aVar != null) {
            aVar.p(true);
        }
        CameraPresetSelectionView cameraPresetSelectionView = this.presetsView;
        if (cameraPresetSelectionView != null) {
            cameraPresetSelectionView.Y0(true);
        }
        if (fc.a.b().a()) {
            fc.a.b().d(false);
            pi();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void hh() {
        super.hh();
        PanTiltCameraControlPanel panTiltCameraControlPanel = this.panTiltCameraControlPanel;
        if (panTiltCameraControlPanel != null) {
            if (panTiltCameraControlPanel.y()) {
                panTiltCameraControlPanel.setVisibility(4);
            } else {
                Fh();
            }
        }
    }

    public final void li(com.tplink.hellotp.features.device.detail.camera.pantilt.b listener) {
        j.h(listener, "listener");
        this.doneClickListener = listener;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ri();
        super.onDestroy();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.joystickcontrol.PanTiltControlComponentView.b
    public void onMove(int i11, int i12) {
        if (this.inRectifyMode) {
            String string = getString(p.cloud_terrace_correcting_hint);
            j.g(string, "getString(R.string.cloud_terrace_correcting_hint)");
            mi(string);
        } else {
            if (this.isInPatrolMode) {
                gi();
                return;
            }
            PanTiltCameraControlPanel panTiltCameraControlPanel = this.panTiltCameraControlPanel;
            if (panTiltCameraControlPanel != null) {
                DeviceContext deviceContext = this.A;
                j.g(deviceContext, "deviceContext");
                panTiltCameraControlPanel.B(deviceContext, i11, i12);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        if (f0.o()) {
            f0.j();
        }
        super.onPause();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        com.tplink.hellotp.features.device.detail.camera.pantilt.c cVar;
        super.onResume();
        CameraPresetSelectionView cameraPresetSelectionView = this.presetsView;
        if (cameraPresetSelectionView != null) {
            AbstractPresetSelectionView.G(cameraPresetSelectionView, false, 1, null);
        }
        CameraPresetSelectionView cameraPresetSelectionView2 = this.presetsView;
        if (cameraPresetSelectionView2 != null) {
            cameraPresetSelectionView2.L0(this.A, this.cameraPresetItemClickListener);
        }
        if (fc.a.b().a()) {
            if (lg()) {
                this.f12831v.p(this.A, new c());
                return;
            } else {
                fc.a.b().d(false);
                pi();
                return;
            }
        }
        if (lg() || (cVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.c) this.f22611g) == null) {
            return;
        }
        DeviceContext deviceContext = this.A;
        j.g(deviceContext, "deviceContext");
        cVar.X7(deviceContext, true);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        PanTiltCameraControlPanel panTiltCameraControlPanel = (PanTiltCameraControlPanel) _$_findCachedViewById(u7.i.camera_action_control_layout);
        this.panTiltCameraControlPanel = panTiltCameraControlPanel;
        if (panTiltCameraControlPanel != null) {
            if (panTiltCameraControlPanel != null) {
                panTiltCameraControlPanel.A(ci());
            }
            this.cameraStatusListener = this.panTiltCameraControlPanel;
        }
        CameraPresetSelectionView cameraPresetSelectionView = (CameraPresetSelectionView) _$_findCachedViewById(u7.i.layout_preset_view);
        this.presetsView = cameraPresetSelectionView;
        if (cameraPresetSelectionView != null && cameraPresetSelectionView != null) {
            cameraPresetSelectionView.setExternalItemClickListener(this);
        }
        cg(view);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void xh() {
        super.xh();
        PanTiltCameraControlPanel panTiltCameraControlPanel = this.panTiltCameraControlPanel;
        if (panTiltCameraControlPanel == null) {
            return;
        }
        panTiltCameraControlPanel.setVisibility(0);
    }

    /* JADX INFO: compiled from: PanTiltCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/PanTiltCameraDetailFragment$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", StreamControlType.RESPONSE, "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            PanTiltCameraDetailFragment.this.gh();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
        }
    }
}
