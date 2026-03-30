package com.tplink.iot.view.account;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.viewmodel.account.AccountChangeNameViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class AccountChangeNameActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f49321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f49322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuItem f49323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f49324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccountChangeNameViewModel f49325e = null;

    class a implements Observer<String> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String str) {
            AccountChangeNameActivity.this.f49324d = str;
            AccountChangeNameActivity.this.f49322b.setText(str);
            Selection.setSelection(AccountChangeNameActivity.this.f49322b.getText(), AccountChangeNameActivity.this.f49322b.getText().length());
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            AccountChangeNameActivity.this.kh(num);
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AccountChangeNameActivity.this.finish();
        }
    }

    private void hh() {
        wb0.a.g(this);
        this.f49325e.r(this.f49322b.getText().toString());
    }

    private boolean ih(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.f49324d)) ? false : true;
    }

    private void jh() {
        if (ih(this.f49322b.getText().toString())) {
            lh();
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == -1) {
                f0.w(this);
                return;
            }
            if (iIntValue == 0) {
                f0.j();
                finish();
            } else {
                if (iIntValue != 1) {
                    return;
                }
                f0.j();
                f0.C(this, getString(R.string.account_login_common_failed_tip));
            }
        }
    }

    private void lh() {
        new TPMaterialDialogV2.Builder(this).i(R.string.discard_changes_tip, R.color.common_tplink_light_gray).o(R.string.common_discard, R.color.common_iot_main_blue, new c()).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).setCancelable(false).create().show();
    }

    private boolean mh(CharSequence charSequence) {
        return (TextUtils.isEmpty(charSequence) || charSequence.equals(this.f49324d)) ? false : true;
    }

    private void subscribeToViewModel() {
        this.f49325e.s().observe(this, new a());
        this.f49325e.t().observe(this, new b());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        MenuItem menuItem = this.f49323c;
        if (menuItem != null) {
            menuItem.setEnabled(mh(editable.toString()));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_account_change_name);
        this.f49325e = (AccountChangeNameViewModel) ViewModelProviders.of(this).get(AccountChangeNameViewModel.class);
        setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
        setToolbarTitle(R.string.common_name);
        setNavigationIcon(R.mipmap.close);
        this.f49321a = (LinearLayout) findViewById(R.id.activity_account_change_name_container);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_nickname_panel_et);
        this.f49322b = drawableEditText;
        drawableEditText.f(this);
        this.f49322b.m();
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        subscribeToViewModel();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_done, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_done);
        this.f49323c = menuItemFindItem;
        menuItemFindItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            jh();
            return false;
        }
        if (itemId == R.id.common_done) {
            hh();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
