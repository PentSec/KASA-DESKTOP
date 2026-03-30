package com.tplink.hellotp.features.device.camera.snapshotplayer;

import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.device.camera.clipplayer.CameraClipPlayerFragment;
import com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.ui.ZoomLayout;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;
import com.tplinkra.common.utils.Utils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import u7.q;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class CameraSnapshotPlayerFragment extends AbstractCameraMediaPlayerFragment {
    private static final String I;
    private static final String L;
    private ImageView A;
    private ViewTreeObserver.OnPreDrawListener B = new a();
    private final Runnable H = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f12673w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ZoomLayout f12674x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f12675y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f12676z;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CameraSnapshotPlayerFragment.this.f12674x.getViewTreeObserver().removeOnPreDrawListener(this);
            ViewGroup viewGroup = (ViewGroup) CameraSnapshotPlayerFragment.this.getView().findViewById(i.snapshot_container);
            int height = viewGroup.getHeight();
            int width = viewGroup.getWidth();
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = Math.min((width * 9) / 16, height);
            viewGroup.setLayoutParams(layoutParams);
            return true;
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (((AbstractCameraMediaPlayerFragment) CameraSnapshotPlayerFragment.this).f12632q != null) {
                ((AbstractCameraMediaPlayerFragment) CameraSnapshotPlayerFragment.this).f12632q.g1(((AbstractCameraMediaPlayerFragment) CameraSnapshotPlayerFragment.this).f12626f, CameraSnapshotPlayerFragment.this.ff());
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraSnapshotPlayerFragment.this.Lf(false);
        }
    }

    static {
        String simpleName = CameraClipPlayerFragment.class.getSimpleName();
        I = simpleName;
        L = simpleName + ".TAG_REMOVE_CLIP_DIALOG";
    }

    private void Bf() {
        if (getView() != null) {
            getView().removeCallbacks(this.H);
            getView().postDelayed(this.H, 5000L);
        }
    }

    private void Ff() {
        String string = getString(p.button_learn_more);
        this.f12676z.setText(zn.c.b(getActivity(), new d.b().e("Roboto/Roboto-Bold.ttf").c(), getString(p.kasa_care_upgrade, string), string));
    }

    private void If() {
        if (getActivity() == null) {
            return;
        }
        ZoomLayout zoomLayout = (ZoomLayout) getView().findViewById(i.zoom_layout);
        this.f12674x = zoomLayout;
        zoomLayout.getViewTreeObserver().addOnPreDrawListener(this.B);
        this.f12674x.u(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lf(boolean z11) {
        if (this.f21519c) {
            this.f12630o.setVisibility(z11 ? 0 : 4);
            this.f12629k.setVisibility(z11 ? 0 : 4);
            this.f12631p.setVisibility(z11 ? 0 : 4);
            this.A.setVisibility(z11 ? 0 : 4);
            this.f12675y.setVisibility(z11 ? 0 : 4);
            TextView textView = this.f12628i;
            if (textView != null) {
                textView.setVisibility(z11 ? 0 : 4);
            }
            TextView textView2 = this.f12627g;
            if (textView2 != null) {
                textView2.setVisibility(z11 ? 0 : 4);
            }
        }
    }

    private void Pf() {
        if (getResources().getConfiguration().orientation == 1) {
            getActivity().setRequestedOrientation(0);
        } else {
            getActivity().setRequestedOrientation(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraActivityOptions ff() {
        CameraActivityOptions cameraActivityOptions = new CameraActivityOptions();
        Boolean bool = Boolean.TRUE;
        cameraActivityOptions.setDeleteActivity(bool);
        cameraActivityOptions.setDeleteSnapshot(bool);
        cameraActivityOptions.setDeleteVideo(bool);
        return cameraActivityOptions;
    }

    @Nullable
    private String jf() {
        if (this.f12626f == null) {
            return "";
        }
        return ActivityEventHelper.a(this.f12626f.g().getUrl(), zd0.a.t(this.f21517a).Y());
    }

    private void nf() {
        boolean z11 = !(this.f12630o.getVisibility() == 0);
        Lf(z11);
        if (z11) {
            Bf();
        }
    }

    private boolean qf() {
        return this.f12626f != null && System.currentTimeMillis() - this.f12626f.h().longValue() > h9.b.d();
    }

    private void tf() {
        String strJf = jf();
        if (TextUtils.isEmpty(strJf)) {
            return;
        }
        if (qf()) {
            this.f12673w.setImageResource(h.bgd_player_media_not_ready);
        } else {
            com.bumptech.glide.c.u(x7.i.e()).v(strJf).I0(this.f12673w);
        }
    }

    public static CameraSnapshotPlayerFragment wf(CameraMediaData cameraMediaData) {
        CameraSnapshotPlayerFragment cameraSnapshotPlayerFragment = new CameraSnapshotPlayerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_CLIP_DATA", Utils.A0(cameraMediaData));
        cameraSnapshotPlayerFragment.setArguments(bundle);
        return cameraSnapshotPlayerFragment;
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    public int Ed() {
        return j.fragment_camera_snapshot_player;
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected String Gd() {
        return jf();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected String Ld(String str) {
        return ("KC_" + this.f12626f.c() + "_" + new SimpleDateFormat("MMddyyyy_HHmm", Locale.ENGLISH).format(new Date(this.f12626f.h().longValue())) + ".jpg").replace(SSLClient.WHITE_SPACE, "");
    }

    @Override // ab.a
    public String S9() {
        return CameraSnapshotPlayerFragment.class.getSimpleName();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected boolean Sd() {
        return false;
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected void je(CameraMediaData cameraMediaData) {
        if (this.f21519c) {
            tf();
            If();
            Ff();
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id2 = view.getId();
        if (id2 == i.close_button) {
            getActivity().onBackPressed();
            return;
        }
        if (id2 == i.image_fullscreen_toggle) {
            Pf();
            return;
        }
        if (id2 == i.kasa_care_description_text) {
            com.tplink.hellotp.features.kasacare.i.c(getActivity(), "CameraStorage");
        } else if (id2 == i.view_root || id2 == i.snapshot_view) {
            nf();
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        tf();
        If();
        Ff();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) view.findViewById(i.close_button);
        this.A = imageView;
        imageView.setColorFilter(getResources().getColor(f.white), PorterDuff.Mode.SRC_IN);
        this.f12675y = view.findViewById(i.image_fullscreen_toggle);
        this.f12673w = (ImageView) view.findViewById(i.snapshot_view);
        this.f12676z = (TextView) view.findViewById(i.kasa_care_description_text);
        this.A.setOnClickListener(this);
        this.f12675y.setOnClickListener(this);
        this.f12676z.setOnClickListener(this);
        this.f12673w.setOnClickListener(this);
        view.findViewById(i.view_root).setOnClickListener(this);
        Bf();
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected void xe() {
        if (this.f21519c) {
            String string = getResources().getString(p.camera_remove_snapshot_title);
            String string2 = getResources().getString(p.camera_remove_snapshot_message);
            AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(getActivity(), q.AppAlertDialog);
            builderPc.setPositiveButton(p.button_remove, new b());
            AlertStyleDialogFragment.gd(string, string2, builderPc).sd(getActivity(), L);
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment
    protected void fe() {
    }
}
