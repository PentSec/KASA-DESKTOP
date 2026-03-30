package com.tplink.hellotp.features.devicesettings.camera.patrolsettings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.camera.patrolsettings.SetPresetNameAndDurationFragment;
import com.tplink.hellotp.features.devicesettings.camera.patrolsettings.adapter.PresetListAdapter;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import en.a;
import gh.b;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCPatrolModeSettingFragment extends AbstractMvpFragment<rf.b, rf.a> implements rf.b, SetPresetNameAndDurationFragment.b {
    public static final String A = "KCPatrolModeSettingFragment";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f16472z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f16473i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f16474k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f16475o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SwitchWithProgressView f16476p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f16477q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RecyclerView f16478r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    PresetListAdapter f16479s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Snackbar f16480v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f16481w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f16482x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a.d f16483y = new b();

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            KCPatrolModeSettingFragment.this.f16476p.b();
            if (!td0.b.Y(KCPatrolModeSettingFragment.this.f16474k) || !Boolean.TRUE.equals(fc.a.b().c().getValue())) {
                KCPatrolModeSettingFragment.this.getPresenter().O5(z11);
                return;
            }
            KCPatrolModeSettingFragment kCPatrolModeSettingFragment = KCPatrolModeSettingFragment.this;
            kCPatrolModeSettingFragment.je(kCPatrolModeSettingFragment.getString(p.cloud_terrace_correcting_hint));
            KCPatrolModeSettingFragment.this.f16476p.setEnableState(false, true);
        }
    }

    class b implements a.d {
        b() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            if (KCPatrolModeSettingFragment.this.f16479s.n(i11).b()) {
                Snackbar snackbar = KCPatrolModeSettingFragment.this.f16480v;
                if (snackbar != null && snackbar.isShown()) {
                    KCPatrolModeSettingFragment.this.f16480v.dismiss();
                }
                KCPatrolModeSettingFragment.this.f16481w.a(SetPresetNameAndDurationFragment.Gd(KCPatrolModeSettingFragment.this.f16479s.n(i11), KCPatrolModeSettingFragment.this.f16473i, KCPatrolModeSettingFragment.this));
            }
        }
    }

    public interface c {
        void a(Fragment fragment);
    }

    private void Wd(boolean z11) {
        if (z11) {
            this.f16475o.setVisibility(0);
        } else {
            this.f16475o.setVisibility(4);
        }
    }

    private void ce() {
        if (getArguments() != null) {
            if (getArguments().containsKey("EXTRA_KEY_DEVICE_ID")) {
                this.f16473i = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            }
            if (TextUtils.isEmpty(this.f16473i)) {
                return;
            }
            this.f16474k = this.f21517a.c().z(this.f16473i);
        }
    }

    public static Fragment de(c cVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        KCPatrolModeSettingFragment kCPatrolModeSettingFragment = new KCPatrolModeSettingFragment();
        kCPatrolModeSettingFragment.setArguments(bundle);
        kCPatrolModeSettingFragment.fe(cVar);
        return kCPatrolModeSettingFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je(String str) {
        if (getView() != null) {
            Snackbar.make(getView(), str, 3000).show();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.patrolsettings.SetPresetNameAndDurationFragment.b
    public void K7(sf.a aVar) {
        sf.a aVarN = this.f16479s.n(aVar.a().intValue() - 1);
        aVarN.f(aVar.c());
        aVarN.g(aVar.e());
        Sd(true);
        this.f16479s.notifyItemChanged(aVar.a().intValue() - 1);
        Sd(false);
    }

    @Override // rf.b
    public void Ng(boolean z11) {
        this.f16476p.a();
        this.f16476p.setEnableState(z11, true);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public rf.a i1() {
        return new com.tplink.hellotp.features.devicesettings.camera.patrolsettings.a(this.f16474k, td0.c.o(zd0.a.r()), getResources());
    }

    public void Sd(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
            Wd(false);
        } else {
            Wd(true);
            ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
        }
    }

    @Override // rf.b
    public void b(String str) {
        Sd(false);
        if (getActivity() != null) {
            Toast.makeText(getActivity(), str, 0).show();
        }
    }

    @Override // rf.b
    public void ee(List<sf.a> list) {
        PresetListAdapter presetListAdapter = new PresetListAdapter(list, getResources());
        this.f16479s = presetListAdapter;
        this.f16478r.setAdapter(presetListAdapter);
        Sd(false);
    }

    public void fe(c cVar) {
        this.f16481w = cVar;
    }

    @Override // rf.b
    public void nc() {
        Snackbar snackbarMake = Snackbar.make(getView(), getString(p.minimum_2_viewpoints_required), 0);
        this.f16480v = snackbarMake;
        snackbarMake.show();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_kcpatrol_mode_setting, viewGroup, false);
        ce();
        this.f16475o = viewInflate.findViewById(i.patrol_mode_setting_section_view);
        Sd(true);
        this.f16478r = (RecyclerView) viewInflate.findViewById(i.preset_list_recycler_view);
        this.f16478r.addItemDecoration(new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20));
        this.f16478r.setHasFixedSize(true);
        this.f16478r.setLayoutManager(new LinearLayoutManager(getContext()));
        en.a.f(this.f16478r).g(this.f16483y);
        this.f16476p = (SwitchWithProgressView) viewInflate.findViewById(i.switch_with_progress_view);
        View viewFindViewById = viewInflate.findViewById(i.patrol_mode_toggle_layout);
        this.f16477q = viewFindViewById;
        new gh.a(viewFindViewById).a(new b.C0502b().o(getString(p.patrol_mode_text)).u(this.f16482x).n());
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Snackbar snackbar = this.f16480v;
        if (snackbar == null || !snackbar.isShown()) {
            return;
        }
        this.f16480v.dismiss();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().Y7();
        getPresenter().t2();
    }
}
