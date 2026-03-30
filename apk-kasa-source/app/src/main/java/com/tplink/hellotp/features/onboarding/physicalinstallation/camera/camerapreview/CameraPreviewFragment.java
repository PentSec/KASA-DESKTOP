package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.features.media.snapshotpreview.CameraSnapshotView;
import com.tplink.hellotp.features.onboarding.common.pager.page.AbstractMvpPagerStaticPageFragment;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import ji.q;
import qi.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraPreviewFragment extends AbstractMvpPagerStaticPageFragment<com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b, com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.a> implements com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b {
    private static DeviceContext A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f19171z = CameraPreviewFragment.class.getSimpleName() + ".EXTRA_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LiveStreamComponentView f19172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CameraSnapshotView f19173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f19174s = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f19175v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f19176w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private q f19177x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f19178y = new b();

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraPreviewFragment.this.f19176w) {
                CameraPreviewFragment.this.f19176w = false;
                CameraPreviewFragment.this.f19172q.E();
                CameraPreviewFragment.this.f19172q.c5(true);
                CameraPreviewFragment.this.getPresenter().n(Integer.valueOf(180 - CameraPreviewFragment.this.f19175v));
            }
        }
    }

    public static CameraPreviewFragment pe(ti.b bVar, DeviceContext deviceContext) {
        A = deviceContext;
        Bundle bundle = new Bundle();
        f.b(bundle, bVar);
        CameraPreviewFragment cameraPreviewFragment = new CameraPreviewFragment();
        cameraPreviewFragment.setArguments(bundle);
        return cameraPreviewFragment;
    }

    private void re() {
        if (this.f19174s) {
            return;
        }
        this.f19172q.E();
        this.f19174s = true;
    }

    @Override // com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b
    public void c0(Integer num) {
        if (num != null) {
            this.f19175v = num.intValue();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.AbstractMvpPagerStaticPageFragment, q4.e
    /* JADX INFO: renamed from: ne, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.a i1() {
        return new c(A, zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.AbstractMvpPagerStaticPageFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.AbstractMvpPagerStaticPageFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        re();
        super.onPause();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.AbstractMvpPagerStaticPageFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f19172q.c5(true);
        this.f19172q.M(A);
        this.f19174s = false;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.AbstractMvpPagerStaticPageFragment, com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        CameraSnapshotView cameraSnapshotView = (CameraSnapshotView) view.findViewById(i.camera_snapshot_view);
        this.f19173r = cameraSnapshotView;
        DeviceContext deviceContext = A;
        if (deviceContext != null) {
            cameraSnapshotView.c(deviceContext.getDeviceId(), true);
        }
        LiveStreamComponentView liveStreamComponentView = (LiveStreamComponentView) view.findViewById(i.live_stream_component_view);
        this.f19172q = liveStreamComponentView;
        liveStreamComponentView.setMediaRendererListener(this.f19177x);
        TextView textView = (TextView) view.findViewById(i.text_rotation);
        textView.setVisibility(0);
        textView.setOnClickListener(this.f19178y);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        LiveStreamComponentView liveStreamComponentView = this.f19172q;
        if (liveStreamComponentView != null) {
            if (!z11) {
                re();
            } else if (this.f19174s) {
                liveStreamComponentView.c5(true);
                this.f19172q.M(A);
                this.f19174s = false;
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.b
    public void t9() {
        this.f19176w = true;
        this.f19172q.M(A);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment
    protected void ud(View view) {
        super.ud(view);
    }

    class a implements q {
        a() {
        }

        @Override // ji.q
        public void Yb(MediaData mediaData, boolean z11) {
            if (mediaData != null) {
                CameraPreviewFragment.this.f19173r.setVisibility(4);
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
