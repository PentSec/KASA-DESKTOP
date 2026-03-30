package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TaskAutomationEnableFragment extends BaseFragment implements Toolbar.OnMenuItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioGroup f57127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartActionDetailActivity f57128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ActionSetupViewModel f57129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f57130g;

    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vc(View view) {
        onBackPressed();
    }

    private void initView() {
        ((TextView) this.f57126c.findViewById(R.id.toolbar_title)).setText(this.f57129f.Y().getName());
        Toolbar toolbar = (Toolbar) this.f57126c.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menu_done);
        toolbar.setOnMenuItemClickListener(this);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57596a.Vc(view);
            }
        });
        this.f57127d = (RadioGroup) this.f57126c.findViewById(R.id.rg_enable_radio);
        if (this.f57129f.Y() == null || this.f57129f.X() == null) {
            return;
        }
        this.f57127d.check(this.f57129f.X().booleanValue() ? R.id.enable_rb : R.id.disable_rb);
    }

    public void Wc(a aVar) {
        this.f57130g = aVar;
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
        this.f57126c = layoutInflater.inflate(R.layout.fragment_smart_enable_automation_card_ui, viewGroup, false);
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f57128e = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        com.tplink.iot.view.quicksetup.base.j.P(this.f57128e, this.f57126c.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.f57129f = (ActionSetupViewModel) ViewModelProviders.of(this.f57128e).get(ActionSetupViewModel.class);
        initView();
        return this.f57126c;
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_done && this.f57130g != null) {
            SmartInfo smartInfoZ = this.f57129f.Z();
            SmartAction actionSetting = smartInfoZ.getActionSetting();
            if (actionSetting == null) {
                actionSetting = new SmartAction();
            }
            List<SmartReferAction> smarts = actionSetting.getSmarts();
            if (smarts == null) {
                smarts = new ArrayList<>();
            }
            String id2 = this.f57129f.Y().getId();
            boolean z11 = true;
            for (SmartReferAction smartReferAction : smarts) {
                if (id2.equals(smartReferAction.getId())) {
                    smartReferAction.setAction(this.f57127d.getCheckedRadioButtonId() == R.id.enable_rb ? 1 : 0);
                    z11 = false;
                }
            }
            if (z11) {
                SmartReferAction smartReferAction2 = new SmartReferAction(id2, this.f57127d.getCheckedRadioButtonId() != R.id.enable_rb ? 0 : 1, this.f57129f.A0());
                smartReferAction2.setAvatarUrl(this.f57129f.Y().getAvatarUrl());
                smartReferAction2.setName(this.f57129f.Y().getName());
                smarts.add(0, smartReferAction2);
            }
            actionSetting.setSmarts(smarts);
            if (actionSetting.getThings() != null && actionSetting.getThings().isEmpty()) {
                actionSetting.setThings(null);
            }
            if (actionSetting.getGroups() != null && actionSetting.getGroups().isEmpty()) {
                actionSetting.setGroups(null);
            }
            smartInfoZ.setActionSetting(actionSetting);
            this.f57129f.N1(smartInfoZ);
            this.f57130g.a();
        }
        return false;
    }
}
