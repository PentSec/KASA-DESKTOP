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
import com.tplink.iot.viewmodel.familymanager.RoomViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;

/* JADX INFO: loaded from: classes5.dex */
public class EditRoomNameActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MenuItem f49966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f49967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f49968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RoomViewModel f49969d;

    @BindView
    DrawableEditText mRoomNameEditText;

    class a implements Observer<RoomBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable RoomBean roomBean) {
            EditRoomNameActivity.this.jh(roomBean);
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            EditRoomNameActivity.this.finish();
        }
    }

    private boolean fh(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.f49967b)) ? false : true;
    }

    private void gh() {
        wb0.a.g(this);
        if (fh(this.mRoomNameEditText.getText().toString())) {
            ih();
        } else {
            finish();
        }
    }

    private void hh() {
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        if (familyDataManager.isRoomNameAlreadyExist(this.f49968c.toString())) {
            f0.C(this, getString(R.string.same_name_home_exist));
        } else {
            this.f49969d.M(familyDataManager.getCurFamily().getFamilyId(), familyDataManager.getCurRoombean().getRoomId(), this.f49968c.toString(), false);
        }
    }

    private void ih() {
        new TPMaterialDialogV2.Builder(this).i(R.string.discard_changes_tip, R.color.common_tplink_light_gray).o(R.string.common_discard, R.color.common_iot_main_blue, new b()).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).setCancelable(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh(RoomBean roomBean) {
        f0.j();
        if (roomBean != null) {
            finish();
        } else {
            f0.A(this, R.string.operation_failed_try_again);
        }
    }

    private void subscribeToViewModel() {
        this.f49969d.F().observe(this, new a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z11 = true;
        if (this.f49968c.toString().getBytes().length > 64) {
            editable.delete(this.f49968c.length() - 1, this.f49968c.length());
            this.mRoomNameEditText.setText(editable);
            this.mRoomNameEditText.setSelection(editable.length());
        }
        if (this.f49966a != null) {
            if (TextUtils.isEmpty(editable.toString()) || (!TextUtils.isEmpty(this.f49967b) && this.f49967b.equals(editable.toString()))) {
                z11 = false;
            }
            this.f49966a.setEnabled(z11);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.edit_room_name_activity);
        ButterKnife.a(this);
        setToolbarTitle(R.string.edit_room_name);
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        if (familyDataManager.getCurRoombean() == null || familyDataManager.getCurRoomList() == null) {
            finish();
        }
        this.mRoomNameEditText.m();
        this.mRoomNameEditText.f(this);
        String roomName = familyDataManager.getCurRoombean().getRoomName();
        this.f49967b = roomName;
        if (TextUtils.isEmpty(roomName)) {
            return;
        }
        q.q(this.mRoomNameEditText, this.f49967b);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f49966a = menu.findItem(R.id.common_save);
        this.f49966a.setEnabled(this.mRoomNameEditText != null && ((TextUtils.isEmpty(this.f49967b) && !TextUtils.isEmpty(this.mRoomNameEditText.getText())) || !TextUtils.equals(this.f49967b, this.mRoomNameEditText.getText().toString())));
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
        this.f49969d = (RoomViewModel) ViewModelProviders.of(this).get(RoomViewModel.class);
        subscribeToViewModel();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f49968c = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
