package com.tplink.iot.view.quicksetup.bulb.quicksetup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import ix.b;
import java.util.List;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class BulbNickNameInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f56077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f56078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupInfoBundle f56079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f56080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BulbQuickSetupViewModel f56081e;

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56079c = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private void initView() {
        Button button = (Button) findViewById(R.id.btn_bottom);
        this.f56078b = button;
        button.setText(getString(R.string.common_next));
        this.f56078b.setEnabled(true);
        this.f56078b.setOnClickListener(this);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.draw_edit_name);
        this.f56077a = drawableEditText;
        drawableEditText.setText(b.j(this.f56079c.getDeviceType(), this.f56079c.getDeviceModel()));
        kh();
        this.f56077a.getEditText().requestFocus();
        this.f56077a.getEditText().setFocusable(true);
        this.f56077a.getEditText().setFocusableInTouchMode(true);
    }

    private void jh() {
        String string = this.f56077a.getText().toString();
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = new QuickSetupDeviceInfoBean();
        quickSetupDeviceInfoBean.setNickname(string);
        List<RoomInfo> listN0 = this.f56081e.n0();
        if (listN0 == null || listN0.isEmpty()) {
            s.u(this.f56079c);
            ix.a.b(this, BulbLocationCustomActivity.class, this.f56079c, quickSetupDeviceInfoBean);
        } else {
            s.u(this.f56079c);
            ix.a.b(this, BulbLocationSelectActivity.class, this.f56079c, quickSetupDeviceInfoBean);
        }
        s.n(this.f56079c.getDeviceType(), this.f56079c.getDeviceModel(), this.f56079c.getDeviceIdMD5(), string);
    }

    private void kh() {
        this.f56077a.f(new a());
    }

    public static void lh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) BulbNickNameInputActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        ih();
        setContentView(R.layout.activity_qs_bulb_name_input);
        QuickSetupInfoBundle quickSetupInfoBundle = this.f56079c;
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBundle == null ? "" : quickSetupInfoBundle.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        this.f56081e = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f56079c.getDeviceModel());
        initView();
        s.x(this.f56079c);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(BulbNickNameInputActivity.this.f56080d.length() - 1, BulbNickNameInputActivity.this.f56080d.length());
                BulbNickNameInputActivity.this.f56077a.setText(editable);
                BulbNickNameInputActivity.this.f56077a.setSelection(editable.length());
            }
            BulbNickNameInputActivity.this.f56078b.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            BulbNickNameInputActivity.this.f56080d = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
