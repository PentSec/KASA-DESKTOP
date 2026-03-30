package com.tplink.iot.view.iotcommon;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.viewmodel.iotcommon.IoTDeviceLocationViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class IoTSettingLocationCustomActivity extends BaseActivity implements FlowTagLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f50997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlowTagLayout f50998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f50999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f51000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IoTDeviceLocationViewModel f51002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f51003g = false;

    class a implements Observer<zy.n<RoomBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<RoomBean> nVar) {
            f0.j();
            if (nVar != null) {
                int iB = nVar.b();
                if (iB != 0) {
                    if (iB != 15009) {
                        f0.A(IoTSettingLocationCustomActivity.this, R.string.operation_failed_try_again);
                        return;
                    } else {
                        IoTSettingLocationCustomActivity.this.oh();
                        return;
                    }
                }
                if (nVar.a() != null) {
                    Intent intent = new Intent();
                    intent.putExtra("extra_new_custom_room_id", nVar.a().getRoomId());
                    IoTSettingLocationCustomActivity.this.setResult(-1, intent);
                }
                IoTSettingLocationCustomActivity.this.finish();
            }
        }
    }

    private void initView() {
        setToolbarTitle(R.string.setting_location);
        FlowTagLayout flowTagLayout = (FlowTagLayout) findViewById(R.id.flow_tag_layout);
        this.f50998b = flowTagLayout;
        flowTagLayout.setFlowTagLayout(nh(), this);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_custom_location);
        this.f50997a = drawableEditText;
        drawableEditText.f(new b());
        this.f50997a.m();
    }

    private void mh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f51001e = intent.getStringExtra("device_id");
        }
    }

    private ArrayList<String> nh() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void ph() {
        this.f51002f.w().observe(this, new a());
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        this.f51003g = true;
        q.q(this.f50997a, str);
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_bulb_setting_location_custom);
        mh();
        this.f51002f = (IoTDeviceLocationViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, ac0.a.h(this.f51001e))).get(IoTDeviceLocationViewModel.class);
        initView();
        ph();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f51000d = menuItemFindItem;
        menuItemFindItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            String strTrim = this.f50997a.getText().toString().trim();
            if (TextUtils.isEmpty(this.f51002f.A(strTrim))) {
                f0.w(this);
                this.f51002f.u(strTrim);
            } else {
                f0.C(this, getString(R.string.same_name_home_exist));
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(IoTSettingLocationCustomActivity.this.f50999c.length() - 1, IoTSettingLocationCustomActivity.this.f50999c.length());
                IoTSettingLocationCustomActivity.this.f50997a.setText(editable);
                IoTSettingLocationCustomActivity.this.f50997a.setSelection(editable.length());
            }
            if (IoTSettingLocationCustomActivity.this.f51000d != null) {
                IoTSettingLocationCustomActivity.this.f51000d.setEnabled(!TextUtils.isEmpty(editable));
            }
            if (IoTSettingLocationCustomActivity.this.f51003g) {
                IoTSettingLocationCustomActivity.this.f51003g = false;
            } else {
                IoTSettingLocationCustomActivity.this.f50998b.c();
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            IoTSettingLocationCustomActivity.this.f50999c = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
