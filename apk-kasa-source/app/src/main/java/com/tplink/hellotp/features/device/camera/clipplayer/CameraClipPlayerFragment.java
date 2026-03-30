package com.tplink.hellotp.features.device.camera.clipplayer;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.features.media.hls.HlsPlayerView;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.a0;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class CameraClipPlayerFragment extends AbstractCameraMediaPlayerFragment {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f12606z = AbstractCameraMediaPlayerFragment.f12624s + ".TAG_REMOVE_CLIP_DIALOG";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HlsPlayerView f12607w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f12608x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AppManager f12609y;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (((AbstractCameraMediaPlayerFragment) CameraClipPlayerFragment.this).f12632q != null) {
                CameraClipPlayerFragment.this.f12607w.k2();
                ((AbstractCameraMediaPlayerFragment) CameraClipPlayerFragment.this).f12632q.g1(((AbstractCameraMediaPlayerFragment) CameraClipPlayerFragment.this).f12626f, CameraClipPlayerFragment.this.Ze());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraActivityOptions Ze() {
        CameraActivityOptions cameraActivityOptions = new CameraActivityOptions();
        Boolean bool = Boolean.TRUE;
        cameraActivityOptions.setDeleteActivity(bool);
        cameraActivityOptions.setDeleteSnapshot(bool);
        cameraActivityOptions.setDeleteVideo(bool);
        return cameraActivityOptions;
    }

    private void ff() {
        if (getResources().getConfiguration().orientation == 2) {
            a0.j(getActivity().getWindow().getDecorView());
        } else {
            a0.m(getActivity().getWindow().getDecorView());
        }
        getActivity().supportPostponeEnterTransition();
    }

    public static CameraClipPlayerFragment jf(CameraMediaData cameraMediaData) {
        CameraClipPlayerFragment cameraClipPlayerFragment = new CameraClipPlayerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_CLIP_DATA", Utils.A0(cameraMediaData));
        cameraClipPlayerFragment.setArguments(bundle);
        return cameraClipPlayerFragment;
    }

    private void nf(CameraMediaData cameraMediaData, String str) {
        DeviceContext deviceContextZ;
        String strE;
        AppManager appManager;
        if (cameraMediaData == null || (appManager = this.f12609y) == null) {
            deviceContextZ = null;
            strE = null;
        } else {
            deviceContextZ = appManager.z(cameraMediaData.d());
            strE = cameraMediaData.e();
        }
        AnalyticsUtil.n(deviceContextZ, strE, str);
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected void Dd() {
        super.Dd();
        CameraMediaData cameraMediaData = this.f12626f;
        if (cameraMediaData != null) {
            this.f12608x = cameraMediaData.i().getStreamUrl();
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    public int Ed() {
        return j.fragment_hls_player;
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected String Gd() {
        return this.f12626f.i().getUrl();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String Ld(java.lang.String r6) {
        /*
            r5 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "MMddyyyy_HHmm"
            java.util.Locale r2 = java.util.Locale.ENGLISH
            r0.<init>(r1, r2)
            if (r6 == 0) goto L14
            java.lang.String r1 = ".mov"
            boolean r6 = r6.contains(r1)
            if (r6 == 0) goto L14
            goto L16
        L14:
            java.lang.String r1 = ".mp4"
        L16:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "KC_"
            r6.<init>(r2)
            com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData r2 = r5.f12626f
            java.lang.String r2 = r2.c()
            r6.append(r2)
            java.lang.String r2 = "_"
            r6.append(r2)
            java.util.Date r2 = new java.util.Date
            com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData r3 = r5.f12626f
            java.lang.Long r3 = r3.h()
            long r3 = r3.longValue()
            r2.<init>(r3)
            java.lang.String r0 = r0.format(r2)
            r6.append(r0)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            java.lang.String r0 = " "
            java.lang.String r1 = ""
            java.lang.String r6 = r6.replace(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.camera.clipplayer.CameraClipPlayerFragment.Ld(java.lang.String):java.lang.String");
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, ab.a
    public void O0(CameraMediaData cameraMediaData) {
        super.O0(cameraMediaData);
        HlsPlayerView hlsPlayerView = this.f12607w;
        if (hlsPlayerView != null) {
            hlsPlayerView.S1();
        }
    }

    @Override // ab.a
    public String S9() {
        return CameraClipPlayerFragment.class.getSimpleName();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected boolean Sd() {
        return true;
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected void fe() {
        ff();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected void je(CameraMediaData cameraMediaData) {
        String streamUrl = cameraMediaData.i().getStreamUrl();
        this.f12608x = streamUrl;
        this.f12607w.j2(streamUrl, cameraMediaData.h());
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, pn.d
    public boolean onBackPressed() {
        this.f12607w.k2();
        return false;
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f12607w.j2(this.f12608x, this.f12626f.h());
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (getActivity().isChangingConfigurations()) {
            return;
        }
        this.f12607w.S1();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Dd();
        super.onViewCreated(view, bundle);
        this.f12607w = (HlsPlayerView) view.findViewById(i.hls_player_view);
        ff();
        this.f12609y = this.f21517a.c();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, ab.a
    public void v0(CameraMediaData cameraMediaData) {
        super.v0(cameraMediaData);
        nf(cameraMediaData, CameraClipPlayerFragment.class.getName());
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected void xe() {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        String string = getResources().getString(p.activity_remove_video_title);
        String string2 = getResources().getString(p.activity_remove_video_message);
        AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(getActivity(), q.AppAlertDialog);
        builderPc.setPositiveButton(p.button_remove, new a());
        AlertStyleDialogFragment.gd(string, string2, builderPc).sd(getActivity(), f12606z);
    }
}
