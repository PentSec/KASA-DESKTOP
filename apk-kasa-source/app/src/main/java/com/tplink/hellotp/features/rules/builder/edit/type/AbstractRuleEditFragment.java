package com.tplink.hellotp.features.rules.builder.edit.type;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.builder.RuleBuilderActivity;
import com.tplink.hellotp.features.rules.d;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.SettingRowView;
import com.tplinkra.router.iotrouter.xml.Rule;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRuleEditFragment extends TPFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f20313o = "AbstractRuleEditFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Rule f20314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected SettingRowView f20315g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected d f20316i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f20317k = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleBuilderActivity.Eh(AbstractRuleEditFragment.this.getActivity(), AbstractRuleEditFragment.this.f20314f.getCloudRuleId());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(td(), viewGroup, false);
        this.f20316i = i.u().m().a();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        SettingRowView settingRowView = (SettingRowView) view.findViewById(u7.i.rule_name);
        this.f20315g = settingRowView;
        settingRowView.setRowLabel(getResources().getString(p.smart_action_label_name));
        this.f20315g.setOnClickListener(this.f20317k);
    }

    protected abstract int td();

    public void v2(Rule rule) {
        this.f20314f = rule;
        if (rule != null) {
            this.f20315g.setRowSubText(rule.getRuleName());
        }
    }
}
