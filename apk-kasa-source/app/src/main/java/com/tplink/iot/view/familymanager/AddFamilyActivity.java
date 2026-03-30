package com.tplink.iot.view.familymanager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.tplink.iot.viewmodel.familymanager.FamilyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;

/* JADX INFO: loaded from: classes5.dex */
public class AddFamilyActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f49937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FamilyViewModel f49938b;

    @BindView
    TPRefreshableButton2 mAddHomeBtn;

    @BindView
    DrawableEditText mAddHomeEditText;

    class a implements Observer<FamilyBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyBean familyBean) {
            AddFamilyActivity.this.ih(familyBean);
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            AddFamilyActivity.this.mAddHomeBtn.h();
            f0.j();
            if (num.intValue() == 15008) {
                AddFamilyActivity.this.jh();
            }
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AddFamilyActivity.this.gotoActivity(AddRoomActivity.class);
            AddFamilyActivity.this.finish();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AddFamilyActivity.this.hh();
            AddFamilyActivity.this.finish();
        }
    }

    class e implements TPMaterialDialogV2.d {
        e() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AddFamilyActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        Intent intent = new Intent(this, (Class<?>) FamilyDetailActivity.class);
        intent.putExtra("args_key_need_add_home", false);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih(FamilyBean familyBean) {
        this.mAddHomeBtn.h();
        f0.j();
        if (familyBean != null) {
            new TPMaterialDialogV2.Builder(this).t(getString(R.string.add_home_confirm_dialog_title)).j(getString(R.string.add_home_confirm_dialog_text)).l(R.string.common_later, R.color.common_iot_light_black, new d()).o(R.string.add_rooms, R.color.common_iot_main_blue, new c()).g(8, 8).setCancelable(false).c(false).create().show();
        } else {
            f0.C(this, "Failed add a home.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.family_num_out_of_range, 8)).o(R.string.action_got_it, R.color.common_iot_main_blue, new e()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void subscribeToViewModel() {
        this.f49938b.H().observe(this, new a());
        this.f49938b.G().observe(this, new b());
    }

    @OnClick
    void addHome() {
        wb0.a.g(this);
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        if ((familyDataManager.getFamilyList() == null || this.f49937a.length() <= 0) ? false : familyDataManager.isHomeNameAlreadyExist(this.f49937a.toString())) {
            this.mAddHomeBtn.h();
            f0.C(this, getString(R.string.same_name_home_exist));
        } else {
            f0.w(this);
            this.f49938b.K(null, this.f49937a.toString(), true);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = this.f49937a.toString().getBytes().length;
        if (length == 0) {
            this.mAddHomeBtn.setEnabled(false);
            return;
        }
        this.mAddHomeBtn.setEnabled(true);
        if (length > 64) {
            editable.delete(this.f49937a.length() - 1, this.f49937a.length());
            this.mAddHomeEditText.setText(editable);
            this.mAddHomeEditText.setSelection(editable.length());
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.add_home_activity);
        ButterKnife.a(this);
        setToolbarTitle(R.string.add_home);
        this.mAddHomeEditText.m();
        this.mAddHomeEditText.f(this);
        this.mAddHomeBtn.setEnabled(false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f49938b = (FamilyViewModel) ViewModelProviders.of(this).get(FamilyViewModel.class);
        subscribeToViewModel();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f49937a = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
