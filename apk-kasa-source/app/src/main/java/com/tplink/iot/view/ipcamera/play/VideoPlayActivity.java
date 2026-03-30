package com.tplink.iot.view.ipcamera.play;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.iot.Utils.ScreenOrientationListenHelper;
import com.tplink.iot.databinding.ActivityVideoPlayNewIpcBinding;
import com.tplink.iot.databinding.LayoutCameraMenuButtonLampBinding;
import com.tplink.iot.databinding.LayoutCameraMenuDefinitionBinding;
import com.tplink.iot.databinding.LayoutCameraMenuInfraredBinding;
import com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding;
import com.tplink.iot.view.cloudvideo.CloudStorageFragment;
import com.tplink.iot.view.ipcamera.cloudconnect.CameraCloudConnectActivity;
import com.tplink.iot.view.ipcamera.cloudconnect.CameraRssiCheckActivity;
import com.tplink.iot.view.ipcamera.play.functionintroduce.CameraFirstShowFunctionGuideDialog;
import com.tplink.iot.view.ipcamera.play.functionintroduce.singlefunctionintroduce.CameraSingleFunctionGuideDialog;
import com.tplink.iot.view.ipcamera.setting.AntiTheftFunctionActivity;
import com.tplink.iot.view.ipcamera.setting.CameraSettingsActivity;
import com.tplink.iot.view.ipcamera.setting.detection.DetectionSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoControlPanelViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.AntiTheftViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.bg;
import com.tplink.iot.viewmodel.ipcamera.setting.hf;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libmediaapi.common.apicallback.OnConnectionTypeChangeListener;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.QuickRespRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.ACTION;
import com.tplink.libtapocameranetwork.model.NightMode;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocamera/play/videoPlay")
public class VideoPlayActivity extends BaseActivity implements EasyPermissions.PermissionCallbacks, View.OnClickListener {
    private LayoutCameraMenuButtonLampBinding A;
    private io.reactivex.disposables.b B;
    private io.reactivex.disposables.b L;
    private ScreenOrientationListenHelper M;
    private CloudStorageFragment P;
    CameraFirstShowFunctionGuideDialog Y;
    private TPMaterialDialogV3 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MultiLiveAdvancedFragment f52429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Stack<com.tplink.libbaseui.base.utils.o> f52430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityVideoPlayNewIpcBinding f52432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VideoPlayViewModel f52433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickRespViewModel f52434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f52435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f52436g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PopupWindow f52437i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f52438i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f52439k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f52440o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PopupWindow f52441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f52444q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Toolbar f52445r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ToastTipBarView f52446s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MultiLiveVideoViewModel f52447v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TalkViewModel f52449w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private VideoControlPanelViewModel f52450x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private o1.a f52451x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BatterySettingsViewModel f52452y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private io.reactivex.disposables.b f52453y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private io.reactivex.disposables.b f52454z;
    private io.reactivex.disposables.a H = new io.reactivex.disposables.a();
    private io.reactivex.disposables.a I = new io.reactivex.disposables.a();
    private boolean Q = false;
    private boolean W = false;
    UniversalDialog.a X = new UniversalDialog.a();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f52442p0 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final Map<String, Integer> f52431b1 = new HashMap();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f52443p1 = false;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f52448v1 = false;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            boolean zK = com.tplink.iot.Utils.iot.m.K(VideoPlayActivity.this.f52433d.f59442r);
            int i12 = R.mipmap.white_lamp_on;
            if (zK) {
                ImageView imageView = VideoPlayActivity.this.f52444q;
                if (!VideoPlayActivity.this.f52447v.Y.get()) {
                    i12 = R.mipmap.white_lamp_off;
                }
                imageView.setImageResource(i12);
                return;
            }
            ImageView imageView2 = VideoPlayActivity.this.f52444q;
            if (!VideoPlayActivity.this.f52447v.L.get()) {
                i12 = R.mipmap.white_lamp_off;
            }
            imageView2.setImageResource(i12);
        }
    }

    class b extends Observable.OnPropertyChangedCallback {
        b() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            if (!VideoPlayActivity.this.f52433d.f59431n4.get()) {
                VideoPlayActivity.this.yi();
                VideoPlayActivity.this.zi();
            } else if (VideoPlayActivity.this.W) {
                VideoPlayActivity.this.Xj();
            }
        }
    }

    class c implements df0.g<o1.a> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(o1.a aVar) throws Exception {
            if (aVar == null) {
                return;
            }
            if (VideoPlayActivity.this.f52451x1 == null || (VideoPlayActivity.this.f52451x1.i() == 0 && aVar.i() == 0)) {
                VideoPlayActivity.this.f52451x1 = aVar;
                return;
            }
            if (VideoPlayActivity.this.f52451x1.i() == 1 && aVar.i() == 0) {
                VideoPlayActivity.this.f52451x1 = aVar;
                if (VideoPlayActivity.this.f52433d != null) {
                    VideoPlayActivity.this.f52433d.f0();
                }
                LiveMediaAPI.resetPipeErrorStatus();
                return;
            }
            VideoPlayActivity.this.f52451x1 = aVar;
            if (VideoPlayActivity.this.f52433d != null) {
                VideoPlayActivity.this.f52433d.b0();
            }
            LiveMediaAPI.resetPipeErrorStatus();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoPlayActivity.this.f52433d.f59431n4.get()) {
                VideoPlayActivity.this.Xj();
            } else {
                VideoPlayActivity.this.W = true;
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52459a;

        static {
            int[] iArr = new int[ScreenOrientationListenHelper.Orientation.values().length];
            f52459a = iArr;
            try {
                iArr[ScreenOrientationListenHelper.Orientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52459a[ScreenOrientationListenHelper.Orientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52459a[ScreenOrientationListenHelper.Orientation.REVERSE_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(VideoPlayActivity.this.f52433d.f59442r)) {
                return;
            }
            if (g80.i.j(VideoPlayActivity.this.f52433d.f59453w)) {
                Toast.makeText(VideoPlayActivity.this, R.string.camera_share_tip_no_permission, 0).show();
            } else {
                VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
                AntiTheftFunctionActivity.nh(videoPlayActivity, videoPlayActivity.f52433d.f59442r, 3);
            }
        }
    }

    class g implements CameraFirstShowFunctionGuideDialog.b {
        g() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.functionintroduce.CameraFirstShowFunctionGuideDialog.b
        public void onFinish() {
            VideoPlayActivity.this.setRequestedOrientation(2);
            VideoPlayActivity.this.vi();
            VideoPlayActivity.this.Ri();
            VideoPlayActivity.this.ak();
            VideoPlayActivity.this.Od("VideoPlay.VideoControlPanelFragment", null);
            VideoPlayActivity.this.ui();
            VideoPlayActivity.this.ck();
            VideoPlayActivity.this.dk();
            VideoPlayActivity.this.Qi();
            if (com.tplink.iot.Utils.iot.d.e(VideoPlayActivity.this.f52433d.f59442r)) {
                com.tplink.iot.Utils.iot.d.l(VideoPlayActivity.this.Y.getActivity(), VideoPlayActivity.this.f52433d.f59442r);
            }
        }
    }

    class h implements Observer<String> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (TextUtils.isEmpty(str)) {
                VideoPlayActivity.this.f52432c.f30545o.setVisibility(8);
            } else {
                VideoPlayActivity.this.f52432c.f30545o.setVisibility(0);
                VideoPlayActivity.this.f52432c.f30545o.setText(str);
            }
        }
    }

    class i implements Observer<Integer> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                if (num.intValue() == 1) {
                    VideoPlayActivity.this.f52444q.setImageResource(R.mipmap.white_lamp_on);
                } else if (num.intValue() == 0) {
                    VideoPlayActivity.this.f52444q.setImageResource(R.mipmap.white_lamp_off);
                }
            }
        }
    }

    class j implements Observer<String> {

        class a implements df0.g<Long> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AntiTheftViewModel f52465a;

            a(AntiTheftViewModel antiTheftViewModel) {
                this.f52465a = antiTheftViewModel;
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Long l11) throws Exception {
                if (VideoPlayActivity.this.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                    this.f52465a.E();
                }
            }
        }

        class b implements Observer<Boolean> {
            b() {
            }

            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Boolean bool) {
                VideoPlayActivity.this.f52432c.f30551w.setVisibility(org.apache.commons.lang.b.d(bool) ? 0 : 8);
            }
        }

        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            VideoPlayActivity.this.f52432c.f30551w.setVisibility(8);
            AntiTheftViewModel antiTheftViewModel = (AntiTheftViewModel) ViewModelProviders.of(VideoPlayActivity.this, new CameraViewModelFactory(VideoPlayActivity.this, str != null ? str : "")).get(AntiTheftViewModel.class);
            VideoPlayActivity.this.H.c(ze0.q.c0(0L, !VideoPlayActivity.this.f52433d.P(str) ? 60 : 30, TimeUnit.SECONDS).M0(new a(antiTheftViewModel)));
            if (antiTheftViewModel.F().hasActiveObservers()) {
                return;
            }
            antiTheftViewModel.F().observe(VideoPlayActivity.this, new b());
        }
    }

    class k implements Observer<String> {

        class a implements Observer<p20.a<Boolean>> {
            a() {
            }

            @Override // androidx.lifecycle.Observer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(p20.a<Boolean> aVar) {
                if (org.apache.commons.lang.b.d(aVar.a())) {
                    VideoPlayActivity.this.f52432c.f30547q.setMessage(VideoPlayActivity.this.getResources().getString(R.string.quick_response_up_to_limit_tip, ((QuickRespRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(VideoPlayActivity.this.f52433d.f59442r == null ? "" : VideoPlayActivity.this.f52433d.f59442r, QuickRespRepository.class)).H().getUsrDefAudioMaxNum()));
                    VideoPlayActivity.this.f52432c.f30547q.f(3000);
                }
            }
        }

        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (VideoPlayActivity.this.f52434e != null) {
                VideoPlayActivity.this.f52434e.f59365w.removeObservers(VideoPlayActivity.this);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            VideoPlayActivity videoPlayActivity2 = VideoPlayActivity.this;
            if (str == null) {
                str = "";
            }
            videoPlayActivity.f52434e = (QuickRespViewModel) ViewModelProviders.of(videoPlayActivity, new CameraViewModelFactory(videoPlayActivity2, str)).get(QuickRespViewModel.class);
            VideoPlayActivity.this.f52434e.f59365w.observe(VideoPlayActivity.this, new a());
        }
    }

    class l extends Observable.OnPropertyChangedCallback {
        l() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            VideoPlayActivity.this.f52439k.setVisibility(VideoPlayActivity.this.f52447v.f59214x.get() ? 0 : 8);
            VideoPlayActivity.this.f52440o.setVisibility(VideoPlayActivity.this.f52447v.f59214x.get() ? 8 : 0);
            if (!VideoPlayActivity.this.f52447v.f59214x.get()) {
                VideoPlayActivity.this.f52440o.setImageResource(VideoPlayActivity.this.f52447v.f59220z.get() ? VideoPlayActivity.this.f52448v1 ? 2131235097 : 2131235096 : VideoPlayActivity.this.f52448v1 ? 2131235099 : 2131235098);
            }
            VideoPlayActivity.this.f52447v.X0();
        }
    }

    class m extends Observable.OnPropertyChangedCallback {
        m() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            qb0.a.d("SmartVideoQualitySupport", "first load bitstreamtype = .is hq = " + VideoPlayActivity.this.f52447v.Q.get());
            VideoPlayActivity.this.f52436g.setText((VideoPlayActivity.this.f52447v.Q.get() ? VideoPlayActivity.this.f52433d.G4 : VideoPlayActivity.this.f52433d.H4).get());
        }
    }

    class n extends Observable.OnPropertyChangedCallback {
        n() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            qb0.a.d("SmartVideoQualitySupport", "first load bitstreamtype =  hq = " + VideoPlayActivity.this.f52447v.Q.get());
            VideoPlayActivity.this.f52436g.setText((VideoPlayActivity.this.f52447v.Q.get() ? VideoPlayActivity.this.f52433d.G4 : VideoPlayActivity.this.f52433d.H4).get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Aj(p20.a aVar) {
        String str = (String) aVar.a();
        if (str != null) {
            TSnackbar.y(this, str, 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bi() {
        if (this.f52430b.size() <= 1) {
            Ei(2);
            return;
        }
        this.f52430b.pop();
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f52430b.peek();
        Sj(oVarPeek.b(), oVarPeek.a(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bj(Boolean bool) {
        if (!org.apache.commons.lang.b.d(bool)) {
            this.f52446s.c();
        } else {
            this.f52446s.setMessage(R.string.show_pratrolling_text);
            this.f52446s.d();
        }
    }

    private int Ci(Context context, float f11) {
        return Math.round(TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cj(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f52446s.c();
        } else {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dj(p20.a aVar) {
        String str;
        if (aVar == null || (str = (String) aVar.a()) == null) {
            return;
        }
        TSnackbar.y(this, str, 3000).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ej(String str) {
        if (!this.f52433d.f59439p4.get()) {
            if (TextUtils.isEmpty(str) || this.f52447v.f59193g.get()) {
                com.tplink.iot.Utils.iot.m.I(this, this.f52432c.f30553y.getLayoutParams(), "", z70.t.a(this, 40.0f));
            } else {
                com.tplink.iot.Utils.iot.m.I(this, this.f52432c.f30553y.getLayoutParams(), str, z70.t.a(this, 40.0f));
            }
        }
        wi(str);
        this.f52435f.setAlpha(Ti(str) ? 1.0f : 0.4f);
        if (!this.f52433d.Z.get()) {
            Nj(str);
            if (str != null) {
                hf.a().b(str).w();
            }
        }
        if (this.A != null) {
            if (com.tplink.iot.Utils.iot.m.K(str)) {
                this.A.d(this.f52433d.C4);
            } else {
                this.A.d(this.f52433d.A4);
            }
        }
        this.f52449w.a0(str);
        this.f52450x.N();
        if (TextUtils.isEmpty(str) || this.f52430b.size() <= 0 || !TextUtils.equals("VideoPlay.CloudTerraceControlFragment", this.f52430b.peek().b()) || !LiveMediaAPI.isPlayingProperly(str)) {
            Od("VideoPlay.VideoControlPanelFragment", null);
        }
    }

    private CloudStorageFragment Fi() {
        CloudStorageFragment cloudStorageFragment = (CloudStorageFragment) getSupportFragmentManager().findFragmentByTag(CloudStorageFragment.class.getName());
        return cloudStorageFragment == null ? new CloudStorageFragment() : cloudStorageFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fj(p20.a aVar) {
        if (this.f52433d.f59458x4.get()) {
            CharSequence charSequence = (CharSequence) aVar.a();
            if (TextUtils.isEmpty(charSequence)) {
                this.f52432c.f30540e.k();
                return;
            }
            this.f52432c.f30540e.setBackground(R.color.transparent);
            this.f52432c.f30540e.d(true);
            this.f52432c.f30540e.m(charSequence, 7000L);
        }
    }

    private BaseFragment Gi() {
        OperationShellFragment operationShellFragment = (OperationShellFragment) getSupportFragmentManager().findFragmentByTag("VideoPlay.CloudTerraceControlFragment");
        if (operationShellFragment == null) {
            operationShellFragment = new OperationShellFragment();
            Bundle bundle = new Bundle();
            bundle.putString("first_operation_fragment_tag", "VideoPlay.CloudTerraceControlFragment");
            bundle.putString("second_operation_fragment_tag", "VideoPlay.CloudTerracePresetFragment");
            if (this.f52433d.I4.get()) {
                bundle.putString("third_operation_fragment_tag", "VideoPlay.CloudTerracePanoramicFragment");
            }
            operationShellFragment.setArguments(bundle);
        }
        return operationShellFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gj(p20.a aVar) {
        Boolean bool = aVar != null ? (Boolean) aVar.a() : null;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.f52433d.g0("VideoPlay.VideoControlPanelFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hj(Long l11) throws Exception {
        if (getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            this.f52452y.Q();
        }
    }

    private int[] Ii(int i11) {
        int[] iArr = new int[2];
        if (i11 == 0) {
            iArr[0] = R.anim.slide_in_left;
            iArr[1] = R.anim.slide_out_right;
        } else if (i11 == 1) {
            iArr[0] = R.anim.pop_down_in;
            iArr[1] = R.anim.pop_down_out;
        } else if (i11 == 2) {
            iArr[0] = 17432576;
            iArr[1] = 17432577;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ij(String str, Integer num) {
        if (num == null || num.intValue() < 0) {
            return;
        }
        Integer num2 = this.f52431b1.get(str);
        if (num2 != null && num2.intValue() >= 0 && ew.e.f(str, num.intValue(), num2.intValue())) {
            ew.e.b(this, str, num.intValue());
        }
        this.f52431b1.put(str, num);
    }

    private PlayBackControlFragment Ji() {
        PlayBackControlFragment playBackControlFragment = (PlayBackControlFragment) getSupportFragmentManager().findFragmentByTag("VideoPlay.PlayBackControlFragment");
        return playBackControlFragment == null ? new PlayBackControlFragment() : playBackControlFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jj(final String str) {
        BatterySettingsViewModel batterySettingsViewModel = this.f52452y;
        if (batterySettingsViewModel != null && batterySettingsViewModel.M() != null) {
            this.f52452y.M().removeObservers(this);
            this.f52452y.M().postValue(null);
        }
        io.reactivex.disposables.b bVar = this.f52454z;
        if (bVar != null && !bVar.isDisposed()) {
            this.f52454z.dispose();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f52452y.X(str);
        this.f52454z = ze0.q.c0(0L, !this.f52433d.P(str) ? 60 : 30, TimeUnit.SECONDS).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.l6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52679a.Hj((Long) obj);
            }
        });
        this.f52452y.M().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.m6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52687a.Ij(str, (Integer) obj);
            }
        });
    }

    private BaseFragment Ki() {
        OperationShellFragment operationShellFragment = (OperationShellFragment) getSupportFragmentManager().findFragmentByTag("QuickResponseFragment");
        if (operationShellFragment != null) {
            return operationShellFragment;
        }
        OperationShellFragment operationShellFragment2 = new OperationShellFragment();
        Bundle bundle = new Bundle();
        bundle.putString("first_operation_fragment_tag", "QuickResponseFragment");
        bundle.putString("device_id_md5", this.f52433d.f59442r);
        operationShellFragment2.setArguments(bundle);
        return operationShellFragment2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Kj(Boolean bool) {
        new TPMaterialDialogV3.Builder(this).s(getString(R.string.str_time_conflict)).i(getString(R.string.str_time_conflict_message)).setCancelable(false).c(false).l(null, R.color.common_iot_light_black, null).n(R.string.common_ok, R.color.common_iot_purple, null).create().show();
    }

    private BaseFragment Li() {
        OperationShellFragment operationShellFragment = (OperationShellFragment) getSupportFragmentManager().findFragmentByTag("VideoPlay.TalkFragment");
        if (operationShellFragment == null) {
            operationShellFragment = new OperationShellFragment();
            Bundle bundle = new Bundle();
            bundle.putString("first_operation_fragment_tag", "VideoPlay.TalkFragment");
            if (this.f52433d.f59443r4.get()) {
                bundle.putString("second_operation_fragment_tag", "VideoPlay.CloudTerraceControlFragment");
            }
            operationShellFragment.setArguments(bundle);
        }
        return operationShellFragment;
    }

    private VideoControlPanelFragment Mi() {
        VideoControlPanelFragment videoControlPanelFragment = (VideoControlPanelFragment) getSupportFragmentManager().findFragmentByTag("VideoPlay.VideoControlPanelFragment");
        return videoControlPanelFragment == null ? new VideoControlPanelFragment() : videoControlPanelFragment;
    }

    private void Mj() {
        this.Q = false;
        EasyPermissions.f(this, getString(R.string.permission_mic_requested), 0, "android.permission.RECORD_AUDIO");
    }

    private BaseFragment Ni() {
        OperationShellFragment operationShellFragment = (OperationShellFragment) getSupportFragmentManager().findFragmentByTag("VideoPlay.VoiceCallFragment");
        if (operationShellFragment == null) {
            operationShellFragment = new OperationShellFragment();
            Bundle bundle = new Bundle();
            bundle.putString("first_operation_fragment_tag", "VideoPlay.VoiceCallFragment");
            if (this.f52433d.f59443r4.get()) {
                bundle.putString("second_operation_fragment_tag", "VideoPlay.CloudTerraceControlFragment");
            }
            operationShellFragment.setArguments(bundle);
        }
        return operationShellFragment;
    }

    @SuppressLint({"CheckResult"})
    private void Nj(final String str) {
        io.reactivex.disposables.b bVar = this.B;
        if (bVar != null && !bVar.isDisposed()) {
            this.B.dispose();
        }
        if (str == null) {
            return;
        }
        final bg bgVarB = hf.a().b(str);
        io.reactivex.disposables.b bVarM0 = bgVarB.E().M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.q6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52712a.ej(str, bgVarB, (String) obj);
            }
        });
        this.B = bVarM0;
        this.I.c(bVarM0);
        bgVarB.H().observe(this, new h());
        bgVarB.C().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.r6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52724a.Yi(bgVarB, (p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oi() {
        String str = this.f52433d.f59442r;
        if (str != null) {
            io.reactivex.disposables.b bVar = this.L;
            if (bVar != null) {
                bVar.dispose();
            }
            LiveMediaAPI.muteAudio(str, true);
            LiveMediaAPI.previewScreenShot(str);
            LiveMediaAPI.stopRecord(str);
            LiveMediaAPI.destroyAllDisplayAndStream();
            CameraSettingsActivity.Ei(this, str, true, true);
        }
    }

    private void Oj() {
        this.f52445r = (Toolbar) findViewById(R.id.toolbar);
        LayoutCameraMenuRefactorBinding layoutCameraMenuRefactorBinding = (LayoutCameraMenuRefactorBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_camera_menu_refactor, this.f52445r, true);
        setSupportActionBar(this.f52445r);
        layoutCameraMenuRefactorBinding.f36982a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.e7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52565a.hj(view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.l()) {
            LiveMediaAPI.setConnectionTypeListenerEnable(true);
            LiveMediaAPI.setConnectionTypeListener(new OnConnectionTypeChangeListener() { // from class: com.tplink.iot.view.ipcamera.play.f7
                @Override // com.tplink.libmediaapi.common.apicallback.OnConnectionTypeChangeListener
                public final void onChange(String str, int i11) {
                    this.f52576a.jj(str, i11);
                }
            });
            this.f52433d.f59444s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.g7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f52636a.kj((String) obj);
                }
            });
        }
        this.f52444q = layoutCameraMenuRefactorBinding.f36985d;
        ImageView imageView = layoutCameraMenuRefactorBinding.f36983b;
        this.f52435f = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.o5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52699a.lj(view);
            }
        });
        layoutCameraMenuRefactorBinding.o(this.f52433d.f59431n4);
        layoutCameraMenuRefactorBinding.e(this.f52433d.f59453w);
        layoutCameraMenuRefactorBinding.m(this.f52433d.X);
        layoutCameraMenuRefactorBinding.d(this.f52433d.f59419b1);
        layoutCameraMenuRefactorBinding.f(this.f52433d.Z);
        layoutCameraMenuRefactorBinding.h(this.f52433d.f59435p0);
        TextView textView = layoutCameraMenuRefactorBinding.f36988g;
        this.f52439k = textView;
        textView.setText(R.string.video_play_mode_auto);
        this.f52439k.setVisibility(this.f52447v.f59214x.get() ? 0 : 8);
        ImageView imageView2 = layoutCameraMenuRefactorBinding.f36984c;
        this.f52440o = imageView2;
        imageView2.setVisibility(this.f52447v.f59214x.get() ? 8 : 0);
        if (!this.f52447v.f59214x.get()) {
            this.f52440o.setImageResource(this.f52447v.f59220z.get() ? 2131235096 : 2131235098);
        }
        l lVar = new l();
        this.f52447v.f59214x.addOnPropertyChangedCallback(lVar);
        this.f52447v.f59220z.addOnPropertyChangedCallback(lVar);
        this.f52447v.f59217y.addOnPropertyChangedCallback(lVar);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.p5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52705a.mj(view);
            }
        };
        this.f52440o.setOnClickListener(onClickListener);
        this.f52439k.setOnClickListener(onClickListener);
        layoutCameraMenuRefactorBinding.p(this.f52433d.f59458x4);
        layoutCameraMenuRefactorBinding.j(this.f52433d.f59462y4);
        layoutCameraMenuRefactorBinding.i(this.f52447v.X);
        TextView textView2 = layoutCameraMenuRefactorBinding.f36989i;
        this.f52436g = textView2;
        textView2.setText((this.f52447v.Q.get() ? this.f52433d.G4 : this.f52433d.H4).get());
        this.f52447v.Q.addOnPropertyChangedCallback(new m());
        this.f52433d.f59462y4.addOnPropertyChangedCallback(new n());
        this.f52436g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.q5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52711a.nj(view);
            }
        });
        layoutCameraMenuRefactorBinding.o(this.f52433d.f59431n4);
        if (com.tplink.iot.Utils.iot.m.K(this.f52433d.f59442r)) {
            layoutCameraMenuRefactorBinding.l(this.f52433d.C4);
        } else {
            layoutCameraMenuRefactorBinding.l(this.f52433d.A4);
        }
        this.f52444q = layoutCameraMenuRefactorBinding.f36985d;
        a aVar = new a();
        boolean zK = com.tplink.iot.Utils.iot.m.K(this.f52433d.f59442r);
        int i11 = R.mipmap.white_lamp_on;
        if (zK) {
            ImageView imageView3 = this.f52444q;
            if (!this.f52447v.Y.get()) {
                i11 = R.mipmap.white_lamp_off;
            }
            imageView3.setImageResource(i11);
            this.f52447v.Y.addOnPropertyChangedCallback(aVar);
        } else {
            ImageView imageView4 = this.f52444q;
            if (!this.f52447v.L.get()) {
                i11 = R.mipmap.white_lamp_off;
            }
            imageView4.setImageResource(i11);
            this.f52447v.L.addOnPropertyChangedCallback(aVar);
        }
        this.f52444q.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.r5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52723a.oj(view);
            }
        });
        this.f52433d.f59431n4.addOnPropertyChangedCallback(new b());
    }

    private void Pi(boolean z11) {
        CloudStorageFragment cloudStorageFragment = this.P;
        if (cloudStorageFragment == null || cloudStorageFragment.getView() == null) {
            return;
        }
        this.P.getView().setVisibility(z11 ? 8 : 0);
    }

    private void Pj(boolean z11) {
        this.f52447v.X.set(z11);
        if (this.f52447v.j0() != null) {
            n40.a.d(this.f52447v.j0(), z11);
            BitStreamType bitStreamTypeB = n40.a.b(this.f52447v.j0());
            if (LiveMediaAPI.getConnectType(this.f52447v.j0()) != 0) {
                bitStreamTypeB = BitStreamType.MAIN_HD;
            }
            this.f52447v.i1(bitStreamTypeB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void Qi() {
        io.reactivex.disposables.b bVar = this.f52453y1;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f52453y1 = o1.d.a(AppContext.f64084c).R0(jf0.a.c()).N(o1.b.b(NetworkInfo.State.CONNECTED)).N(o1.b.c(0, 1)).o0(bf0.a.a()).M0(new c());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void Qj() {
        if (this.f52437i == null) {
            this.f52437i = new PopupWindow();
            LayoutCameraMenuDefinitionBinding layoutCameraMenuDefinitionBinding = (LayoutCameraMenuDefinitionBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_camera_menu_definition, this.f52445r, false);
            layoutCameraMenuDefinitionBinding.e(this.f52447v.Q);
            layoutCameraMenuDefinitionBinding.h(this.f52433d.f59462y4);
            layoutCameraMenuDefinitionBinding.f(this.f52447v.X);
            View root = layoutCameraMenuDefinitionBinding.getRoot();
            this.f52437i.setContentView(root);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.h6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f52644a.pj(view);
                }
            };
            TextView textView = (TextView) root.findViewById(R.id.definition_hq);
            TextView textView2 = (TextView) root.findViewById(R.id.definition_lq);
            String str = this.f52433d.G4.get();
            String str2 = this.f52433d.H4.get();
            textView.setText(str);
            textView2.setText(str2);
            textView.setOnClickListener(onClickListener);
            textView2.setOnClickListener(onClickListener);
            root.findViewById(R.id.definition_smart_hq_lq).setOnClickListener(onClickListener);
            Paint paint = new Paint();
            paint.setTextSize(Zj(this, 13.0f));
            float fMeasureText = paint.measureText(str);
            float fMeasureText2 = paint.measureText(str2);
            float fMeasureText3 = paint.measureText(getResources().getString(R.string.video_play_mode_auto));
            int iMax = ((int) Math.max(fMeasureText, fMeasureText2)) + 1;
            if (layoutCameraMenuDefinitionBinding.d().get()) {
                iMax = (int) Math.max(iMax, fMeasureText3);
            }
            int iCi = (((int) (paint.getFontMetrics().descent - paint.getFontMetrics().ascent)) * 2) + Ci(this, 60.0f) + 1;
            if (layoutCameraMenuDefinitionBinding.d().get()) {
                iCi = (((int) (paint.getFontMetrics().descent - paint.getFontMetrics().ascent)) * 3) + Ci(this, 96.0f) + 1;
            }
            this.f52437i.setHeight(iCi);
            this.f52437i.setWidth(iMax + Ci(this, 35.0f));
            this.f52437i.setOutsideTouchable(true);
            this.f52437i.setTouchInterceptor(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.i6
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f52653a.qj(view, motionEvent);
                }
            });
            this.f52437i.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.k6
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.f52671a.rj();
                }
            });
        }
        int[] iArr = new int[2];
        this.f52436g.getLocationOnScreen(iArr);
        int width = iArr[0] + ((this.f52436g.getWidth() - this.f52437i.getWidth()) / 2);
        int height = this.f52445r.getHeight() - Ci(this, 1.0f);
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        this.f52437i.showAtLocation(this.f52445r, BadgeDrawable.TOP_START, width, height + rect.top);
        this.f52436g.setTextColor(getResources().getColor(R.color.camera_live_menu_selected));
        this.f52443p1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ri() {
        if (this.M != null) {
            return;
        }
        ScreenOrientationListenHelper screenOrientationListenHelper = new ScreenOrientationListenHelper(this);
        this.M = screenOrientationListenHelper;
        screenOrientationListenHelper.f(new ScreenOrientationListenHelper.b() { // from class: com.tplink.iot.view.ipcamera.play.s5
            @Override // com.tplink.iot.Utils.ScreenOrientationListenHelper.b
            public final void a(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
                this.f52732a.Ui(z11, orientation);
            }
        });
    }

    private void Rj() {
        new UniversalDialog.a().r(getString(R.string.panorama_loading_to_stop_exit)).v(getString(R.string.panorama_stop_panorama)).t(getString(R.string.common_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.b7
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52508a.finish();
            }
        }).m().show(getSupportFragmentManager(), "");
    }

    private void Sj(String str, Bundle bundle, int i11) {
        BaseFragment baseFragmentKi;
        if (("VideoPlay.TalkFragment".equals(str) || "VideoPlay.VoiceCallFragment".equals(str)) && !xi()) {
            this.f52430b.pop();
            this.f52449w.c0(str);
            Mj();
            return;
        }
        Pi(true);
        str.hashCode();
        switch (str) {
            case "QuickResponseFragment":
                baseFragmentKi = Ki();
                break;
            case "VideoPlay.VideoControlPanelFragment":
                baseFragmentKi = Mi();
                Pi(false);
                break;
            case "VideoPlay.VoiceCallFragment":
                baseFragmentKi = Ni();
                break;
            case "VideoPlay.TalkFragment":
                baseFragmentKi = Li();
                break;
            case "VideoPlay.CloudTerraceControlFragment":
                baseFragmentKi = Gi();
                break;
            case "VideoPlay.PlayBackControlFragment":
                baseFragmentKi = Ji();
                break;
            default:
                baseFragmentKi = Mi();
                Pi(false);
                break;
        }
        Lj(baseFragmentKi, str, bundle, i11, R.id.control_fragment);
    }

    private boolean Ti(String str) {
        return str != null && g80.d.g(str);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void Tj() {
        if (this.f52441p == null) {
            this.f52441p = new PopupWindow();
            LayoutCameraMenuInfraredBinding layoutCameraMenuInfraredBinding = (LayoutCameraMenuInfraredBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout.layout_camera_menu_infrared, this.f52445r, false);
            layoutCameraMenuInfraredBinding.d(this.f52447v.f59214x);
            layoutCameraMenuInfraredBinding.e(this.f52447v.f59220z);
            layoutCameraMenuInfraredBinding.f(this.f52447v.f59217y);
            View root = layoutCameraMenuInfraredBinding.getRoot();
            this.f52441p.setContentView(root);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.n6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f52694a.sj(view);
                }
            };
            root.findViewById(R.id.infrared_mode_auto).setOnClickListener(onClickListener);
            root.findViewById(R.id.infrared_mode_day).setOnClickListener(onClickListener);
            root.findViewById(R.id.infrared_mode_night).setOnClickListener(onClickListener);
            Paint paint = new Paint();
            paint.setTextSize(Zj(this, 13.0f));
            float fMeasureText = paint.measureText(getResources().getString(R.string.video_play_mode_auto));
            float fMeasureText2 = paint.measureText(getResources().getString(R.string.video_play_mode_day));
            float fMeasureText3 = paint.measureText(getResources().getString(R.string.video_play_mode_night));
            int iMax = ((int) Math.max(fMeasureText, fMeasureText2)) + 1;
            if (fMeasureText3 > iMax) {
                iMax = ((int) fMeasureText3) + 1;
            }
            this.f52441p.setHeight((Math.max(getResources().getDrawable(2131235098).getIntrinsicHeight(), ((int) (paint.getFontMetrics().descent - paint.getFontMetrics().ascent)) + 1) * 3) + Ci(this, 95.0f) + 1);
            this.f52441p.setWidth(iMax + getResources().getDrawable(2131235098).getIntrinsicWidth() + Ci(this, 45.0f));
            this.f52441p.setOutsideTouchable(true);
            this.f52441p.setTouchInterceptor(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.o6
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f52700a.tj(view, motionEvent);
                }
            });
            this.f52441p.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.p6
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    this.f52706a.uj();
                }
            });
        }
        int[] iArr = new int[2];
        this.f52439k.getLocationOnScreen(iArr);
        int width = iArr[0] + ((this.f52439k.getWidth() - this.f52441p.getWidth()) / 2);
        int height = this.f52445r.getHeight() - Ci(this, 1.0f);
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        this.f52441p.showAtLocation(this.f52445r, BadgeDrawable.TOP_START, width, height + rect.top);
        if (this.f52447v.f59214x.get()) {
            this.f52439k.setTextColor(getResources().getColor(R.color.camera_live_menu_selected));
        } else {
            this.f52440o.setImageResource(this.f52447v.f59217y.get() ? 2131235099 : 2131235097);
        }
        this.f52448v1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ui(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
        if (!this.f52433d.f59435p0.get() && z11 && ScreenOrientationListenHelper.e(this) && orientation != null) {
            int i11 = e.f52459a[orientation.ordinal()];
            if (i11 == 1) {
                setRequestedOrientation(1);
            } else if (i11 == 2) {
                setRequestedOrientation(0);
            } else {
                if (i11 != 3) {
                    return;
                }
                setRequestedOrientation(8);
            }
        }
    }

    private void Uj() {
        CameraFirstShowFunctionGuideDialog cameraFirstShowFunctionGuideDialogCe = CameraFirstShowFunctionGuideDialog.ce(this.f52433d.K(), this.f52433d.f59442r, new g());
        this.Y = cameraFirstShowFunctionGuideDialogCe;
        cameraFirstShowFunctionGuideDialogCe.show(getSupportFragmentManager(), CameraFirstShowFunctionGuideDialog.I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vi(View view) {
        if (!this.f52433d.f59429k.get()) {
            CameraCloudConnectActivity.jh(this, this.f52433d.f59442r);
            return;
        }
        VideoPlayViewModel videoPlayViewModel = this.f52433d;
        videoPlayViewModel.e0(videoPlayViewModel.f59442r);
        CameraRssiCheckActivity.jh(this, this.f52433d.f59442r);
    }

    private void Vj() {
        new UniversalDialog.a().r(getString(R.string.panorama_loading_to_stop_exit)).v(getString(R.string.panorama_stop_panorama)).t(getString(R.string.common_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.c7
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52517a.Bi();
            }
        }).m().show(getSupportFragmentManager(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wi(View view) {
        if (!this.f52433d.f59429k.get()) {
            CameraCloudConnectActivity.jh(this, this.f52433d.f59442r);
            return;
        }
        VideoPlayViewModel videoPlayViewModel = this.f52433d;
        videoPlayViewModel.e0(videoPlayViewModel.f59442r);
        VideoPlayViewModel videoPlayViewModel2 = this.f52433d;
        videoPlayViewModel2.F(videoPlayViewModel2.f59442r);
    }

    private void Wj() {
        new UniversalDialog.a().r(getString(R.string.panorama_loading_to_stop_exit)).v(getString(R.string.panorama_stop_panorama)).t(getString(R.string.common_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.g6
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52635a.Oi();
            }
        }).m().show(getSupportFragmentManager(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Xi() {
        Ri();
        ak();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xj() {
        new TPMaterialDialogV2.Builder(this).setMessage(R.string.doorbell_is_ringing_title).o(R.string.video_control_voice_call, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.play.j6
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f52662a.vj(view);
            }
        }).l(R.string.action_ignore, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.play.u6
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                VideoPlayActivity.wj(view);
            }
        }).setCancelable(false).c(false).g(8, 8).show();
        this.W = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yi(final bg bgVar, p20.a aVar) {
        Boolean bool = aVar != null ? (Boolean) aVar.a() : null;
        if (bool == null) {
            return;
        }
        bgVar.j0(true);
        if (!org.apache.commons.lang.b.d(bool)) {
            TPMaterialDialogV3 tPMaterialDialogV3 = this.Z;
            if (tPMaterialDialogV3 != null) {
                tPMaterialDialogV3.dismiss();
                return;
            }
            return;
        }
        TPMaterialDialogV3 tPMaterialDialogV32 = this.Z;
        if (tPMaterialDialogV32 == null || !tPMaterialDialogV32.isShowing()) {
            TPMaterialDialogV3 tPMaterialDialogV3B = qo.c.b(this, new yf0.a() { // from class: com.tplink.iot.view.ipcamera.play.x6
                @Override // yf0.a
                public final Object invoke() {
                    return VideoPlayActivity.fj(bgVar);
                }
            });
            this.Z = tPMaterialDialogV3B;
            tPMaterialDialogV3B.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.y6
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.f52789a.gj(dialogInterface);
                }
            });
            this.Z.show();
        }
    }

    private void Yj(String str) {
        new TPMaterialDialogV2.Builder(this).setTitle(R.string.sdcard_fail_to_initialize).i(R.string.sdcard_abnormal_tips, R.color.common_iot_dark_black).o(R.string.wss_function_learn_more, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.play.a7
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f52497a.xj(view);
            }
        }).l(R.string.action_got_it, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zi(String str) {
        LiveMediaAPI.allDisplayScreenshotPreview();
        LiveMediaAPI.stopRecord(str);
        LiveMediaAPI.destroyAllDisplayAndStream();
        CameraSettingsActivity.Ei(this, str, true, true);
    }

    private int Zj(Context context, float f11) {
        return Math.round(TypedValue.applyDimension(2, f11, context.getResources().getDisplayMetrics()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aj(String str) {
        DetectionSettingActivity.sh(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ak() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.M;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bj(String str, bg bgVar, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            com.tplink.iot.Utils.iot.d.g(this, str);
        } else {
            bgVar.y();
        }
    }

    private void bk() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.M;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cj(final bg bgVar, final String str) {
        bgVar.M().o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.z6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52797a.bj(str, bgVar, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void ck() {
        this.f52433d.M().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.t5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52741a.yj((p20.a) obj);
            }
        });
        this.f52433d.L().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.v5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52756a.zj((p20.a) obj);
            }
        });
        this.f52433d.O().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.w5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52771a.Aj((p20.a) obj);
            }
        });
        this.f52433d.L.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.x5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52780a.Bj((Boolean) obj);
            }
        });
        this.f52433d.M.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.z5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52796a.Cj((Boolean) obj);
            }
        });
        this.f52449w.I().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.a6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52496a.Dj((p20.a) obj);
            }
        });
        this.f52433d.f59444s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.b6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52507a.Ej((String) obj);
            }
        });
        this.f52433d.f59424f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.c6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52516a.Fj((p20.a) obj);
            }
        });
        this.f52433d.H.observe(this, new i());
        this.f52449w.f59399s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.d6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52525a.Gj((p20.a) obj);
            }
        });
        this.f52433d.f59459y.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.e6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52564a.Jj((String) obj);
            }
        });
        this.f52447v.Z.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.u5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52749a.Kj((Boolean) obj);
            }
        });
        this.f52433d.f59463z.observe(this, new j());
        this.f52433d.P.observe(this, new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void dj(String str) {
        LiveMediaAPI.allDisplayScreenshotPreview();
        LiveMediaAPI.stopRecord(str);
        LiveMediaAPI.destroyAllDisplayAndStream();
        CameraSettingsActivity.Ei(this, str, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dk() {
        if (this.f52433d.f59439p4.get()) {
            com.tplink.iot.Utils.iot.m.G(this, this.f52432c.f30553y.getLayoutParams());
            this.f52445r.setVisibility(8);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.hide();
                return;
            }
            return;
        }
        if (this.f52447v.f59193g.get()) {
            com.tplink.iot.Utils.iot.m.I(this, this.f52432c.f30553y.getLayoutParams(), "", z70.t.a(this, 40.0f));
        } else {
            com.tplink.iot.Utils.iot.m.I(this, this.f52432c.f30553y.getLayoutParams(), this.f52433d.f59442r, z70.t.a(this, 40.0f));
        }
        this.f52445r.setVisibility(0);
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.show();
        }
        this.f52433d.A4.notifyChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ej(final String str, final bg bgVar, String str2) throws Exception {
        TPCameraDeviceContext tPCameraDeviceContextY0;
        qb0.a.f("SDCardManager", "******************" + str2);
        if (str2 == null) {
            return;
        }
        tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str);
        switch (str2) {
            case "dilatant_suspect":
                Yj(str);
                return;
            case "formatSuccess":
                this.X.x(getString(R.string.sdcard_formatted)).r(getString(R.string.sdcard_formatted_msg)).t(getString(R.string.device_setting_to_setting)).v(getString(R.string.common_ok)).u(null).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.play.w6
                    @Override // com.tplink.iot.widget.UniversalDialog.c
                    public final void a() {
                        this.f52772a.dj(str);
                    }
                });
                break;
            case "formatFail":
                this.X.r(getString(R.string.device_setting_format_failed)).v(getString(R.string.common_ok)).u(null).s(null).n(true);
                break;
            case "recordOpen":
                if (tPCameraDeviceContextY0.getCameraDevice() == null || !tPCameraDeviceContextY0.getCameraDevice().isUserRoleTypeDevice()) {
                    this.X.x(getString(R.string.sdcard_identified)).r(getString(R.string.sdcard_identified_msg)).v(getString(R.string.common_ok)).t(getString(R.string.device_setting_to_setting)).u(null).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.play.s6
                        @Override // com.tplink.iot.widget.UniversalDialog.c
                        public final void a() {
                            this.f52733a.Zi(str);
                        }
                    });
                    break;
                } else {
                    return;
                }
                break;
            case "recordClose":
                if (tPCameraDeviceContextY0.getCameraDevice() == null || !tPCameraDeviceContextY0.getCameraDevice().isUserRoleTypeDevice()) {
                    this.X.r(getString(R.string.device_setting_detetion_close_msg_v2)).v(getString(R.string.video_control_detection_enable)).t(getString(R.string.action_cancel)).n(true).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.t6
                        @Override // com.tplink.iot.widget.UniversalDialog.d
                        public final void a() {
                            this.f52742a.aj(str);
                        }
                    }).s(null);
                    break;
                } else {
                    return;
                }
                break;
            case "unformatted":
                this.X.x(getString(R.string.new_sd_card_identified_title)).r(getString(R.string.new_sd_card_identified_text)).v(getString(R.string.initialize)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.v6
                    @Override // com.tplink.iot.widget.UniversalDialog.d
                    public final void a() {
                        this.f52757a.cj(bgVar, str);
                    }
                }).s(null);
                break;
        }
        this.X.m().show(getSupportFragmentManager(), "SdCardStatusDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ pf0.j fj(bg bgVar) {
        bgVar.y();
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gj(DialogInterface dialogInterface) {
        this.Z = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hj(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ij(int i11) {
        this.f52432c.f30550v.setVisibility(0);
        this.f52432c.f30550v.setText("Debug:" + z70.c.a(i11));
    }

    private void initData() {
        this.f52433d = (VideoPlayViewModel) ViewModelProviders.of(this).get(VideoPlayViewModel.class);
        this.f52447v = (MultiLiveVideoViewModel) ViewModelProviders.of(this).get(MultiLiveVideoViewModel.class);
        this.f52449w = (TalkViewModel) ViewModelProviders.of(this).get(TalkViewModel.class);
        this.f52450x = (VideoControlPanelViewModel) ViewModelProviders.of(this).get(VideoControlPanelViewModel.class);
        this.f52452y = (BatterySettingsViewModel) ViewModelProviders.of(this).get(BatterySettingsViewModel.class);
        this.f52433d.f59442r = getIntent().getStringExtra("device_id_md5");
        VideoPlayViewModel videoPlayViewModel = this.f52433d;
        videoPlayViewModel.f59444s.setValue(videoPlayViewModel.f59442r);
        this.f52442p0 = getIntent().getBooleanExtra("capture_flag", false);
        Stack<com.tplink.libbaseui.base.utils.o> stackN = this.f52433d.N();
        this.f52430b = stackN;
        stackN.clear();
        this.f52450x.Q(this.f52433d);
    }

    private void initView() {
        ActivityVideoPlayNewIpcBinding activityVideoPlayNewIpcBinding = (ActivityVideoPlayNewIpcBinding) DataBindingUtil.setContentView(this, R.layout.activity_video_play_new_ipc);
        this.f52432c = activityVideoPlayNewIpcBinding;
        activityVideoPlayNewIpcBinding.d(this.f52433d);
        this.f52432c.f30542g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.n5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52693a.Vi(view);
            }
        });
        this.f52432c.f30543i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.y5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52788a.Wi(view);
            }
        });
        this.f52432c.f30551w.setOnClickListener(new f());
        Oj();
        ToastTipBarView toastTipBarView = this.f52432c.f30539d;
        this.f52446s = toastTipBarView;
        toastTipBarView.findViewById(R.id.tv_action).setOnClickListener(this);
        VideoPlayViewModel videoPlayViewModel = this.f52433d;
        if (bw.a.a(videoPlayViewModel.f59442r, videoPlayViewModel.K())) {
            Ai();
            Uj();
            w10.e.u(this.f52433d.f59442r, false);
        } else {
            vi();
            Od("VideoPlay.VideoControlPanelFragment", null);
            ui();
            ck();
            dk();
            Qi();
            if (com.tplink.iot.Utils.iot.d.e(this.f52433d.f59442r)) {
                com.tplink.iot.Utils.iot.d.l(this, this.f52433d.f59442r);
            }
        }
        this.f52432c.f30538c.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jj(String str, final int i11) {
        qb0.a.f("ConnectionType", "connectType " + i11 + ", Thread: " + Thread.currentThread());
        if (TextUtils.equals(str, this.f52433d.f59442r)) {
            this.f52432c.f30550v.post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.f6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52574a.ij(i11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kj(String str) {
        int connectionType = LiveMediaAPI.getConnectionType(str);
        this.f52432c.f30550v.setVisibility(0);
        this.f52432c.f30550v.setText("Debug:" + z70.c.a(connectionType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lj(View view) {
        if (view.getAlpha() != 1.0f) {
            return;
        }
        if (this.f52433d.f59435p0.get()) {
            Wj();
        } else {
            Oi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mj(View view) {
        if (g80.i.j(this.f52433d.f59453w)) {
            Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
            return;
        }
        if (this.f52448v1) {
            zi();
            return;
        }
        Tj();
        if (cw.a.a(Hi())) {
            CameraSingleFunctionGuideDialog.Zc("C420_DAY_NIGHT_MODE", Hi(), null).show(getSupportFragmentManager(), CameraSingleFunctionGuideDialog.f52604r);
            w10.e.w(Hi(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nj(View view) {
        if (this.f52443p1) {
            yi();
            return;
        }
        Qj();
        if (g80.i.b(this.f52433d.f59424f, R.string.live_video_change_resolutions_tips)) {
            this.f52433d.f59424f.setValue(new p20.a<>(""));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oj(View view) {
        if (g80.i.j(this.f52433d.f59453w)) {
            Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
        } else if (com.tplink.iot.Utils.iot.m.K(this.f52433d.f59442r)) {
            MultiLiveVideoViewModel multiLiveVideoViewModel = this.f52447v;
            multiLiveVideoViewModel.o1(multiLiveVideoViewModel.k0() == 1 ? ACTION.STOP : ACTION.START);
        } else {
            uo.f.j(this.f52433d.f59442r, ((Integer) g80.i.f(this.f52433d.H, 0)).intValue() != 1);
            this.f52447v.r1(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pj(View view) {
        if (view.getId() == R.id.definition_smart_hq_lq) {
            Pj(true);
            uo.f.h(this.f52447v.j0(), CurrentSmartMode.AUTO_MODE);
            return;
        }
        this.f52447v.X.set(false);
        if (this.f52447v.j0() != null) {
            n40.a.d(this.f52447v.j0(), false);
        }
        this.f52447v.i1(view.getId() == R.id.definition_hq ? BitStreamType.MAIN_HD : BitStreamType.MINOR_VGA);
        uo.f.g(this.f52447v.j0());
        uo.f.h(this.f52447v.j0(), (view.getId() == R.id.definition_hq ? BitStreamType.MAIN_HD : BitStreamType.MINOR_VGA).getValue());
        yi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean qj(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4) {
            return false;
        }
        this.f52436g.getLocationOnScreen(new int[2]);
        if (r5[0] < motionEvent.getRawX() && motionEvent.getRawX() < r5[0] + this.f52436g.getWidth() && r5[1] < motionEvent.getRawY() && motionEvent.getRawY() < r5[1] + this.f52436g.getHeight()) {
            return true;
        }
        yi();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rj() {
        this.f52436g.setTextColor(getResources().getColor(R.color.white));
        this.f52443p1 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sj(View view) {
        int id2 = view.getId();
        this.f52447v.h1(id2 == R.id.infrared_mode_auto ? NightMode.AUTO : id2 == R.id.infrared_mode_day ? NightMode.DAY : NightMode.NIGHT);
        zi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean tj(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4) {
            return false;
        }
        this.f52439k.getLocationOnScreen(new int[2]);
        if (r5[0] < motionEvent.getRawX() && motionEvent.getRawX() < r5[0] + this.f52439k.getWidth() && r5[1] < motionEvent.getRawY() && motionEvent.getRawY() < r5[1] + this.f52439k.getHeight()) {
            return true;
        }
        zi();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ui() {
        this.P = Fi();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (!this.P.isAdded()) {
            fragmentTransactionBeginTransaction.add(R.id.fl_cloud_storage_fragment, this.P, CloudStorageFragment.class.getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uj() {
        if (this.f52447v.f59214x.get()) {
            this.f52439k.setTextColor(getResources().getColor(R.color.white));
        } else {
            this.f52440o.setImageResource(this.f52447v.f59217y.get() ? 2131235098 : 2131235096);
        }
        this.f52448v1 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vi() {
        if (this.f52429a == null) {
            this.f52429a = new MultiLiveAdvancedFragment();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (!this.f52429a.isAdded()) {
            MultiLiveAdvancedFragment multiLiveAdvancedFragment = this.f52429a;
            fragmentTransactionBeginTransaction.replace(R.id.video_fragment, multiLiveAdvancedFragment, multiLiveAdvancedFragment.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vj(View view) {
        this.f52433d.g0("VideoPlay.VoiceCallFragment");
    }

    private void wi(String str) {
        boolean z11 = false;
        if (TextUtils.isEmpty(str)) {
            this.f52433d.Z.set(false);
            return;
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        if (cameraDevice != null && cameraDevice.isCameraLocked()) {
            z11 = true;
        }
        this.f52435f.setEnabled(!z11);
        this.f52433d.Z.set(z11);
    }

    private boolean xi() {
        return EasyPermissions.a(this, "android.permission.RECORD_AUDIO");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xj(View view) {
        WssAmazonInstrWebActivity.jh(this, "https://www.tp-link.com/en/support/faq/2592/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yj(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool != null) {
            if (!bool.booleanValue()) {
                if (g80.i.j(this.f52433d.L)) {
                    this.f52446s.d();
                }
                Ai();
            } else {
                this.f52446s.c();
                this.f52432c.f30547q.c();
                this.f52432c.f30551w.setVisibility(8);
                Di();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zj(p20.a aVar) {
        String str = (String) aVar.a();
        if (str != null) {
            Od(str, null);
        }
    }

    public void Ai() {
        setRequestedOrientation(1);
    }

    public void Di() {
        setRequestedOrientation(0);
    }

    public void Ei(int i11) {
        super.finish();
        if (i11 != 3) {
            int[] iArrIi = Ii(i11);
            overridePendingTransition(iArrIi[0], iArrIi[1]);
        }
    }

    public String Hi() {
        return this.f52433d.f59442r;
    }

    protected void Lj(Fragment fragment, String str, Bundle bundle, int i11, int i12) {
        int i13;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                Bundle arguments = fragment.getArguments();
                if (arguments != null) {
                    for (String str2 : bundle.keySet()) {
                        if (bundle.get(str2) instanceof String) {
                            arguments.putString(str2, bundle.getString(str2));
                        } else if (bundle.get(str2) instanceof Boolean) {
                            arguments.putBoolean(str2, bundle.getBoolean(str2));
                        } else if (bundle.get(str2) instanceof Long) {
                            arguments.putLong(str2, bundle.getLong(str2));
                        } else if (bundle.get(str2) instanceof Serializable) {
                            arguments.putSerializable(str2, bundle.getSerializable(str2));
                        } else if (bundle.get(str2) instanceof Parcelable) {
                            arguments.putParcelable(str2, bundle.getParcelable(str2));
                        }
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        if ("VideoPlay.VideoControlPanelFragment".equals(str)) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.pop_down_in, R.anim.pop_down_out);
        } else {
            int[] iArrA = com.tplink.iot.Utils.k.a(i11);
            int i14 = iArrA[0];
            if (i14 != 0 && (i13 = iArrA[1]) != 0) {
                fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
            }
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, str).commitAllowingStateLoss();
    }

    public void Od(String str, Bundle bundle) {
        boolean z11;
        com.tplink.libbaseui.base.utils.o oVar = new com.tplink.libbaseui.base.utils.o();
        oVar.d(str);
        oVar.c(bundle);
        if (this.f52430b.size() <= 0 || !TextUtils.equals(str, this.f52430b.peek().b())) {
            Iterator<com.tplink.libbaseui.base.utils.o> it = this.f52430b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                } else if (it.next().b().equalsIgnoreCase(str)) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                while (!this.f52430b.pop().b().equalsIgnoreCase(str) && this.f52430b.size() > 0) {
                }
            }
            this.f52430b.push(oVar);
            Sj(str, bundle, 1);
        }
    }

    public boolean Si(String str) {
        String str2;
        if (TextUtils.isEmpty(str) || (str2 = this.f52433d.f59442r) == null) {
            return false;
        }
        return str.equals(com.tplink.iot.Utils.iot.m.o(str2));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            LiveMediaAPI.disableRelayTimer();
            this.f52447v.h0();
        } else if (action == 1 || action == 3) {
            this.f52447v.i0();
            LiveMediaAPI.enableRelayTimer();
        }
        return zDispatchTouchEvent;
    }

    @Override // android.app.Activity
    public void finish() {
        Ei(0);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity
    public boolean handleRingEvent(String str, NotificationEvent notificationEvent) {
        if (notificationEvent != NotificationEvent.RING_EVENT_ARRIVE || !TextUtils.equals(str, this.f52433d.f59442r)) {
            return false;
        }
        if (!LiveMediaAPI.isDoubleTalkClientAlive(str)) {
            this.mHandler.post(new d());
        }
        return true;
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        String strG;
        if (i11 != 0 || (strG = this.f52449w.G()) == null) {
            return;
        }
        this.f52433d.g0(strG);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        CloudStorageFragment cloudStorageFragment;
        super.onActivityResult(i11, i12, intent);
        if (1 != i11 || this.Q) {
            if (i11 != 1345 || (cloudStorageFragment = (CloudStorageFragment) getSupportFragmentManager().findFragmentByTag(CloudStorageFragment.class.getName())) == null) {
                return;
            }
            cloudStorageFragment.onActivityResult(i11, i12, intent);
            return;
        }
        if (!EasyPermissions.a(this, "android.permission.RECORD_AUDIO")) {
            this.f52449w.f59396p.set(false);
            this.f52449w.f59398r.set(false);
        } else {
            String strG = this.f52449w.G();
            if (strG != null) {
                this.f52433d.g0(strG);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f52433d.f59439p4.get()) {
            Ai();
        } else if (this.f52433d.f59435p0.get()) {
            Vj();
        } else {
            Bi();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        ALCameraDevice cameraDevice;
        if (view.getId() == R.id.locked_cover && (str2 = this.f52433d.f59442r) != null && (cameraDevice = TPIoTClientManager.Y0(str2).getCameraDevice()) != null) {
            com.tplink.iot.viewmodel.home.m.g(this, cameraDevice.getLockMessage());
        }
        if (view.getId() != R.id.tv_action || (str = this.f52433d.f59442r) == null) {
            return;
        }
        if (TPIoTClientManager.Y0(str).getCameraDevice().isUserRoleTypeDevice()) {
            Toast.makeText(this, R.string.camera_share_tip_no_permission, 0).show();
        } else {
            this.f52433d.H();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f52433d.h0(configuration.orientation == 2);
        dk();
        this.f52433d.D();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.b bVar = this.f52454z;
        if (bVar != null && !bVar.isDisposed()) {
            this.f52454z.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.L;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        io.reactivex.disposables.a aVar = this.H;
        if (aVar != null) {
            aVar.dispose();
        }
        yi();
        zi();
        this.I.e();
        ScreenOrientationListenHelper screenOrientationListenHelper = this.M;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.d();
        }
        String str = this.f52433d.f59442r;
        if (str != null) {
            LiveMediaAPI.stopRecord(str);
            hf.a().b(this.f52433d.f59442r).x();
        }
        LiveMediaAPI.destroyAllDisplayAndStream();
        z70.t.f("");
        io.reactivex.disposables.b bVar3 = this.f52453y1;
        if (bVar3 != null) {
            bVar3.dispose();
        }
        if (com.tplink.libbaseui.base.core.m.l()) {
            LiveMediaAPI.setConnectionTypeListenerEnable(false);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return true;
        }
        if (this.f52433d.f59435p0.get()) {
            Rj();
            return true;
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        VideoPlayViewModel videoPlayViewModel = this.f52433d;
        if (videoPlayViewModel != null && this.f52442p0) {
            LiveMediaAPI.previewScreenShot(videoPlayViewModel.f59442r);
        }
        bk();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.f52435f.setAlpha(Ti(this.f52433d.f59442r) ? 1.0f : 0.4f);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        EasyPermissions.d(i11, strArr, iArr, this);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f52450x.N();
        this.f52447v.V0();
        this.f52447v.p0(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (TextUtils.isEmpty(this.f52433d.f59442r)) {
            return;
        }
        VideoPlayViewModel videoPlayViewModel = this.f52433d;
        if (bw.a.a(videoPlayViewModel.f59442r, videoPlayViewModel.K())) {
            return;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.d7
            @Override // java.lang.Runnable
            public final void run() {
                this.f52526a.Xi();
            }
        }, 800L);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f52438i1 = System.currentTimeMillis();
        this.f52433d.D();
        this.f52433d.c0();
        this.f52449w.X();
        LiveMediaAPI.setPlayInPreviewPage(false);
        LiveMediaAPI.bindCallingVariable(this.f52449w.f59396p);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.I.dispose();
        LiveMediaAPI.disableRelayTimer();
        if (LiveMediaAPI.getCallingObservable() == this.f52449w.f59396p) {
            LiveMediaAPI.bindCallingVariable(null);
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
        new AppSettingsDialog.b(this).d(R.string.permission_setting_ask_again).c(R.string.action_yes).b(R.string.action_no).e(i11 == 0 ? 1 : -1).a().d();
    }

    public void yi() {
        PopupWindow popupWindow = this.f52437i;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f52437i.dismiss();
        this.f52437i = null;
    }

    public void zi() {
        PopupWindow popupWindow = this.f52441p;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f52441p.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void wj(View view) {
    }
}
