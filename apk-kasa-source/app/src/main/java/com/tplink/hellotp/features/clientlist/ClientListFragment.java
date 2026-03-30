package com.tplink.hellotp.features.clientlist;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.work.WorkRequest;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.features.clientlist.dialogs.ClientInfoDialog;
import com.tplink.hellotp.features.clientlist.view.ClientCountView;
import com.tplink.hellotp.features.clientlist.view.ClientViewModel;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import java.util.ArrayList;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ClientListFragment extends AbstractMvpFragment<com.tplink.hellotp.features.clientlist.b, com.tplink.hellotp.features.clientlist.a> implements com.tplink.hellotp.features.clientlist.b, View.OnClickListener {
    DeviceContext A;
    RangeExtenderDeviceState B;
    ka.d H;
    ka.c I;
    private Toolbar M;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ClientCountView f12298i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ClientCountView f12299k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ClientCountView f12300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    RadioButton f12301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    RadioButton f12302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ListView f12303r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ListView f12304s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ViewSwitcher f12305v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    View f12306w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View f12307x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    List<ClientViewModel> f12308y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    List<oa.a> f12309z;
    Handler L = new Handler();
    private AdapterView.OnItemClickListener P = new b();
    private AdapterView.OnItemClickListener Q = new c();
    private Runnable W = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClientListFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            ClientListFragment.this.je(ClientListFragment.this.f12308y.get(i11));
        }
    }

    class c implements AdapterView.OnItemClickListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            ClientListFragment.this.ne(ClientListFragment.this.f12309z.get(i11));
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ClientListFragment.this.getPresenter().A();
            ClientListFragment.this.L.postDelayed(this, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        }
    }

    class e implements ClientInfoDialog.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClientViewModel f12314a;

        e(ClientViewModel clientViewModel) {
            this.f12314a = clientViewModel;
        }

        @Override // com.tplink.hellotp.features.clientlist.dialogs.ClientInfoDialog.c
        public void a() {
            ClientListFragment.this.me(this.f12314a);
        }
    }

    class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClientViewModel f12316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f12317b;

        f(ClientViewModel clientViewModel, ActionDialogFragment actionDialogFragment) {
            this.f12316a = clientViewModel;
            this.f12317b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClientListFragment clientListFragment = ClientListFragment.this;
            clientListFragment.qd(clientListFragment.getString(p.re_client_list_blocking), "ClientListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
            ClientListFragment.this.getPresenter().g7(this.f12316a);
            this.f12317b.dismiss();
        }
    }

    class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oa.a f12319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f12320b;

        g(oa.a aVar, ActionDialogFragment actionDialogFragment) {
            this.f12319a = aVar;
            this.f12320b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClientListFragment clientListFragment = ClientListFragment.this;
            clientListFragment.qd(clientListFragment.getString(p.re_client_list_unblocking), "ClientListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
            ClientListFragment.this.getPresenter().Z0(this.f12319a);
            this.f12320b.dismiss();
        }
    }

    private void Sd() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("ClientListFragment.EXTRA_KEY_DEVICE_ID")) {
            return;
        }
        DeviceContext deviceContextZ = this.f21517a.c().z(arguments.getString("ClientListFragment.EXTRA_KEY_DEVICE_ID"));
        this.A = deviceContextZ;
        if (deviceContextZ != null) {
            this.B = (RangeExtenderDeviceState) td0.b.f(deviceContextZ, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        }
    }

    private void Wd() {
        this.M.setNavigationOnClickListener(new a());
        this.M.setNavigationIcon(h.icon_back);
        this.M.setTitle(p.re_client_list_title);
    }

    public static ClientListFragment ce(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("ClientListFragment.EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        ClientListFragment clientListFragment = new ClientListFragment();
        clientListFragment.setArguments(bundle);
        return clientListFragment;
    }

    private void de() {
        this.f12298i = (ClientCountView) this.f21518b.findViewById(i.band_2g_info);
        this.f12299k = (ClientCountView) this.f21518b.findViewById(i.band_5g_info);
        this.f12300o = (ClientCountView) this.f21518b.findViewById(i.band_total_info);
        this.f12301p = (RadioButton) this.f21518b.findViewById(i.page_tab_client_list);
        this.f12302q = (RadioButton) this.f21518b.findViewById(i.page_tab_block_list);
        this.f12303r = (ListView) this.f21518b.findViewById(i.clients_listview);
        this.f12304s = (ListView) this.f21518b.findViewById(i.clients_block_listview);
        this.f12305v = (ViewSwitcher) this.f21518b.findViewById(i.device_list_switcher);
        this.f12306w = this.f21518b.findViewById(i.client_empty_view);
        this.f12307x = this.f21518b.findViewById(i.client_blocked_empty_view);
        this.f12308y = new ArrayList();
        this.f12309z = new ArrayList();
        this.H = new ka.d(getActivity(), this.f12308y);
        this.I = new ka.c(getActivity(), this.f12309z);
        this.f12303r.setEmptyView(this.f12306w);
        this.f12303r.setAdapter((ListAdapter) this.H);
        this.f12304s.setEmptyView(this.f12307x);
        this.f12304s.setAdapter((ListAdapter) this.I);
        this.f12307x.setVisibility(8);
        this.f12303r.setOnItemClickListener(this.P);
        this.f12304s.setOnItemClickListener(this.Q);
        this.f12301p.setOnClickListener(this);
        this.f12302q.setOnClickListener(this);
        this.f12301p.toggle();
        this.f12305v.setDisplayedChild(0);
        this.f12298i.setBandTextView(getString(p.text_two_g_label));
        this.f12299k.setBandTextView(getString(p.text_five_g_label));
        this.f12300o.setBandTextView(getString(p.re_client_list_total_title));
        RangeExtenderDeviceState rangeExtenderDeviceState = this.B;
        if (rangeExtenderDeviceState != null) {
            int iJ = Utils.J(rangeExtenderDeviceState.getClientNum2G(), 0);
            int iJ2 = Utils.J(this.B.getClientNum5G(), 0);
            this.f12298i.setClientNum(iJ);
            this.f12299k.setClientNum(iJ2);
            this.f12300o.setClientNum(iJ + iJ2);
        }
        this.M = (Toolbar) this.f21518b.findViewById(i.toolbar);
        Wd();
    }

    private void fe() {
        this.f12305v.setDisplayedChild(1);
        this.f12306w.setVisibility(8);
        this.f12304s.setEmptyView(this.f12307x);
        this.I.b(this.f12309z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je(ClientViewModel clientViewModel) {
        ClientInfoDialog clientInfoDialogPc = ClientInfoDialog.Pc(clientViewModel);
        clientInfoDialogPc.Tc(new e(clientViewModel));
        try {
            clientInfoDialogPc.show(getChildFragmentManager(), "ClientInfoDialog");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void le() {
        this.f12305v.setDisplayedChild(0);
        this.f12307x.setVisibility(8);
        this.H.b(this.f12308y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me(ClientViewModel clientViewModel) {
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        int i11 = p.re_client_list_block;
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(i11));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", String.format(getString(p.re_client_details_block_client_prompt), this.A.getDeviceAlias()));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Lc(new f(clientViewModel, actionDialogFragment));
        try {
            actionDialogFragment.show(getChildFragmentManager(), "ClientListFragment.TAG_CONFIRM_BLOCK_DIALOG");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne(oa.a aVar) {
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        int i11 = p.re_client_list_unblock;
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(i11));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", String.format(getString(p.alert_unblock_client_title), this.A.getDeviceAlias()));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Lc(new g(aVar, actionDialogFragment));
        try {
            actionDialogFragment.show(getChildFragmentManager(), "ClientListFragment.TAG_UNBLOCK_DIALOG");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void pe() {
        int i11 = 0;
        int i12 = 0;
        for (ClientViewModel clientViewModel : this.f12308y) {
            if (clientViewModel.getNetworkType().equals(NetworkType.WIFI2G)) {
                i11++;
            } else if (clientViewModel.getNetworkType().equals(NetworkType.WIFI5G)) {
                i12++;
            }
        }
        RangeExtenderDeviceState rangeExtenderDeviceState = this.B;
        if (rangeExtenderDeviceState != null) {
            rangeExtenderDeviceState.setClientNum2G(Integer.valueOf(i11));
            this.B.setClientNum5G(Integer.valueOf(i12));
        }
        this.f12298i.setClientNum(i11);
        this.f12299k.setClientNum(i12);
        this.f12300o.setClientNum(i11 + i12);
    }

    @Override // com.tplink.hellotp.features.clientlist.b
    public void Hc(ClientViewModel clientViewModel) {
        Rc("ClientListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        getPresenter().A();
        oa.a aVar = new oa.a();
        aVar.d(clientViewModel.getMacAddress());
        aVar.e(clientViewModel.getHostname());
        this.f12309z.add(aVar);
        this.f12308y.remove(clientViewModel);
        pe();
        le();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.clientlist.a i1() {
        return new com.tplink.hellotp.features.clientlist.c(zd0.a.t(this.f21517a), this.A);
    }

    @Override // com.tplink.hellotp.features.clientlist.b
    public void P0(List<ClientViewModel> list) {
        this.f12308y = list;
        pe();
        if (this.f12305v.getDisplayedChild() == 0) {
            this.H.b(this.f12308y);
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.b
    public void a(String str) {
        if (this.f21519c) {
            Toast.makeText(getActivity(), str, 0).show();
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.b
    public void o1(List<oa.a> list) {
        this.f12309z = list;
        if (this.f12305v.getDisplayedChild() == 1) {
            this.I.b(list);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.page_tab_client_list) {
            le();
        } else if (id2 == i.page_tab_block_list) {
            fe();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Sd();
        this.f21518b = layoutInflater.inflate(j.fragment_client_list, viewGroup, false);
        de();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().A();
        this.L.postDelayed(this.W, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f21517a.c().getDiscoveryManager().A();
        this.L.removeCallbacks(this.W);
    }

    @Override // com.tplink.hellotp.features.clientlist.b
    public void va(oa.a aVar) {
        Rc("ClientListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        getPresenter().A();
        this.f12309z.remove(aVar);
        fe();
    }
}
