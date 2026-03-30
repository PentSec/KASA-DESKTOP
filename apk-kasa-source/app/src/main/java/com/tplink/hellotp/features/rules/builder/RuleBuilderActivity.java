package com.tplink.hellotp.features.rules.builder;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.router.iotrouter.xml.Rule;
import java.util.ArrayList;
import u7.j;
import u7.p;
import vl.e;
import vl.f;
import vl.g;
import x7.i;
import yl.d;

/* JADX INFO: loaded from: classes3.dex */
public class RuleBuilderActivity extends AbstractMvpActivity<f, e> implements d.a, f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20245q = "RuleBuilderActivity";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f20246r = RuleBuilderActivity.class.getSimpleName() + "_TAG_SAVE_ERROR_DIALOG";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private vl.d f20247k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private yl.d f20248o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f20249p = false;

    private void Ah(boolean z11) {
        yl.a aVarWh = wh();
        if (aVarWh != null) {
            try {
                View viewFindViewById = findViewById(aVarWh.K());
                if (viewFindViewById != null && (viewFindViewById instanceof ButtonWithProgressView)) {
                    ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) viewFindViewById;
                    if (z11) {
                        buttonWithProgressView.c();
                    } else {
                        buttonWithProgressView.a();
                    }
                }
            } catch (ClassCastException e11) {
                r.b(f20245q, Log.getStackTraceString(e11));
            }
        }
    }

    private void Bh() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.alert_save_smart_action_error_title), getString(p.alert_save_smart_action_error_message), AlertStyleDialogFragment.Tc(this));
        alertStyleDialogFragmentGd.setCancelable(false);
        if (!this.f10593e || alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(this, f20246r);
    }

    public static void Ch(Activity activity) {
        Dh(activity, null);
    }

    public static void Dh(Activity activity, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) RuleBuilderActivity.class);
        if (routerRuleType != null) {
            intent.putExtra("EXTRA_KEY_ROUTER_RULE_TYPE", routerRuleType.getValue());
        }
        activity.startActivity(intent);
    }

    public static void Eh(Activity activity, Long l11) {
        Intent intent = new Intent(activity, (Class<?>) RuleBuilderActivity.class);
        if (l11 != null) {
            intent.putExtra("EXTRA_RULE_FOR_EDIT", l11);
        }
        activity.startActivity(intent);
    }

    private String uh() {
        return getIntent() != null ? getIntent().getStringExtra("EXTRA_KEY_ROUTER_RULE_TYPE") : "";
    }

    @Nullable
    private Rule vh() {
        if (getIntent() == null) {
            return null;
        }
        return ((com.tplink.hellotp.features.rules.a) i.u().m().b()).g(Long.valueOf(getIntent().getLongExtra("EXTRA_RULE_FOR_EDIT", 0L)));
    }

    @Nullable
    private yl.a wh() {
        try {
            return (yl.a) getSupportFragmentManager().findFragmentById(u7.i.content);
        } catch (ClassCastException e11) {
            r.b(f20245q, Log.getStackTraceString(e11));
            return null;
        }
    }

    private void xh() {
        Fragment fragment;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Pair<Fragment, String> pairI = this.f20248o.i(0);
        if (pairI == null || (fragment = pairI.first) == null) {
            return;
        }
        String str = pairI.second;
        fragmentTransactionBeginTransaction.add(u7.i.content, fragment, str).addToBackStack(str).commit();
    }

    private void yh(Rule rule) {
        this.f20247k.c(rule);
        ArrayList arrayList = new ArrayList();
        arrayList.add(SetNameFragment.f20264g);
        this.f20248o.c(arrayList);
    }

    private void zh() {
        if (this.f20248o.g()) {
            finish();
        }
    }

    @Override // vl.f
    public void O9(String str, int i11) {
        g.a(str, i11);
        finish();
    }

    @Override // yl.d.a
    public void T1() {
        zh();
    }

    @Override // vl.f
    public void b(String str) {
        Bh();
        Ah(false);
    }

    @Override // yl.d.a
    public void j() {
        if (this.f20248o.h()) {
            Ah(true);
            if (this.f20249p) {
                getPresenter().X3(this.f20247k);
            } else {
                getPresenter().P7(this.f20247k);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        pn.b.u().v(new pn.c(i11, i12, intent));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        zh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f20247k = new vl.d();
        Rule ruleVh = vh();
        this.f20249p = ruleVh != null;
        this.f20248o = new yl.d(this.f20247k, this, u7.i.content, getSupportFragmentManager(), this.f20249p);
        if (this.f20249p) {
            yh(ruleVh);
        } else {
            this.f20248o.b(uh());
        }
        xh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e i1() {
        return new a(i.u().m().b(), zd0.a.s(getApplicationContext()));
    }

    @Override // vl.f
    public void u() {
        finish();
    }

    @Override // vl.f
    public void z() {
        Bh();
        Ah(false);
    }
}
