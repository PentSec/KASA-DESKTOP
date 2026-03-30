package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartActionTaskAdapter;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TaskAutomationFragment extends BaseFragment implements SmartActionTaskAdapter.a, Toolbar.OnMenuItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionSetupViewModel f57132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartActionViewModel f57133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartActionTaskAdapter f57134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MenuItem f57135g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SmartActionDetailActivity f57136i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f57137k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TaskAutomationFragment.this.onBackPressed();
        }
    }

    class b implements Observer<List<com.tplink.iot.model.smart.b>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<com.tplink.iot.model.smart.b> list) {
            TaskAutomationFragment.this.f57134f.t(list != null ? TaskAutomationFragment.this.f57133e.O() : new ArrayList<>());
            TaskAutomationFragment.this.Yc();
        }
    }

    public interface c {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yc() {
        MenuItem menuItem = this.f57135g;
        if (menuItem != null) {
            menuItem.setEnabled(this.f57134f.q() != null);
        }
    }

    private void Zc() {
        this.f57133e.N();
    }

    private void gd() {
        this.f57133e.l0().observe(getViewLifecycleOwner(), new b());
    }

    private void initView() {
        ((TextView) this.f57131c.findViewById(R.id.toolbar_title)).setText(R.string.smart_action_add_tasks_choose_automation);
        Toolbar toolbar = (Toolbar) this.f57131c.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menu_done);
        MenuItem menuItemFindItem = toolbar.getMenu().findItem(R.id.action_done);
        this.f57135g = menuItemFindItem;
        if (menuItemFindItem != null) {
            menuItemFindItem.setTitle(R.string.common_next);
        }
        toolbar.setOnMenuItemClickListener(this);
        toolbar.setNavigationOnClickListener(new a());
        SmartActionTaskAdapter smartActionTaskAdapter = new SmartActionTaskAdapter(this.f57133e);
        this.f57134f = smartActionTaskAdapter;
        smartActionTaskAdapter.s(this);
        RecyclerView recyclerView = (RecyclerView) this.f57131c.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f57136i));
        recyclerView.setAdapter(this.f57134f);
        com.tplink.iot.Utils.extension.z.m(recyclerView);
        Yc();
    }

    @Override // com.tplink.iot.adapter.smart.SmartActionTaskAdapter.a
    public void F2(int i11) {
        Yc();
    }

    @Override // com.tplink.iot.adapter.smart.SmartActionTaskAdapter.a
    public void Ob(int i11) {
        this.f57132d.u1(this.f57133e.O().get(i11));
        c cVar = this.f57137k;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void cd(c cVar) {
        this.f57137k = cVar;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (getFragmentManager() == null) {
            return true;
        }
        getFragmentManager().popBackStackImmediate();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f57131c = layoutInflater.inflate(R.layout.fragment_smart_task_item_add_list_card_ui, viewGroup, false);
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f57136i = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        com.tplink.iot.view.quicksetup.base.j.P(this.f57136i, this.f57131c.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.f57132d = (ActionSetupViewModel) ViewModelProviders.of(this.f57136i).get(ActionSetupViewModel.class);
        this.f57133e = (SmartActionViewModel) ViewModelProviders.of(this.f57136i).get(SmartActionViewModel.class);
        initView();
        gd();
        Zc();
        return this.f57131c;
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_done) {
            return false;
        }
        int iP = this.f57134f.p();
        if (iP == -1) {
            return true;
        }
        this.f57132d.s1(this.f57133e.O().get(iP));
        c cVar = this.f57137k;
        if (cVar == null) {
            return true;
        }
        cVar.a();
        return true;
    }
}
