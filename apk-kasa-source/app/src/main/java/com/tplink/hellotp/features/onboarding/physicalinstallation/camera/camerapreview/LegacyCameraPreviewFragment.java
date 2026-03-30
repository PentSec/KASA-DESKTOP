package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.features.media.snapshotpreview.CameraSnapshotView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import ji.q;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyCameraPreviewFragment extends AbstractMvpFragment<com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b, com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.a> implements com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b {
    public static final String B = LegacyCameraPreviewFragment.class.getSimpleName() + ".EXTRA_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private zj.b f19181i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f19182k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LiveStreamComponentView f19183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CameraSnapshotView f19184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private xk.a f19185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f19186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.tplink.hellotp.features.device.a f19187s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private yj.a f19188v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Integer f19189w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f19190x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f19191y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q f19192z = new b();
    private View.OnClickListener A = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LegacyCameraPreviewFragment.this.getActivity() == null) {
                return;
            }
            LegacyCameraPreviewFragment.this.getActivity().onBackPressed();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LegacyCameraPreviewFragment.this.f19190x) {
                LegacyCameraPreviewFragment.this.f19190x = false;
                LegacyCameraPreviewFragment.this.f19183o.E();
                LegacyCameraPreviewFragment.this.f19183o.c5(true);
                LegacyCameraPreviewFragment.this.getPresenter().n(Integer.valueOf(180 - LegacyCameraPreviewFragment.this.f19189w.intValue()));
            }
        }
    }

    public static LegacyCameraPreviewFragment Sd(Bundle bundle) {
        LegacyCameraPreviewFragment legacyCameraPreviewFragment = new LegacyCameraPreviewFragment();
        legacyCameraPreviewFragment.setArguments(bundle);
        return legacyCameraPreviewFragment;
    }

    private xk.b Wd(String str) {
        return this.f19188v.e(this.f19187s, str);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.a i1() {
        return new com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.c(this.f19182k, zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b
    public void c0(Integer num) {
        if (num != null) {
            this.f19189w = num;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof zj.b) {
            this.f19181i = (zj.b) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_physical_install_preview, viewGroup, false);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = B;
            if (arguments.containsKey(str)) {
                String string = getArguments().getString(str);
                this.f19186r = getArguments().getString("EXTRA_KEY_FRAGMENT_TAG");
                if (!TextUtils.a(string)) {
                    DeviceContext deviceContextZ = i.u().c().z(string);
                    this.f19182k = deviceContextZ;
                    this.f19187s = new com.tplink.hellotp.features.device.a(deviceContextZ.getDeviceType(), this.f19182k.getModel());
                }
                if (this.f19182k == null) {
                    this.f19182k = new DeviceContextImpl();
                }
            }
        }
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.f19183o.E();
        super.onPause();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f19183o.c5(true);
        this.f19183o.M(this.f19182k);
        getPresenter().m4();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        CameraSnapshotView cameraSnapshotView = (CameraSnapshotView) view.findViewById(u7.i.camera_snapshot_view);
        this.f19184p = cameraSnapshotView;
        cameraSnapshotView.c(this.f19182k.getDeviceId(), true);
        LiveStreamComponentView liveStreamComponentView = (LiveStreamComponentView) view.findViewById(u7.i.live_stream_component_view);
        this.f19183o = liveStreamComponentView;
        liveStreamComponentView.setMediaRendererListener(this.f19192z);
        this.f19188v = new yj.a(getResources(), this.f19191y, this.f19181i);
        xk.b bVarWd = Wd(this.f19186r);
        if (bVarWd == null) {
            return;
        }
        xk.a aVar = new xk.a(view);
        this.f19185q = aVar;
        aVar.d(bVarWd);
        TextView textView = (TextView) view.findViewById(u7.i.text_rotation);
        textView.setVisibility(0);
        textView.setOnClickListener(this.A);
    }

    @Override // com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b
    public void t9() {
        this.f19190x = true;
        this.f19183o.M(this.f19182k);
    }

    class b implements q {
        b() {
        }

        @Override // ji.q
        public void Yb(MediaData mediaData, boolean z11) {
            if (mediaData != null) {
                LegacyCameraPreviewFragment.this.f19184p.setVisibility(4);
            }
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
    }
}
