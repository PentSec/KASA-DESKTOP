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
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TaskShortcutFragment extends BaseFragment implements SmartActionTaskAdapter.a, Toolbar.OnMenuItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionSetupViewModel f57169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartActionViewModel f57170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartActionTaskAdapter f57171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MenuItem f57172g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SmartActionDetailActivity f57173i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f57174k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TaskShortcutFragment.this.onBackPressed();
        }
    }

    class b implements Observer<List<com.tplink.iot.model.smart.b>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<com.tplink.iot.model.smart.b> list) {
            TaskShortcutFragment.this.f57171f.t(list != null ? TaskShortcutFragment.this.f57170e.f0() : new ArrayList<>());
            TaskShortcutFragment.this.Yc();
        }
    }

    public interface c {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yc() {
        MenuItem menuItem = this.f57172g;
        if (menuItem != null) {
            menuItem.setEnabled(this.f57171f.q() != null);
        }
    }

    private void Zc() {
        int iP = this.f57171f.p();
        if (this.f57174k == null || iP == -1) {
            return;
        }
        SmartInfo smartInfoZ = this.f57169d.Z();
        List<SmartInfo> listF0 = this.f57170e.f0();
        SmartAction actionSetting = smartInfoZ.getActionSetting();
        if (actionSetting == null) {
            actionSetting = new SmartAction();
        }
        List<SmartReferAction> smarts = actionSetting.getSmarts();
        if (smarts == null) {
            smarts = new ArrayList<>();
        }
        SmartInfo smartInfo = listF0.get(iP);
        String id2 = smartInfo.getId();
        Iterator<SmartReferAction> it = smarts.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            if (id2.equals(it.next().getId())) {
                z11 = false;
            }
        }
        if (z11) {
            SmartReferAction smartReferAction = new SmartReferAction(id2, 2, this.f57169d.A0());
            smartReferAction.setAvatarUrl(smartInfo.getAvatarUrl());
            smartReferAction.setName(smartInfo.getName());
            smarts.add(0, smartReferAction);
        }
        actionSetting.setSmarts(smarts);
        if (actionSetting.getThings() != null && actionSetting.getThings().isEmpty()) {
            actionSetting.setThings(null);
        }
        if (actionSetting.getGroups() != null && actionSetting.getGroups().isEmpty()) {
            actionSetting.setGroups(null);
        }
        smartInfoZ.setActionSetting(actionSetting);
        this.f57169d.F1(true);
        this.f57169d.N1(smartInfoZ);
        this.f57174k.a();
    }

    private void cd() {
        this.f57170e.N();
    }

    private void initView() {
        ((TextView) this.f57168c.findViewById(R.id.toolbar_title)).setText(R.string.smart_action_add_tasks_choose_shortcut);
        Toolbar toolbar = (Toolbar) this.f57168c.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menu_done);
        this.f57172g = toolbar.getMenu().findItem(R.id.action_done);
        toolbar.setOnMenuItemClickListener(this);
        toolbar.setNavigationOnClickListener(new a());
        SmartActionTaskAdapter smartActionTaskAdapter = new SmartActionTaskAdapter(this.f57170e);
        this.f57171f = smartActionTaskAdapter;
        smartActionTaskAdapter.s(this);
        RecyclerView recyclerView = (RecyclerView) this.f57168c.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f57173i));
        recyclerView.setAdapter(this.f57171f);
        com.tplink.iot.Utils.extension.z.m(recyclerView);
        Yc();
    }

    private void jd() {
        this.f57170e.l0().observe(getViewLifecycleOwner(), new b());
    }

    @Override // com.tplink.iot.adapter.smart.SmartActionTaskAdapter.a
    public void F2(int i11) {
        Yc();
    }

    @Override // com.tplink.iot.adapter.smart.SmartActionTaskAdapter.a
    public void Ob(int i11) {
        if (this.f57174k != null) {
            this.f57169d.u1(this.f57170e.f0().get(i11));
            this.f57174k.b();
        }
    }

    public void gd(c cVar) {
        this.f57174k = cVar;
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
        this.f57168c = layoutInflater.inflate(R.layout.fragment_smart_task_item_add_list_card_ui, viewGroup, false);
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f57173i = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        com.tplink.iot.view.quicksetup.base.j.P(this.f57173i, this.f57168c.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.f57169d = (ActionSetupViewModel) ViewModelProviders.of(this.f57173i).get(ActionSetupViewModel.class);
        this.f57170e = (SmartActionViewModel) ViewModelProviders.of(this.f57173i).get(SmartActionViewModel.class);
        initView();
        jd();
        cd();
        return this.f57168c;
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_done) {
            return false;
        }
        Zc();
        return true;
    }
}
