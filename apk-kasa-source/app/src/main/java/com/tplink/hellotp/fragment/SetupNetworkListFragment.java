package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tplink.hellotp.activity.REReconfigActivity;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.common.APInfo;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;
import u7.k;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetupNetworkListFragment extends TPFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f21475g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f21478o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f21479p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<APInfo> f21474f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f21476i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WirelessBand f21477k = null;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            APInfo item = SetupNetworkListFragment.this.f21475g.getItem(i11);
            if (SetupNetworkListFragment.this.f21479p != null) {
                SetupNetworkListFragment.this.f21479p.cg(item);
            }
        }
    }

    class b implements View.OnClickListener {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SetupNetworkListFragment.this.f21517a.q().B(SetupNetworkListFragment.this.f21477k);
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupNetworkListFragment setupNetworkListFragment = SetupNetworkListFragment.this;
            setupNetworkListFragment.qd(setupNetworkListFragment.getString(p.toast_waiting), "SetupNetworkListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
            SetupNetworkListFragment.this.f21517a.q().F(SetupNetworkListFragment.this.f21477k);
            SetupNetworkListFragment.this.f21478o.postDelayed(new a(), cn.f.f2108s.intValue());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupNetworkListFragment.this.f21479p.Y();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupNetworkListFragment.this.f21479p.f();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21485a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21485a = iArr;
            try {
                iArr[SubTaskEnum.DISCOVER_WIFI_2G_HOSTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21485a[SubTaskEnum.DISCOVER_WIFI_5G_HOSTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface f {
        void Y();

        void cg(APInfo aPInfo);

        void f();
    }

    private class g extends um.c<APInfo> {
        public g(Context context, List<APInfo> list) {
            super(list);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            APInfo item = getItem(i11);
            if (view == null) {
                view = ((LayoutInflater) SetupNetworkListFragment.this.getActivity().getSystemService("layout_inflater")).inflate(j.view_network_list_item, viewGroup, false);
            }
            int i12 = i.ssid;
            ((TextView) view.findViewById(i12)).setText(item.getSSID());
            ((TextView) view.findViewById(i12)).setTextColor(SetupNetworkListFragment.this.getResources().getColor(u7.f.brownish_grey));
            if (SetupNetworkListFragment.this.f21476i != null && SetupNetworkListFragment.this.f21476i.equals(item.getSSID())) {
                ((TextView) view.findViewById(i12)).setTextColor(SetupNetworkListFragment.this.getResources().getColor(u7.f.light_blue));
            }
            return view;
        }
    }

    public SetupNetworkListFragment() {
        this.f21478o = null;
        this.f21478o = new Handler();
    }

    private void Ld() {
        ((TPActivity) getActivity()).getSupportActionBar().hide();
        this.f21475g = new g(getActivity(), this.f21474f);
        ListView listView = (ListView) this.f21518b.findViewById(i.network_listview);
        listView.setAdapter((ListAdapter) this.f21475g);
        listView.setOnItemClickListener(new a());
        this.f21518b.findViewById(i.choose_network_refresh).setOnClickListener(new b());
        this.f21518b.findViewById(i.choose_network_exit).setOnClickListener(new c());
        ((Button) this.f21518b.findViewById(i.can_not_find_button)).setOnClickListener(new d());
    }

    public void Dd(List<APInfo> list) {
        this.f21474f = list;
    }

    public void Ed(String str) {
        this.f21476i = str;
    }

    public void Gd(WirelessBand wirelessBand) {
        this.f21477k = wirelessBand;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof f) {
            this.f21479p = (f) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(k.menu_sp_setup_network_list, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_network_list, viewGroup, false);
        Ld();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("SetupNetworkListFragment", "on event: " + pVar.f2164b);
        int i11 = e.f21485a[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            if (this.f21477k == WirelessBand.BAND_2G) {
                List<APInfo> wifi2GList = this.f21517a.l().getWifi2GList();
                this.f21474f = wifi2GList;
                this.f21475g.a(wifi2GList);
                this.f21475g.notifyDataSetChanged();
                Rc("SetupNetworkListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
                return;
            }
            return;
        }
        if (i11 == 2 && this.f21477k == WirelessBand.BAND_5G) {
            List<APInfo> wifi5GList = this.f21517a.l().getWifi5GList();
            this.f21474f = wifi5GList;
            this.f21475g.a(wifi5GList);
            this.f21475g.notifyDataSetChanged();
            Rc("SetupNetworkListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        r.e("SetupNetworkListFragment", "onOptionsItemSelected()");
        if (menuItem.getItemId() == i.action_refresh) {
            ((REReconfigActivity) getActivity()).w();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f21475g.a(this.f21474f);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        ve0.c.b().s(this);
        super.onStop();
    }
}
