package com.tplink.hellotp.features.device.detail.camera.outdoor.whitelight;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import bc.a;
import com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.outdoor.whitelight.view.WhiteLightView;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteLightCameraDetailFragment extends OutdoorCameraDetailFragment {
    private WhiteLightView O4;
    private boolean P4 = false;

    public static WhiteLightCameraDetailFragment hi(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putBoolean("EXTRA_IS_WATCH_LIVE", z11);
        WhiteLightCameraDetailFragment whiteLightCameraDetailFragment = new WhiteLightCameraDetailFragment();
        whiteLightCameraDetailFragment.setArguments(bundle);
        return whiteLightCameraDetailFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void If() {
        super.If();
        ii(this.P4);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    /* JADX INFO: renamed from: Rh, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return super.i1();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, on.b
    public void X() {
        super.X();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    public int Xf() {
        return j.fragment_white_light_camera_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment
    protected void ci(long j11) {
        WhiteLightView whiteLightView = this.O4;
        if (whiteLightView != null) {
            ai(whiteLightView, j11);
        }
        super.ci(j11);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment
    protected void ei(long j11) {
        WhiteLightView whiteLightView = this.O4;
        if (whiteLightView != null) {
            Wh(whiteLightView, j11);
        }
        super.ei(j11);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void gh() {
        super.gh();
        this.O4.Z(this.A);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment
    protected void gi(long j11) {
        WhiteLightView whiteLightView = this.O4;
        if (whiteLightView != null) {
            Wh(whiteLightView, j11);
        }
        super.gi(j11);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void hh() {
        super.hh();
        WhiteLightView whiteLightView = this.O4;
        if (whiteLightView == null || whiteLightView.getVisibility() != 0) {
            return;
        }
        this.O4.setVisibility(4);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.fragment.TPFragment, com.tplink.hellotp.activity.TPActivity.d
    public void l6() {
        WhiteLightView whiteLightView;
        if (!zg() && (whiteLightView = this.O4) != null && whiteLightView.getVisibility() != 0) {
            this.O4.setVisibility(0);
        }
        super.l6();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.O4.Y();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.O4.Z(this.A);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.outdoor.OutdoorCameraDetailFragment, com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        WhiteLightView whiteLightView = (WhiteLightView) view.findViewById(i.camera_white_light_view);
        this.O4 = whiteLightView;
        whiteLightView.setActivity(getActivity());
    }

    private void ii(boolean z11) {
    }
}
