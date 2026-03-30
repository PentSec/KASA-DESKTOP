package com.tplink.hellotp.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.work.WorkRequest;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.dialogfragment.REClientDetailsDialogFragment;
import com.tplink.hellotp.model.AccessCtlInfo;
import com.tplink.hellotp.model.ClientInfo;
import com.tplink.hellotp.model.NetworkType;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TpTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class REClientListFragment extends TPFragment implements REClientDetailsDialogFragment.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static String f21375y = "REClientListFragment";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static String f21376z = "REClientListFragment.TAG_PROGRESS_DIALOG_FRAGMENT";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f21377f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Timer f21383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TimerTask f21384r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ListView f21378g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListView f21379i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private h f21380k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private g f21381o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21382p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f21385s = 15000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f21386v = WorkRequest.MIN_BACKOFF_MILLIS;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f21387w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f21388x = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REClientListFragment.this.re();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REClientListFragment.this.me();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21391a;

        c(String str) {
            this.f21391a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            REClientListFragment.this.Rc(this.f21391a);
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClientInfo f21393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f21394b;

        d(ClientInfo clientInfo, ActionDialogFragment actionDialogFragment) {
            this.f21393a = clientInfo;
            this.f21394b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REClientListFragment rEClientListFragment = REClientListFragment.this;
            rEClientListFragment.qd(rEClientListFragment.getString(p.re_client_list_blocking), REClientListFragment.f21376z);
            REClientListFragment.this.Ld(this.f21393a);
            this.f21394b.dismiss();
        }
    }

    class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccessCtlInfo f21396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f21397b;

        e(AccessCtlInfo accessCtlInfo, ActionDialogFragment actionDialogFragment) {
            this.f21396a = accessCtlInfo;
            this.f21397b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REClientListFragment rEClientListFragment = REClientListFragment.this;
            rEClientListFragment.qd(rEClientListFragment.getString(p.re_client_list_unblocking), REClientListFragment.f21376z);
            REClientListFragment.this.Fe(this.f21396a.getMacAddr());
            this.f21397b.dismiss();
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21400b;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21400b = iArr;
            try {
                iArr[SubTaskEnum.GET_CLIENT_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21400b[SubTaskEnum.GET_ACCESS_CONTROL_SETTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21400b[SubTaskEnum.GET_ACCESS_CONTROL_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21400b[SubTaskEnum.BLOCK_CLIENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21400b[SubTaskEnum.UNBLOCK_CLIENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[NetworkType.values().length];
            f21399a = iArr2;
            try {
                iArr2[NetworkType.NETWORK_2G.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21399a[NetworkType.NETWORK_5G.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private class g extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f21401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<AccessCtlInfo> f21402b;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AccessCtlInfo f21404a;

            a(AccessCtlInfo accessCtlInfo) {
                this.f21404a = accessCtlInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                REClientListFragment.this.xe(this.f21404a);
            }
        }

        public g(Context context, List<AccessCtlInfo> list) {
            this.f21401a = context;
            this.f21402b = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccessCtlInfo getItem(int i11) {
            return this.f21402b.get(i11);
        }

        protected void b(List<AccessCtlInfo> list) {
            this.f21402b = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<AccessCtlInfo> list = this.f21402b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            AccessCtlInfo accessCtlInfo = this.f21402b.get(i11);
            if (view == null) {
                view = ((LayoutInflater) this.f21401a.getSystemService("layout_inflater")).inflate(j.view_re_blocked_client_item, viewGroup, false);
            }
            ((TextView) view.findViewById(u7.i.device_name)).setText(accessCtlInfo.getName());
            ((TextView) view.findViewById(u7.i.device_mac_title)).setText(REClientListFragment.this.getString(p.re_client_list_mac) + ": ");
            ((TextView) view.findViewById(u7.i.device_mac)).setText(accessCtlInfo.getMacAddr());
            view.setOnClickListener(new a(accessCtlInfo));
            if (i11 == this.f21402b.size() - 1) {
                view.findViewById(u7.i.footer).setVisibility(0);
            } else {
                view.findViewById(u7.i.footer).setVisibility(8);
            }
            return view;
        }
    }

    public class h extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f21406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<ClientInfo> f21407b;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ClientInfo f21409a;

            a(ClientInfo clientInfo) {
                this.f21409a = clientInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                REClientListFragment.this.pe(this.f21409a);
            }
        }

        public h(Context context, List<ClientInfo> list) {
            this.f21406a = context;
            this.f21407b = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClientInfo getItem(int i11) {
            return this.f21407b.get(i11);
        }

        public void b(List<ClientInfo> list) {
            this.f21407b = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<ClientInfo> list = this.f21407b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            ClientInfo clientInfo = this.f21407b.get(i11);
            if (view == null) {
                view = ((LayoutInflater) this.f21406a.getSystemService("layout_inflater")).inflate(j.view_re_client_item, viewGroup, false);
            }
            ((TextView) view.findViewById(u7.i.device_name)).setText(clientInfo.getHostName());
            ((TextView) view.findViewById(u7.i.uplink_speed)).setText(REClientListFragment.this.Od(String.valueOf(clientInfo.getLinkSpeed())));
            ((TextView) view.findViewById(u7.i.connect_time)).setText(TpTime.b(clientInfo.getConnTime(), this.f21406a));
            NetworkType networkType = clientInfo.getNetworkType();
            ImageView imageView = (ImageView) view.findViewById(u7.i.device_band_badge);
            int i12 = f.f21399a[networkType.ordinal()];
            if (i12 == 1) {
                imageView.setImageResource(u7.h.icon_2_g_badge_sm_active);
            } else if (i12 == 2) {
                imageView.setImageResource(u7.h.icon_5_g_badge_sm_active);
            }
            if (i11 == this.f21407b.size() - 1) {
                view.findViewById(u7.i.footer).setVisibility(0);
            } else {
                view.findViewById(u7.i.footer).setVisibility(8);
            }
            view.setOnClickListener(new a(clientInfo));
            return view;
        }
    }

    private class i extends TimerTask {
        private i() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            REClientListFragment.this.f21517a.q().getAccessControlInfo();
        }

        /* synthetic */ i(REClientListFragment rEClientListFragment, a aVar) {
            this();
        }
    }

    private void De(boolean z11) {
        a aVar = null;
        if (z11) {
            this.f21383q = new Timer();
            i iVar = new i(this, aVar);
            this.f21384r = iVar;
            this.f21383q.schedule(iVar, 0L, this.f21385s);
            return;
        }
        Timer timer = this.f21383q;
        if (timer != null) {
            timer.cancel();
            this.f21383q.purge();
            this.f21383q = null;
        }
        TimerTask timerTask = this.f21384r;
        if (timerTask != null) {
            timerTask.cancel();
            this.f21384r = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fe(String str) {
        this.f21517a.q().I(str);
    }

    private void Ke() {
        List<AccessCtlInfo> blockedList = (this.f21517a.l().U() && this.f21517a.l().V()) ? this.f21517a.l().getBlockedList() : new ArrayList<>();
        if (this.f21381o == null) {
            this.f21381o = new g(getActivity(), blockedList);
        } else if (this.f21377f.findViewById(u7.i.page_tab_block_list).isSelected()) {
            this.f21381o.b(blockedList);
            this.f21379i.setAdapter((ListAdapter) this.f21381o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld(ClientInfo clientInfo) {
        this.f21517a.q().j(clientInfo);
    }

    private void Le() {
        ArrayList arrayList = (ArrayList) this.f21517a.l().getConnectedClients();
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < arrayList.size()) {
            ClientInfo clientInfo = (ClientInfo) arrayList.get(i11);
            if (clientInfo.getNetworkType() == NetworkType.NETWORK_2G) {
                i12++;
            } else if (clientInfo.getNetworkType() == NetworkType.NETWORK_5G) {
                i13++;
            } else if (clientInfo.getNetworkType() == NetworkType.NETWORK_ETHERNET) {
                arrayList.remove(i11);
                i11--;
            }
            i11++;
        }
        ((TextView) this.f21377f.findViewById(u7.i.client_num_total)).setText(String.valueOf(i12 + i13));
        ((TextView) this.f21377f.findViewById(u7.i.client_num_2g)).setText(String.valueOf(i12));
        ((TextView) this.f21377f.findViewById(u7.i.client_num_5g)).setText(String.valueOf(i13));
        if (this.f21380k == null) {
            this.f21380k = new h(getActivity(), arrayList);
        } else if (this.f21377f.findViewById(u7.i.page_tab_client_list).isSelected()) {
            this.f21380k.b(arrayList);
            this.f21378g.setAdapter((ListAdapter) this.f21380k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Od(String str) {
        return str + " Mbps";
    }

    private void Sd(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f(f21375y, "get access control block success");
            this.f21517a.q().getAccessControlInfo();
            return;
        }
        r.f(f21375y, "get access control block error: " + str);
    }

    private void Wd(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f(f21375y, "get access control unblock success");
            this.f21517a.q().getAccessControlInfo();
            this.f21382p = true;
        } else {
            r.f(f21375y, "get access control unblock error: " + str);
        }
    }

    private void ce(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f(f21375y, "get access control list success");
            Ke();
            return;
        }
        r.f(f21375y, "get access control list error: " + str);
    }

    private void de(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f(f21375y, "get access control setting success");
            Ke();
            return;
        }
        r.f(f21375y, "get access control setting error: " + str);
    }

    private void fe(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f(f21375y, "get client list success");
            Le();
            return;
        }
        r.f(f21375y, "get client list error: " + str);
    }

    private void je() {
        this.f21378g = (ListView) this.f21377f.findViewById(u7.i.clients_listview);
        this.f21379i = (ListView) this.f21377f.findViewById(u7.i.clients_block_listview);
        this.f21378g.setEmptyView(this.f21377f.findViewById(u7.i.client_empty_view));
        this.f21379i.setEmptyView(this.f21377f.findViewById(u7.i.client_blocked_empty_view));
        re();
        this.f21377f.findViewById(u7.i.page_tab_client_list).setOnClickListener(this.f21387w);
        this.f21377f.findViewById(u7.i.page_tab_block_list).setOnClickListener(this.f21388x);
        le();
    }

    private void le() {
        if (((TPActivity) getActivity()).getSupportActionBar() != null) {
            ((TPActivity) getActivity()).getSupportActionBar().show();
            ((TPActivity) getActivity()).getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            ((TPActivity) getActivity()).getSupportActionBar().setHomeAsUpIndicator(u7.h.icon_back);
            ((TPActivity) getActivity()).getSupportActionBar().setTitle(p.re_client_list_title);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        List<AccessCtlInfo> blockedList = (this.f21517a.l().U() && this.f21517a.l().V()) ? this.f21517a.l().getBlockedList() : new ArrayList<>();
        g gVar = this.f21381o;
        if (gVar == null) {
            this.f21381o = new g(getActivity(), blockedList);
        } else {
            gVar.b(blockedList);
        }
        this.f21379i.setAdapter((ListAdapter) this.f21381o);
        this.f21379i.setVisibility(0);
        this.f21378g.setVisibility(8);
        this.f21377f.findViewById(u7.i.client_empty_view).setVisibility(8);
        this.f21377f.findViewById(u7.i.page_tab_client_list).setSelected(false);
        this.f21377f.findViewById(u7.i.page_tab_block_list).setSelected(true);
    }

    private void ne() {
        r.e(f21375y, "Client is in white list");
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.re_client_list_white_list));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.re_client_list_device_in_white_list));
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.setCancelable(false);
        infoDialogFragment.show(getChildFragmentManager(), "REClientListFragment.TAG_CLIENT_IN_WHITE_LIST_DIALOG_FRAGMENT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe(ClientInfo clientInfo) {
        r.e(f21375y, "showing client: " + clientInfo.getHostName());
        REClientDetailsDialogFragment rEClientDetailsDialogFragment = new REClientDetailsDialogFragment();
        rEClientDetailsDialogFragment.Rc(this);
        Bundle bundle = new Bundle();
        bundle.putSerializable("REClientDetailsDialogFragment.ARGS_CLIENT_INFO", clientInfo);
        rEClientDetailsDialogFragment.setArguments(bundle);
        rEClientDetailsDialogFragment.show(getChildFragmentManager(), "REClientListFragment.TAG_CLIENT_INFO_DIALOG_FRAGMENT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        ArrayList arrayList = (ArrayList) this.f21517a.l().getConnectedClients();
        if (arrayList != null) {
            int i11 = 0;
            while (i11 < arrayList.size()) {
                if (((ClientInfo) arrayList.get(i11)).getNetworkType() == NetworkType.NETWORK_ETHERNET) {
                    arrayList.remove(i11);
                    i11--;
                }
                i11++;
            }
        }
        h hVar = this.f21380k;
        if (hVar == null) {
            this.f21380k = new h(getActivity(), arrayList);
        } else {
            hVar.b(arrayList);
        }
        this.f21378g.setAdapter((ListAdapter) this.f21380k);
        this.f21378g.setVisibility(0);
        this.f21379i.setVisibility(8);
        this.f21377f.findViewById(u7.i.client_blocked_empty_view).setVisibility(8);
        this.f21377f.findViewById(u7.i.page_tab_client_list).setSelected(true);
        this.f21377f.findViewById(u7.i.page_tab_block_list).setSelected(false);
    }

    private void ve(ClientInfo clientInfo) {
        r.e(f21375y, "show confirm block dialog");
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        int i11 = p.re_client_list_block;
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(i11));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", String.format(getString(p.re_client_details_block_client_prompt), this.f21517a.l().f21717r.optString("KEY_DEVICE_NAME", "")));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Lc(new d(clientInfo, actionDialogFragment));
        actionDialogFragment.show(getChildFragmentManager(), "REClientListFragment.TAG_CONFIRM_BLOCK_DIALOG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe(AccessCtlInfo accessCtlInfo) {
        r.e(f21375y, "show unblock dialog");
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        int i11 = p.re_client_list_unblock;
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(i11));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", String.format(getString(p.alert_unblock_client_title), this.f21517a.l().f21717r.optString("KEY_DEVICE_NAME", "")));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Lc(new e(accessCtlInfo, actionDialogFragment));
        actionDialogFragment.show(getChildFragmentManager(), "REClientListFragment.TAG_UNBLOCK_DIALOG");
    }

    @Override // com.tplink.hellotp.dialogfragment.REClientDetailsDialogFragment.c
    public void Eb(ClientInfo clientInfo) {
        ve(clientInfo);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21377f = layoutInflater.inflate(j.activity_re_client_list, viewGroup, false);
        je();
        return this.f21377f;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e(f21375y, "on event");
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        int i11 = f.f21400b[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            fe(statusType, str);
            return;
        }
        if (i11 == 2) {
            de(statusType, str);
            return;
        }
        if (i11 == 3) {
            ce(statusType, str);
        } else if (i11 == 4) {
            Sd(statusType, str);
        } else {
            if (i11 != 5) {
                return;
            }
            Wd(statusType, str);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Le();
        Ke();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        De(true);
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        ve0.c.b().s(this);
        De(false);
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.hellotp.fragment.TPFragment
    public void qd(String str, String str2) {
        super.qd(str, str2);
        new Handler().postDelayed(new c(str2), this.f21386v);
    }

    @Override // com.tplink.hellotp.dialogfragment.REClientDetailsDialogFragment.c
    public void y1() {
        ne();
    }
}
