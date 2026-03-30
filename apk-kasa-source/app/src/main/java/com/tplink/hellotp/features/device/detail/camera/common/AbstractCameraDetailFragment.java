package com.tplink.hellotp.features.device.detail.camera.common;

import an.h;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.work.WorkRequest;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.common.d;
import com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.features.cvrsetting.CVRSettingActivity;
import com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.features.device.camera.twowaytalk.TwoWayTalkComponentView;
import com.tplink.hellotp.features.device.detail.camera.activitylist.CameraActivityListView;
import com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivity;
import com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRStatus;
import com.tplink.hellotp.features.device.detail.camera.livetimestamp.LiveTimestampView;
import com.tplink.hellotp.features.device.detail.camera.microphone.MicrophoneControlDialogFragment;
import com.tplink.hellotp.features.device.detail.camera.offoverlay.CameraOffOverlayView;
import com.tplink.hellotp.features.device.detail.camera.videorecording.VideoRecordingComponentView;
import com.tplink.hellotp.features.device.detail.camera.videorecording.VideoRecordingPulsingView;
import com.tplink.hellotp.features.device.schedule.list.DeviceScheduleActivity;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupActivity;
import com.tplink.hellotp.features.media.snapshotpreview.CameraSnapshotView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ZoomLayout;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplink.hellotp.util.a0;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import vb.i;
import vb.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractCameraDetailFragment<V extends vb.j, P extends vb.i<V>> extends AbstractMvpFragment<V, P> implements rb.f, vb.j, ji.q, ji.b, ub.b, SDCardStatusPrompter.b, TwoWayTalkComponentView.c {
    private static final String A4;
    private static final String B4;
    private static final String C4;
    private static boolean D4 = false;
    private static boolean E4 = false;
    private static boolean F4 = false;
    private static boolean G4 = false;
    private static long H4 = 0;
    private static boolean I4 = false;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private static final String f12802u4 = "AbstractCameraDetailFragment";

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private static final String f12803v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private static final String f12804w4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private static final String f12805x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private static final String f12806y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private static final String f12807z4;
    protected DeviceContext A;
    private boolean B;
    private ZoomLayout I;
    private AbstractCameraDetailFragment<V, P>.y L;
    private PowerManager M;
    private View M1;
    protected Handler P;
    private AudioManager Q;
    private View V1;
    protected com.tplink.hellotp.features.kasacare.featurechecker.a W;
    protected VideoRecordingComponentView X;
    private VideoRecordingPulsingView Y;
    protected ViewGroup Z;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private io.reactivex.disposables.b f12809b2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AlertStyleDialogFragment f12810i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private View f12811i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private ie.a f12812i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f12813k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f12816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f12818p;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private View f12820p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LiveStreamComponentView f12824q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected LiveTimestampView f12826r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f12828s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected CameraOffOverlayView f12831v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private View f12832v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @Nullable
    private View f12833v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected TwoWayTalkComponentView f12835w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ContentObserver f12836x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @Nullable
    private CameraActivityListView f12838x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f12839y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @Nullable
    private View f12841y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CameraSnapshotView f12842z;
    protected boolean H = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f12819p0 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private String f12808b1 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f12837x1 = 100;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f12840y1 = false;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final MediatorLiveData<p20.a<String>> f12821p2 = new MediatorLiveData<>();
    private boolean V2 = false;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private AudioManager.OnAudioFocusChangeListener f12822p3 = new v();

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private View.OnClickListener f12834v3 = new w();

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private View.OnClickListener f12814m4 = new View.OnClickListener() { // from class: vb.d
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f91304a.Jg(view);
        }
    };

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private View.OnClickListener f12815n4 = new View.OnClickListener() { // from class: vb.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f91305a.Lg(view);
        }
    };

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private View.OnClickListener f12817o4 = new View.OnClickListener() { // from class: vb.f
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f91306a.Pg(view);
        }
    };

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f12823p4 = new h();

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private VideoRecordingComponentView.d f12825q4 = new k();

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private Runnable f12827r4 = new l();

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private View.OnClickListener f12829s4 = new View.OnClickListener() { // from class: vb.g
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f91307a.ah(view);
        }
    };

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private Runnable f12830t4 = new n();

    class b implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f12845a;

        b(Bitmap bitmap) {
            this.f12845a = bitmap;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            if (AbstractCameraDetailFragment.this.getView() != null) {
                Snackbar.make(AbstractCameraDetailFragment.this.getView(), AbstractCameraDetailFragment.this.getString(u7.p.screenshot_saved_to_photos), 0).show();
            }
            Rect textureViewPosition = AbstractCameraDetailFragment.this.f12824q.getTextureViewPosition();
            if (AbstractCameraDetailFragment.this.zg()) {
                vb.t.f91352a.g(AbstractCameraDetailFragment.this.getActivity(), this.f12845a, textureViewPosition, AbstractCameraDetailFragment.this.M1, true);
            } else {
                vb.t.f91352a.g(AbstractCameraDetailFragment.this.getActivity(), this.f12845a, textureViewPosition, AbstractCameraDetailFragment.this.V1, false);
            }
        }
    }

    class c implements df0.l<Integer, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f12847a;

        c(Bitmap bitmap) {
            this.f12847a = bitmap;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Integer num) throws Exception {
            return ze0.q.h0(Boolean.valueOf(vb.t.f91352a.f(AbstractCameraDetailFragment.this.getContext(), this.f12847a)));
        }
    }

    class d implements MicrophoneControlDialogFragment.e {
        d() {
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.microphone.MicrophoneControlDialogFragment.e
        public void a(int i11) {
            AbstractCameraDetailFragment.this.f12837x1 = i11;
        }
    }

    class e implements DialogInterface.OnDismissListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            AbstractCameraDetailFragment.this.f12840y1 = false;
        }
    }

    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractCameraDetailFragment.this.Ih();
            if (an.i.h(AbstractCameraDetailFragment.this.getContext(), "android.permission.RECORD_AUDIO")) {
                AbstractCameraDetailFragment abstractCameraDetailFragment = AbstractCameraDetailFragment.this;
                abstractCameraDetailFragment.f12835w.n0(abstractCameraDetailFragment.A);
            }
            dialogInterface.dismiss();
        }
    }

    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            ((com.tplink.hellotp.features.device.devicedeleter.b) ((TPFragment) AbstractCameraDetailFragment.this).f21517a.h().get(com.tplink.hellotp.features.device.devicedeleter.b.class)).delete(AbstractCameraDetailFragment.this.A);
            dialogInterface.dismiss();
            AbstractCameraDetailFragment.this.f12810i = null;
            boolean unused = AbstractCameraDetailFragment.D4 = false;
            if (AbstractCameraDetailFragment.this.getActivity() != null) {
                AbstractCameraDetailFragment.this.getActivity().finish();
            }
        }
    }

    class h implements ViewTreeObserver.OnPreDrawListener {
        h() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            AbstractCameraDetailFragment.this.f12813k.getViewTreeObserver().removeOnPreDrawListener(this);
            int height = AbstractCameraDetailFragment.this.f12813k.getHeight();
            int width = AbstractCameraDetailFragment.this.f12813k.getWidth();
            ViewGroup.LayoutParams layoutParams = AbstractCameraDetailFragment.this.f12813k.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = Math.min((width * 9) / 16, height);
            AbstractCameraDetailFragment.this.f12813k.setLayoutParams(layoutParams);
            return true;
        }
    }

    class i implements DialogInterface.OnClickListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (AbstractCameraDetailFragment.this.getActivity() != null) {
                AbstractCameraDetailFragment.this.getActivity().finish();
            }
        }
    }

    class j implements DialogInterface.OnClickListener {
        j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class k implements VideoRecordingComponentView.d {
        k() {
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.VideoRecordingComponentView.d
        public void a(boolean z11) {
            if (((TPFragment) AbstractCameraDetailFragment.this).f21519c && AbstractCameraDetailFragment.this.Y != null) {
                if (z11) {
                    AbstractCameraDetailFragment.this.Y.a();
                } else {
                    AbstractCameraDetailFragment.this.Y.b();
                }
            }
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.VideoRecordingComponentView.d
        public void b() {
            if (((TPFragment) AbstractCameraDetailFragment.this).f21519c) {
                AbstractCameraDetailFragment.this.Dh();
            }
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.videorecording.VideoRecordingComponentView.d
        public void b1() {
            if (((TPFragment) AbstractCameraDetailFragment.this).f21519c && AbstractCameraDetailFragment.this.getView() != null) {
                Snackbar.make(AbstractCameraDetailFragment.this.getView(), AbstractCameraDetailFragment.this.getString(u7.p.manual_capture_dialog_message), 0).show();
            }
        }
    }

    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractCameraDetailFragment.this.hh();
        }
    }

    class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractCameraDetailFragment.this.f12833v2.clearAnimation();
            AbstractCameraDetailFragment.this.f12833v2.setVisibility(8);
        }
    }

    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractCameraDetailFragment.this.Hh();
            if (AbstractCameraDetailFragment.this.getPresenter() != 0) {
                ((vb.i) AbstractCameraDetailFragment.this.getPresenter()).S3(AbstractCameraDetailFragment.this.A);
            }
        }
    }

    class o implements DialogInterface.OnClickListener {
        o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            WebViewerActivity.qh(AbstractCameraDetailFragment.this.getActivity(), "https://www.tp-link.com/en/support/faq/2592/");
        }
    }

    static /* synthetic */ class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12861a;

        static {
            int[] iArr = new int[CameraCVRStatus.values().length];
            f12861a = iArr;
            try {
                iArr[CameraCVRStatus.OCCUPIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12861a[CameraCVRStatus.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    class q implements Runnable {
        q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractCameraDetailFragment.this.getActivity() != null) {
                try {
                } catch (Settings.SettingNotFoundException e11) {
                    com.tplink.hellotp.util.r.c(AbstractCameraDetailFragment.f12802u4, e11.getMessage(), e11);
                }
                boolean z11 = Settings.System.getInt(AbstractCameraDetailFragment.this.getContext().getContentResolver(), "accelerometer_rotation") == 1;
                if (z11) {
                    AbstractCameraDetailFragment.this.getActivity().setRequestedOrientation(-1);
                }
                boolean unused = AbstractCameraDetailFragment.E4 = false;
            }
        }
    }

    class r extends ContentObserver {
        r(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            super.onChange(z11);
            AbstractCameraDetailFragment.this.Mh();
        }
    }

    class s implements View.OnClickListener {
        s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.util.r.a(AbstractCameraDetailFragment.f12802u4, "go to device settings");
            DeviceSettingActivity.zh(AbstractCameraDetailFragment.this.getActivity(), AbstractCameraDetailFragment.this.A);
        }
    }

    class t implements View.OnClickListener {
        t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractCameraDetailFragment.this.getActivity() != null) {
                AbstractCameraDetailFragment.this.getActivity().setRequestedOrientation(0);
                boolean unused = AbstractCameraDetailFragment.E4 = true;
            }
        }
    }

    class u implements View.OnClickListener {
        u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.util.r.a(AbstractCameraDetailFragment.f12802u4, "go to schedule");
            DeviceScheduleActivity.INSTANCE.a(AbstractCameraDetailFragment.this.getActivity(), AbstractCameraDetailFragment.this.A);
        }
    }

    class v implements AudioManager.OnAudioFocusChangeListener {
        v() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i11) {
            if (i11 == -1) {
                com.tplink.hellotp.util.r.a(AbstractCameraDetailFragment.f12802u4, "AUDIOFOCUS_LOSS");
                AbstractCameraDetailFragment.this.f12824q.A();
                AbstractCameraDetailFragment.this.Q.abandonAudioFocus(AbstractCameraDetailFragment.this.f12822p3);
            } else if (i11 == 1) {
                com.tplink.hellotp.util.r.a(AbstractCameraDetailFragment.f12802u4, "AUDIOFOCUS_GAIN again");
            }
        }
    }

    class w implements View.OnClickListener {
        w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractCameraDetailFragment.this.getActivity() != null) {
                AbstractCameraDetailFragment.this.getActivity().finish();
            }
        }
    }

    class x implements h.c {
        x() {
        }

        @Override // an.h.c
        public void we() {
            AbstractCameraDetailFragment.this.Pf();
        }
    }

    private class y implements ComponentCallbacks2 {
        private y() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i11) {
            if (i11 == 20) {
                AbstractCameraDetailFragment.this.Tg();
            }
        }

        /* synthetic */ y(AbstractCameraDetailFragment abstractCameraDetailFragment, a aVar) {
            this();
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    static {
        String simpleName = AbstractCameraDetailFragment.class.getSimpleName();
        f12803v4 = simpleName + "_TIMEOUT_DIALOG";
        f12804w4 = simpleName + "_PROGRESS_DIALOG";
        f12805x4 = simpleName + "_UNAUTHORIZED_ERROR_DIALOG";
        f12806y4 = simpleName + ".TAG_MANUAL_CAPTURE_DIALOG";
        f12807z4 = simpleName + ".TAG_TIMEZONE_CONFLICT_DIALOG";
        A4 = simpleName + "_TAG_CAMERA_IS_BUSY";
        B4 = simpleName + "_TAG_DEVICE_IS_OFFLINE";
        C4 = simpleName + "_TAG_RECORDING_CONNECTION_ERROR";
        D4 = false;
        E4 = false;
        F4 = false;
        G4 = false;
        H4 = 3000L;
        I4 = false;
    }

    private void Ah() {
        if (this.f21519c) {
            String string = getString(u7.p.unable_to_connect_to_server_title);
            String string2 = getString(u7.p.error_server_connection_failed);
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
            builderTc.setPositiveButton(u7.p.button_ok_uppercase, new i());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (getActivity() != null) {
                alertStyleDialogFragmentGd.sd(getActivity(), B4);
            }
        }
    }

    private void Bf() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("EXTRA_MICROPHONE_DIALOG");
        if (fragmentFindFragmentByTag instanceof DialogFragment) {
            ((DialogFragment) fragmentFindFragmentByTag).dismiss();
        }
    }

    private void Bh() {
        if (getActivity() == null || getActivity().getSupportFragmentManager() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        String str = f12803v4;
        if (((AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str)) == null) {
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", getString(u7.p.kc_detail_timeout_msg), ag());
            alertStyleDialogFragmentGd.setCancelable(false);
            if (!this.f21519c || alertStyleDialogFragmentGd.isVisible() || getActivity() == null) {
                return;
            }
            alertStyleDialogFragmentGd.sd(getActivity(), str);
            getActivity().getSupportFragmentManager().executePendingTransactions();
        }
    }

    private void Ch(String str) {
        if (!Zc() || getView() == null) {
            return;
        }
        Snackbar.make(getView(), str, -1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh() {
        if (this.f21519c) {
            String string = getString(u7.p.unable_to_connect_to_server_title);
            String string2 = getString(u7.p.error_server_connection_failed);
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
            builderTc.setPositiveButton(u7.p.button_ok_uppercase, new j());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (getActivity() != null) {
                alertStyleDialogFragmentGd.sd(getActivity(), C4);
            }
        }
    }

    private void Eh() {
        if (this.f12810i != null) {
            return;
        }
        D4 = true;
        String string = getString(u7.p.alert_no_associated_account_title);
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
        builderTc.setPositiveButton(u7.p.button_ok_uppercase, new g());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builderTc);
        this.f12810i = alertStyleDialogFragmentGd;
        alertStyleDialogFragmentGd.setCancelable(false);
        if (!this.f21519c || this.f12810i.isVisible() || getActivity() == null) {
            return;
        }
        this.f12810i.sd(getActivity(), f12805x4);
    }

    private void Ff() {
        if (this.f12810i == null || getFragmentManager() == null) {
            return;
        }
        try {
            this.f12810i.dismiss();
        } catch (IllegalStateException unused) {
            com.tplink.hellotp.util.r.b(f12802u4, "failed to dismiss dialog");
        }
        this.f12810i = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh() {
        if (!G4) {
            this.f12835w.n0(this.A);
            return;
        }
        com.tplink.hellotp.util.r.a(f12802u4, "resumeTwoWayTalk");
        if (this.f12835w.a0()) {
            return;
        }
        G4 = false;
        this.f12835w.n0(this.A);
    }

    private boolean Hg(MediaStreamResponse mediaStreamResponse) {
        return (mediaStreamResponse == null || mediaStreamResponse.getResponseCode() == null || mediaStreamResponse.getResponseCode().intValue() != -20651) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh() {
        this.P.removeCallbacks(this.f12830t4);
        this.P.postDelayed(this.f12830t4, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    private boolean Ig(MediaStreamResponse mediaStreamResponse) {
        if (mediaStreamResponse == null) {
            return false;
        }
        return wa.a.e(mediaStreamResponse.getResponseCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih() {
        String str = f12802u4;
        com.tplink.hellotp.util.r.a(str, "startStreaming");
        if (getActivity() == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) getActivity().getSystemService("audio");
        this.Q = audioManager;
        if (audioManager.requestAudioFocus(this.f12822p3, 3, 2) == 1) {
            com.tplink.hellotp.util.r.a(str, "AUDIOFOCUS_REQUEST_GRANTED");
            this.f12824q.N(this.A, StreamType.AUDIO);
        }
        this.f12824q.N(this.A, StreamType.VIDEO);
        F4 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jg(View view) {
        ih();
    }

    private void Kh() {
        this.P.removeCallbacks(this.f12830t4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lg(View view) {
        nh();
    }

    private void Lh() {
        if (this.f12836x == null || getActivity() == null) {
            return;
        }
        getActivity().getContentResolver().unregisterContentObserver(this.f12836x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh() {
        AudioManager audioManager = this.Q;
        if (audioManager != null) {
            this.f12835w.setVolume(audioManager.getStreamMaxVolume(3), this.Q.getStreamVolume(3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pf() {
        io.reactivex.disposables.b bVar = this.f12809b2;
        if (bVar != null && !bVar.isDisposed()) {
            this.f12809b2.dispose();
        }
        Bitmap currentBitmap = this.f12824q.getCurrentBitmap();
        if (currentBitmap == null || currentBitmap.getHeight() <= 0 || currentBitmap.getWidth() <= 0) {
            return;
        }
        this.f12809b2 = ze0.q.h0(1).R0(jf0.a.c()).P(new c(currentBitmap)).o0(bf0.a.a()).M0(new b(currentBitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pg(View view) {
        if (this.f12840y1) {
            return;
        }
        MicrophoneControlDialogFragment microphoneControlDialogFragmentQd = MicrophoneControlDialogFragment.qd(this.A, this.f12837x1, !zg());
        microphoneControlDialogFragmentQd.yd(new d());
        microphoneControlDialogFragmentQd.ud(new e());
        if (zg()) {
            Rect rect = new Rect();
            if (getActivity() == null) {
                return;
            }
            getActivity().getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            microphoneControlDialogFragmentQd.Lc(this.f12820p1, rect.top, Wf());
        } else {
            microphoneControlDialogFragmentQd.Lc(this.f12832v1, 0, Wf());
        }
        this.f12840y1 = true;
        microphoneControlDialogFragmentQd.show(getChildFragmentManager(), "EXTRA_MICROPHONE_DIALOG");
    }

    private Boolean Sf() {
        return Boolean.valueOf(td0.b.m(this.A, "traits.devices.ContinuousVideoRecording"));
    }

    private void Vf() {
        x7.i iVarU;
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string) && (iVarU = x7.i.u()) != null) {
                DeviceContext deviceContextZ = iVarU.c().z(string);
                this.A = deviceContextZ;
                if (deviceContextZ == null) {
                    this.A = (DeviceContextImpl) getArguments().getSerializable("EXTRA_KEY_DEVICE_CONTEXT");
                }
            }
            if (getArguments().containsKey("EXTRA_IS_WATCH_LIVE")) {
                this.B = getArguments().getBoolean("EXTRA_IS_WATCH_LIVE");
            }
            if (getArguments().containsKey("EXTRA_IS_ONLY_ADD_VIEW_PORT")) {
                this.H = getArguments().getBoolean("EXTRA_IS_ONLY_ADD_VIEW_PORT");
            }
            if (getArguments().containsKey("EXTRA_IN_CLIP_NOT_READY_STATE")) {
                this.f12819p0 = getArguments().getBoolean("EXTRA_IN_CLIP_NOT_READY_STATE", false);
            }
        }
        if (this.A == null) {
            this.A = new DeviceContextImpl();
        }
    }

    @NonNull
    private AlertDialog.Builder ag() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), u7.q.AppAlertDialog);
        builder.setPositiveButton(u7.p.button_continue_uppercase, new f());
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ah(View view) {
        if (this.A != null) {
            e(true);
            if (this.A.getStreamVersion() == null || this.A.getStreamVersion().intValue() < 1) {
                getPresenter().y6(this.A);
            } else {
                getPresenter().C6(this.A);
            }
        }
    }

    private void bg() {
        Tg();
        CameraCVRActivity.INSTANCE.c(getActivity(), this.A, this.f12808b1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ch(p20.a aVar) {
        String str = (String) aVar.a();
        if (str == null || str.isEmpty()) {
            return;
        }
        Ch(str);
    }

    private void dg() {
        this.W = (com.tplink.hellotp.features.kasacare.featurechecker.a) this.f21517a.h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class);
    }

    private void eh() {
        if (this.A != null) {
            x7.i.u().p().a().o(Collections.singletonList(this.A), td0.c.o(zd0.a.r()));
        }
    }

    private void jh() {
        if (this.X != null) {
            ((vb.i) this.f22611g).m6(this.A);
        }
    }

    private void mh() {
        com.tplink.hellotp.util.r.a(f12802u4, "resumeStreaming");
        this.f12824q.x(this.A);
    }

    private boolean ng(MediaStreamResponse mediaStreamResponse) {
        return (mediaStreamResponse == null || mediaStreamResponse.getResponseCode() == null || mediaStreamResponse.getResponseCode().intValue() != -40919) ? false : true;
    }

    private void nh() {
        an.h.a(getActivity(), null, getString(u7.p.screenshot_request_permission_message), new x());
    }

    private void oh() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.A, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            cameraDeviceState.setSwitchState(CameraSwitchState.OFF);
        }
        this.f12835w.setTwoWayTalkReady(false);
    }

    private void ph() {
        this.f12831v.k(this.A);
    }

    private boolean qh() {
        CameraSnapshotView cameraSnapshotView;
        li.a aVarJ = this.f21517a.p().a().j(this.A.getDeviceId());
        if (aVarJ == null || aVarJ.c() == null || (cameraSnapshotView = this.f12842z) == null) {
            return false;
        }
        cameraSnapshotView.setVisibility(0);
        this.f12842z.d(this.A.getDeviceId(), true, this.B);
        return true;
    }

    private void rh() {
        if (this.H) {
            this.f12816o.setText(u7.p.add_viewport);
            return;
        }
        TextView textView = this.f12816o;
        if (textView != null) {
            textView.setText(this.A.getDeviceAlias());
        }
    }

    private boolean sg(MediaStreamResponse mediaStreamResponse) {
        return ho.a.f77480a.e(mediaStreamResponse);
    }

    private void sh(View view) {
        a0.j(getActivity().getWindow().getDecorView());
        vh(view);
        this.f12835w.B();
    }

    private void tf() {
        if (lg()) {
            return;
        }
        getPresenter().a0(this.A);
    }

    private boolean tg() {
        return AlertStyleDialogFragment.Jc((AppCompatActivity) getActivity(), f12803v4) != null;
    }

    private void th(Long l11, boolean z11) {
        Lf(z11);
        this.X.setRecordingAvailable(z11);
    }

    private void uh(View view) {
        ImageView imageView = (ImageView) view.findViewById(u7.i.device_setting);
        this.f12818p = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new s());
        }
        ImageView imageView2 = (ImageView) view.findViewById(u7.i.iv_full_screen);
        this.f12828s = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new t());
        }
        ImageView imageView3 = (ImageView) view.findViewById(u7.i.iv_screenshot);
        this.M1 = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this.f12815n4);
        }
        ImageView imageView4 = (ImageView) view.findViewById(u7.i.iv_microphone);
        this.f12811i1 = imageView4;
        if (imageView4 != null) {
            this.f12811i1.setVisibility(td0.b.v(this.A) ? 0 : 8);
            this.f12811i1.setOnClickListener(this.f12817o4);
        }
        View viewFindViewById = view.findViewById(u7.i.device_schedule);
        this.f12839y = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new u());
        }
        this.f12820p1 = view.findViewById(u7.i.bottom_tool_container);
    }

    private boolean vg() {
        return D4;
    }

    private void vh(View view) {
        if (zg()) {
            return;
        }
        View viewFindViewById = view.findViewById(u7.i.iv_close_full_screen);
        View viewFindViewById2 = view.findViewById(u7.i.iv_exit_full_screen);
        View viewFindViewById3 = view.findViewById(u7.i.iv_microphone_full_screen);
        this.f12832v1 = view.findViewById(u7.i.camera_action_layout_id);
        this.V1 = view.findViewById(u7.i.iv_screenshot_full_screen);
        if (this.B) {
            viewFindViewById2.setVisibility(4);
            viewFindViewById.setVisibility(0);
            viewFindViewById.setOnClickListener(this.f12834v3);
        } else {
            viewFindViewById.setVisibility(4);
            viewFindViewById2.setVisibility(0);
            viewFindViewById2.setOnClickListener(this.f12814m4);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(td0.b.v(this.A) ? 0 : 8);
            viewFindViewById3.setOnClickListener(this.f12817o4);
        }
        View view2 = this.V1;
        if (view2 != null) {
            view2.setVisibility(0);
            this.V1.setOnClickListener(this.f12815n4);
        }
    }

    private boolean wh(MediaData mediaData) {
        return ho.a.f77480a.g(mediaData);
    }

    private boolean yg(MediaStreamResponse mediaStreamResponse) {
        return (mediaStreamResponse == null || mediaStreamResponse.getResponseCode() == null || mediaStreamResponse.getResponseCode().intValue() != 404) ? false : true;
    }

    private void yh() {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (supportFragmentManager == null) {
            return;
        }
        String str = A4;
        if (((AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str)) == null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), u7.q.AppAlertDialog);
            builder.setPositiveButton(u7.p.button_ok_uppercase, new DialogInterface.OnClickListener() { // from class: vb.h
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    dialogInterface.dismiss();
                }
            });
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(u7.p.camera_cvr_is_busy_title), getString(u7.p.camera_cvr_is_busy_text), builder);
            if (!this.f21519c || alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(getActivity(), str);
        }
    }

    private void zh() {
        View view;
        if (!this.f12819p0 || (view = this.f12833v2) == null) {
            return;
        }
        view.setVisibility(0);
        this.f12833v2.animate().alpha(0.0f).setDuration(5000L).start();
        this.f12833v2.findViewById(u7.i.dismiss_button).setOnClickListener(new m());
    }

    @Override // ji.q
    public void B1(MediaStreamResponse mediaStreamResponse) {
        th(null, false);
        Lf(false);
        if (yg(mediaStreamResponse)) {
            if (getPresenter() == null || I4) {
                return;
            }
            I4 = true;
            getPresenter().o7(this.A);
            return;
        }
        if (Ig(mediaStreamResponse)) {
            getPresenter().R6(this.A, mediaStreamResponse.getResponseCode());
            return;
        }
        if (ng(mediaStreamResponse)) {
            Tg();
            oh();
            this.f12824q.c5(false);
            X();
            return;
        }
        if (sg(mediaStreamResponse)) {
            Ah();
        } else if (Hg(mediaStreamResponse)) {
            Tg();
            getActivity().finish();
        }
    }

    @Override // vb.j
    public void B6(CVRStatus cVRStatus, CameraCVRStatus cameraCVRStatus) {
        e(false);
        if (this.f12841y2 == null || cVRStatus == null) {
            return;
        }
        if (!Utils.O(Boolean.valueOf(cVRStatus.getEnabled()), false)) {
            Ch(getString(u7.p.camera_cvr_is_not_enabled_msg));
            return;
        }
        if (cVRStatus.getSdCardStatus() != SDCardStatus.OK) {
            if (!Zc() || getActivity() == null) {
                return;
            }
            new SDCardStatusPrompter(getResources()).i(cVRStatus.getSdCardStatus(), getChildFragmentManager(), this, getActivity(), this.A);
            return;
        }
        int i11 = p.f12861a[cameraCVRStatus.ordinal()];
        if (i11 == 1) {
            yh();
        } else {
            if (i11 != 2) {
                return;
            }
            bg();
        }
    }

    protected void Fh() {
        this.P.removeCallbacks(this.f12827r4);
        if (zg()) {
            return;
        }
        this.P.postDelayed(this.f12827r4, 3000L);
    }

    protected void If() {
        if (lg()) {
            fh();
            return;
        }
        boolean zQh = qh();
        LiveStreamComponentView liveStreamComponentView = this.f12824q;
        if (liveStreamComponentView != null) {
            liveStreamComponentView.c5(!zQh);
        }
        this.f12831v.setVisibility(8);
        if (G4) {
            return;
        }
        this.f12835w.X();
    }

    protected void Jh() {
        this.P.removeCallbacks(this.f12827r4);
    }

    protected void Lf(boolean z11) {
        LiveTimestampView liveTimestampView;
        if (tg() || (liveTimestampView = this.f12826r) == null) {
            return;
        }
        if (liveTimestampView.getVisibility() != 4 && !z11) {
            this.f12826r.setVisibility(4);
        } else {
            if (this.f12826r.getVisibility() == 0 || !z11) {
                return;
            }
            this.f12826r.setVisibility(0);
        }
    }

    @Override // vb.j
    public void Mc(@Nullable CameraCVRStatus cameraCVRStatus) {
        e(false);
        if (this.f12841y2 == null || cameraCVRStatus == null) {
            return;
        }
        int i11 = p.f12861a[cameraCVRStatus.ordinal()];
        if (i11 == 1) {
            yh();
        } else {
            if (i11 != 2) {
                return;
            }
            bg();
        }
    }

    @Override // com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter.b
    public void Md() {
        if (getActivity() == null || this.A == null) {
            return;
        }
        CVRSettingActivity.INSTANCE.e(getActivity(), this.A);
    }

    @Override // vb.j
    public void Ne() {
        if (F4) {
            mh();
        } else {
            Ih();
        }
    }

    @Override // vb.j
    public void S5(boolean z11) {
        if (z11) {
            MandatoryActivityZoneSetupActivity.INSTANCE.a(getActivity(), this.A);
        }
    }

    @Override // vb.j
    public void Sc(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f12808b1 = str;
        h8.a.c(getContext()).d(this.A.getDeviceId(), this.f12808b1);
    }

    @Override // vb.j
    public void Tg() {
        com.tplink.hellotp.util.r.a(f12802u4, "stopStreaming");
        LiveTimestampView liveTimestampView = this.f12826r;
        if (liveTimestampView != null) {
            liveTimestampView.A();
        }
        LiveStreamComponentView liveStreamComponentView = this.f12824q;
        if (liveStreamComponentView != null) {
            liveStreamComponentView.E();
        }
        AudioManager audioManager = this.Q;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.f12822p3);
        }
        ZoomLayout zoomLayout = this.I;
        if (zoomLayout != null) {
            zoomLayout.v();
        }
        F4 = false;
        G4 = false;
    }

    @Override // vb.j
    public void W5(CVRStatus cVRStatus) {
        if (cVRStatus == null || cVRStatus.getSdCardDetectStatus() != SDCardDetectStatus.DILATANT_SUSPECT) {
            return;
        }
        d.b bVarH = new d.b().g(getContext().getString(u7.p.vod_setting_sd_card_abnormal_tips)).k(getContext().getString(u7.p.button_ok)).i(getContext().getString(u7.p.button_learn_more)).h(new o());
        if (this.f21519c) {
            com.tplink.common.d.INSTANCE.a(getActivity(), bVarH, "EXTRA_SDC_CARD_DILATANT_SUSPECT");
            this.f12812i2.g(this.A.getDeviceId(), true);
        }
    }

    public int Wf() {
        return 0;
    }

    @Override // on.b
    public void X() {
        I4 = false;
        rh();
        If();
        if (this.H) {
            return;
        }
        if (!G4) {
            this.f12835w.X();
        }
        this.X.G(this.A);
        CameraActivityListView cameraActivityListView = this.f12838x2;
        if (cameraActivityListView != null) {
            cameraActivityListView.G(this.A);
        }
        jh();
    }

    public abstract int Xf();

    @Override // ji.q
    public void Yb(MediaData mediaData, boolean z11) {
        if (mediaData == null) {
            return;
        }
        if (wh(mediaData)) {
            th(null, false);
            Lf(false);
            Tg();
            if (getPresenter() != null) {
                this.f12835w.G();
            }
            If();
            Bh();
            return;
        }
        StreamType streamType = mediaData.getStreamType();
        StreamType streamType2 = StreamType.VIDEO;
        if (streamType == streamType2) {
            this.f12842z.setVisibility(4);
            th(Long.valueOf((mediaData.getUtcTimestamp() != 0 || mediaData.getCurrentFrameTimeMs() == null) ? TimeUnit.SECONDS.toMillis(mediaData.getUtcTimestamp()) : mediaData.getCurrentFrameTimeMs().longValue()), true);
            kh(mediaData);
        }
        if (com.tplink.libbaseui.base.core.m.l() && mediaData.getStreamType() == streamType2 && mediaData.getStreamNetworkType() != null) {
            String str = mediaData.getStreamNetworkType() == StreamNetworkType.P2P ? "P2P" : mediaData.getStreamNetworkType() == StreamNetworkType.LOCAL ? "Local" : mediaData.getStreamNetworkType() == StreamNetworkType.UPNP ? "UPNP" : mediaData.getStreamNetworkType() == StreamNetworkType.RELAY ? "Relay" : mediaData.getStreamNetworkType() == StreamNetworkType.PROXY_LOCAL ? "Proxy" : "";
            TextView textView = this.f12816o;
            if (textView != null) {
                if (this.H) {
                    textView.setText(u7.p.add_viewport);
                    return;
                }
                textView.setText(this.A.getDeviceAlias() + "(" + str + ")");
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.twowaytalk.TwoWayTalkComponentView.c
    public void b4(boolean z11) {
        G4 = z11;
    }

    protected void cg(View view) {
        if (this.H) {
            View view2 = this.f12839y;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.f12841y2;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            VideoRecordingComponentView videoRecordingComponentView = this.X;
            if (videoRecordingComponentView != null) {
                videoRecordingComponentView.setVisibility(8);
            }
            TwoWayTalkComponentView twoWayTalkComponentView = this.f12835w;
            if (twoWayTalkComponentView != null) {
                twoWayTalkComponentView.setVisibility(8);
            }
            ImageView imageView = this.f12818p;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = this.f12816o;
            if (textView != null) {
                textView.setText(u7.p.add_viewport);
            }
            View view4 = this.M1;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            ImageView imageView2 = this.f12828s;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
    }

    @Override // vb.j
    public void e(boolean z11) {
        if (z11) {
            super.qd(getString(u7.p.view_text_macro_loading), f12804w4);
        } else {
            super.Rc(f12804w4);
        }
    }

    protected void fh() {
        this.f12831v.setVisibility(0);
        ph();
        this.f12835w.setTwoWayTalkReady(false);
    }

    protected void gh() {
        If();
        this.f12824q.c5(true);
        Ih();
        if (an.i.h(getContext(), "android.permission.RECORD_AUDIO")) {
            this.f12835w.n0(this.A);
        }
        tf();
    }

    protected void hh() {
        if (this.X.getVisibility() == 0) {
            this.X.setVisibility(4);
        }
    }

    protected void ih() {
        getActivity().setRequestedOrientation(1);
        E4 = true;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, com.tplink.hellotp.activity.TPActivity.d
    public void l6() {
        super.l6();
        if (zg()) {
            return;
        }
        xh();
        Fh();
    }

    protected boolean lg() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.A, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    protected void lh() {
        this.f12836x = new r(new Handler());
        if (getActivity() != null) {
            getActivity().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f12836x);
        }
    }

    @Override // ji.b
    public void m0(byte[] bArr, long j11) {
        this.f12835w.W(bArr, j11);
    }

    @Override // vb.j
    public void nd() {
        if (this.f12810i == null) {
            Tg();
            Eh();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getActivity().setVolumeControlStream(3);
        this.M = (PowerManager) getActivity().getSystemService("power");
        this.L = new y(this, null);
        getActivity().registerComponentCallbacks(this.L);
        Vf();
        this.P = new Handler();
        dg();
        if (bundle != null) {
            AlertStyleDialogFragment.kd((AppCompatActivity) getActivity(), f12803v4, ag());
        }
        this.f12812i2 = ie.a.d(getContext());
        this.f12821p2.removeSource(wb.a.a().b());
        MediatorLiveData<p20.a<String>> mediatorLiveData = this.f12821p2;
        LiveData liveDataB = wb.a.a().b();
        MediatorLiveData<p20.a<String>> mediatorLiveData2 = this.f12821p2;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData.addSource(liveDataB, new vb.c(mediatorLiveData2));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(Xf(), viewGroup, false);
        this.f12821p2.observe(getViewLifecycleOwner(), new Observer() { // from class: vb.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91301a.ch((p20.a) obj);
            }
        });
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        io.reactivex.disposables.b bVar = this.f12809b2;
        if (bVar != null && !bVar.isDisposed()) {
            this.f12809b2.dispose();
        }
        super.onDestroy();
        Handler handler = this.P;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f12826r.A();
        if (getActivity() != null && this.L != null) {
            getActivity().unregisterComponentCallbacks(this.L);
        }
        super.onDestroyView();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        com.tplink.hellotp.util.r.a(f12802u4, "onPause");
        super.onPause();
        vb.t.f91352a.d();
        Ff();
        Kh();
        Bf();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        com.tplink.hellotp.util.r.a(f12802u4, "onResume");
        super.onResume();
        if (vg()) {
            Eh();
        }
        Mh();
        lh();
        if (this.H) {
            return;
        }
        this.X.K();
        Hh();
        if (!Sf().booleanValue() || this.f12812i2.c(this.A.getDeviceId())) {
            return;
        }
        getPresenter().T2(this.A);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        VideoResolution videoResolution;
        com.tplink.hellotp.util.r.a(f12802u4, "onStart");
        super.onStart();
        Fh();
        this.f12835w.Z();
        if (!F4 && getPresenter() != null) {
            getPresenter().o7(this.A);
        }
        if (!tg() && !lg()) {
            if (an.i.h(getContext(), "android.permission.RECORD_AUDIO")) {
                this.P.postDelayed(new Runnable() { // from class: vb.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f91302a.Gh();
                    }
                }, 500L);
            }
            X();
            Ne();
        }
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.A, CameraDeviceState.class);
        if (cameraDeviceState != null && (videoResolution = cameraDeviceState.getVideoResolution()) != null) {
            this.I.setMaxZoom(videoResolution.getMaxZoom());
        }
        if (E4) {
            this.P.postDelayed(new q(), H4);
        }
        getPresenter().s2(this.A);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        TwoWayTalkComponentView twoWayTalkComponentView;
        com.tplink.hellotp.util.r.a(f12802u4, "onStop");
        if (getActivity() != null && !getActivity().isChangingConfigurations()) {
            Tg();
        }
        if (!G4 && getActivity() != null && !getActivity().isChangingConfigurations() && (twoWayTalkComponentView = this.f12835w) != null) {
            twoWayTalkComponentView.G();
            this.f12835w.E();
        }
        this.X.M();
        Lh();
        super.onStop();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.tplink.hellotp.util.r.a(f12802u4, "onViewCreated");
        this.Z = (ViewGroup) view.findViewById(u7.i.root_view);
        this.f12816o = (TextView) view.findViewById(u7.i.device_alias_view);
        LiveTimestampView liveTimestampView = (LiveTimestampView) view.findViewById(u7.i.live_timestamp_textView);
        this.f12826r = liveTimestampView;
        liveTimestampView.A();
        LiveStreamComponentView liveStreamComponentView = (LiveStreamComponentView) view.findViewById(u7.i.live_stream_component_view);
        this.f12824q = liveStreamComponentView;
        liveStreamComponentView.setMediaRendererListener(this);
        this.f12824q.setAudioConsumeListener(this);
        CameraOffOverlayView cameraOffOverlayView = (CameraOffOverlayView) view.findViewById(u7.i.camera_off_overlay_view);
        this.f12831v = cameraOffOverlayView;
        cameraOffOverlayView.setTurnOnButtonClickListener(new a());
        this.f12842z = (CameraSnapshotView) view.findViewById(u7.i.camera_snapshot_view);
        TwoWayTalkComponentView twoWayTalkComponentView = (TwoWayTalkComponentView) view.findViewById(u7.i.hold_to_talk_view);
        this.f12835w = twoWayTalkComponentView;
        twoWayTalkComponentView.K(this.A);
        this.f12835w.setTwoWayTalkDelegate(this);
        if (zg()) {
            uh(view);
        } else {
            sh(view);
        }
        this.f12813k = (FrameLayout) view.findViewById(u7.i.root_live_view);
        ZoomLayout zoomLayout = (ZoomLayout) view.findViewById(u7.i.zoom_layout);
        this.I = zoomLayout;
        zoomLayout.getViewTreeObserver().addOnPreDrawListener(this.f12823p4);
        this.I.u(getActivity());
        this.f12826r.setAlpha(0.8f);
        this.Y = (VideoRecordingPulsingView) view.findViewById(u7.i.view_recording_pulsing);
        VideoRecordingComponentView videoRecordingComponentView = (VideoRecordingComponentView) view.findViewById(u7.i.button_recording_component);
        this.X = videoRecordingComponentView;
        videoRecordingComponentView.setListener(this.f12825q4);
        if (!this.H) {
            this.X.G(this.A);
        }
        CameraActivityListView cameraActivityListView = (CameraActivityListView) view.findViewById(u7.i.camera_activity_list);
        this.f12838x2 = cameraActivityListView;
        if (cameraActivityListView != null) {
            cameraActivityListView.B(this);
        }
        View viewFindViewById = view.findViewById(u7.i.clip_still_uploading);
        this.f12833v2 = viewFindViewById;
        if (viewFindViewById != null) {
            zh();
        }
        View viewFindViewById2 = view.findViewById(u7.i.camera_cvr);
        this.f12841y2 = viewFindViewById2;
        if (viewFindViewById2 != null) {
            if (Sf().booleanValue()) {
                this.f12841y2.setVisibility(0);
            } else {
                this.f12841y2.setVisibility(8);
            }
            this.f12841y2.setOnClickListener(this.f12829s4);
        }
        if (bundle == null) {
            tf();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, com.tplink.hellotp.activity.TPActivity.d
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (!z11 || zg() || getActivity() == null) {
            return;
        }
        a0.j(getActivity().getWindow().getDecorView());
    }

    @Override // vb.j
    public void q3(int i11) {
        this.f12837x1 = i11;
    }

    @Override // ji.q
    public void r1(MediaStreamResponse mediaStreamResponse) {
        if (!this.H && this.X != null && mediaStreamResponse != null) {
            if (zg()) {
                jh();
            }
            this.X.A(mediaStreamResponse.getLocal(), mediaStreamResponse.getStreamUrl(), mediaStreamResponse.getCookie());
        }
        eh();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment, ub.b
    public void startActivity(Intent intent) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Tg();
        activity.startActivity(intent);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: wf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public P td() {
        com.tplink.hellotp.features.kasacare.d dVar = (com.tplink.hellotp.features.kasacare.d) this.f21517a.h().get(com.tplink.hellotp.features.kasacare.d.class);
        return new vb.p(this.f21517a.c(), zd0.a.t(this.f21517a), dVar, (com.tplink.hellotp.data.cvr.cvrstatus.a) this.f21517a.h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class), this.W, (com.tplink.hellotp.domain.cameracloudservice.a) this.f21517a.h().get(com.tplink.hellotp.domain.cameracloudservice.a.class), (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a.class), (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class), (com.tplink.hellotp.domain.device.authentication.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.authentication.a.class), (p8.a) this.f21517a.h().get(p8.a.class));
    }

    @Override // ub.b
    public <T extends DialogFragment> void x(T t11, String str) {
        if (getActivity() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        try {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isVisible()) {
                com.tplink.hellotp.util.r.g(f12802u4, "Fragment already visible");
            } else if (!t11.isVisible() && this.f21519c) {
                t11.show(supportFragmentManager, str);
            }
        } catch (IllegalStateException e11) {
            com.tplink.hellotp.util.r.g(f12802u4, Log.getStackTraceString(e11));
        }
    }

    protected void xh() {
        if (this.H) {
            return;
        }
        this.f12835w.requestLayout();
        this.f12835w.setVisibility(0);
        RelativeLayout relativeLayout = this.f12835w.f12691w;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        this.f12835w.Z();
        if (this.X.getVisibility() != 0) {
            this.X.setVisibility(this.V2 ? 0 : 8);
            jh();
        }
    }

    @Override // vb.j
    public void y6(boolean z11) {
        this.V2 = z11;
        this.X.setVisibility(z11 ? 0 : 8);
    }

    @Override // vb.j
    public void z2(CVRStatus cVRStatus) {
        e(false);
        if (this.f12841y2 == null || cVRStatus == null) {
            return;
        }
        if (!Utils.O(Boolean.valueOf(cVRStatus.getEnabled()), false)) {
            Ch(getString(u7.p.camera_cvr_is_not_enabled_msg));
            return;
        }
        if (cVRStatus.getSdCardStatus() != SDCardStatus.OK) {
            if (!Zc() || getActivity() == null) {
                return;
            }
            new SDCardStatusPrompter(getResources()).i(cVRStatus.getSdCardStatus(), getChildFragmentManager(), this, getActivity(), this.A);
            return;
        }
        if (getActivity() == null || this.A == null) {
            return;
        }
        e(true);
        ((vb.i) this.f22611g).F2(this.A);
    }

    protected boolean zg() {
        return getActivity() == null || getResources().getConfiguration().orientation == 1;
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractCameraDetailFragment abstractCameraDetailFragment = AbstractCameraDetailFragment.this;
            abstractCameraDetailFragment.f12831v.p(abstractCameraDetailFragment.A, new C0249a());
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment$a$a, reason: collision with other inner class name */
        class C0249a extends AndroidResponseHandler {
            C0249a() {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                AbstractCameraDetailFragment.this.gh();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
            }
        }
    }

    private void kh(MediaData mediaData) {
    }

    @Override // ji.q
    public void f9(boolean z11) {
    }

    @Override // com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter.b
    public void K9() {
    }
}
