package com.tplink.hellotp.features.rules.builder.edit;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.router.iotrouter.xml.Rule;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RuleEditActivity extends AbstractMvpActivity<wl.b, wl.a> implements wl.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f20286s = "RuleEditActivity";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f20287v = RuleEditActivity.class.getSimpleName() + "_DELETE_DIALOG";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rule f20288k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Long f20289o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ButtonWithProgressView f20290p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AlertStyleDialogFragment f20291q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f20292r = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditActivity.this.finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditActivity.this.zh();
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (RuleEditActivity.this.getPresenter() != null) {
                RuleEditActivity.this.f20290p.c();
                RuleEditActivity.this.getPresenter().p5(RuleEditActivity.this.f20289o);
            }
            dialogInterface.dismiss();
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    public static void Ah(Activity activity, Long l11) {
        Intent intent = new Intent(activity, (Class<?>) RuleEditActivity.class);
        intent.putExtra("EXTRA_RULE_ID", l11);
        activity.startActivity(intent);
    }

    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).commit();
        }
    }

    private void xh() {
        if (getIntent() != null) {
            this.f20289o = Long.valueOf(getIntent().getLongExtra("EXTRA_RULE_ID", 0L));
            this.f20288k = ((com.tplink.hellotp.features.rules.a) x7.i.u().m().b()).g(this.f20289o);
        }
    }

    private void yh() {
        AbstractRuleEditFragment abstractRuleEditFragmentA = wl.c.a(this.f20288k);
        if (abstractRuleEditFragmentA == null) {
            return;
        }
        L2(abstractRuleEditFragmentA, AbstractRuleEditFragment.f20313o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh() {
        if (this.f20291q == null) {
            AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(this);
            builderLc.setPositiveButton(p.button_delete, new c());
            builderLc.setNegativeButton(p.button_cancel_uppercase, new d());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.alert_delete_smart_action_title), "", builderLc);
            this.f20291q = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (this.f20291q.isVisible()) {
            return;
        }
        this.f20291q.sd(this, f20287v);
    }

    @Override // wl.b
    public void h(IOTResponse iOTResponse) {
        if (TextUtils.isEmpty(iOTResponse.getMsg())) {
            Toast.makeText(this, getResources().getString(p.network_error), 0).show();
        } else {
            Toast.makeText(this, getResources().getString(p.network_error) + SSLClient.WHITE_SPACE + iOTResponse.getMsg(), 0).show();
        }
        this.f20290p.a();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xh();
        setContentView(j.activity_rule_edit);
        ((Toolbar) findViewById(i.toolbar)).setNavigationOnClickListener(new a());
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) findViewById(i.rule_delete_button);
        this.f20290p = buttonWithProgressView;
        buttonWithProgressView.setOnClickListener(this.f20292r);
        yh();
        if (getPresenter() != null) {
            getPresenter().T3(this.f20289o);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        getPresenter().P4(this.f20289o);
    }

    @Override // wl.b
    public void v1() {
        this.f20290p.a();
        finish();
    }

    @Override // wl.b
    public void v2(Rule rule) {
        try {
            AbstractRuleEditFragment abstractRuleEditFragment = (AbstractRuleEditFragment) getSupportFragmentManager().findFragmentById(i.content);
            if (abstractRuleEditFragment == null) {
                r.g(f20286s, "Could not find fragment instance");
            } else {
                abstractRuleEditFragment.v2(rule);
            }
        } catch (ClassCastException e11) {
            r.b(f20286s, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: wh, reason: merged with bridge method [inline-methods] */
    public wl.a i1() {
        return new wl.d(x7.i.u().m().b(), zd0.a.s(getApplicationContext()));
    }
}
