package com.tplink.iot.view.familymanager;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.viewmodel.familymanager.FamilyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;

/* JADX INFO: loaded from: classes5.dex */
public class EditFamilyNameActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MenuItem f49959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f49960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f49961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FamilyViewModel f49962d;

    @BindView
    DrawableEditText mHomeNameEditText;

    class a implements Observer<FamilyBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyBean familyBean) {
            EditFamilyNameActivity.this.jh(familyBean);
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            EditFamilyNameActivity.this.finish();
        }
    }

    private boolean fh(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.f49960b)) ? false : true;
    }

    private void gh() {
        wb0.a.g(this);
        if (fh(this.mHomeNameEditText.getText().toString())) {
            ih();
        } else {
            finish();
        }
    }

    private void hh() {
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        if (familyDataManager.isHomeNameAlreadyExist(this.f49961c.toString())) {
            f0.C(this, getString(R.string.same_name_home_exist));
        } else if (familyDataManager.getCurFamily() != null) {
            this.f49962d.K(familyDataManager.getCurFamily().getFamilyId(), this.f49961c.toString(), false);
        }
    }

    private void ih() {
        new TPMaterialDialogV2.Builder(this).i(R.string.discard_changes_tip, R.color.common_tplink_light_gray).o(R.string.common_discard, R.color.common_iot_main_blue, new b()).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).setCancelable(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh(FamilyBean familyBean) {
        f0.j();
        if (familyBean != null) {
            finish();
        } else {
            f0.A(this, R.string.operation_failed_try_again);
        }
    }

    private void subscribeToViewModel() {
        this.f49962d.H().observe(this, new a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z11 = true;
        if (this.f49961c.toString().getBytes().length > 64) {
            editable.delete(this.f49961c.length() - 1, this.f49961c.length());
            this.mHomeNameEditText.setText(editable);
            this.mHomeNameEditText.setSelection(editable.length());
        }
        if (this.f49959a != null) {
            if (TextUtils.isEmpty(editable.toString()) || (!TextUtils.isEmpty(this.f49960b) && this.f49960b.equals(editable.toString()))) {
                z11 = false;
            }
            this.f49959a.setEnabled(z11);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.edit_home_name_activity);
        ButterKnife.a(this);
        setToolbarTitle(R.string.edit_home_name);
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        if (familyDataManager.getCurFamily() == null || familyDataManager.getFamilyList() == null) {
            finish();
            return;
        }
        this.mHomeNameEditText.m();
        this.mHomeNameEditText.f(this);
        String familyName = familyDataManager.getCurFamily().getFamilyName();
        this.f49960b = familyName;
        if (TextUtils.isEmpty(familyName)) {
            return;
        }
        q.q(this.mHomeNameEditText, this.f49960b);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f49959a = menu.findItem(R.id.common_save);
        this.f49959a.setEnabled(this.mHomeNameEditText != null && ((TextUtils.isEmpty(this.f49960b) && !TextUtils.isEmpty(this.mHomeNameEditText.getText())) || !TextUtils.equals(this.f49960b, this.mHomeNameEditText.getText().toString())));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.common_save) {
            f0.w(this);
            hh();
        } else if (itemId == 16908332) {
            gh();
            return false;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f49962d = (FamilyViewModel) ViewModelProviders.of(this).get(FamilyViewModel.class);
        subscribeToViewModel();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f49961c = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
