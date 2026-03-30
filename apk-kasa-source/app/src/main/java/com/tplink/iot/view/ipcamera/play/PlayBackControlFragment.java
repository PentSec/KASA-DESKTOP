package com.tplink.iot.view.ipcamera.play;

import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.playback.RecordTypeAdapter;
import com.tplink.iot.adapter.playback.SnapshotAdapter;
import com.tplink.iot.databinding.FragmentPlayBackControlBinding;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackClipViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libmediaapi.vod.VodMediaAPI;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.business.model.PlayBackEventType;
import com.tplink.libtapocameranetwork.model.DailyPlaybackItem;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class PlayBackControlFragment extends BaseFragment implements vv.f, r00.b, r00.c, TimeAxisLayout.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentPlayBackControlBinding f52308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PlaybackMainViewModel f52309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PlayBackControlViewModel f52310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PlayBackClipViewModel f52311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SnapshotAdapter f52312g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f52313i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RecyclerView f52314k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RecordTypeAdapter f52315o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f52316p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SnapshotAdapter.a f52317q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SnapshotAdapter.b f52318r = new SnapshotAdapter.b() { // from class: com.tplink.iot.view.ipcamera.play.l2
        @Override // com.tplink.iot.adapter.playback.SnapshotAdapter.b
        public final void y1(int i11) {
            this.f52676a.yd(i11);
        }
    };

    class a implements SnapshotAdapter.a {
        a() {
        }

        @Override // com.tplink.iot.adapter.playback.SnapshotAdapter.a
        public void a(qt.d dVar) {
            PlayBackControlFragment.this.f52310e.S0(dVar.e());
        }

        @Override // com.tplink.iot.adapter.playback.SnapshotAdapter.a
        public void b(qt.d dVar) {
            PlayBackControlFragment.this.f52311f.G(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n20.l lVar = (n20.l) it.next();
            arrayList.add(new com.tplink.libbaseui.base.widget.calendar.a(lVar.c(), lVar.b() + 1, lVar.a()));
        }
        this.f52310e.f59291v1.set(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(Integer num) {
        if (num != null) {
            this.f52312g.z(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(Boolean bool) {
        View viewFindViewById = this.f52308c.f33741f.findViewById(R.id.play_back_ruler_layout);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (this.f52310e.f59283p0.get()) {
            layoutParams.height = com.tplink.libbaseui.base.utils.e.a(getContext(), 106.0f);
        } else {
            layoutParams.height = com.tplink.libbaseui.base.utils.e.a(getContext(), 152.0f);
        }
        layoutParams.width = -1;
        viewFindViewById.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed(List list) {
        this.f52315o.o(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd(Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(this.f52310e.L());
                this.f52310e.d1(calendar);
                this.f52310e.f59296x1.set(new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5)));
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(this.f52310e.L());
            this.f52310e.d1(calendar2);
            this.f52310e.f59296x1.set(new com.tplink.libbaseui.base.widget.calendar.a(calendar2.get(1), calendar2.get(2) + 1, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(Boolean bool) {
        if (bool == null || !bool.booleanValue() || this.f52310e.L() == this.f52310e.S()) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.f52310e.L());
        this.f52310e.d1(calendar);
        this.f52310e.T0(calendar.get(1), calendar.get(2), calendar.get(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        int i11 = this.f52310e.M().get(1);
        int i12 = this.f52310e.M().get(2);
        this.f52310e.f59296x1.set(new com.tplink.libbaseui.base.widget.calendar.a(i11, i12 + 1, this.f52310e.M().get(5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sd(p20.a aVar) {
        n20.t tVar = (n20.t) aVar.c();
        if (tVar != null) {
            this.f52310e.Y0(false);
            this.f52310e.f59268b2.set(true);
            long j11 = tVar.f83150a / 1000;
            if (j11 > 0) {
                long j12 = 1000 * j11;
                this.f52310e.f59276i2.set(this.f52310e.e0(j11 + ((long) this.f52310e.G0(j12))));
                this.f52310e.U0(j12);
                return;
            }
            PlayBackControlViewModel playBackControlViewModel = this.f52310e;
            int iG0 = playBackControlViewModel.G0(playBackControlViewModel.S());
            PlayBackControlViewModel playBackControlViewModel2 = this.f52310e;
            this.f52310e.f59276i2.set(playBackControlViewModel2.e0(playBackControlViewModel2.S() / 1000) + iG0);
            PlayBackControlViewModel playBackControlViewModel3 = this.f52310e;
            playBackControlViewModel3.U0(playBackControlViewModel3.S());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wd(p20.a aVar) {
        Integer num = (Integer) aVar.a();
        if (num != null) {
            this.f52310e.f59276i2.set(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce(n20.u uVar) {
        if (uVar == null || uVar.e().isEmpty()) {
            this.f52310e.f59285p2.set(new Pair<>(new ArrayList(), new ArrayList()));
            this.f52310e.V0(new ArrayList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f52310e.f59297x2.set(uVar.f());
        this.f52310e.f59300y2.set(uVar.c());
        this.f52310e.V2.set(uVar.d());
        for (DailyPlaybackItem dailyPlaybackItem : uVar.e()) {
            int iE0 = this.f52310e.e0(dailyPlaybackItem.getStartTime());
            int iE02 = this.f52310e.e0(dailyPlaybackItem.getEndTime());
            if (uVar.f() && dailyPlaybackItem.getStartTime() >= uVar.a()) {
                iE0 += uVar.b();
                iE02 += uVar.b();
            }
            if (iE02 < iE0) {
                qb0.a.d("VideoPlay.PlayBackControlFragment", "startTime " + iE0 + " endTime " + iE02);
                if (this.f52310e.N(dailyPlaybackItem.getStartTime()) < 0) {
                    iE0 = 0;
                } else {
                    iE02 = 86399;
                }
            }
            if (PlayBackEventType.MOTION.getName().equals(dailyPlaybackItem.getType())) {
                arrayList2.add(new int[]{iE0, iE02});
            } else if (PlayBackEventType.TIMING.getName().equals(dailyPlaybackItem.getType())) {
                arrayList.add(new int[]{iE0, iE02});
            } else {
                arrayList2.add(new int[]{iE0, iE02});
            }
        }
        this.f52310e.f59285p2.set(new Pair<>(arrayList, arrayList2));
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList3.add(1);
        }
        if (!arrayList2.isEmpty()) {
            arrayList3.add(2);
        }
        this.f52310e.V0(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void de(p20.a aVar) {
        Long l11;
        if (aVar == null || (l11 = (Long) aVar.a()) == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(l11.longValue());
        this.f52310e.d1(calendar);
        this.f52310e.f59284p1.set(new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5)));
        this.f52310e.f59299y1.set(calendar);
        this.f52310e.Z0(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fe(List list) {
        VodMediaAPI.releaseDownloadImage();
        this.f52312g.t(list);
    }

    private void je() {
        this.f52310e.b1(getViewLifecycleOwner());
        this.f52310e.Z().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.i2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52649a.Ad((List) obj);
            }
        });
        this.f52310e.T().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.o2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52697a.Gd((Boolean) obj);
            }
        });
        this.f52310e.b0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.p2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52703a.Ld((Boolean) obj);
            }
        });
        this.f52310e.U().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.q2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52709a.Od((p20.a) obj);
            }
        });
        this.f52310e.X().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.r2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52720a.Sd((p20.a) obj);
            }
        });
        this.f52310e.a0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.s2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52729a.Wd((p20.a) obj);
            }
        });
        this.f52310e.V().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.t2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52738a.ce((n20.u) obj);
            }
        });
        this.f52310e.W().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.u2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52747a.de((p20.a) obj);
            }
        });
        this.f52310e.d0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.j2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52658a.fe((List) obj);
            }
        });
        this.f52309d.P.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.k2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52667a.Cd((Integer) obj);
            }
        });
        this.f52310e.f59267b1.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.m2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52684a.Dd((Boolean) obj);
            }
        });
        this.f52310e.i0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.n2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52691a.Ed((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(int i11) {
        TextView textView = this.f52316p;
        if (textView != null) {
            if (i11 <= 0) {
                textView.setVisibility(8);
            } else {
                textView.setText(getString(R.string.camera_playback_detected_events, Integer.valueOf(i11)));
                this.f52316p.setVisibility(0);
            }
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void Ma() {
        this.f52309d.f59318w.set(true);
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void U6(int i11, boolean z11, boolean z12) {
        if (z11) {
            qb0.a.d("VideoPlay.PlayBackControlFragment", "byUser secondsInDay " + i11);
            this.f52310e.Y0(true);
            this.f52310e.f59268b2.set(false);
            this.f52310e.X0(i11, z12);
        }
    }

    @Override // r00.b
    public void Xd(int i11, int i12, int i13) {
        qb0.a.d("VideoPlay.PlayBackControlFragment", "year " + i11 + " month " + i12 + " day " + i13);
        this.f52310e.T0(i11, i12, i13);
        this.f52310e.M0();
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f52310e.f59275i1.get()) {
        }
        boolean z11 = false;
        switch (view.getId()) {
            case R.id.date_cur_date /* 2131363415 */:
                if (!this.f52310e.X.get()) {
                    this.f52310e.X.set(!r6.get());
                    PlayBackControlViewModel playBackControlViewModel = this.f52310e;
                    playBackControlViewModel.C(playBackControlViewModel.X.get());
                    ObservableBoolean observableBoolean = this.f52310e.Z;
                    observableBoolean.set(!observableBoolean.get() && this.f52309d.f59320y.get());
                    ObservableBoolean observableBoolean2 = this.f52310e.Y;
                    if (!observableBoolean2.get() && !this.f52309d.f59320y.get() && !this.f52310e.f59275i1.get()) {
                        z11 = true;
                    }
                    observableBoolean2.set(z11);
                }
                break;
            case R.id.date_index_back /* 2131363416 */:
                this.f52310e.X.set(!r6.get());
                PlayBackControlViewModel playBackControlViewModel2 = this.f52310e;
                playBackControlViewModel2.C(playBackControlViewModel2.X.get());
                ObservableBoolean observableBoolean3 = this.f52310e.Z;
                observableBoolean3.set(!observableBoolean3.get() && this.f52309d.f59320y.get());
                ObservableBoolean observableBoolean4 = this.f52310e.Y;
                if (!observableBoolean4.get() && !this.f52309d.f59320y.get() && !this.f52310e.f59275i1.get()) {
                    z11 = true;
                }
                observableBoolean4.set(z11);
                break;
            case R.id.date_move_backward /* 2131363418 */:
                if (!this.f52310e.X.get()) {
                    this.f52310e.m0();
                    this.f52310e.f59296x1.set(new com.tplink.libbaseui.base.widget.calendar.a(this.f52310e.M().get(1), this.f52310e.M().get(2) + 1, this.f52310e.M().get(5)));
                } else {
                    this.f52310e.n0();
                }
                break;
            case R.id.date_move_forward /* 2131363419 */:
                if (!this.f52310e.X.get()) {
                    this.f52310e.k0();
                    this.f52310e.f59296x1.set(new com.tplink.libbaseui.base.widget.calendar.a(this.f52310e.M().get(1), this.f52310e.M().get(2) + 1, this.f52310e.M().get(5)));
                } else {
                    this.f52310e.l0();
                }
                break;
            case R.id.date_today /* 2131363425 */:
                this.f52310e.j0();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52308c = (FragmentPlayBackControlBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_play_back_control, viewGroup, false);
        String stringExtra = requireActivity().getIntent().getStringExtra("device_id_md5");
        long longExtra = requireActivity().getIntent().getLongExtra("record_time", 0L);
        this.f52309d = (PlaybackMainViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), stringExtra)).get(PlaybackMainViewModel.class);
        this.f52310e = (PlayBackControlViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), stringExtra)).get(PlayBackControlViewModel.class);
        PlayBackClipViewModel playBackClipViewModel = (PlayBackClipViewModel) ViewModelProviders.of(requireActivity()).get(PlayBackClipViewModel.class);
        this.f52311f = playBackClipViewModel;
        playBackClipViewModel.E(this.f52310e);
        this.f52311f.D(this.f52309d);
        this.f52311f.A(stringExtra);
        PlayBackControlViewModel playBackControlViewModel = (PlayBackControlViewModel) ViewModelProviders.of(requireActivity(), new CameraViewModelFactory(requireActivity(), stringExtra)).get(PlayBackControlViewModel.class);
        this.f52310e = playBackControlViewModel;
        playBackControlViewModel.o0();
        this.f52310e.p0(this.f52309d);
        this.f52310e.W0();
        if (longExtra > 0) {
            this.f52310e.Q0(System.currentTimeMillis(), longExtra);
        } else {
            this.f52310e.P0(System.currentTimeMillis());
        }
        this.f52308c.d(this.f52309d);
        this.f52308c.j(this.f52310e);
        this.f52308c.e(this);
        this.f52308c.h(this);
        this.f52308c.i(this);
        this.f52308c.f(this);
        this.f52310e.V1.set(4.0f);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        calendar.setTimeInMillis(System.currentTimeMillis());
        this.f52310e.f59284p1.set(new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5)));
        this.f52313i = (RecyclerView) this.f52308c.f33742g.findViewById(R.id.rv_snapshot);
        this.f52316p = (TextView) this.f52308c.f33742g.findViewById(R.id.tv_today_activity);
        this.f52313i.setLayoutManager(new LinearLayoutManager(getActivity()));
        SnapshotAdapter snapshotAdapter = new SnapshotAdapter(getActivity(), ((LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(stringExtra, LiveVideoRepository.class)).R(), this.f52317q);
        this.f52312g = snapshotAdapter;
        snapshotAdapter.v(stringExtra);
        this.f52312g.x(this.f52309d.Q.get());
        this.f52312g.w(this.f52318r);
        this.f52313i.setAdapter(this.f52312g);
        RecyclerView recyclerView = (RecyclerView) this.f52308c.f33740e.findViewById(R.id.rv_record_types);
        this.f52314k = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        RecordTypeAdapter recordTypeAdapter = new RecordTypeAdapter(getActivity());
        this.f52315o = recordTypeAdapter;
        recordTypeAdapter.p(stringExtra);
        this.f52314k.setAdapter(this.f52315o);
        je();
        return this.f52308c.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void s2(int i11, boolean z11) {
        qb0.a.d("VideoPlay.PlayBackControlFragment", "secondsInDay " + i11 + " minus " + z11);
        this.f52310e.R0(i11, z11);
    }

    @Override // r00.c
    public void u8(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        Calendar calendarG0 = this.f52310e.g0();
        com.tplink.libbaseui.base.widget.calendar.a aVar2 = new com.tplink.libbaseui.base.widget.calendar.a(calendarG0.get(1), calendarG0.get(2) + 1, calendarG0.get(5));
        if (aVar.b(aVar2) > 0) {
            if (this.f52310e.W.get()) {
                this.f52310e.l0();
            }
        } else if (aVar.b(aVar2) < 0) {
            this.f52310e.n0();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void A9() {
    }

    @Override // com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout.b
    public void sa() {
    }
}
