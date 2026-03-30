package com.tplink.iot.view.ipcamera.play;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.Observable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.ControlComponent;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.view.ipcamera.setting.detection.DetectionSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TapoCareFunctionActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoControlPanelViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.DetectionRectViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class VideoControlPanelFragment extends BaseFragment implements r.a {
    private CameraLoadingView A;
    private TextView B;
    private TextView H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private VideoPlayViewModel f52402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LensMaskViewModel f52403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoControlPanelViewModel f52404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudTerraceControlViewModel f52405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MultiLiveVideoViewModel f52406g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DetectionRectViewModel f52407i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f52408k;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CloudVideoViewModel f52414s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeviceCloudProductV2 f52415v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MutableLiveData<Boolean> f52409o = new MutableLiveData<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.reactivex.disposables.a f52410p = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<ControlComponent> f52412q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<TextView> f52413r = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f52416w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f52417x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f52418y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f52419z = false;
    private final Observable.OnPropertyChangedCallback I = new d();
    private final View.OnClickListener L = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.l5
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52678a.wf(view);
        }
    };
    private final View.OnClickListener M = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.m5
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52686a.Bf(view);
        }
    };
    private final View.OnClickListener P = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.u4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52748a.Le(view);
        }
    };
    private final View.OnClickListener Q = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.v4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52755a.Ve(view);
        }
    };
    private final View.OnClickListener W = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.w4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52770a.Ye(view);
        }
    };
    private final View.OnClickListener X = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.x4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52779a.jf(view);
        }
    };
    private final View.OnClickListener Y = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.y4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52787a.nf(view);
        }
    };
    private final View.OnClickListener Z = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.z4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52795a.qf(view);
        }
    };

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final View.OnClickListener f52411p0 = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.a5
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f52495a.tf(view);
        }
    };

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            p20.a<String> value;
            if (!VideoControlPanelFragment.this.f52402c.f59431n4.get() || VideoControlPanelFragment.this.f52402c.W == null || (value = VideoControlPanelFragment.this.f52402c.f59423e.getValue()) == null) {
                return;
            }
            String strC = value.c();
            if (strC != null && TextUtils.equals(VideoControlPanelFragment.this.f52402c.W, VideoControlPanelFragment.this.f52402c.f59442r)) {
                VideoControlPanelFragment.this.f52402c.g0(strC);
            }
            VideoControlPanelFragment.this.f52402c.W = null;
            VideoControlPanelFragment.this.f52406g.f59194i.setValue(Boolean.FALSE);
        }
    }

    class b implements Observer<DeviceCloudProductV2> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(DeviceCloudProductV2 deviceCloudProductV2) {
            VideoControlPanelFragment.this.f52415v = deviceCloudProductV2;
        }
    }

    class c implements Observer<List<OrderInfo>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            VideoControlPanelFragment videoControlPanelFragment = VideoControlPanelFragment.this;
            videoControlPanelFragment.f52416w = videoControlPanelFragment.f52414s.X0(list);
        }
    }

    class d extends Observable.OnPropertyChangedCallback {
        d() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            VideoControlPanelFragment.this.dg();
        }
    }

    class e implements df0.g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                VideoControlPanelFragment.this.bg();
            } else {
                VideoControlPanelFragment.this.f52402c.g0("VideoPlay.CloudTerraceControlFragment");
            }
        }
    }

    class f implements df0.g<Boolean> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue() && !g80.i.j(VideoControlPanelFragment.this.f52403d.f59109a)) {
                VideoControlPanelFragment.this.bg();
                return;
            }
            if (VideoControlPanelFragment.this.f52405f.f0()) {
                TSnackbar.B(VideoControlPanelFragment.this, R.string.cloud_terrace_correcting_hint, -1).O();
            } else if (VideoControlPanelFragment.this.f52405f.g0()) {
                TSnackbar.B(VideoControlPanelFragment.this, R.string.cloud_terrace_control_cruising, -1).O();
            } else {
                VideoControlPanelFragment.this.f52403d.w();
            }
        }
    }

    class g implements TPMaterialDialogV2.d {
        g() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            VideoControlPanelFragment.this.f52402c.H();
        }
    }

    class h implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f52427a;

        h(TPMaterialDialogV2 tPMaterialDialogV2) {
            this.f52427a = tPMaterialDialogV2;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f52427a.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bf(View view) {
        if (com.tplink.iot.Utils.iot.m.R(this.f52402c.f59442r) || !pe()) {
            this.f52406g.f59206q.set(true);
            if (this.f52406g.f59193g.get()) {
                this.f52402c.f59423e.setValue(new p20.a<>("VideoPlay.TalkFragment"));
            } else {
                this.f52402c.g0("VideoPlay.TalkFragment");
            }
        }
    }

    private void De() {
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        this.f52408k = activity.getIntent().getStringExtra("device_id_md5");
        this.f52402c = (VideoPlayViewModel) ViewModelProviders.of(activity).get(VideoPlayViewModel.class);
        this.f52406g = (MultiLiveVideoViewModel) ViewModelProviders.of(activity).get(MultiLiveVideoViewModel.class);
        LensMaskViewModel lensMaskViewModel = (LensMaskViewModel) ViewModelProviders.of(activity).get(LensMaskViewModel.class);
        this.f52403d = lensMaskViewModel;
        lensMaskViewModel.Q(activity);
        this.f52404e = (VideoControlPanelViewModel) ViewModelProviders.of(getActivity()).get(VideoControlPanelViewModel.class);
        this.f52414s = (CloudVideoViewModel) ViewModelProviders.of(getActivity()).get(CloudVideoViewModel.class);
        String str = this.f52408k;
        if (str == null) {
            str = "";
        }
        this.f52407i = (DetectionRectViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DetectionRectViewModel.class);
        this.f52405f = (CloudTerraceControlViewModel) ViewModelProviders.of(activity).get(CloudTerraceControlViewModel.class);
        this.f52404e.P(this.f52408k);
    }

    private void Fe() {
        if (this.f52404e.B() != null) {
            this.f52404e.B().f59431n4.addOnPropertyChangedCallback(this.I);
            this.f52404e.B().f59448v.addOnPropertyChangedCallback(this.I);
            this.f52404e.B().f59433o4.addOnPropertyChangedCallback(this.I);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ff(String str) {
        boolean zIsUserRoleTypeDevice;
        if (!TextUtils.equals(str, this.f52408k) && g80.i.i(this.f52406g.f59194i)) {
            VideoPlayViewModel videoPlayViewModel = this.f52402c;
            if (videoPlayViewModel.W != null) {
                videoPlayViewModel.W = null;
            }
        }
        this.f52408k = str;
        this.f52409o.setValue(Boolean.valueOf(TextUtils.isEmpty(str)));
        this.f52403d.P(this.f52408k);
        this.f52404e.z();
        this.f52404e.C();
        ne(this.f52408k);
        String str2 = this.f52408k;
        if (str2 != null) {
            String strO = com.tplink.iot.Utils.iot.m.o(str2);
            if (strO != null) {
                this.f52414s.G0(strO);
            }
            this.f52407i.r(this.f52408k);
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f52408k).getCameraDevice();
            zIsUserRoleTypeDevice = cameraDevice != null ? cameraDevice.isUserRoleTypeDevice() : false;
            this.f52418y = zIsUserRoleTypeDevice;
        } else {
            zIsUserRoleTypeDevice = true;
        }
        if (getView() != null) {
            getView().setBackgroundResource(zIsUserRoleTypeDevice ? R.color.camera_standard_background : R.color.white);
        }
        dg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void If(p20.a aVar) {
        if (aVar == null || aVar.b()) {
            return;
        }
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TSnackbar.C(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke(Boolean bool) {
        this.f52419z = org.apache.commons.lang.b.d(bool);
        dg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(View view) {
        if (com.tplink.iot.Utils.iot.m.R(this.f52402c.f59442r) || !pe()) {
            this.f52402c.g0("QuickResponseFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lf(Boolean bool) {
        if (bool == null || this.f52402c.f59442r == null || !bool.booleanValue()) {
            return;
        }
        this.f52402c.f59431n4.set(false);
        this.f52402c.f59433o4.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pf(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f52402c.G();
        }
        this.f52417x = org.apache.commons.lang.b.d(bool);
        dg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sf(Boolean bool) {
        if (this.A == null) {
            return;
        }
        if (org.apache.commons.lang.b.d(bool)) {
            this.A.b();
        } else {
            this.A.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(View view) {
        if (pe()) {
            return;
        }
        this.f52402c.E().G(new e()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vf(Boolean bool) {
        if (this.A == null) {
            return;
        }
        if (org.apache.commons.lang.b.d(bool)) {
            this.A.b();
        } else {
            this.A.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wf(p20.a aVar) {
        ve();
        xe();
        Fe();
        dg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Xf(Boolean bool) {
        TextView textViewRe = re(10);
        if (!bool.booleanValue()) {
            if (textViewRe != null) {
                textViewRe.setText(R.string.live_detection_rect_close);
                textViewRe.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ContextCompat.getDrawable(getContext(), 2131232752), (Drawable) null, (Drawable) null);
                LiveMediaAPI.setDetectRegionOption(this.f52408k, false);
                return;
            }
            return;
        }
        if (textViewRe != null) {
            textViewRe.setText(R.string.live_detection_rect_open);
            textViewRe.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ContextCompat.getDrawable(getContext(), 2131232753), (Drawable) null, (Drawable) null);
            LiveMediaAPI.setDetectRegionOption(this.f52408k, true);
            LiveMediaAPI.setUseDetectTextLabel(this.f52408k, g80.i.j(this.f52407i.f59890e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(View view) {
        if (pe()) {
            return;
        }
        this.f52402c.E().G(new f()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze() {
        DetectionSettingActivity.sh(getActivity(), this.f52408k);
    }

    private void ag() {
        for (ControlComponent controlComponent : com.tplink.iot.Utils.iot.o.INSTANCE.a().values()) {
            if (controlComponent != null) {
                controlComponent.e(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bg() {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(requireContext());
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.j(getResources().getString(R.string.close_patrol_mode_before_operate_pan_title)).l(R.string.common_cancel, R.color.common_grey, new h(tPMaterialDialogV2Create)).o(R.string.smart_action_device_turn_off, R.color.common_iot_main_blue, new g()).g(8, 8).setCancelable(false).c(false).create();
        tPMaterialDialogV2Create.show();
    }

    private void cg() {
        this.f52402c.f59444s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.t4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52740a.Ff((String) obj);
            }
        });
        this.f52402c.f59431n4.addOnPropertyChangedCallback(new a());
        Observer<? super p20.a<String>> observer = new Observer() { // from class: com.tplink.iot.view.ipcamera.play.e5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52563a.If((p20.a) obj);
            }
        };
        this.f52403d.f59119p.observe(this, observer);
        this.f52404e.f59415i.observe(this, observer);
        if (!this.f52403d.f59109a.hasActiveObservers()) {
            MutableLiveData<Boolean> mutableLiveData = this.f52403d.f59109a;
            FragmentActivity activity = getActivity();
            Objects.requireNonNull(activity);
            mutableLiveData.observe(activity, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.f5
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f52573a.Lf((Boolean) obj);
                }
            });
        }
        this.f52403d.f59109a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.g5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52634a.Pf((Boolean) obj);
            }
        });
        this.f52414s.I0().observe(this, new b());
        this.f52414s.d1().observe(this, new c());
        this.f52403d.f59110b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.h5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52643a.Sf((Boolean) obj);
            }
        });
        this.f52404e.f59409b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.i5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52652a.Vf((Boolean) obj);
            }
        });
        this.f52404e.f59416k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.j5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52661a.Wf((p20.a) obj);
            }
        });
        this.f52407i.f59889d.observe(requireActivity(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.k5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52670a.Xf((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dg() {
        VideoPlayViewModel videoPlayViewModelB = this.f52404e.B();
        if (videoPlayViewModelB != null) {
            TextView textViewRe = re(0);
            boolean zR = com.tplink.iot.Utils.iot.m.R(videoPlayViewModelB.f59442r);
            if (textViewRe != null) {
                boolean z11 = (this.f52418y && !zR) || (videoPlayViewModelB.f59441q4.get() && videoPlayViewModelB.f59431n4.get() && !this.f52417x && !this.f52419z);
                boolean z12 = (this.f52418y && !zR) || !videoPlayViewModelB.f59441q4.get() || !videoPlayViewModelB.f59431n4.get() || this.f52417x || this.f52419z;
                textViewRe.setEnabled(z11);
                textViewRe.setAlpha(z12 ? 0.5f : 1.0f);
            }
            TextView textViewRe2 = re(1);
            if (textViewRe2 != null) {
                boolean z13 = (this.f52418y && !zR) || (videoPlayViewModelB.f59441q4.get() && videoPlayViewModelB.f59431n4.get() && !this.f52417x && !this.f52419z);
                boolean z14 = (this.f52418y && !zR) || !videoPlayViewModelB.f59441q4.get() || !videoPlayViewModelB.f59431n4.get() || this.f52417x || this.f52419z;
                textViewRe2.setEnabled(z13);
                textViewRe2.setAlpha(z14 ? 0.5f : 1.0f);
            }
            TextView textViewRe3 = re(2);
            if (textViewRe3 != null) {
                boolean z15 = this.f52418y || !(!videoPlayViewModelB.f59431n4.get() || this.f52417x || this.f52419z);
                boolean z16 = this.f52418y || !videoPlayViewModelB.f59431n4.get() || this.f52417x || this.f52419z;
                textViewRe3.setEnabled(z15);
                textViewRe3.setAlpha(z16 ? 0.5f : 1.0f);
            }
            TextView textViewRe4 = re(3);
            if (textViewRe4 != null) {
                boolean z17 = this.f52418y || (videoPlayViewModelB.f59445s4.get() && !this.f52419z && videoPlayViewModelB.f59433o4.get());
                boolean z18 = this.f52418y || !videoPlayViewModelB.f59445s4.get() || !videoPlayViewModelB.f59433o4.get() || this.f52419z;
                textViewRe4.setEnabled(z17);
                textViewRe4.setAlpha(z18 ? 0.5f : 1.0f);
                textViewRe4.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ContextCompat.getDrawable(getContext(), this.f52417x ? 2131235195 : R.drawable.monitoring), (Drawable) null, (Drawable) null);
            }
            TextView textViewRe5 = re(4);
            if (textViewRe5 != null) {
                boolean z19 = this.f52418y || ((videoPlayViewModelB.f59447u4.get() || videoPlayViewModelB.f59452v4.get()) && videoPlayViewModelB.f59431n4.get() && !this.f52417x && !this.f52419z);
                boolean z21 = this.f52418y || !(videoPlayViewModelB.f59447u4.get() || videoPlayViewModelB.f59452v4.get()) || !videoPlayViewModelB.f59431n4.get() || this.f52417x || this.f52419z;
                textViewRe5.setEnabled(z19);
                textViewRe5.setAlpha(z21 ? 0.5f : 1.0f);
                textViewRe5.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ContextCompat.getDrawable(getContext(), videoPlayViewModelB.f59448v.get() ? 2131231819 : 2131231816), (Drawable) null, (Drawable) null);
                textViewRe5.setText(videoPlayViewModelB.f59448v.get() ? R.string.camera_alarm_on : R.string.camera_alarm_off);
            }
            TextView textViewRe6 = re(5);
            if (textViewRe6 != null) {
                boolean z22 = !g80.i.j(this.f52409o);
                textViewRe6.setEnabled(z22);
                textViewRe6.setAlpha(z22 ? 1.0f : 0.5f);
            }
            TextView textViewRe7 = re(9);
            if (textViewRe7 != null) {
                boolean z23 = (this.f52418y || g80.i.j(this.f52409o)) ? false : true;
                textViewRe7.setEnabled(z23);
                textViewRe7.setAlpha(z23 ? 1.0f : 0.5f);
            }
            TextView textViewRe8 = re(10);
            if (textViewRe8 != null) {
                boolean z24 = (videoPlayViewModelB.f59431n4.get() && !this.f52419z) || this.f52418y;
                boolean z25 = !videoPlayViewModelB.f59431n4.get() || this.f52419z || this.f52418y;
                textViewRe8.setEnabled(z24);
                Boolean value = this.f52407i.f59889d.getValue();
                if (value == null || !value.booleanValue()) {
                    LiveMediaAPI.setDetectRegionOption(this.f52408k, false);
                    textViewRe8.setText(R.string.live_detection_rect_close);
                    textViewRe8.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ContextCompat.getDrawable(getContext(), 2131232752), (Drawable) null, (Drawable) null);
                } else {
                    LiveMediaAPI.setDetectRegionOption(this.f52408k, true);
                    LiveMediaAPI.setUseDetectTextLabel(this.f52408k, g80.i.j(this.f52407i.f59890e));
                    textViewRe8.setText(R.string.live_detection_rect_open);
                    textViewRe8.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ContextCompat.getDrawable(getContext(), 2131232753), (Drawable) null, (Drawable) null);
                }
                textViewRe8.setAlpha(z25 ? 0.5f : 1.0f);
            }
            TextView textViewRe9 = re(11);
            if (textViewRe9 != null) {
                boolean z26 = (this.f52418y && !zR) || !(!videoPlayViewModelB.f59431n4.get() || this.f52417x || this.f52419z);
                boolean z27 = (this.f52418y && !zR) || !videoPlayViewModelB.f59431n4.get() || this.f52417x || this.f52419z;
                textViewRe9.setEnabled(z26);
                textViewRe9.setAlpha(z27 ? 0.5f : 1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff(Boolean bool) throws Exception {
        this.f52404e.f59409b.postValue(Boolean.FALSE);
        if (bool.booleanValue()) {
            this.f52404e.O(!this.f52402c.f59448v.get());
            return;
        }
        UniversalDialog universalDialogM = new UniversalDialog.a().x(getString(R.string.video_control_detection_not_enable)).r(getString(R.string.video_control_alerts_not_enable_message)).t(getString(R.string.action_cancel)).v(getString(R.string.video_control_detection_enable)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.d5
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52524a.Ze();
            }
        }).m();
        FragmentManager fragmentManager = getFragmentManager();
        Objects.requireNonNull(fragmentManager);
        universalDialogM.show(fragmentManager, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jf(View view) {
        if (pe()) {
            return;
        }
        this.f52404e.f59409b.postValue(Boolean.TRUE);
        if (this.f52402c.f59448v.get()) {
            this.f52404e.O(!this.f52402c.f59448v.get());
        } else {
            this.f52410p.c(this.f52402c.J().M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.b5
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f52506a.ff((Boolean) obj);
                }
            }));
        }
    }

    private void le(int i11, View.OnClickListener onClickListener) {
        ControlComponent controlComponent = com.tplink.iot.Utils.iot.o.INSTANCE.a().get(Integer.valueOf(i11));
        if (controlComponent != null) {
            controlComponent.e(onClickListener);
            this.f52412q.add(controlComponent);
        }
    }

    private void me(int i11, View.OnClickListener onClickListener, int i12) {
        ControlComponent controlComponent = com.tplink.iot.Utils.iot.o.INSTANCE.a().get(Integer.valueOf(i11));
        if (controlComponent != null) {
            controlComponent.e(onClickListener);
            this.f52412q.add(i12, controlComponent);
        }
    }

    private void ne(String str) {
        if (str != null) {
            ((FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, FirmwareRepository.class)).f66030b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.c5
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f52515a.Ke((Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(View view) {
        String str = this.f52402c.f59442r;
        if (str != null) {
            LiveMediaAPI.stopRecord(str);
            LiveMediaAPI.destroyAllDisplayAndStream();
            PlaybackAndMemoriesActivity.Ih(getActivity(), str);
        }
    }

    private boolean pe() {
        if (g80.i.j(this.f52409o)) {
            return true;
        }
        if (!g80.i.j(this.f52402c.f59453w)) {
            return false;
        }
        Toast.makeText(getContext(), R.string.camera_share_tip_no_permission, 0).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qf(View view) {
        if (pe()) {
            return;
        }
        uo.z.t(this.f52402c.f59442r);
        if (this.f52414s.z0(this.f52415v) || this.f52414s.y0(this.f52415v) || this.f52416w) {
            TapoCareFunctionActivity.Uh(requireContext(), this.f52402c.f59442r);
        } else {
            BillingDialogActivity.fh(getActivity(), com.tplink.libbaseui.base.utils.v.l(com.tplink.iot.Utils.iot.m.o(this.f52408k), com.tplink.iot.Utils.iot.m.r(this.f52408k)));
        }
    }

    private TextView re(int i11) {
        List<TextView> list = this.f52413r;
        if (list == null) {
            return null;
        }
        for (TextView textView : list) {
            if (textView.getTag() != null && ((Integer) textView.getTag()).intValue() == i11) {
                return textView;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void tf(View view) {
        if (pe()) {
            return;
        }
        this.f52407i.o();
    }

    private void ve() {
        this.f52412q.clear();
        le(0, this.M);
        if (this.f52402c.f59443r4.get()) {
            le(2, this.Q);
        }
        le(1, this.L);
        if (this.f52402c.E4.get()) {
            le(11, this.P);
        }
        le(3, this.W);
        if (this.f52402c.f59447u4.get() || this.f52402c.f59452v4.get()) {
            le(4, this.X);
        }
        if (this.f52402c.D4.get()) {
            le(10, this.f52411p0);
        }
        le(5, this.Y);
        if (TextUtils.isEmpty(this.f52408k) || !yz.b.f(this.f52408k)) {
            return;
        }
        if (this.f52412q.size() < 5) {
            le(9, this.Z);
        } else if (this.f52412q.size() == 5) {
            me(9, this.Z, 4);
        } else {
            me(9, this.Z, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wf(View view) {
        if (com.tplink.iot.Utils.iot.m.R(this.f52402c.f59442r) || !pe()) {
            this.f52406g.f59206q.set(true);
            if (this.f52406g.f59193g.get()) {
                this.f52402c.f59423e.setValue(new p20.a<>("VideoPlay.VoiceCallFragment"));
            } else {
                this.f52402c.g0("VideoPlay.VoiceCallFragment");
            }
        }
    }

    private void xe() {
        if (this.f52412q.size() <= 6) {
            TextView textView = this.B;
            if (textView != null && this.H != null) {
                textView.setVisibility(8);
                this.H.setVisibility(8);
                this.f52413r.remove(this.B);
                this.f52413r.remove(this.H);
            }
        } else if (!this.f52413r.contains(this.B) && !this.f52413r.contains(this.H)) {
            this.B.setVisibility(0);
            this.H.setVisibility(0);
            this.f52413r.add(3, this.B);
            this.f52413r.add(this.H);
        }
        for (int i11 = 0; i11 < this.f52413r.size(); i11++) {
            TextView textView2 = this.f52413r.get(i11);
            if (textView2 != null) {
                if (this.f52412q.size() <= i11 || this.f52412q.get(i11) == null) {
                    textView2.setVisibility(4);
                } else {
                    textView2.setVisibility(0);
                    ControlComponent controlComponent = this.f52412q.get(i11);
                    textView2.setText(controlComponent.getTextId());
                    textView2.setTag(Integer.valueOf(controlComponent.getId()));
                    textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, ContextCompat.getDrawable(getContext(), controlComponent.getDrawableId()), (Drawable) null, (Drawable) null);
                    View.OnClickListener clickListener = controlComponent.getClickListener();
                    if (clickListener != null) {
                        textView2.setOnClickListener(clickListener);
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 1345) {
            this.f52414s.G0(com.tplink.iot.Utils.iot.m.o(this.f52408k));
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_video_panel, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.talk_tv);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.control_tv);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.call_tv);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.privacy_tv);
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.alerts_tv);
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.memory_tv);
        this.B = (TextView) viewInflate.findViewById(R.id.four_tv);
        this.H = (TextView) viewInflate.findViewById(R.id.eight_tv);
        this.A = (CameraLoadingView) viewInflate.findViewById(R.id.loading_view);
        this.f52413r.add(textView);
        this.f52413r.add(textView2);
        this.f52413r.add(textView3);
        this.f52413r.add(this.B);
        this.f52413r.add(textView4);
        this.f52413r.add(textView5);
        this.f52413r.add(textView6);
        this.f52413r.add(this.H);
        De();
        cg();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f52410p.e();
        ag();
        this.f52413r.clear();
        this.f52413r = null;
        VideoControlPanelViewModel videoControlPanelViewModel = this.f52404e;
        if (videoControlPanelViewModel == null || videoControlPanelViewModel.B() == null) {
            return;
        }
        this.f52404e.B().f59431n4.removeOnPropertyChangedCallback(this.I);
        this.f52404e.B().f59448v.removeOnPropertyChangedCallback(this.I);
        this.f52404e.B().f59433o4.removeOnPropertyChangedCallback(this.I);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f52407i.q();
    }

    @Override // com.tplink.libbaseui.base.utils.r.a
    public void z8() {
        this.f52414s.G0(com.tplink.iot.Utils.iot.m.o(this.f52408k));
    }
}
