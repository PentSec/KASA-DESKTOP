package com.tplink.hellotp.features.smartactions.manage.create;

import android.os.Bundle;
import com.tplink.hellotp.features.rules.builder.RuleChooseCreateTypeFragment;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartActionsChooseCreateTypeFragment extends RuleChooseCreateTypeFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f21124p = "SmartActionsChooseCreateTypeFragment";

    public static SmartActionsChooseCreateTypeFragment Cd() {
        Bundle bundle = new Bundle();
        SmartActionsChooseCreateTypeFragment smartActionsChooseCreateTypeFragment = new SmartActionsChooseCreateTypeFragment();
        smartActionsChooseCreateTypeFragment.setArguments(bundle);
        return smartActionsChooseCreateTypeFragment;
    }

    @Override // com.tplink.hellotp.features.rules.builder.RuleChooseCreateTypeFragment, yl.a
    public String f() {
        return f21124p;
    }

    @Override // com.tplink.hellotp.features.rules.builder.RuleChooseCreateTypeFragment
    protected int ud() {
        return j.fragment_smart_actions_rule_building_choose_create_type;
    }
}
