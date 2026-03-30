package com.tplink.hellotp.features.devicesettings.camera.activityzone;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.a0;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ji.q;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCActivityZoneSettingFragmentV2 extends AbstractMvpFragment<com.tplink.hellotp.features.devicesettings.camera.activityzone.b, com.tplink.hellotp.features.devicesettings.camera.activityzone.a> implements com.tplink.hellotp.features.devicesettings.camera.activityzone.b {
    private DeviceContext A;
    private Integer H;
    private int I;
    private DetectArea P;
    private i Q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewPortLayout f15944i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f15946k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f15947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f15948p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f15950q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f15951r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f15952s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f15953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LiveStreamComponentView f15954w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextureView f15955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f15956y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f15957z;
    private boolean B = false;
    private List<DetectArea> L = new ArrayList();
    private List<DetectArea> M = new ArrayList();
    private q W = new a();
    private ViewPortLayout.b X = new b();
    private View.OnClickListener Y = new c();
    private View.OnClickListener Z = new d();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View.OnClickListener f15949p0 = new e();

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private View.OnClickListener f15943b1 = new f();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private View.OnClickListener f15945i1 = new g();

    class b implements ViewPortLayout.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void a(hf.c cVar) {
            KCActivityZoneSettingFragmentV2.this.nf();
            KCActivityZoneSettingFragmentV2.this.Le();
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void b(hf.c cVar, boolean z11) {
            if (z11) {
                return;
            }
            KCActivityZoneSettingFragmentV2.this.Le();
            KCActivityZoneSettingFragmentV2.this.wf(cVar);
            KCActivityZoneSettingFragmentV2.this.qf();
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void c(hf.c cVar) {
            KCActivityZoneSettingFragmentV2.this.nf();
            KCActivityZoneSettingFragmentV2.this.qf();
            KCActivityZoneSettingFragmentV2.this.wf(cVar);
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void d() {
            KCActivityZoneSettingFragmentV2.this.wf(null);
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout.b
        public void e(hf.c cVar) {
            KCActivityZoneSettingFragmentV2.this.nf();
            KCActivityZoneSettingFragmentV2.this.Le();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingFragmentV2.this.f15944i.R();
            KCActivityZoneSettingFragmentV2.this.jf();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!KCActivityZoneSettingFragmentV2.this.le()) {
                Toast.makeText(KCActivityZoneSettingFragmentV2.this.getContext(), KCActivityZoneSettingFragmentV2.this.getString(p.setting_add_zone_tip, 4), 0).show();
            } else {
                KCActivityZoneSettingFragmentV2.this.f15944i.a();
                KCActivityZoneSettingFragmentV2.this.jf();
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingFragmentV2.this.f15944i.Q();
            KCActivityZoneSettingFragmentV2.this.jf();
            KCActivityZoneSettingFragmentV2.this.wf(null);
            KCActivityZoneSettingFragmentV2.this.nf();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingFragmentV2.this.getActivity().setRequestedOrientation(0);
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCActivityZoneSettingFragmentV2.this.getActivity().setRequestedOrientation(1);
        }
    }

    class h implements DialogInterface.OnClickListener {
        h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            KCActivityZoneSettingFragmentV2.this.getActivity().finish();
            dialogInterface.dismiss();
        }
    }

    public interface i {
        void p4(boolean z11);
    }

    private void Bf(List<DetectArea> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        RectF contentRect = this.f15944i.getContentRect();
        this.f15944i.Q();
        if (contentRect != null) {
            Iterator<DetectArea> it = list.iterator();
            while (it.hasNext()) {
                this.f15944i.c(xe.c.b(contentRect, it.next()), ne());
            }
            jf();
        }
    }

    public static KCActivityZoneSettingFragmentV2 De(DeviceContext deviceContext, int i11, int i12) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (i11 != -1) {
            bundle.putInt("EXTRA_KEY_PRESET_INDEX", i11);
        }
        bundle.putInt("EXTRA_DETECTION_TYPE", i12);
        KCActivityZoneSettingFragmentV2 kCActivityZoneSettingFragmentV2 = new KCActivityZoneSettingFragmentV2();
        kCActivityZoneSettingFragmentV2.setArguments(bundle);
        return kCActivityZoneSettingFragmentV2;
    }

    private void Ff(List<hf.c> list) {
        List<DetectArea> listC = xe.c.c(this.f15944i.getContentRect(), list);
        if (ne()) {
            getPresenter().T4(this.A, listC, this.H);
        } else {
            getPresenter().h5(this.A, listC, this.H);
        }
        this.B = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Le() {
        if (this.f15944i.getViewPortCount() > 0) {
            this.M.clear();
            this.M.addAll(xe.c.c(this.f15944i.getContentRect(), this.f15944i.getViewPorts()));
        } else if (isVisible()) {
            this.M.clear();
        }
    }

    private void Ve(boolean z11) {
        this.f15948p.setAlpha(z11 ? 1.0f : 0.5f);
        View view = this.f15950q;
        if (view != null) {
            view.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    private void Ye(boolean z11) {
        this.f15951r.setEnabled(z11);
        this.f15951r.setAlpha(z11 ? 1.0f : 0.5f);
        View view = this.f15952s;
        if (view != null) {
            view.setEnabled(z11);
            this.f15952s.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    private void Ze(boolean z11) {
        this.f15946k.setEnabled(z11);
        this.f15946k.setAlpha(z11 ? 1.0f : 0.5f);
        View view = this.f15947o;
        if (view != null) {
            view.setEnabled(z11);
            this.f15947o.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    private void de() {
        if (getArguments() != null) {
            if (getArguments().containsKey("EXTRA_KEY_DEVICE_ID")) {
                String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
                if (!TextUtils.a(string)) {
                    this.A = this.f21517a.c().z(string);
                }
            }
            if (getArguments().containsKey("EXTRA_KEY_PRESET_INDEX")) {
                this.H = Integer.valueOf(getArguments().getInt("EXTRA_KEY_PRESET_INDEX", -1));
            }
            if (getArguments().containsKey("EXTRA_DETECTION_TYPE")) {
                this.I = getArguments().getInt("EXTRA_DETECTION_TYPE", -1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jf() {
        this.f15944i.V();
        Le();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean le() {
        return this.f15944i.getViewPortCount() < 4;
    }

    private boolean ne() {
        return this.I == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nf() {
        Ve(le());
        Ze(this.f15944i.getSelectedViewPort() != null);
        Ye(this.f15944i.getViewPortCount() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qf() {
        if (this.f15944i.getSelectedViewPort() != null) {
            hf.c selectedViewPort = this.f15944i.getSelectedViewPort();
            ArrayList arrayList = new ArrayList();
            arrayList.add(selectedViewPort);
            if (gf.a.c(xe.c.c(this.f15944i.getContentRect(), arrayList), 3)) {
                this.f15957z.setVisibility(0);
            } else {
                this.f15957z.setVisibility(4);
            }
        }
    }

    private boolean re() {
        KCActivityZoneSettingActivityV2 kCActivityZoneSettingActivityV2 = (KCActivityZoneSettingActivityV2) getActivity();
        if (kCActivityZoneSettingActivityV2 == null || kCActivityZoneSettingActivityV2.yh() == null || kCActivityZoneSettingActivityV2.yh().isEmpty()) {
            return false;
        }
        this.M = kCActivityZoneSettingActivityV2.yh();
        return true;
    }

    private void tf(List<DetectArea> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.L.clear();
        this.L.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ve() {
        Bf(new ArrayList(this.M));
        if (this.P == null || this.f15944i.getContentRect() == null) {
            return;
        }
        this.f15944i.setSelectedViewPort(new hf.c(xe.c.b(this.f15944i.getContentRect(), this.P)));
        this.f15944i.V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x001c), top: B:13:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void wf(hf.c r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L1c
            com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout r0 = r1.f15944i     // Catch: java.lang.Throwable -> L21
            android.graphics.RectF r0 = r0.getContentRect()     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L1c
            com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout r0 = r1.f15944i     // Catch: java.lang.Throwable -> L21
            android.graphics.RectF r0 = r0.getContentRect()     // Catch: java.lang.Throwable -> L21
            java.util.List r2 = r2.a()     // Catch: java.lang.Throwable -> L21
            com.tplinkra.iot.devices.camera.impl.DetectArea r2 = xe.c.a(r0, r2)     // Catch: java.lang.Throwable -> L21
            r1.P = r2     // Catch: java.lang.Throwable -> L21
            goto L1f
        L1c:
            r2 = 0
            r1.P = r2     // Catch: java.lang.Throwable -> L21
        L1f:
            monitor-exit(r1)
            return
        L21:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingFragmentV2.wf(hf.c):void");
    }

    private void xe() {
        if (ne()) {
            getPresenter().A1(this.A, this.H);
        } else {
            getPresenter().d(this.A, this.H);
        }
    }

    public void Fe() {
        if (this.M.isEmpty()) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: xe.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f92731a.ve();
            }
        }, 500L);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void H0(boolean z11) {
        if (isResumed()) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), ln.b.f82009a, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
            }
        }
    }

    public void Ke() {
        if (this.B) {
            return;
        }
        Ff(this.f15944i.getViewPorts());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    @NonNull
    /* JADX INFO: renamed from: ce, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.activityzone.a i1() {
        return new com.tplink.hellotp.features.devicesettings.camera.activityzone.c(zd0.a.s(getContext()));
    }

    public List<DetectArea> fe() {
        return this.M;
    }

    public void ff(boolean z11) {
        LiveStreamComponentView liveStreamComponentView = this.f15954w;
        if (liveStreamComponentView == null) {
            return;
        }
        if (z11) {
            liveStreamComponentView.x(this.A);
            return;
        }
        liveStreamComponentView.c5(true);
        this.f15954w.M(this.A);
        KCActivityZoneSettingActivityV2.Hh(true);
    }

    public boolean je() {
        return this.f15944i.getViewPortCount() > 0;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void l(IOTResponse iOTResponse) {
        this.B = false;
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
        builderTc.setPositiveButton(p.button_ok_uppercase, new h());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getResources().getString(p.alert_something_wrong_error_title), getResources().getString(p.alert_something_wrong_error_message), builderTc);
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "KCActivityZoneSettingFragmentV2_ERROR_DIALOG");
    }

    public boolean me() {
        if (this.L.size() != this.M.size()) {
            return true;
        }
        return (this.L.size() == 0 || gf.a.a(this.L, this.M, 3)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            this.Q = (i) context;
        } catch (ClassCastException unused) {
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        de();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.activity_zone_setting_v2, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        if (!z11) {
            ff(KCActivityZoneSettingActivityV2.zh());
        }
        if (z11 || this.M.isEmpty() || this.f15944i.getViewPortCount() > 0) {
            return;
        }
        Fe();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (KCActivityZoneSettingActivityV2.zh()) {
            this.f15954w.E();
            KCActivityZoneSettingActivityV2.Hh(false);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ff(KCActivityZoneSettingActivityV2.zh());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("EXTRA_DETECTION_TYPE", this.I);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        LiveStreamComponentView liveStreamComponentView = (LiveStreamComponentView) view.findViewById(u7.i.live_stream_component_view);
        this.f15954w = liveStreamComponentView;
        liveStreamComponentView.setMediaRendererListener(this.W);
        this.f15955x = (TextureView) view.findViewById(u7.i.live_view);
        ViewPortLayout viewPortLayout = (ViewPortLayout) view.findViewById(u7.i.view_port_layout);
        this.f15944i = viewPortLayout;
        viewPortLayout.setViewPortLayoutListener(this.X);
        if (ne()) {
            this.f15944i.setFrameColorBlue();
        } else {
            this.f15944i.setFrameColorGreen();
        }
        View viewFindViewById = view.findViewById(u7.i.adding_mode_controls_view);
        this.f15953v = viewFindViewById;
        View viewFindViewById2 = viewFindViewById.findViewById(u7.i.delete_button);
        this.f15946k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.Y);
        View viewFindViewById3 = this.f15953v.findViewById(u7.i.delete_button_tv);
        this.f15947o = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.Y);
        }
        View viewFindViewById4 = this.f15953v.findViewById(u7.i.add_button);
        this.f15948p = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this.Z);
        View viewFindViewById5 = this.f15953v.findViewById(u7.i.add_button_tv);
        this.f15950q = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(this.Z);
        }
        View viewFindViewById6 = this.f15953v.findViewById(u7.i.clear_all_button);
        this.f15951r = viewFindViewById6;
        viewFindViewById6.setOnClickListener(this.f15949p0);
        View viewFindViewById7 = this.f15953v.findViewById(u7.i.clear_all_button_tv);
        this.f15952s = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(this.f15949p0);
        }
        if (!pe()) {
            a0.j(getActivity().getWindow().getDecorView());
        }
        View viewFindViewById8 = this.f15953v.findViewById(u7.i.landscape_button);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(this.f15943b1);
        }
        View viewFindViewById9 = this.f15953v.findViewById(u7.i.landscape_button_tv);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(this.f15943b1);
        }
        View viewFindViewById10 = this.f15953v.findViewById(u7.i.portrait_button);
        if (viewFindViewById10 != null) {
            viewFindViewById10.setOnClickListener(this.f15945i1);
        }
        this.f15956y = (TextView) view.findViewById(u7.i.detection_areas_des);
        if (ne()) {
            this.f15956y.setText(getString(p.person_detection_areas));
        } else {
            this.f15956y.setText(getString(p.motion_detection_areas));
        }
        this.f15957z = (TextView) view.findViewById(u7.i.entire_view_covered_tv);
        if (bundle != null || re()) {
            Fe();
        } else {
            xe();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, com.tplink.hellotp.activity.TPActivity.d
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (!z11 || pe() || getActivity() == null) {
            return;
        }
        a0.j(getActivity().getWindow().getDecorView());
    }

    protected boolean pe() {
        return getActivity() == null || getResources().getConfiguration().orientation == 1;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void r(List<DetectArea> list) {
        tf(list);
        Bf(list);
        nf();
        i iVar = this.Q;
        if (iVar != null) {
            iVar.p4((list == null || list.isEmpty()) ? false : true);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.b
    public void u() {
        this.B = false;
        getActivity().finish();
    }

    class a implements q {
        a() {
        }

        @Override // ji.q
        public void B1(MediaStreamResponse mediaStreamResponse) {
        }

        @Override // ji.q
        public void f9(boolean z11) {
        }

        @Override // ji.q
        public void r1(MediaStreamResponse mediaStreamResponse) {
        }

        @Override // ji.q
        public void Yb(MediaData mediaData, boolean z11) {
        }
    }
}
