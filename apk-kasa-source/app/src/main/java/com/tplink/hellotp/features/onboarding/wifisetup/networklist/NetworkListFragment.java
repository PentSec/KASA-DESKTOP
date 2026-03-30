package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.features.onboarding.wifisetup.networklist.CannotFindNetworkFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkListFragment extends AbstractMvpFragment<com.tplink.hellotp.features.onboarding.wifisetup.networklist.b, com.tplink.hellotp.features.onboarding.wifisetup.networklist.a> implements com.tplink.hellotp.features.onboarding.wifisetup.networklist.b, yk.d {
    public static final String A = "NetworkListFragment";
    private static final String B = NetworkListFragment.class.getSimpleName() + ".TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private yk.c f19901i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private yk.b f19902k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private yk.a f19903o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ScanNetwork f19904p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SimpleSectionedRecyclerViewAdapter f19905q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RecyclerView f19906r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private NetworkListAdapter f19907s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeviceContext f19908v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.networklist.d f19909w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SwipeRefreshLayout f19910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private bl.e f19911y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CannotFindNetworkFragment.c f19912z = new e();

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements SwipeRefreshLayout.OnRefreshListener {
        b() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            NetworkListFragment.this.getPresenter().K();
            NetworkListFragment.this.pb(false);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NetworkListFragment.this.me("home_network_not_found");
            FragmentManager childFragmentManager = NetworkListFragment.this.getChildFragmentManager();
            CannotFindNetworkFragment cannotFindNetworkFragment = new CannotFindNetworkFragment();
            cannotFindNetworkFragment.Xb(NetworkListFragment.this.f19901i);
            cannotFindNetworkFragment.Rc(NetworkListFragment.this.f19912z);
            cannotFindNetworkFragment.setCancelable(false);
            cannotFindNetworkFragment.show(childFragmentManager, CannotFindNetworkFragment.f19885e);
        }
    }

    class d implements bl.e {
        d() {
        }

        @Override // bl.e
        public void a() {
            NetworkListFragment.this.me("open_network_not_supported");
            new UnsecuredNetworkFragment().show(NetworkListFragment.this.getChildFragmentManager(), UnsecuredNetworkFragment.f19926b);
        }

        @Override // bl.e
        public void b(AccessPoint accessPoint) {
            NetworkListFragment.this.f19903o.J9(accessPoint);
        }

        @Override // bl.e
        public void c() {
            new Wpa3NetworkNotSupportFragment().show(NetworkListFragment.this.getChildFragmentManager(), Wpa3NetworkNotSupportFragment.f19929b);
        }

        @Override // bl.e
        public void d() {
            NetworkListFragment.this.f19903o.tg();
        }

        @Override // bl.e
        public void e(AccessPoint accessPoint) {
            accessPoint.setPassword(NetworkListFragment.this.f19909w.g(accessPoint.getSsid()));
            NetworkListFragment.this.f19903o.Yc(accessPoint);
        }
    }

    class e implements CannotFindNetworkFragment.c {
        e() {
        }

        @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.CannotFindNetworkFragment.c
        public void onRefresh() {
            NetworkListFragment.this.de(false);
            NetworkListFragment.this.getPresenter().K();
        }
    }

    private List<bl.d> Sd(List<AccessPoint> list, Boolean bool) {
        ArrayList arrayList = new ArrayList();
        Iterator<AccessPoint> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new bl.c(this.f19908v, it.next(), bool));
        }
        arrayList.add(new bl.b());
        return arrayList;
    }

    private void Wd() {
        yk.b bVar = this.f19902k;
        if (bVar != null) {
            this.f19904p = bVar.Vc();
        }
        yk.c cVar = this.f19901i;
        if (cVar != null) {
            this.f19908v = cVar.getDeviceContext();
        }
        this.f19909w = new com.tplink.hellotp.features.onboarding.wifisetup.networklist.d(getContext());
    }

    private void ce() {
        DeviceContext deviceContext = this.f19908v;
        if (deviceContext != null) {
            ((TextView) this.f21518b.findViewById(i.tv_subtext_1)).setText(getString(p.choose_a_network_message, DeviceType.getDeviceTypeFrom(deviceContext).getDisplayString(getContext(), this.f19908v)));
        }
        RecyclerView recyclerView = (RecyclerView) this.f21518b.findViewById(i.recycler_view);
        this.f19906r = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        NetworkListAdapter networkListAdapter = new NetworkListAdapter(new ArrayList(), this.f19911y);
        this.f19907s = networkListAdapter;
        this.f19906r.setAdapter(networkListAdapter);
        this.f19906r.addItemDecoration(new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20));
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) this.f21518b.findViewById(i.container_swipe);
        this.f19910x = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeResources(f.spinning_phase1, f.spinning_phase2, f.spinning_phase3);
        this.f19910x.setOnRefreshListener(new b());
        this.f21518b.findViewById(i.button_cant_find_network).setOnClickListener(new c());
    }

    private void fe(int i11, int i12) {
        ArrayList arrayList = new ArrayList();
        if (i11 > 0 || i12 > 0) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(0, i11 > 0 ? getString(p.choose_network_previous_uppercase) : getString(p.choose_network_recommended_uppercase)));
            if (i11 <= 0) {
                i11 = i12;
            }
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11, getResources().getString(p.choose_network_other_uppercase)));
        } else {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(0, getResources().getString(p.choose_network_select_a_network_uppercase)));
        }
        SimpleSectionedRecyclerViewAdapter.c[] cVarArr = new SimpleSectionedRecyclerViewAdapter.c[arrayList.size()];
        if (this.f19905q == null) {
            this.f19905q = new BaseDeviceSectionedAdapter(getContext(), j.view_network_list_section_header, this.f19907s);
        }
        this.f19905q.r((SimpleSectionedRecyclerViewAdapter.c[]) arrayList.toArray(cVarArr));
        this.f19905q.notifyDataSetChanged();
        this.f19906r.setAdapter(this.f19905q);
    }

    private void je(List<AccessPoint> list) {
        bl.a.b(list);
        List<String> listE = this.f19909w.e();
        if (listE.size() > 0) {
            fe(le(list, listE), 0);
        } else {
            fe(0, le(list, this.f19909w.c()));
        }
    }

    private int le(List<AccessPoint> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list2.size(); i11++) {
            String str = list2.get(i11);
            for (int i12 = 0; i12 < list.size(); i12++) {
                AccessPoint accessPoint = list.get(i12);
                if (str.equals(accessPoint.getSsid())) {
                    list.remove(accessPoint);
                    arrayList.add(accessPoint);
                }
            }
        }
        list.addAll(0, arrayList);
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me(String str) {
        AnalyticsUtil.k(this.f19908v, null, str);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.wifisetup.networklist.a i1() {
        return new com.tplink.hellotp.features.onboarding.wifisetup.networklist.c(this.f19908v, td0.c.o(zd0.a.t(this.f21517a)));
    }

    @Override // yk.d
    public void Xb(yk.c cVar) {
        this.f19901i = cVar;
    }

    public void de(boolean z11) {
        SwipeRefreshLayout swipeRefreshLayout = this.f19910x;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(z11);
        }
    }

    @Override // yk.d
    public String f() {
        return A;
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.b
    public void l8(ScanNetwork scanNetwork) {
        if (scanNetwork == null) {
            return;
        }
        je(scanNetwork.getAccessPointList());
        this.f19907s.o(Sd(scanNetwork.getAccessPointList(), scanNetwork.getWpa3Support()));
        this.f19907s.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof yk.b) {
            this.f19902k = (yk.b) activity;
        }
        if (activity instanceof yk.a) {
            this.f19903o = (yk.a) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_wifi_network_list, viewGroup, false);
        Wd();
        ce();
        l8(this.f19904p);
        this.f21518b.setOnTouchListener(new a());
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.networklist.b
    public void pb(boolean z11) {
        de(false);
        if (z11) {
            ln.b.g((AppCompatActivity) getActivity(), B);
        } else {
            ln.b.b((AppCompatActivity) getActivity(), B);
        }
    }
}
