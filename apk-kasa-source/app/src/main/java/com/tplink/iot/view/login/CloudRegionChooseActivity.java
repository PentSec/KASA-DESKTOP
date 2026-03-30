package com.tplink.iot.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.tplink.iot.view.login.RegionListNewAdapter;
import com.tplink.iot.widget.skin.SkinCompatWordIndexView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.login.CloudRegionCode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CloudRegionChooseActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<pt.a> f55361a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f55362b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55363c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f55364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f55366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EditText f55367g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f55368i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SkinCompatWordIndexView f55369k;

    @BindView
    Toolbar mToolbar;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RegionListNewAdapter f55370o;

    class b implements SkinCompatWordIndexView.a {
        b() {
        }

        @Override // com.tplink.iot.widget.skin.SkinCompatWordIndexView.a
        public void a(String str) {
            int iQ = CloudRegionChooseActivity.this.f55370o.q(str);
            if (iQ >= 0) {
                ((LinearLayoutManager) CloudRegionChooseActivity.this.f55368i.getLayoutManager()).scrollToPositionWithOffset(iQ, 0);
            }
        }
    }

    class c implements RegionListNewAdapter.c {
        c() {
        }

        @Override // com.tplink.iot.view.login.RegionListNewAdapter.c
        public void a(String str, String str2) {
            CloudRegionChooseActivity.this.f55362b = str2;
            CloudRegionChooseActivity.this.f55370o.s(str);
            CloudRegionChooseActivity.this.qh(true);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CloudRegionChooseActivity.this.mh();
        }
    }

    class e implements TPMaterialDialogV3.d {
        e() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
        public void onClick(View view) {
            CloudRegionChooseActivity.this.finish();
        }
    }

    class f implements TPMaterialDialogV3.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
        public void onClick(View view) {
            CloudRegionChooseActivity.this.setResult(101);
            CloudRegionChooseActivity.this.finish();
        }
    }

    private void initView() {
        oh();
        if (this.f55364d) {
            this.mToolbar.setNavigationIcon(R.mipmap.close);
        }
        if (this.f55365e) {
            findViewById(R.id.tv_kasa_choose_region_tip).setVisibility(0);
        }
        this.f55368i = (RecyclerView) findViewById(R.id.region_lv);
        EditText editText = (EditText) findViewById(R.id.region_searchbar);
        this.f55367g = editText;
        editText.addTextChangedListener(new a());
        SkinCompatWordIndexView skinCompatWordIndexView = (SkinCompatWordIndexView) findViewById(R.id.region_wiv);
        this.f55369k = skinCompatWordIndexView;
        skinCompatWordIndexView.setOnTouchingLetterChangedListener(new b());
        if (ap.a.e(getApplicationContext())) {
            this.f55369k.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh(String str) {
        if (str.isEmpty()) {
            this.f55370o.r(this.f55361a, true);
            if (ap.a.e(getApplicationContext())) {
                this.f55369k.setVisibility(0);
            }
            findViewById(R.id.region_no_match).setVisibility(8);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f55361a.size(); i11++) {
            pt.a aVar = this.f55361a.get(i11);
            if (pt.a.e(aVar.b()).toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(aVar);
            }
        }
        this.f55370o.r(arrayList, false);
        if (ap.a.e(getApplicationContext())) {
            this.f55369k.setVisibility(8);
        }
        if (arrayList.isEmpty()) {
            findViewById(R.id.region_no_match).setVisibility(0);
        } else {
            findViewById(R.id.region_no_match).setVisibility(8);
        }
    }

    private void lh() {
        rh();
        if (this.f55361a.size() != 0) {
            RegionListNewAdapter regionListNewAdapter = new RegionListNewAdapter(this, new c());
            this.f55370o = regionListNewAdapter;
            regionListNewAdapter.r(this.f55361a, true);
            this.f55368i.setAdapter(this.f55370o);
            if (TextUtils.isEmpty(this.f55362b)) {
                return;
            }
            String strC = ap.a.c(this, this.f55362b);
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            this.f55370o.s(strC);
            ((LinearLayoutManager) this.f55368i.getLayoutManager()).scrollToPositionWithOffset(this.f55370o.p(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh() {
        wb0.a.g(this);
        Intent intent = new Intent();
        intent.putExtra("REGION_CODE", this.f55362b);
        setResult(-1, intent);
        finish();
    }

    private void nh() {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("REGION_CODE");
            this.f55363c = stringExtra;
            this.f55362b = stringExtra;
            this.f55364d = intent.getBooleanExtra("args_is_from_dashboard", false);
            if (intent.hasExtra("args_is_modify_region_code")) {
                this.f55365e = intent.getBooleanExtra("args_is_modify_region_code", false);
            }
        }
    }

    private void oh() {
        if (fl0.d.e().o()) {
            return;
        }
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
    }

    private void ph() {
        new TPMaterialDialogV3.Builder(this).i(getString(R.string.region_choose_log_out)).setCancelable(false).c(false).k(R.string.common_cancel, R.color.common_iot_light_black, null).n(R.string.common_logout, R.color.common_iot_main_blue, new f()).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh(boolean z11) {
        TextView textView = this.f55366f;
        if (textView == null) {
            return;
        }
        if (z11) {
            textView.setEnabled(true);
            this.f55366f.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        } else {
            textView.setEnabled(false);
            this.f55366f.setTextColor(getResources().getColor(R.color.common_iot_light_green));
        }
    }

    private void rh() {
        for (CloudRegionCode cloudRegionCode : CloudRegionCode.values()) {
            pt.a aVar = new pt.a(cloudRegionCode.getRegionCode(), getString(cloudRegionCode.getResId()), false);
            List<pt.a> list = this.f55361a;
            list.add(list.size(), aVar);
            String str = this.f55362b;
            if (str != null && str.equals(cloudRegionCode.getRegionCode())) {
                aVar.d(true);
                qh(true);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f55364d || this.f55365e) {
            ph();
        } else if (this.f55363c.equalsIgnoreCase(this.f55362b)) {
            super.onBackPressed();
        } else {
            new TPMaterialDialogV3.Builder(this).i(getString(R.string.high_speed_mode_quit_hint)).setCancelable(false).c(false).k(R.string.common_cancel, R.color.common_iot_light_black, null).n(R.string.common_leave, R.color.common_iot_main_blue, new e()).create().show();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_cloud_region_choose);
        ButterKnife.a(this);
        nh();
        initView();
        lh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_done, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_done);
        menuItemFindItem.setActionView(R.layout.login_region_menu_view);
        TextView textView = (TextView) menuItemFindItem.getActionView().findViewById(R.id.tv_login_region);
        this.f55366f = textView;
        textView.setText(R.string.common_done);
        this.f55366f.setOnClickListener(new d());
        RegionListNewAdapter regionListNewAdapter = this.f55370o;
        qh(regionListNewAdapter != null && regionListNewAdapter.p() >= 0);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        wb0.a.g(this);
        onBackPressed();
        return true;
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            CloudRegionChooseActivity.this.kh(charSequence.toString());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
