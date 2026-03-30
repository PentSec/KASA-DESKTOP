package com.tplink.iot.view.ipcamera.play;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentTalkBinding;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class TalkFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentTalkBinding f52394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VideoPlayViewModel f52395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TalkViewModel f52396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ContentObserver f52397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioManager f52398g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private VolumeControlDialogFragment f52399i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f52400k;

    class a extends ContentObserver {
        a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            super.onChange(z11);
            TalkFragment.this.qd();
        }
    }

    private void cd() {
        this.f52396e.C(TalkMode.HALP_DUPLEX);
        AudioManager audioManager = this.f52398g;
        if (audioManager != null) {
            this.f52396e.e0(audioManager.getStreamMaxVolume(3), this.f52398g.getStreamVolume(3));
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void gd() {
        this.f52394c.f35672d.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.r4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f52722a.kd(view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd() {
        if (this.f52394c.f35672d.isPressed()) {
            this.f52394c.f35671c.o();
            this.f52396e.h0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean kd(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f52394c.f35672d.setPressed(true);
            this.f52394c.f35671c.o();
            this.f52396e.f59397q.set(true);
            new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.s4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52731a.jd();
                }
            }, 400L);
        } else if (action == 1 || action == 3) {
            this.f52394c.f35672d.setPressed(false);
            this.f52396e.f59397q.set(false);
            this.f52394c.f35671c.p();
            this.f52396e.j0();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.back_tv) {
            this.f52395d.g0("VideoPlay.VideoControlPanelFragment");
        } else {
            if (id2 != R.id.control_iv) {
                return;
            }
            sd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(DialogInterface dialogInterface) {
        this.f52396e.A.set(false);
        this.f52394c.f35669a.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qd() {
        AudioManager audioManager = this.f52398g;
        if (audioManager != null) {
            int streamVolume = audioManager.getStreamVolume(3);
            this.f52396e.e0(this.f52398g.getStreamMaxVolume(3), streamVolume);
        }
    }

    private void sd() {
        this.f52394c.f35669a.setAlpha(0.4f);
        VolumeControlDialogFragment volumeControlDialogFragmentPd = VolumeControlDialogFragment.pd(false);
        this.f52399i = volumeControlDialogFragmentPd;
        volumeControlDialogFragmentPd.Tc(this.f52394c.f35669a, 0, 0);
        this.f52399i.jd(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.q4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f52710a.pd(dialogInterface);
            }
        });
        this.f52399i.show(getChildFragmentManager(), "VOLUME_DIALOG");
        this.f52396e.A.set(true);
    }

    private void td() {
        if (this.f52397f != null) {
            Context context = getContext();
            Objects.requireNonNull(context);
            context.getContentResolver().unregisterContentObserver(this.f52397f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52394c = (FragmentTalkBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_talk, viewGroup, false);
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        this.f52395d = (VideoPlayViewModel) ViewModelProviders.of(activity).get(VideoPlayViewModel.class);
        TalkViewModel talkViewModel = (TalkViewModel) ViewModelProviders.of(getActivity()).get(TalkViewModel.class);
        this.f52396e = talkViewModel;
        if (talkViewModel.f59390e.get() == 0) {
            this.f52396e.f59390e.set(60);
            this.f52396e.Z();
        }
        this.f52400k = this.f52395d.f59442r;
        this.f52394c.d(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.p4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52704a.onClick(view);
            }
        });
        this.f52394c.e(this.f52396e);
        Context context = getContext();
        Objects.requireNonNull(context);
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.f52398g = audioManager;
        audioManager.setMode(-1);
        gd();
        this.f52396e.f59396p.set(true);
        this.f52396e.f59398r.set(false);
        return this.f52394c.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        VolumeControlDialogFragment volumeControlDialogFragment = this.f52399i;
        if (volumeControlDialogFragment != null) {
            volumeControlDialogFragment.dismissAllowingStateLoss();
        }
        if (this.f52396e.f59394k.get()) {
            this.f52396e.b0(false, this.f52400k);
        }
        this.f52396e.f59396p.set(false);
        this.f52396e.f59398r.set(false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        cd();
        rd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        td();
        this.f52396e.f59396p.set(false);
        this.f52396e.D(this.f52400k);
        this.f52395d.g0("VideoPlay.VideoControlPanelFragment");
    }

    public void rd() {
        this.f52397f = new a(new Handler());
        Context context = getContext();
        Objects.requireNonNull(context);
        context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f52397f);
    }
}
