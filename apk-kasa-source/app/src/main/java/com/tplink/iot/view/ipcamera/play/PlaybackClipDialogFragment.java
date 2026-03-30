package com.tplink.iot.view.ipcamera.play;

import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.DialogFragmentClipPlaybackBinding;
import com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackClipViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;

/* JADX INFO: loaded from: classes5.dex */
public class PlaybackClipDialogFragment extends BaseFragment implements vv.f, ClipTimeAxisLayout.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DialogFragmentClipPlaybackBinding f52363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PlayBackControlViewModel f52364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PlayBackClipViewModel f52365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PlaybackMainViewModel f52366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PlaybackVodViewModel f52367g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52368i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f52369k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f52370o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f52371p = false;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            if (PlaybackClipDialogFragment.this.isVisible()) {
                PlaybackClipDialogFragment.this.sd();
                if (PlaybackClipDialogFragment.this.f52365e.v() <= 0 || PlaybackClipDialogFragment.this.f52365e.t() <= 0) {
                    return;
                }
                if (PlaybackClipDialogFragment.this.f52364d.f59276i2.get() <= PlaybackClipDialogFragment.this.f52365e.t()) {
                    PlaybackClipDialogFragment.this.f52371p = false;
                } else {
                    if (PlaybackClipDialogFragment.this.f52371p) {
                        return;
                    }
                    PlaybackClipDialogFragment.this.f52371p = true;
                    PlaybackClipDialogFragment.this.f52364d.R0(PlaybackClipDialogFragment.this.f52365e.v(), PlaybackClipDialogFragment.this.f52365e.z());
                }
            }
        }
    }

    private PlaybackClipDialogFragment() {
    }

    private void dismiss() {
        this.f52366f.W.set(false);
        this.f52366f.Y.postValue(new p20.a<>(Boolean.TRUE));
    }

    public static PlaybackClipDialogFragment jd(String str, int i11, int i12) {
        PlaybackClipDialogFragment playbackClipDialogFragment = new PlaybackClipDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        bundle.putInt("START_CLIP_TIME", i11);
        bundle.putInt("END_CLIP_TIME", i12);
        playbackClipDialogFragment.setArguments(bundle);
        return playbackClipDialogFragment;
    }

    private void kd() {
        if (getArguments() != null) {
            this.f52368i = getArguments().getString("device_id_md5");
            this.f52369k = getArguments().getInt("START_CLIP_TIME");
            this.f52370o = getArguments().getInt("END_CLIP_TIME");
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        String str = this.f52368i;
        if (str == null) {
            str = "";
        }
        this.f52364d = (PlayBackControlViewModel) ViewModelProviders.of(fragmentActivityRequireActivity, new CameraViewModelFactory(fragmentActivityRequireActivity2, str)).get(PlayBackControlViewModel.class);
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
        String str2 = this.f52368i;
        if (str2 == null) {
            str2 = "";
        }
        this.f52366f = (PlaybackMainViewModel) ViewModelProviders.of(fragmentActivityRequireActivity3, new CameraViewModelFactory(fragmentActivityRequireActivity4, str2)).get(PlaybackMainViewModel.class);
        FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
        FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
        String str3 = this.f52368i;
        this.f52367g = (PlaybackVodViewModel) ViewModelProviders.of(fragmentActivityRequireActivity5, new CameraViewModelFactory(fragmentActivityRequireActivity6, str3 != null ? str3 : "")).get(PlaybackVodViewModel.class);
        PlayBackClipViewModel playBackClipViewModel = (PlayBackClipViewModel) ViewModelProviders.of(requireActivity()).get(PlayBackClipViewModel.class);
        this.f52365e = playBackClipViewModel;
        playBackClipViewModel.E(this.f52364d);
        this.f52365e.D(this.f52366f);
        this.f52365e.A(this.f52368i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.f52365e.B(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(x40.f fVar) {
        String str;
        Pair pair = (Pair) fVar.a();
        if (pair == null || (str = (String) pair.second) == null) {
            return;
        }
        this.f52365e.C(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sd() {
        if (this.f52365e.y()) {
            this.f52365e.B(false);
            this.f52367g.E(this.f52365e.u());
        }
    }

    private void td() {
        this.f52364d.f59298y.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.w3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52769a.pd((p20.a) obj);
            }
        });
        this.f52364d.f59276i2.addOnPropertyChangedCallback(new a());
        this.f52365e.u().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.x3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52778a.qd((x40.f) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout.b
    public void A2(int i11, boolean z11, int i12, boolean z12) {
        this.f52365e.H(i11, z11, i12, z12);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout.b
    public void I1(int i11, boolean z11, int i12, boolean z12) {
        this.f52365e.H(i11, z11, i12, z12);
        if (this.f52365e.f59254o.get()) {
            this.f52364d.R0(i11, z11);
        } else {
            this.f52367g.H();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout.b
    public void c9(int i11, boolean z11, int i12, boolean z12) {
        this.f52365e.H(i11, z11, i12, z12);
        if (this.f52365e.f59254o.get()) {
            this.f52364d.R0(i11, z11);
        } else {
            this.f52367g.H();
        }
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.nav_close) {
            dismiss();
        } else {
            if (id2 != R.id.select_rect_action_done) {
                return;
            }
            this.f52365e.F();
            dismiss();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        kd();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        int i11;
        DialogFragmentClipPlaybackBinding dialogFragmentClipPlaybackBinding = (DialogFragmentClipPlaybackBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_fragment_clip_playback, viewGroup, false);
        this.f52363c = dialogFragmentClipPlaybackBinding;
        dialogFragmentClipPlaybackBinding.h(this.f52364d);
        this.f52363c.d(this.f52365e);
        int i12 = this.f52369k;
        if (i12 > 0 && (i11 = this.f52370o) > 0) {
            this.f52365e.f59249e.set((i12 + i11) / 2);
            this.f52365e.f59250f.set(this.f52369k);
            this.f52365e.f59251g.set(this.f52370o);
        }
        this.f52363c.e(this);
        this.f52363c.f(this);
        td();
        return this.f52363c.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        sd();
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout.b
    public void p1(int i11, boolean z11, int i12, boolean z12) {
        this.f52365e.H(i11, z11, i12, z12);
        if (this.f52365e.f59254o.get()) {
            this.f52364d.R0(i11, z11);
        } else {
            this.f52367g.H();
        }
    }

    public void rd(int i11, int i12) {
        this.f52369k = i11;
        this.f52370o = i12;
        PlayBackClipViewModel playBackClipViewModel = this.f52365e;
        if (playBackClipViewModel == null || i11 <= 0 || i12 <= 0) {
            return;
        }
        playBackClipViewModel.f59249e.set((i11 + i12) / 2);
        this.f52365e.f59250f.set(i11);
        this.f52365e.f59251g.set(i12);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void A9() {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void Ma() {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void sa() {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void s2(int i11, boolean z11) {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void U6(int i11, boolean z11, boolean z12) {
    }
}
