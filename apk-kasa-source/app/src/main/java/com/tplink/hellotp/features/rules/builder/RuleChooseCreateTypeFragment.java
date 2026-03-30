package com.tplink.hellotp.features.rules.builder;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeListView;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class RuleChooseCreateTypeFragment extends TPFragment implements yl.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f20250o = "RuleChooseCreateTypeFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private yl.b f20251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected vl.c f20252g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RuleTypeListView f20253i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RuleTypeListView.b f20254k = new a();

    class a implements RuleTypeListView.b {
        a() {
        }

        @Override // com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeListView.b
        public void a(RouterRuleType routerRuleType) {
            if (RuleChooseCreateTypeFragment.this.f20252g.f(routerRuleType)) {
                RuleChooseCreateTypeFragment ruleChooseCreateTypeFragment = RuleChooseCreateTypeFragment.this;
                ruleChooseCreateTypeFragment.f20252g.g(ruleChooseCreateTypeFragment.getActivity(), routerRuleType);
            } else if (RuleChooseCreateTypeFragment.this.f20251f != null) {
                RuleChooseCreateTypeFragment.this.f20251f.getBuilder().b(routerRuleType);
                RuleChooseCreateTypeFragment.this.f20251f.K();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleChooseCreateTypeFragment.this.f20251f.L();
        }
    }

    private void Ad() {
        ((Toolbar) this.f21518b.findViewById(i.tool_bar)).setNavigationOnClickListener(new b());
    }

    public static RuleChooseCreateTypeFragment yd() {
        Bundle bundle = new Bundle();
        RuleChooseCreateTypeFragment ruleChooseCreateTypeFragment = new RuleChooseCreateTypeFragment();
        ruleChooseCreateTypeFragment.setArguments(bundle);
        return ruleChooseCreateTypeFragment;
    }

    @Override // yl.a
    public int K() {
        return 0;
    }

    @Override // yl.a
    public String f() {
        return f20250o;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x7.i iVarU = x7.i.u();
        this.f20252g = new vl.c(iVarU.c(), iVarU.n().a());
        View viewInflate = layoutInflater.inflate(ud(), viewGroup, false);
        this.f21518b = viewInflate;
        this.f20253i = (RuleTypeListView) viewInflate.findViewById(i.rule_type_choose_list_view);
        Ad();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f20253i.setIRuleTypeList(this.f20254k);
    }

    protected int ud() {
        return j.fragment_rule_building_choose_create_type;
    }

    @Override // yl.a
    public void w3(yl.b bVar) {
        this.f20251f = bVar;
    }
}
