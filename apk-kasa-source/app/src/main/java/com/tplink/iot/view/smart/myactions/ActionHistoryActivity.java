package com.tplink.iot.view.smart.myactions;

import a7.e;
import a7.g;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.smart.SmartLogViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import sp.l;
import x6.f;

/* JADX INFO: loaded from: classes5.dex */
public class ActionHistoryActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f57659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPSmartRefreshLayout f57660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<SmartLog> f57661c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f57662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartLogViewModel f57663e;

    class a implements g {
        a() {
        }

        @Override // a7.g
        public void c(@NonNull f fVar) {
            ActionHistoryActivity.this.f57663e.w(ActionHistoryActivity.this.f57663e.y());
        }
    }

    class b implements e {
        b() {
        }

        @Override // a7.e
        public void n(@NonNull f fVar) {
            ActionHistoryActivity.this.f57663e.t(ActionHistoryActivity.this.f57663e.v());
        }
    }

    private void X() {
        this.f57662d.i(this.f57661c);
        this.f57659a.setVisibility(this.f57661c.isEmpty() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih(View view) {
        f0.w(this);
        this.f57663e.q();
    }

    private void initView() {
        this.f57659a = (TextView) findViewById(R.id.tv_empty_history);
        this.f57662d = new l(this);
        ((ExpandableListView) findViewById(R.id.rv_history_list)).setAdapter(this.f57662d);
        TPSmartRefreshLayout tPSmartRefreshLayout = (TPSmartRefreshLayout) findViewById(R.id.logs_refresh_layout);
        this.f57660b = tPSmartRefreshLayout;
        tPSmartRefreshLayout.R(new SmartRefreshHeader(this));
        this.f57660b.P(new SmartRefreshFooter(this));
        this.f57660b.H(true);
        this.f57660b.F(true);
        this.f57660b.G(false);
        this.f57660b.O(new a());
        this.f57660b.M(new b());
        this.f57661c = this.f57663e.u();
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(List list) {
        this.f57660b.r();
        this.f57660b.m();
        this.f57661c = list;
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Boolean bool) {
        f0.j();
        if (bool == null || !bool.booleanValue()) {
            f0.A(this, R.string.operation_failed_try_again);
        } else {
            this.f57663e.C(null);
            mh();
        }
    }

    public static void lh(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ActionHistoryActivity.class));
    }

    private void nh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.smart_history_clear)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_clear, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: cy.c
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f74072a.ih(view);
            }
        }).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void oh() {
        this.f57663e.s().observe(this, new Observer() { // from class: cy.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74070a.jh((List) obj);
            }
        });
        this.f57663e.r().observe(this, new Observer() { // from class: cy.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74071a.kh((Boolean) obj);
            }
        });
    }

    public void mh() {
        TPSmartRefreshLayout tPSmartRefreshLayout = this.f57660b;
        if (tPSmartRefreshLayout != null) {
            tPSmartRefreshLayout.j();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_smart_history_card_ui);
        setToolbarTitle(R.string.smart_history);
        j.l0(this, R.color.kasa_common_background);
        this.f57663e = (SmartLogViewModel) ViewModelProviders.of(this).get(SmartLogViewModel.class);
        initView();
        oh();
        SmartLogViewModel smartLogViewModel = this.f57663e;
        smartLogViewModel.w(smartLogViewModel.y());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_delete, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_delete) {
            nh();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
