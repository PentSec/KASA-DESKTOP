package com.tplink.iot.view.ipcamera.play;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityPlaybackNewIpcBinding;
import com.tplink.iot.view.ipcamera.cloudconnect.CameraNotLocalActivity;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.iot.view.ipcamera.setting.StoreManageActivity;
import com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.ChildCamAndHubStoreManageActivity;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackClipViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class PlayBackMainFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlayBackFragment f52329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PlayBackControlFragment f52330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PlaybackClipDialogFragment f52331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ActivityPlaybackNewIpcBinding f52332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PlaybackMainViewModel f52333g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PlayBackControlViewModel f52334i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PlayBackClipViewModel f52335k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f52336o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f52337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private io.reactivex.disposables.b f52338q;

    class a implements Observer<p20.a<String>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<String> aVar) {
            String strA = aVar.a();
            if (strA != null) {
                PlayBackMainFragment.this.le(strA);
            }
        }
    }

    class b implements RelayLimitDialogFragment.a {
        b() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
            PlayBackMainFragment.this.Lc();
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            PlayBackMainFragment.this.f52333g.M.postValue(new p20.a<>(Boolean.TRUE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(Long l11) throws Exception {
        this.f52332f.f28732e.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(View view) {
        Intent intent = com.tplink.iot.Utils.iot.m.M(this.f52337p) ? new Intent(getContext(), (Class<?>) ChildCamAndHubStoreManageActivity.class) : new Intent(getContext(), (Class<?>) StoreManageActivity.class);
        intent.putExtra("device_id_md5", this.f52337p);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(View view) {
        CameraNotLocalActivity.hh(requireActivity(), this.f52337p);
        this.f52332f.f28732e.setVisibility(8);
        io.reactivex.disposables.b bVar = this.f52338q;
        if (bVar != null) {
            bVar.dispose();
            this.f52338q = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed(DialogInterface dialogInterface) {
        this.f52336o = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd(p20.a aVar) {
        String str = (String) aVar.a();
        if (str != null) {
            TSnackbar.A(TSnackbar.t(this), str, 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(PlaybackMainViewModel.b bVar) {
        TipsBar tipsBar = this.f52332f.f28730c;
        String str = bVar.f59323a;
        boolean z11 = bVar.f59324b;
        tipsBar.o(str, z11, z11 ? 0L : 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od() {
        this.f52332f.f28730c.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sd(p20.a aVar) {
        Object obj;
        Pair pair = (Pair) aVar.a();
        if (pair == null || (obj = pair.first) == null || pair.second == null) {
            return;
        }
        je(((Integer) obj).intValue(), ((Integer) pair.second).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        sd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool != null && bool.booleanValue()) {
            this.f52332f.f28732e.setVisibility(0);
            ud();
            return;
        }
        io.reactivex.disposables.b bVar = this.f52338q;
        if (bVar != null) {
            bVar.dispose();
            this.f52338q = null;
        }
        this.f52332f.f28732e.setVisibility(8);
    }

    private void je(int i11, int i12) {
        PlaybackClipDialogFragment playbackClipDialogFragment = this.f52331e;
        if (playbackClipDialogFragment == null) {
            this.f52331e = PlaybackClipDialogFragment.jd(this.f52337p, i11, i12);
        } else {
            playbackClipDialogFragment.rd(i11, i12);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
        PlayBackControlFragment playBackControlFragment = this.f52330d;
        if (playBackControlFragment != null && !playBackControlFragment.isHidden()) {
            fragmentTransactionBeginTransaction.hide(this.f52330d);
        }
        if (this.f52331e.isAdded()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.bottom_sheet_in, R.anim.bottom_sheet_out);
            fragmentTransactionBeginTransaction.show(this.f52331e);
        } else {
            PlaybackClipDialogFragment playbackClipDialogFragment2 = this.f52331e;
            fragmentTransactionBeginTransaction.add(R.id.control_fragment, playbackClipDialogFragment2, playbackClipDialogFragment2.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le(String str) {
        if (getActivity() == null || this.f52336o) {
            return;
        }
        this.f52336o = true;
        RelayLimitDialogFragment relayLimitDialogFragment = new RelayLimitDialogFragment();
        relayLimitDialogFragment.Vc(str);
        relayLimitDialogFragment.Yc(new b());
        relayLimitDialogFragment.Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.h3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f52641a.Ed(dialogInterface);
            }
        });
        relayLimitDialogFragment.show(requireActivity().getSupportFragmentManager(), "main.RelayLimitDialogFragment");
    }

    private void me() {
        this.f52333g.A().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.a3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52493a.Gd((p20.a) obj);
            }
        });
        this.f52333g.L.observe(getViewLifecycleOwner(), new a());
        g80.i.e(this.f52333g.f59312o, this, new h80.b() { // from class: com.tplink.iot.view.ipcamera.play.b3
            @Override // h80.b
            public final void a(Object obj) {
                this.f52504a.Ld((PlaybackMainViewModel.b) obj);
            }
        }, new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.c3
            @Override // java.lang.Runnable
            public final void run() {
                this.f52513a.Od();
            }
        });
        this.f52333g.X.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.d3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52522a.Sd((p20.a) obj);
            }
        });
        this.f52333g.Y.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.e3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52561a.Wd((p20.a) obj);
            }
        });
        this.f52333g.Z.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.f3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52571a.ce((p20.a) obj);
            }
        });
    }

    private void sd() {
        if (this.f52330d == null) {
            this.f52330d = new PlayBackControlFragment();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
        PlaybackClipDialogFragment playbackClipDialogFragment = this.f52331e;
        if (playbackClipDialogFragment != null && !playbackClipDialogFragment.isHidden()) {
            fragmentTransactionBeginTransaction.hide(this.f52331e);
        }
        if (this.f52330d.isAdded()) {
            fragmentTransactionBeginTransaction.show(this.f52330d);
        } else {
            PlayBackControlFragment playBackControlFragment = this.f52330d;
            fragmentTransactionBeginTransaction.add(R.id.control_fragment, playBackControlFragment, playBackControlFragment.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void td() {
        if (this.f52329c == null) {
            this.f52329c = new PlayBackFragment();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
        if (!this.f52329c.isAdded()) {
            PlayBackFragment playBackFragment = this.f52329c;
            fragmentTransactionBeginTransaction.add(R.id.video_fragment, playBackFragment, playBackFragment.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void ud() {
        io.reactivex.disposables.b bVar = this.f52338q;
        if (bVar != null) {
            bVar.dispose();
            this.f52338q = null;
        }
        this.f52338q = ze0.q.f1(5L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.g3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52632a.Ad((Long) obj);
            }
        });
    }

    public void de() {
        PlayBackFragment playBackFragment = this.f52329c;
        if (playBackFragment != null) {
            playBackFragment.qd();
        }
    }

    public void fe() {
        PlayBackFragment playBackFragment = this.f52329c;
        if (playBackFragment != null) {
            playBackFragment.sd();
        }
    }

    public void ne() {
        PlaybackMainViewModel playbackMainViewModel;
        if (getActivity() == null || (playbackMainViewModel = this.f52333g) == null) {
            return;
        }
        if (playbackMainViewModel.f59321z.get()) {
            com.tplink.iot.Utils.iot.m.G(requireActivity(), this.f52332f.f28734g.getLayoutParams());
            this.f52332f.f28728a.setVisibility(8);
        } else {
            com.tplink.iot.Utils.iot.m.I(requireActivity(), this.f52332f.f28734g.getLayoutParams(), this.f52337p, z70.t.a(requireContext(), 40.0f));
            StatusBarUtils.k(getActivity(), true);
            this.f52332f.f28728a.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52332f = (ActivityPlaybackNewIpcBinding) DataBindingUtil.inflate(layoutInflater, R.layout.activity_playback_new_ipc, viewGroup, false);
        requireActivity().getWindow().addFlags(128);
        this.f52337p = requireActivity().getIntent().getStringExtra("device_id_md5");
        this.f52333g = (PlaybackMainViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), this.f52337p)).get(PlaybackMainViewModel.class);
        this.f52334i = (PlayBackControlViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), this.f52337p)).get(PlayBackControlViewModel.class);
        PlayBackClipViewModel playBackClipViewModel = (PlayBackClipViewModel) ViewModelProviders.of(requireActivity()).get(PlayBackClipViewModel.class);
        this.f52335k = playBackClipViewModel;
        playBackClipViewModel.E(this.f52334i);
        this.f52335k.D(this.f52333g);
        this.f52335k.A(this.f52337p);
        if (this.f52333g.f59321z.get()) {
            this.f52333g.K(true);
        }
        td();
        sd();
        me();
        ne();
        this.f52332f.f28730c.setCloseBtnImageResId(2131231839);
        this.f52332f.f28730c.setCloseBtnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52785a.Cd(view);
            }
        });
        this.f52332f.f28732e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.z2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52793a.Dd(view);
            }
        });
        return this.f52332f.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        io.reactivex.disposables.b bVar = this.f52338q;
        if (bVar != null) {
            bVar.dispose();
            this.f52338q = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f52333g.v();
        this.f52335k.p();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f52332f.f28730c.k();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        PlayBackFragment playBackFragment = this.f52329c;
        if (playBackFragment != null) {
            playBackFragment.setUserVisibleHint(z11);
        }
    }

    public boolean yd() {
        PlayBackFragment playBackFragment = this.f52329c;
        return playBackFragment != null && playBackFragment.cd();
    }
}
