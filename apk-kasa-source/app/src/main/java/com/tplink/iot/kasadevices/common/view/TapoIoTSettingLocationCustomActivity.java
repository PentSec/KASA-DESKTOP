package com.tplink.iot.kasadevices.common.view;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.EditTextPlus;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.viewmodel.iotcommon.IoTDeviceLocationViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TapoIoTSettingLocationCustomActivity extends BaseActivity implements FlowTagLayout.c, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EditTextPlus f42406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlowTagLayout f42407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f42408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IoTDeviceLocationViewModel f42410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f42411f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f42412g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Button f42413i;

    class a implements Observer<zy.n<RoomBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<RoomBean> nVar) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (nVar != null) {
                int iB = nVar.b();
                if (iB != 0) {
                    if (iB != 15009) {
                        com.tplink.libbaseui.base.utils.f0.A(TapoIoTSettingLocationCustomActivity.this, R.string.operation_failed_try_again);
                        return;
                    } else {
                        TapoIoTSettingLocationCustomActivity.this.rh();
                        return;
                    }
                }
                if (nVar.a() != null) {
                    Intent intent = new Intent();
                    intent.putExtra("extra_new_custom_room_id", nVar.a().getRoomId());
                    TapoIoTSettingLocationCustomActivity.this.setResult(-1, intent);
                }
                TapoIoTSettingLocationCustomActivity.this.finish();
            }
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.f42412g = textView;
        textView.setOnClickListener(this);
        qh(false);
        if (this.f42410e.C()) {
            this.f42412g.setVisibility(8);
        }
        Button button = (Button) findViewById(R.id.save_btn);
        this.f42413i = button;
        button.setOnClickListener(this);
        ph(false);
        FlowTagLayout flowTagLayout = (FlowTagLayout) findViewById(R.id.flow_tag_layout);
        this.f42407b = flowTagLayout;
        flowTagLayout.setFlowTagLayout(oh(), this);
        EditTextPlus editTextPlus = (EditTextPlus) findViewById(R.id.edit_custom_location);
        this.f42406a = editTextPlus;
        editTextPlus.addTextChangedListener(new b());
        this.f42406a.requestFocus();
    }

    private void nh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f42409d = intent.getStringExtra("device_id");
        }
    }

    private ArrayList<String> oh() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ResourceAsColor"})
    public void ph(boolean z11) {
        Resources resources;
        int i11;
        Button button = this.f42413i;
        if (button != null) {
            button.setEnabled(z11);
            this.f42413i.setTextColor(getResources().getColor(z11 ? R.color.white : R.color.color_B4B4B4));
            Button button2 = this.f42413i;
            if (z11) {
                resources = getResources();
                i11 = R.color.color_00CCB4;
            } else {
                resources = getResources();
                i11 = R.color.mode_setting_tv_offline_bg;
            }
            button2.setBackgroundColor(resources.getColor(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh(boolean z11) {
        TextView textView = this.f42412g;
        if (textView != null) {
            textView.setEnabled(z11);
            this.f42412g.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void sh() {
        this.f42410e.w().observe(this, new a());
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        this.f42411f = true;
        ss.a.a(this.f42406a, str, 64);
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.text_nav_action || view.getId() == R.id.save_btn) {
            String strTrim = this.f42406a.getText().toString().trim();
            if (!TextUtils.isEmpty(this.f42410e.A(strTrim))) {
                com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.same_name_home_exist));
            } else {
                com.tplink.libbaseui.base.utils.f0.w(this);
                this.f42410e.u(strTrim);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        nh();
        IoTDeviceLocationViewModel ioTDeviceLocationViewModel = (IoTDeviceLocationViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, ac0.a.h(this.f42409d))).get(IoTDeviceLocationViewModel.class);
        this.f42410e = ioTDeviceLocationViewModel;
        if (ioTDeviceLocationViewModel.C()) {
            setContentView(R.layout.activity_tapo_setting_location_custom_kasa_style);
        } else {
            setContentView(R.layout.activity_tapo_setting_location_custom);
        }
        initView();
        sh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(TapoIoTSettingLocationCustomActivity.this.f42408c.length() - 1, TapoIoTSettingLocationCustomActivity.this.f42408c.length());
                TapoIoTSettingLocationCustomActivity.this.f42406a.setText(editable);
                TapoIoTSettingLocationCustomActivity.this.f42406a.setSelection(editable.length());
            }
            TapoIoTSettingLocationCustomActivity.this.qh(!TextUtils.isEmpty(editable));
            TapoIoTSettingLocationCustomActivity.this.ph(!TextUtils.isEmpty(editable));
            if (TapoIoTSettingLocationCustomActivity.this.f42411f) {
                TapoIoTSettingLocationCustomActivity.this.f42411f = false;
            } else {
                TapoIoTSettingLocationCustomActivity.this.f42407b.c();
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            TapoIoTSettingLocationCustomActivity.this.f42408c = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
