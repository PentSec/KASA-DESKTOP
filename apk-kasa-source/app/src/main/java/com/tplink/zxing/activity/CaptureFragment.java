package com.tplink.zxing.activity;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.zxing.decoding.CaptureActivityHandler;
import com.tplink.zxing.view.ViewfinderView;
import java.io.IOException;
import pe0.d;
import pe0.e;
import pe0.f;
import re0.c;

/* JADX INFO: loaded from: classes4.dex */
public class CaptureFragment extends Fragment implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CaptureActivityHandler f72022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewfinderView f72023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private se0.b f72025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediaPlayer f72026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f72027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f72028g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceView f72029i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SurfaceHolder f72030k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private qe0.a f72031o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Camera f72032p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MediaPlayer.OnCompletionListener f72033q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    b f72034r;

    class a implements MediaPlayer.OnCompletionListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.seekTo(0);
        }
    }

    public interface b {
        void a(Exception exc);
    }

    private void Rc() {
        if (this.f72027f && this.f72026e == null) {
            getActivity().setVolumeControlStream(3);
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f72026e = mediaPlayer;
            mediaPlayer.setAudioStreamType(3);
            this.f72026e.setOnCompletionListener(this.f72033q);
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = getResources().openRawResourceFd(f.beep);
            try {
                this.f72026e.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                this.f72026e.setVolume(0.1f, 0.1f);
                this.f72026e.prepare();
            } catch (IOException unused) {
                this.f72026e = null;
            }
        }
    }

    private void Tc(SurfaceHolder surfaceHolder) {
        try {
            c.c().l(surfaceHolder);
            this.f72032p = c.c().e();
            b bVar = this.f72034r;
            if (bVar != null) {
                bVar.a(null);
            }
            if (this.f72022a == null) {
                this.f72022a = new CaptureActivityHandler(this);
            }
        } catch (Exception e11) {
            b bVar2 = this.f72034r;
            if (bVar2 != null) {
                bVar2.a(e11);
            }
        }
    }

    private void Uc() {
        if (this.f72028g) {
            FragmentActivity activity = getActivity();
            getActivity();
            ((Vibrator) activity.getSystemService("vibrator")).vibrate(200L);
        }
    }

    public void Jc() {
        this.f72023b.c();
    }

    public Handler Lc() {
        return this.f72022a;
    }

    public void Pc(String str, Bitmap bitmap) {
        this.f72025d.b();
        Uc();
        if (str == null || TextUtils.isEmpty(str)) {
            qe0.a aVar = this.f72031o;
            if (aVar != null) {
                aVar.b();
                return;
            }
            return;
        }
        qe0.a aVar2 = this.f72031o;
        if (aVar2 != null) {
            aVar2.a(bitmap, str);
        }
    }

    public void Vc(qe0.a aVar) {
        this.f72031o = aVar;
    }

    public void Wc(b bVar) {
        this.f72034r = bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        c.i(getActivity().getApplication());
        this.f72024c = false;
        this.f72025d = new se0.b(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        int i11;
        Bundle arguments = getArguments();
        View viewInflate = (arguments == null || (i11 = arguments.getInt("layout_id")) == -1) ? null : layoutInflater.inflate(i11, (ViewGroup) null);
        if (viewInflate == null) {
            viewInflate = layoutInflater.inflate(e.fragment_capture, (ViewGroup) null);
        }
        this.f72023b = (ViewfinderView) viewInflate.findViewById(d.viewfinder_view);
        SurfaceView surfaceView = (SurfaceView) viewInflate.findViewById(d.preview_view);
        this.f72029i = surfaceView;
        this.f72030k = surfaceView.getHolder();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f72025d.c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        CaptureActivityHandler captureActivityHandler = this.f72022a;
        if (captureActivityHandler != null) {
            captureActivityHandler.a();
            this.f72022a = null;
        }
        c.c().b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f72024c) {
            Tc(this.f72030k);
        } else {
            this.f72030k.addCallback(this);
            this.f72030k.setType(3);
        }
        this.f72027f = true;
        FragmentActivity activity = getActivity();
        getActivity();
        if (((AudioManager) activity.getSystemService("audio")).getRingerMode() != 2) {
            this.f72027f = false;
        }
        Rc();
        this.f72028g = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (this.f72024c) {
            return;
        }
        this.f72024c = true;
        Tc(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f72024c = false;
        Camera camera = this.f72032p;
        if (camera == null || camera == null || !c.c().j()) {
            return;
        }
        if (!c.c().k()) {
            this.f72032p.setPreviewCallback(null);
        }
        this.f72032p.stopPreview();
        c.c().h().a(null, 0);
        c.c().d().a(null, 0);
        c.c().o(false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
    }
}
