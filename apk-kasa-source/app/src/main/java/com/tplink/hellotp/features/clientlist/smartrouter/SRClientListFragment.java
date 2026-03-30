package com.tplink.hellotp.features.clientlist.smartrouter;

import android.os.Bundle;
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
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.features.clientlist.smartrouter.a;
import com.tplink.hellotp.features.clientlist.smartrouter.dialog.SRClientInfoDialog;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import na.a;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRClientListFragment extends AbstractMvpFragment<com.tplink.hellotp.features.clientlist.smartrouter.c, com.tplink.hellotp.features.clientlist.smartrouter.b> implements com.tplink.hellotp.features.clientlist.smartrouter.c, View.OnClickListener, a.InterfaceC0617a, a.c {
    private static final String H;
    private static final String I;
    private AdapterView.OnItemClickListener A = new d();
    private SRClientInfoDialog.c B = new e();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    RadioButton f12344i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    RadioButton f12345k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ListView f12346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ListView f12347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ViewSwitcher f12348q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    View f12349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    View f12350s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.tplink.hellotp.features.clientlist.smartrouter.a f12351v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    la.a f12352w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    DeviceContext f12353x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Toolbar f12354y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f f12355z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRClientListFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ma.a f12357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f12358b;

        b(ma.a aVar, ActionDialogFragment actionDialogFragment) {
            this.f12357a = aVar;
            this.f12358b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRClientListFragment.this.getPresenter().w1(this.f12357a);
            this.f12358b.dismiss();
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SRClientItemViewModel f12360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f12361b;

        c(SRClientItemViewModel sRClientItemViewModel, ActionDialogFragment actionDialogFragment) {
            this.f12360a = sRClientItemViewModel;
            this.f12361b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRClientListFragment.this.getPresenter() != null) {
                SRClientListFragment.this.getPresenter().u2(this.f12360a);
            }
            this.f12361b.dismiss();
        }
    }

    class d implements AdapterView.OnItemClickListener {
        d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            SRClientListFragment.this.me((ma.a) SRClientListFragment.this.f12352w.getItem(i11 - 1));
        }
    }

    class e implements SRClientInfoDialog.c {
        e() {
        }

        @Override // com.tplink.hellotp.features.clientlist.smartrouter.dialog.SRClientInfoDialog.c
        public void a(SRClientItemViewModel sRClientItemViewModel) {
            if (SRClientListFragment.this.f12355z != null) {
                SRClientListFragment.this.f12355z.re(sRClientItemViewModel);
            }
        }
    }

    public interface f {
        void re(SRClientItemViewModel sRClientItemViewModel);
    }

    static {
        String simpleName = SRClientListFragment.class.getSimpleName();
        H = simpleName + "TAG_UNBLOCK_DIALOG";
        I = simpleName + "TAG_CONFIRM_BLOCK_DIALOG";
    }

    private void Ed() {
        LayoutInflater layoutInflater = getActivity().getLayoutInflater();
        ListView listView = this.f12346o;
        int i11 = j.view_client_list_header_footer;
        listView.addFooterView(layoutInflater.inflate(i11, (ViewGroup) null));
        this.f12346o.addHeaderView(layoutInflater.inflate(i11, (ViewGroup) null));
        this.f12347p.addFooterView(layoutInflater.inflate(i11, (ViewGroup) null));
        this.f12347p.addHeaderView(layoutInflater.inflate(i11, (ViewGroup) null));
    }

    private void Ld() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("ClientListFragment.EXTRA_KEY_DEVICE_ID")) {
            return;
        }
        this.f12353x = this.f21517a.c().z(arguments.getString("ClientListFragment.EXTRA_KEY_DEVICE_ID"));
    }

    private void Od() {
        this.f12354y.setNavigationOnClickListener(new a());
        this.f12354y.setNavigationIcon(h.icon_back);
        this.f12354y.setTitle(p.smart_router_client_list_title);
    }

    public static SRClientListFragment Sd(String str, f fVar) {
        Bundle bundle = new Bundle();
        bundle.putString("ClientListFragment.EXTRA_KEY_DEVICE_ID", str);
        SRClientListFragment sRClientListFragment = new SRClientListFragment();
        sRClientListFragment.setArguments(bundle);
        sRClientListFragment.Wd(fVar);
        return sRClientListFragment;
    }

    private void ce() {
        this.f12344i = (RadioButton) this.f21518b.findViewById(i.page_tab_client_list);
        this.f12345k = (RadioButton) this.f21518b.findViewById(i.page_tab_block_list);
        this.f12346o = (ListView) this.f21518b.findViewById(i.clients_listview);
        this.f12347p = (ListView) this.f21518b.findViewById(i.clients_block_listview);
        Ed();
        this.f12348q = (ViewSwitcher) this.f21518b.findViewById(i.device_list_switcher);
        this.f12349r = this.f21518b.findViewById(i.client_empty_view);
        this.f12350s = this.f21518b.findViewById(i.client_blocked_empty_view);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f12351v = new com.tplink.hellotp.features.clientlist.smartrouter.a(j.view_sr_client_item, arrayList, this);
        this.f12352w = new la.a(j.view_sr_blocked_client, arrayList2);
        this.f12346o.setEmptyView(this.f12349r);
        this.f12346o.setAdapter((ListAdapter) this.f12351v);
        this.f12347p.setEmptyView(this.f12350s);
        this.f12347p.setAdapter((ListAdapter) this.f12352w);
        this.f12350s.setVisibility(8);
        this.f12347p.setOnItemClickListener(this.A);
        this.f12344i.setOnClickListener(this);
        this.f12345k.setOnClickListener(this);
        this.f12344i.toggle();
        this.f12348q.setDisplayedChild(0);
        this.f12354y = (Toolbar) this.f21518b.findViewById(i.toolbar);
        Od();
    }

    private void de() {
        this.f12348q.setDisplayedChild(1);
        this.f12349r.setVisibility(8);
        this.f12347p.setEmptyView(this.f12350s);
        this.f12352w.notifyDataSetChanged();
    }

    private void fe(SRClientItemViewModel sRClientItemViewModel) {
        if (this.f21519c) {
            new na.a(getActivity(), sRClientItemViewModel, this).h();
        }
    }

    private void je() {
        this.f12348q.setDisplayedChild(0);
        this.f12350s.setVisibility(8);
        this.f12346o.setEmptyView(this.f12349r);
        this.f12351v.notifyDataSetChanged();
    }

    private void le(SRClientItemViewModel sRClientItemViewModel) {
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        int i11 = p.re_client_list_block;
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(i11));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", String.format(getString(p.alert_block_client_title), this.f12353x.getDeviceAlias()));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Lc(new c(sRClientItemViewModel, actionDialogFragment));
        try {
            actionDialogFragment.show(getChildFragmentManager(), I);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me(ma.a aVar) {
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        int i11 = p.re_client_list_unblock;
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(i11));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", String.format(getString(p.alert_unblock_client_title), this.f12353x.getDeviceAlias()));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Lc(new b(aVar, actionDialogFragment));
        try {
            actionDialogFragment.show(getChildFragmentManager(), H);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.clientlist.smartrouter.b i1() {
        return new com.tplink.hellotp.features.clientlist.smartrouter.d(zd0.a.t(this.f21517a), this.f12353x, getResources());
    }

    @Override // na.a.InterfaceC0617a
    public void H2(SRClientItemViewModel sRClientItemViewModel) {
        if (getPresenter() != null) {
            getPresenter().H4(sRClientItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.a.c
    public void J5(int i11) {
        fe((SRClientItemViewModel) this.f12351v.getItem(i11));
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.c
    public void P0(List<SRClientItemViewModel> list) {
        this.f12351v.a(list);
        if (this.f12348q.getDisplayedChild() == 0) {
            this.f12351v.notifyDataSetChanged();
        }
    }

    public void Wd(f fVar) {
        this.f12355z = fVar;
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.c
    public void a(String str) {
        if (this.f21519c) {
            if ("ERROR_SMART_DEVICE_NOT_APPLICABLE".equalsIgnoreCase(str)) {
                Toast.makeText(getActivity(), p.smart_router_client_cannot_block_pause_kasa_device, 0).show();
            } else {
                Toast.makeText(getActivity(), str, 0).show();
            }
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.a.c
    public void db(int i11) {
        SRClientItemViewModel sRClientItemViewModel = (SRClientItemViewModel) this.f12351v.getItem(i11);
        FragmentManager childFragmentManager = getChildFragmentManager();
        String str = SRClientInfoDialog.f12392c;
        SRClientInfoDialog sRClientInfoDialogPc = (SRClientInfoDialog) childFragmentManager.findFragmentByTag(str);
        if (sRClientInfoDialogPc == null) {
            sRClientInfoDialogPc = SRClientInfoDialog.Pc(sRClientItemViewModel, this.B);
        }
        try {
            sRClientInfoDialogPc.show(childFragmentManager, str);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // na.a.InterfaceC0617a
    public void j2(SRClientItemViewModel sRClientItemViewModel) {
        le(sRClientItemViewModel);
    }

    @Override // na.a.InterfaceC0617a
    public void l9(SRClientItemViewModel sRClientItemViewModel, int i11) {
        if (getPresenter() != null) {
            getPresenter().b1(sRClientItemViewModel, i11);
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.c
    public void o1(List<ma.a> list) {
        this.f12352w.a(list);
        if (this.f12348q.getDisplayedChild() == 1) {
            this.f12352w.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.page_tab_client_list) {
            je();
        } else if (id2 == i.page_tab_block_list) {
            de();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Ld();
        this.f21518b = layoutInflater.inflate(j.fragment_sr_client_list, viewGroup, false);
        ce();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getPresenter().Y0();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().A();
        getPresenter().F0();
    }
}
