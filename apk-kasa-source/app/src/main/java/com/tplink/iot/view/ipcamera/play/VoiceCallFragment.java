package com.tplink.iot.view.ipcamera.play;

import android.content.Context;
import android.content.DialogInterface;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentVoiceCallBinding;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class VoiceCallFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentVoiceCallBinding f52478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VideoPlayViewModel f52479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TalkViewModel f52480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ContentObserver f52481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioManager f52482g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52483i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private VolumeControlDialogFragment f52484k;

    class a extends ContentObserver {
        a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            super.onChange(z11);
            VoiceCallFragment.this.pd();
        }
    }

    private void Zc() {
        this.f52480e.C(TalkMode.AEC);
        AudioManager audioManager = this.f52482g;
        if (audioManager != null) {
            this.f52480e.e0(audioManager.getStreamMaxVolume(3), this.f52482g.getStreamVolume(3));
        }
    }

    private void cd() {
        AudioManager audioManager = (AudioManager) getActivity().getSystemService("audio");
        this.f52482g = audioManager;
        audioManager.setMode(-1);
        this.f52482g.setSpeakerphoneOn(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(DialogInterface dialogInterface) {
        this.f52478c.f35981b.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(DialogInterface dialogInterface) {
        this.f52480e.A.set(false);
        this.f52478c.f35981b.setAlpha(1.0f);
    }

    private void kd() {
        if (this.f52480e.H() == 0) {
            return;
        }
        uo.f.G(this.f52483i, (System.currentTimeMillis() - r0) / 1000.0d);
        this.f52480e.d0(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back_tv /* 2131362182 */:
                this.f52479d.g0("VideoPlay.VideoControlPanelFragment");
                break;
            case R.id.call_button /* 2131362789 */:
                this.f52480e.f59396p.set(false);
                this.f52479d.g0("VideoPlay.VideoControlPanelFragment");
                break;
            case R.id.control_iv /* 2131363285 */:
                rd();
                break;
            case R.id.microphone_button /* 2131366482 */:
                this.f52480e.o0();
                break;
            case R.id.speaker_button /* 2131368174 */:
                this.f52480e.n0();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pd() {
        AudioManager audioManager = this.f52482g;
        if (audioManager != null) {
            int streamVolume = audioManager.getStreamVolume(3);
            this.f52480e.e0(this.f52482g.getStreamMaxVolume(3), streamVolume);
        }
    }

    private void rd() {
        this.f52478c.f35981b.setAlpha(0.4f);
        VolumeControlDialogFragment volumeControlDialogFragmentPd = VolumeControlDialogFragment.pd(false);
        this.f52484k = volumeControlDialogFragmentPd;
        volumeControlDialogFragmentPd.jd(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.k7
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f52672a.gd(dialogInterface);
            }
        });
        this.f52484k.Tc(this.f52478c.f35981b, 0, 0);
        this.f52484k.jd(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.l7
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f52680a.jd(dialogInterface);
            }
        });
        this.f52484k.show(getChildFragmentManager(), "VOLUME_DIALOG");
        this.f52480e.A.set(true);
    }

    private void sd() {
        if (this.f52481f != null) {
            Context context = getContext();
            Objects.requireNonNull(context);
            context.getContentResolver().unregisterContentObserver(this.f52481f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52478c = (FragmentVoiceCallBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_voice_call, viewGroup, false);
        cd();
        VideoPlayViewModel videoPlayViewModel = (VideoPlayViewModel) ViewModelProviders.of(getActivity()).get(VideoPlayViewModel.class);
        this.f52479d = videoPlayViewModel;
        this.f52483i = videoPlayViewModel.f59442r;
        TalkViewModel talkViewModel = (TalkViewModel) ViewModelProviders.of(getActivity()).get(TalkViewModel.class);
        this.f52480e = talkViewModel;
        talkViewModel.E();
        this.f52480e.f59396p.set(true);
        this.f52480e.f59398r.set(true);
        this.f52478c.e(this.f52480e);
        this.f52478c.d(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.j7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52663a.onClick(view);
            }
        });
        Zc();
        return this.f52478c.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        kd();
        VolumeControlDialogFragment volumeControlDialogFragment = this.f52484k;
        if (volumeControlDialogFragment != null) {
            volumeControlDialogFragment.dismissAllowingStateLoss();
        }
        if (this.f52480e.f59394k.get()) {
            this.f52480e.b0(false, this.f52483i);
        }
        this.f52480e.f59396p.set(false);
        this.f52480e.f59398r.set(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        sd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        qd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f52480e.D(this.f52483i);
        this.f52480e.f59398r.set(false);
        this.f52480e.l0();
        this.f52479d.g0("VideoPlay.VideoControlPanelFragment");
    }

    public void qd() {
        this.f52481f = new a(new Handler());
        Context context = getContext();
        Objects.requireNonNull(context);
        context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f52481f);
    }
}
