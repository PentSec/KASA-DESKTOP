package com.tplink.hellotp.features.activitycenterold.setting.settinglist;

import aa.e;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.features.activitycenterold.setting.builder.SettingBuilderActivity;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.smarthome.model.PortraitManager;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SettingListActivity extends AbstractMvpActivity<b, com.tplink.hellotp.features.activitycenterold.setting.settinglist.a> implements b, ca.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RecyclerView f12047k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private vl.c f12048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private RouterRuleType f12049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SettingListAdapter f12050q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SimpleSectionedRecyclerViewAdapter f12051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CircularProgressView f12052s;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ca.b f12053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f12055c;

        a(ca.b bVar, int i11, ActionDialogFragment actionDialogFragment) {
            this.f12053a = bVar;
            this.f12054b = i11;
            this.f12055c = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SettingListActivity.this.getPresenter() != null) {
                SettingListActivity.this.getPresenter().h1(this.f12053a, this.f12054b);
            }
            this.f12055c.dismiss();
        }
    }

    private void uh() {
        this.f12047k.setLayoutManager(new LinearLayoutManager(this));
        SettingListAdapter settingListAdapter = new SettingListAdapter(new ArrayList(), this);
        this.f12050q = settingListAdapter;
        this.f12047k.setAdapter(settingListAdapter);
        this.f12052s = (CircularProgressView) findViewById(i.loading_progress_view);
        this.f12049p = RouterRuleType.NOTIFICATION_RULE;
        this.f12048o = new vl.c(this.f10589a.c(), this.f10589a.n().a());
    }

    private void vh(ca.b bVar, int i11) {
        if (bVar == null) {
            return;
        }
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", bVar.d());
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.notification_delete_message));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.setCancelable(true);
        actionDialogFragment.Lc(new a(bVar, i11, actionDialogFragment));
        actionDialogFragment.show(getSupportFragmentManager(), ActionDialogFragment.class.getSimpleName());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.b
    public void Gf() {
        CircularProgressView circularProgressView = this.f12052s;
        if (circularProgressView != null) {
            circularProgressView.setVisibility(8);
        }
    }

    @Override // ca.a
    public void Oa(ca.b bVar) {
        SettingBuilderActivity.Dh(this, RouterRuleType.NOTIFICATION_RULE, true, bVar.e());
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.b
    public void S7(int[] iArr) {
        String string;
        ArrayList arrayList = new ArrayList();
        SimpleSectionedRecyclerViewAdapter.c cVar = new SimpleSectionedRecyclerViewAdapter.c(iArr[0], getResources().getString(p.notification_setting_universal_notifications));
        if (td0.b.o(this)) {
            string = getString(p.notification_setting_detail) + "\n\n" + getString(p.notification_setting_device_notifications);
        } else {
            string = getString(p.notification_setting_device_notifications);
        }
        SimpleSectionedRecyclerViewAdapter.c cVar2 = new SimpleSectionedRecyclerViewAdapter.c(iArr[1], string);
        arrayList.add(cVar);
        arrayList.add(cVar2);
        if (this.f12051r == null) {
            this.f12051r = new BaseDeviceSectionedAdapter(this, j.view_notification_header, this.f12050q);
        }
        this.f12051r.r((SimpleSectionedRecyclerViewAdapter.c[]) arrayList.toArray(new SimpleSectionedRecyclerViewAdapter.c[arrayList.size()]));
        this.f12051r.notifyDataSetChanged();
        this.f12047k.setAdapter(this.f12051r);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.b
    public void Td(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.b
    public void X9(int i11) {
        if (this.f10593e) {
            this.f12050q.o(i11);
        }
    }

    @Override // ca.a
    public void h1(ca.b bVar, int i11) {
        vh(bVar, i11);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.b
    public void l7(ca.b bVar, int i11) {
        if (this.f10593e) {
            this.f12050q.v(i11, bVar);
        }
    }

    @Override // ca.a
    public void mc() {
        if (this.f12048o.f(this.f12049p)) {
            this.f12048o.g(this, this.f12049p);
        } else {
            SettingBuilderActivity.Ch(this, RouterRuleType.NOTIFICATION_RULE);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_notification_setting);
        this.f12047k = (RecyclerView) findViewById(i.notification_recycler_view);
        uh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        getPresenter().init();
    }

    @Override // ca.a
    public void p1(ca.b bVar, int i11, boolean z11) {
        if (getPresenter() != null) {
            getPresenter().p1(bVar, i11, z11);
        }
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.b
    public void setData(List<ca.b> list) {
        this.f12050q.u(list);
        this.f12050q.notifyDataSetChanged();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.settinglist.b
    public void showLoadingView() {
        CircularProgressView circularProgressView = this.f12052s;
        if (circularProgressView != null) {
            circularProgressView.setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.activitycenterold.setting.settinglist.a i1() {
        x7.i iVarU = x7.i.u();
        return new c((aa.b) iVarU.o().getSettings(), zd0.a.s(getApplicationContext()), new e(iVarU.c(), new DeviceImageResolver(PortraitManager.D(this), getResources(), this), this), td0.b.o(this), td0.b.n(this), this);
    }
}
