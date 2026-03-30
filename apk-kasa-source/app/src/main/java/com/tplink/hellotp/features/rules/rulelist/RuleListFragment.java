package com.tplink.hellotp.features.rules.rulelist;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RuleBuilderActivity;
import com.tplink.hellotp.features.rules.rulelist.RuleListAdapter;
import com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView;
import com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeListView;
import com.tplink.hellotp.ui.dialog.appstyle.AppStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.k;
import u7.p;
import vl.g;

/* JADX INFO: loaded from: classes3.dex */
public class RuleListFragment extends AbstractMvpFragment<bm.b, bm.a> implements bm.b, cm.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f20464x = "RuleListFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RuleTypeListView f20465i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f20466k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private vl.c f20467o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private RecyclerView f20468p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RuleListAdapter f20469q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f20470r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20471s = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Comparator<cm.b> f20472v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RuleTypeListView.b f20473w = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleListFragment.this.Sd();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleListFragment.this.Od();
        }
    }

    class c implements Comparator<cm.b> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(cm.b bVar, cm.b bVar2) {
            if (bVar == null) {
                return -1;
            }
            return bVar.g().compareToIgnoreCase(bVar2.g());
        }
    }

    class d implements RuleTypeListView.b {
        d() {
        }

        @Override // com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeListView.b
        public void a(RouterRuleType routerRuleType) {
            if (RuleListFragment.this.f20467o.f(routerRuleType)) {
                RuleListFragment.this.f20467o.g(RuleListFragment.this.getActivity(), routerRuleType);
            } else if (RuleListFragment.this.getActivity() != null) {
                RuleBuilderActivity.Dh(RuleListFragment.this.getActivity(), routerRuleType);
            }
        }
    }

    class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cm.b f20478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f20479b;

        e(cm.b bVar, ActionDialogFragment actionDialogFragment) {
            this.f20478a = bVar;
            this.f20479b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RuleListFragment.this.getPresenter() != null) {
                RuleListFragment.this.getPresenter().Y(this.f20478a);
                this.f20479b.dismiss();
            }
        }
    }

    private boolean Gd() {
        Iterator<DeviceContext> it = this.f21517a.c().getSavedDevices().iterator();
        while (it.hasNext()) {
            if ("IOT.ROUTER".equalsIgnoreCase(it.next().getDeviceType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od() {
        if (getActivity() == null) {
            return;
        }
        AddNewDeviceActivity.INSTANCE.b(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd() {
        WebViewerActivity.qh(getActivity(), "https://www.tp-link.com/us/products/details/SR20.html");
    }

    private void Wd() {
        if (this.f20469q.m() != null && this.f20469q.m().size() > 49) {
            re();
        } else {
            if (getActivity() == null) {
                return;
            }
            RuleBuilderActivity.Ch(getActivity());
        }
    }

    private boolean ce(RecyclerView.ViewHolder viewHolder, Long l11, int i11) {
        boolean z11 = (viewHolder != null ? viewHolder.getAdapterPosition() : -1) == i11;
        RuleListAdapter.a aVar = (RuleListAdapter.a) viewHolder;
        return z11 && (l11 != null && l11.equals(aVar != null ? Long.valueOf(aVar.l()) : null));
    }

    public static RuleListFragment de() {
        Bundle bundle = new Bundle();
        RuleListFragment ruleListFragment = new RuleListFragment();
        ruleListFragment.setArguments(bundle);
        return ruleListFragment;
    }

    private void fe() {
        zd0.a aVarT = zd0.a.t(this.f21517a);
        if (!Gd() || !aVarT.c0()) {
            ne();
        } else {
            this.f20470r.setVisibility(8);
            ve();
        }
    }

    private void je() {
        this.f20465i.setIRuleTypeList(this.f20473w);
        Toolbar toolbar = (Toolbar) this.f21518b.findViewById(i.tool_bar);
        if (getActivity() != null) {
            ((AppCompatActivity) getActivity()).setSupportActionBar(toolbar);
            ActionBar supportActionBar = ((AppCompatActivity) getActivity()).getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setTitle(p.smart_action_title_text_plural);
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
        }
        RuleListAdapter ruleListAdapter = new RuleListAdapter(new ArrayList(), this);
        this.f20469q = ruleListAdapter;
        this.f20468p.setAdapter(ruleListAdapter);
        this.f20468p.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f21518b.findViewById(i.learn_more_button).setOnClickListener(new a());
        this.f21518b.findViewById(i.add_smart_router_text).setOnClickListener(new b());
    }

    private void le(cm.b bVar) {
        if (bVar == null) {
            return;
        }
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", bVar.g());
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.smart_action_delete_alert_content));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.setCancelable(true);
        actionDialogFragment.Lc(new e(bVar, actionDialogFragment));
        actionDialogFragment.show(getChildFragmentManager(), ActionDialogFragment.class.getSimpleName());
    }

    private void me() {
        if (this.f20470r.getVisibility() != 0) {
            setHasOptionsMenu(true);
            this.f21518b.findViewById(i.rule_empty_view).setVisibility(0);
            this.f20468p.setVisibility(8);
        }
    }

    private void ne() {
        setHasOptionsMenu(false);
        this.f20470r.setVisibility(0);
        this.f21518b.findViewById(i.rule_empty_view).setVisibility(8);
        this.f20468p.setVisibility(8);
    }

    private void pe() {
        if (this.f20470r.getVisibility() != 0) {
            setHasOptionsMenu(true);
            this.f21518b.findViewById(i.rule_empty_view).setVisibility(8);
            this.f20468p.setVisibility(0);
            this.f20470r.setVisibility(8);
        }
    }

    private void re() {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        Resources resources = getActivity().getResources();
        AppStyleDialogFragment.Tc(new com.tplink.hellotp.ui.dialog.appstyle.a().c(resources.getString(p.smart_action_too_many_actions_alert_title)).h(resources.getString(p.smart_action_too_many_actions_alert_content)).e(h.icon_too_many_actions).f(j.dialog_app_style_larger_image).a()).kd((AppCompatActivity) getActivity());
    }

    private void ve() {
        RuleListAdapter ruleListAdapter;
        if (getPresenter() == null || (ruleListAdapter = this.f20469q) == null || ruleListAdapter.m() == null) {
            return;
        }
        getPresenter().f6(this.f20469q.m(), false);
    }

    @Override // cm.d
    public void E4(cm.b bVar, View view, boolean z11) {
        if (getPresenter() != null) {
            getPresenter().I6(bVar, z11, this.f20468p.getChildViewHolder(view).getAdapterPosition());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public bm.a td() {
        return new bm.c(zd0.a.t(this.f21517a), (com.tplink.hellotp.features.rules.a) this.f21517a.m().b());
    }

    @Override // cm.d
    public void Y(cm.b bVar) {
        if (this.f21519c) {
            le(bVar);
        }
    }

    @Override // bm.b
    public void b(String str) {
        if (this.f21519c) {
            Toast.makeText(getActivity(), str, 0).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        if (this.f20471s) {
            return;
        }
        menuInflater.inflate(k.menu_rules, menu);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x7.i iVarU = x7.i.u();
        this.f20467o = new vl.c(iVarU.c(), iVarU.n().a());
        View viewInflate = layoutInflater.inflate(j.fragment_rules_list, viewGroup, false);
        this.f21518b = viewInflate;
        this.f20465i = (RuleTypeListView) viewInflate.findViewById(i.rule_type_choose_list_view);
        this.f20468p = (RecyclerView) this.f21518b.findViewById(i.rule_list);
        this.f20470r = this.f21518b.findViewById(i.no_sr20_view);
        je();
        setHasOptionsMenu(true);
        this.f20466k = new g(getActivity());
        return this.f21518b;
    }

    public void onEventMainThread(g.c cVar) {
        if (this.f21519c) {
            this.f20466k.d(cVar.f91646a, cVar.f91647b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332 && getActivity() != null) {
            getActivity().finish();
        }
        if (itemId != i.action_add_smart_action) {
            return super.onOptionsItemSelected(menuItem);
        }
        Wd();
        return true;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        fe();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().p(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }

    @Override // bm.b
    public void setData(List<cm.b> list) {
        if (this.f21519c) {
            if (list.isEmpty()) {
                me();
                this.f20471s = true;
            } else {
                pe();
                Collections.sort(list, this.f20472v);
                this.f20469q.q(list);
                this.f20469q.notifyDataSetChanged();
                this.f20471s = false;
            }
            if (getActivity() != null) {
                getActivity().invalidateOptionsMenu();
            }
        }
    }

    @Override // bm.b
    public void vb(long j11, int i11, boolean z11) {
        if (this.f21519c) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f20468p.findViewHolderForAdapterPosition(i11);
            try {
                if (ce(viewHolderFindViewHolderForAdapterPosition, Long.valueOf(j11), i11)) {
                    ((AbstractRuleItemView) viewHolderFindViewHolderForAdapterPosition.itemView).d(z11);
                }
            } catch (ClassCastException e11) {
                r.b(f20464x, Log.getStackTraceString(e11));
            }
        }
    }

    public void onEventMainThread(g.b bVar) {
        if (this.f21519c) {
            this.f20466k.c();
        }
    }
}
