package com.tplink.hellotp.features.manualwansetup;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.util.Pair;
import bi.d;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.WanConnectionType;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ManualWanSetupChooseTypeFragment extends TPFragment implements ci.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<d> f18361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bi.a f18362g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckBox f18363i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ButtonWithProgressView f18364k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListView f18365o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f18366p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ci.b f18367q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.tplink.hellotp.features.manualwansetup.b f18368r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f18369s = new c();

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            ManualWanSetupChooseTypeFragment manualWanSetupChooseTypeFragment = ManualWanSetupChooseTypeFragment.this;
            manualWanSetupChooseTypeFragment.f18366p = (d) manualWanSetupChooseTypeFragment.f18361f.get(i11);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualWanSetupChooseTypeFragment.this.f18367q.L();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zIsChecked = ManualWanSetupChooseTypeFragment.this.f18363i.isChecked();
            WanConnectionType wanConnectionTypeB = ManualWanSetupChooseTypeFragment.this.f18366p.b();
            if (ManualWanSetupChooseTypeFragment.this.f18368r == null || ManualWanSetupChooseTypeFragment.this.f18367q == null) {
                return;
            }
            ManualWanSetupChooseTypeFragment.this.f18368r.v();
            ManualWanSetupChooseTypeFragment.this.f18368r.J(wanConnectionTypeB);
            ManualWanSetupChooseTypeFragment.this.f18368r.x(zIsChecked);
            ManualWanSetupChooseTypeFragment.this.f18367q.K();
        }
    }

    private void Ed() {
        this.f18361f = new ArrayList();
        Resources resources = getResources();
        this.f18361f.add(d.a(WanConnectionType.DHCP, resources));
        this.f18361f.add(d.a(WanConnectionType.STATIC, resources));
        this.f18361f.add(d.a(WanConnectionType.PPPOE, resources));
        this.f18361f.add(d.a(WanConnectionType.L2TP, resources));
        this.f18361f.add(d.a(WanConnectionType.PPTP, resources));
    }

    @NonNull
    private WanConnectionType Gd() {
        if (getArguments() == null) {
            return WanConnectionType.DHCP;
        }
        String string = getArguments().getString("EXTRA_CURRENT_WAN_CONNECTION_TYPE");
        if (TextUtils.isEmpty(string)) {
            return WanConnectionType.DHCP;
        }
        WanConnectionType wanConnectionTypeFromValue = WanConnectionType.fromValue(string);
        return wanConnectionTypeFromValue == null ? WanConnectionType.DHCP : wanConnectionTypeFromValue;
    }

    private void Ld() {
        Ed();
        this.f18362g = new bi.a(this.f18361f);
        Pair<d, Integer> pairWd = Wd(Gd());
        this.f18366p = pairWd.first;
        this.f18365o.setAdapter((ListAdapter) this.f18362g);
        this.f18365o.setOnItemClickListener(new a());
        this.f18365o.setItemChecked(pairWd.second.intValue(), true);
        this.f18364k.setOnClickListener(this.f18369s);
        ((Toolbar) this.f21518b.findViewById(i.tool_bar)).setNavigationOnClickListener(new b());
    }

    private void Od() {
        ci.b bVar = this.f18367q;
        if (bVar != null) {
            this.f18368r = bVar.M();
        }
    }

    public static ManualWanSetupChooseTypeFragment Sd(@NonNull WanConnectionType wanConnectionType) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_CURRENT_WAN_CONNECTION_TYPE", wanConnectionType.getValue());
        ManualWanSetupChooseTypeFragment manualWanSetupChooseTypeFragment = new ManualWanSetupChooseTypeFragment();
        manualWanSetupChooseTypeFragment.setArguments(bundle);
        return manualWanSetupChooseTypeFragment;
    }

    @NonNull
    private Pair<d, Integer> Wd(@NonNull WanConnectionType wanConnectionType) {
        if (this.f18361f == null) {
            return new Pair<>(d.a(WanConnectionType.DHCP, getResources()), 0);
        }
        for (int i11 = 0; i11 < this.f18361f.size(); i11++) {
            d dVar = this.f18361f.get(i11);
            if (wanConnectionType.equals(dVar.b())) {
                return new Pair<>(dVar, Integer.valueOf(i11));
            }
        }
        return new Pair<>(d.a(WanConnectionType.DHCP, getResources()), 0);
    }

    @Override // ci.a
    public int K() {
        return i.choose_type_next_button;
    }

    @Override // ci.a
    public String f() {
        return ManualWanSetupChooseTypeFragment.class.getSimpleName();
    }

    @Override // ci.a
    public void oa(ci.b bVar) {
        this.f18367q = bVar;
        Od();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_wan_manul_choose_type, viewGroup, false);
        this.f21518b = viewInflate;
        this.f18365o = (ListView) viewInflate.findViewById(i.list);
        this.f18363i = (CheckBox) this.f21518b.findViewById(i.check_box);
        this.f18364k = (ButtonWithProgressView) this.f21518b.findViewById(i.choose_type_next_button);
        Ld();
        return this.f21518b;
    }
}
