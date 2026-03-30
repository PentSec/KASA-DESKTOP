package com.tplink.iot.kasadevicescommon.iotcommon.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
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

/* JADX INFO: loaded from: classes4.dex */
public class KasaIoTSettingLocationCustomActivity extends BaseActivity implements FlowTagLayout.c, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f45434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlowTagLayout f45435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f45436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IoTDeviceLocationViewModel f45438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45439f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f45440g;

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
                        f0.A(KasaIoTSettingLocationCustomActivity.this, R.string.operation_failed_try_again);
                        return;
                    } else {
                        KasaIoTSettingLocationCustomActivity.this.ph();
                        return;
                    }
                }
                if (nVar.a() != null) {
                    Intent intent = new Intent();
                    intent.putExtra("extra_new_custom_room_id", nVar.a().getRoomId());
                    KasaIoTSettingLocationCustomActivity.this.setResult(-1, intent);
                }
                KasaIoTSettingLocationCustomActivity.this.finish();
            }
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.f45440g = textView;
        textView.setOnClickListener(this);
        oh(false);
        FlowTagLayout flowTagLayout = (FlowTagLayout) findViewById(R.id.flow_tag_layout);
        this.f45435b = flowTagLayout;
        flowTagLayout.setFlowTagLayout(nh(), this);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_custom_location);
        this.f45434a = drawableEditText;
        drawableEditText.f(new b());
        this.f45434a.m();
    }

    private void mh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f45437d = intent.getStringExtra("device_id");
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
    public void oh(boolean z11) {
        TextView textView = this.f45440g;
        if (textView != null) {
            textView.setEnabled(z11);
            this.f45440g.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void qh() {
        this.f45438e.w().observe(this, new a());
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        this.f45439f = true;
        com.tplink.iot.Utils.iot.q.q(this.f45434a, str);
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.text_nav_action) {
            String strTrim = this.f45434a.getText().toString().trim();
            if (!TextUtils.isEmpty(this.f45438e.A(strTrim))) {
                f0.C(this, getString(R.string.same_name_home_exist));
            } else {
                f0.w(this);
                this.f45438e.u(strTrim);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_kasa_setting_location_custom);
        mh();
        this.f45438e = (IoTDeviceLocationViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, ac0.a.h(this.f45437d))).get(IoTDeviceLocationViewModel.class);
        initView();
        qh();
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
                editable.delete(KasaIoTSettingLocationCustomActivity.this.f45436c.length() - 1, KasaIoTSettingLocationCustomActivity.this.f45436c.length());
                KasaIoTSettingLocationCustomActivity.this.f45434a.setText(editable);
                KasaIoTSettingLocationCustomActivity.this.f45434a.setSelection(editable.length());
            }
            KasaIoTSettingLocationCustomActivity.this.oh(!TextUtils.isEmpty(editable));
            if (KasaIoTSettingLocationCustomActivity.this.f45439f) {
                KasaIoTSettingLocationCustomActivity.this.f45439f = false;
            } else {
                KasaIoTSettingLocationCustomActivity.this.f45435b.c();
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            KasaIoTSettingLocationCustomActivity.this.f45436c = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
