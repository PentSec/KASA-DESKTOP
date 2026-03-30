package com.tplink.iot.view.ipcamera.play;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentPlayBackVideoBinding;
import com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRatePicker;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerRelativeLayout;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VodPlayRate;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import java.util.Calendar;
import qw.a;

/* JADX INFO: loaded from: classes5.dex */
public class PlayBackFragment extends BaseFragment implements vv.f, a.InterfaceC0693a, ScrollPlayRatePicker.a, TimeAxisLayout.b, r00.b, r00.c, TouchListenerRelativeLayout.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentPlayBackVideoBinding f52320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f52321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PlaybackMainViewModel f52322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PlaybackVodViewModel f52323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PlayBackControlViewModel f52324g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f52325i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f52326k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f52327o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private n20.t f52328p;

    private void Yc(View view) {
        if (view.getId() == R.id.tool_full_screen || !(this.f52322e.f59320y.get() || this.f52322e.f59314q.get())) {
            switch (view.getId()) {
                case R.id.play_error /* 2131367022 */:
                    if (!this.f52322e.f59316s.get()) {
                        this.f52322e.f59314q.set(true);
                        this.f52322e.f59315r.set(false);
                        this.f52324g.K0();
                    }
                    break;
                case R.id.tool_full_screen /* 2131368774 */:
                    this.f52323f.I.set(false);
                    PlaybackMainViewModel playbackMainViewModel = this.f52322e;
                    playbackMainViewModel.P(true ^ playbackMainViewModel.f59321z.get());
                    break;
                case R.id.tool_pic /* 2131368781 */:
                    if (!this.f52322e.f59314q.get() && !this.f52324g.f59275i1.get()) {
                        this.f52323f.B();
                        break;
                    }
                    break;
                case R.id.tool_play /* 2131368782 */:
                    boolean z11 = !this.f52323f.H.get();
                    this.f52323f.H.set(z11);
                    if (!z11) {
                        VodMediaAPI.pauseDisplay(this.f52327o);
                        VodMediaAPI.disableRelayTimer();
                    } else if (!VodMediaAPI.isStreamAlive(this.f52327o)) {
                        qd();
                    } else {
                        VodMediaAPI.resumeDisplay(this.f52327o);
                    }
                    break;
                case R.id.tool_rate /* 2131368784 */:
                    if (this.f52323f.H.get() && !this.f52323f.f59343y.get()) {
                        ObservableBoolean observableBoolean = this.f52323f.I;
                        observableBoolean.set(true ^ observableBoolean.get());
                    } else if (this.f52323f.I.get()) {
                        this.f52323f.I.set(false);
                    }
                    break;
                case R.id.tool_sound /* 2131368786 */:
                case R.id.tool_sound_clip /* 2131368787 */:
                    this.f52322e.Q();
                    break;
                case R.id.tool_video /* 2131368789 */:
                    if (!this.f52322e.f59314q.get() && !this.f52324g.f59275i1.get()) {
                        if (this.f52323f.H.get() || this.f52323f.f59343y.get()) {
                            this.f52323f.I();
                        }
                        if (this.f52323f.f59343y.get()) {
                            this.f52323f.I.set(false);
                            this.f52322e.A.set(false);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    private void Zc(View view) {
        if (view.getId() == R.id.back_fullscreen || !this.f52322e.f59314q.get()) {
            switch (view.getId()) {
                case R.id.back_fullscreen /* 2131362180 */:
                    if (this.f52322e.f59321z.get()) {
                        this.f52322e.P(false);
                        this.f52322e.B.set(false);
                        this.f52322e.A.set(false);
                    }
                    break;
                case R.id.date_move_backward /* 2131363418 */:
                    this.f52324g.n0();
                    break;
                case R.id.date_move_forward /* 2131363419 */:
                    this.f52324g.l0();
                    break;
                case R.id.date_today /* 2131363425 */:
                    this.f52324g.j0();
                    this.f52322e.B.set(false);
                    break;
                case R.id.tool_clip /* 2131368772 */:
                    if (!g80.d.f(this.f52327o)) {
                        this.f52322e.Z.postValue(new p20.a<>(Boolean.TRUE));
                    } else {
                        td();
                    }
                    break;
                case R.id.tool_play_date /* 2131368783 */:
                    this.f52322e.B.set(!r3.get());
                    break;
                case R.id.tool_rate_full_screen /* 2131368785 */:
                    if (this.f52323f.H.get() && !this.f52323f.f59343y.get()) {
                        this.f52322e.A.set(!r3.get());
                    } else if (this.f52322e.A.get()) {
                        this.f52322e.A.set(false);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.f52324g.K0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(p20.a aVar) {
        n20.t tVar = (n20.t) aVar.a();
        if (tVar != null) {
            this.f52328p = tVar;
            this.f52323f.s();
            int i11 = tVar.f83151b;
            if (i11 > 0) {
                long j11 = tVar.f83150a;
                if (j11 > 0) {
                    long j12 = j11 / 1000;
                    int[] iArr = tVar.f83152c;
                    int i12 = tVar.f83154e;
                    boolean z11 = tVar.f83153d;
                    this.f52324g.Z.set(false);
                    this.f52324g.Y.set(true);
                    this.f52324g.X.set(false);
                    this.f52322e.f59320y.set(false);
                    this.f52322e.f59314q.set(true);
                    this.f52324g.c1();
                    VodMediaAPI.resumeDisplay(this.f52327o);
                    this.f52323f.H.set(true);
                    String value = this.f52323f.L.get().getValue();
                    if (!getUserVisibleHint()) {
                        qb0.a.d("PlayBackFragment", "由于回放页面不可见,不播放");
                        return;
                    }
                    this.f52325i = System.currentTimeMillis();
                    if (iArr == null) {
                        if (VodMediaAPI.isStreamAlive(this.f52327o)) {
                            VodMediaAPI.seekVodStreamDisplay(this.f52327o, i11, j12, value);
                            return;
                        } else {
                            rd(j12);
                            return;
                        }
                    }
                    if (2 != i12) {
                        VodMediaAPI.startVodStreamDisplay(this.f52327o, this.f52320c.f33755d, j12, i11, iArr, value, z11);
                        return;
                    } else if (VodMediaAPI.isStreamAlive(this.f52327o)) {
                        VodMediaAPI.filterVodStreamDisplay(this.f52327o, i11, j12, value, iArr);
                        return;
                    } else {
                        VodMediaAPI.startVodStreamDisplay(this.f52327o, this.f52320c.f33755d, j12, i11, iArr, value, z11);
                        return;
                    }
                }
            }
            this.f52324g.Z.set(true);
            this.f52324g.Y.set(false);
            this.f52324g.X.set(false);
            VodMediaAPI.releaseStream(this.f52327o);
            VodMediaAPI.clearPlayerCache(this.f52327o);
            this.f52323f.hideLoadingView();
            this.f52322e.f59320y.set(true);
            this.f52322e.f59315r.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(p20.a aVar) {
        Integer num = (Integer) aVar.a();
        if (num != null) {
            PlaybackMainViewModel playbackMainViewModel = this.f52322e;
            if (playbackMainViewModel != null) {
                playbackMainViewModel.f59316s.set(false);
            }
            if (num.intValue() == -71101) {
                PlaybackMainViewModel playbackMainViewModel2 = this.f52322e;
                if (playbackMainViewModel2 != null) {
                    playbackMainViewModel2.f59316s.set(true);
                    return;
                }
                return;
            }
            if (num.intValue() == -71102) {
                TSnackbar.A(TSnackbar.t(this), getString(R.string.playback_download_expire_hint), 3000).O();
            } else {
                TSnackbar.A(TSnackbar.t(this), getString(R.string.common_operation_failed), 3000).O();
            }
        }
    }

    private void pd() {
        if (this.f52325i == 0) {
            return;
        }
        uo.f.t(this.f52327o, (this.f52326k - r0) / 1000.0d, com.tplink.iot.Utils.l.a(LiveMediaAPI.getConnectionType(this.f52327o)));
        this.f52325i = 0L;
    }

    private void td() {
        this.f52322e.W.set(true);
        int iE0 = this.f52324g.f59276i2.get();
        int iE02 = iE0 + 60;
        PlayBackControlViewModel playBackControlViewModel = this.f52324g;
        long jF0 = playBackControlViewModel.f0(playBackControlViewModel.f59276i2.get(), false);
        PlayBackControlViewModel playBackControlViewModel2 = this.f52324g;
        long j11 = playBackControlViewModel2.L / 1000;
        if (j11 > 0) {
            jF0 = j11;
        }
        qt.d dVarC0 = playBackControlViewModel2.c0(jF0);
        if (dVarC0 != null) {
            iE0 = this.f52324g.e0(dVarC0.e());
            iE02 = this.f52324g.e0(dVarC0.c());
            int i11 = iE02 - iE0;
            if (i11 < 60) {
                iE02 = iE0 + 60;
            } else if (i11 > 600) {
                iE02 = iE0 + 600;
            }
        }
        this.f52322e.X.postValue(new p20.a<>(new Pair(Integer.valueOf(iE0), Integer.valueOf(iE02))));
    }

    private void ud() {
        this.f52322e.M.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.v2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52753a.gd((p20.a) obj);
            }
        });
        this.f52324g.X().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.w2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52768a.jd((p20.a) obj);
            }
        });
        this.f52324g.Y().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.x2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52777a.kd((p20.a) obj);
            }
        });
    }

    @Override // qw.a.InterfaceC0693a
    public void K2(View view) {
        view.getId();
    }

    @Override // com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerRelativeLayout.a
    public void M(MotionEvent motionEvent) {
        qb0.a.d("PlayBackFragment", "onActionDown");
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void Ma() {
        this.f52322e.f59318w.set(true);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRatePicker.a
    public void P(VodPlayRate vodPlayRate) {
        VodPlayRate vodPlayRate2 = this.f52323f.L.get();
        this.f52323f.L.set(vodPlayRate);
        this.f52323f.M.set(vodPlayRate.getDisplayValue());
        this.f52323f.s();
        if (VodMediaAPI.isStreamAlive(this.f52327o)) {
            this.f52322e.f59318w.set(true);
            this.f52324g.D(this.f52327o, vodPlayRate, vodPlayRate2);
        } else {
            rd(this.f52324g.L / 1000);
        }
        this.f52323f.I.set(false);
        this.f52322e.A.set(false);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void U6(int i11, boolean z11, boolean z12) {
        if (z11) {
            qb0.a.d("PlayBackFragment", "byUser secondsInDay " + i11);
            this.f52324g.Y0(true);
            this.f52324g.X0(i11, z12);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerRelativeLayout.a
    public void Xa(MotionEvent motionEvent) {
        qb0.a.d("PlayBackFragment", "onActionUp");
        if (this.f52322e.f59321z.get()) {
            if (!this.f52322e.B.get() && !this.f52322e.A.get()) {
                float y11 = motionEvent.getY();
                if (getActivity() == null) {
                    return;
                }
                DisplayMetrics displayMetrics = new DisplayMetrics();
                requireActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                if (y11 >= displayMetrics.heightPixels - (displayMetrics.density * 50.0f)) {
                    this.f52322e.J();
                    this.f52322e.w();
                    return;
                } else if (this.f52322e.H.get()) {
                    this.f52322e.t();
                    this.f52322e.H.set(false);
                    return;
                } else {
                    this.f52322e.J();
                    this.f52322e.w();
                    return;
                }
            }
            this.f52322e.t();
            float rawX = motionEvent.getRawX();
            if (getActivity() == null) {
                return;
            }
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            requireActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics2);
            float f11 = displayMetrics2.widthPixels;
            float f12 = displayMetrics2.density;
            if (this.f52322e.B.get()) {
                if (rawX < f11 - (f12 * 360.0f)) {
                    this.f52322e.B.set(false);
                }
            } else {
                if (!this.f52322e.A.get() || rawX >= f11 - (f12 * 120.0f)) {
                    return;
                }
                this.f52322e.A.set(false);
            }
        }
    }

    @Override // r00.b
    public void Xd(int i11, int i12, int i13) {
        qb0.a.d("PlayBackFragment", "year " + i11 + " month " + i12 + " day " + i13);
        this.f52324g.T0(i11, i12, i13);
        this.f52324g.M0();
        this.f52322e.B.set(false);
    }

    public boolean cd() {
        PlaybackVodViewModel playbackVodViewModel = this.f52323f;
        if (playbackVodViewModel == null) {
            return false;
        }
        return playbackVodViewModel.H.get();
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Yc(view);
        Zc(view);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52320c = (FragmentPlayBackVideoBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_play_back_video, viewGroup, false);
        this.f52327o = requireActivity().getIntent().getStringExtra("device_id_md5");
        PlaybackMainViewModel playbackMainViewModel = (PlaybackMainViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), this.f52327o)).get(PlaybackMainViewModel.class);
        this.f52322e = playbackMainViewModel;
        playbackMainViewModel.N(false, this.f52327o);
        this.f52324g = (PlayBackControlViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), this.f52327o)).get(PlayBackControlViewModel.class);
        PlaybackVodViewModel playbackVodViewModel = (PlaybackVodViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), this.f52327o)).get(PlaybackVodViewModel.class);
        this.f52323f = playbackVodViewModel;
        playbackVodViewModel.D(this.f52322e, this.f52324g);
        this.f52323f.C();
        this.f52320c.j(this);
        this.f52320c.m(this.f52322e);
        this.f52320c.o(this.f52323f);
        this.f52320c.i(this.f52324g);
        this.f52320c.d(this);
        this.f52320c.h(this);
        this.f52320c.e(this);
        this.f52320c.l(this);
        this.f52320c.A.setListener(this);
        this.f52320c.f(this);
        ud();
        View root = this.f52320c.getRoot();
        this.f52321d = root;
        return root;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        VodMediaAPI.stopDisplay(this.f52327o);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerRelativeLayout.a
    public void onSingleTapUp(MotionEvent motionEvent) {
        qb0.a.d("PlayBackFragment", "onSingleTapUp");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        VodMediaAPI.bindRecordingVariable(this.f52323f.f59343y);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (VodMediaAPI.getRecordingObservable() == this.f52323f.f59343y) {
            VodMediaAPI.bindRecordingVariable(null);
        }
    }

    public void qd() {
        n20.t tVar;
        if (!this.f52323f.H.get() || (tVar = this.f52328p) == null || tVar.f83151b <= 0 || tVar.f83150a <= 0) {
            return;
        }
        qb0.a.d("PlayBackFragment", "start play");
        this.f52325i = System.currentTimeMillis();
        this.f52324g.K0();
        this.f52322e.C();
    }

    public void rd(long j11) {
        if (this.f52323f.H.get()) {
            qb0.a.d("PlayBackFragment", "start play");
            this.f52325i = System.currentTimeMillis();
            this.f52324g.L0(j11);
            this.f52322e.C();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void s2(int i11, boolean z11) {
        qb0.a.d("PlayBackFragment", "secondsInDay " + i11 + " minus " + z11);
        this.f52322e.f59318w.set(true);
        this.f52324g.R0(i11, z11);
    }

    public void sd() {
        if (this.f52323f.H.get()) {
            qb0.a.d("PlayBackFragment", "stop play");
            this.f52326k = System.currentTimeMillis();
            VodMediaAPI.stopRecord(this.f52327o);
            VodMediaAPI.releaseStream(this.f52327o);
            VodMediaAPI.clearPlayerCache(this.f52327o);
            pd();
        }
        this.f52324g.q0();
    }

    @Override // r00.c
    public void u8(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        Calendar calendarG0 = this.f52324g.g0();
        com.tplink.libbaseui.base.widget.calendar.a aVar2 = new com.tplink.libbaseui.base.widget.calendar.a(calendarG0.get(1), calendarG0.get(2) + 1, calendarG0.get(5));
        if (aVar.b(aVar2) > 0) {
            if (this.f52324g.W.get()) {
                this.f52324g.l0();
            }
        } else if (aVar.b(aVar2) < 0) {
            this.f52324g.n0();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void A9() {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void sa() {
    }
}
