package com.tplink.iot.view.group.info;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;

/* JADX INFO: loaded from: classes5.dex */
public class GroupNameKasaUiActivity extends BaseActivity implements TextWatcher, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EditText f50479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f50480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GroupSettingViewModel f50481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f50485g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f50486i;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                f0.j();
                GroupNameKasaUiActivity.this.hh();
            } else {
                f0.j();
                GroupNameKasaUiActivity.this.finish();
            }
        }
    }

    private void fh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50483e = intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
            this.f50484f = intent.getStringExtra("group_name");
            this.f50485g = !TextUtils.isEmpty(this.f50483e);
        }
    }

    public static void gh(Activity activity, int i11, String str) {
        Intent intent = new Intent(activity, (Class<?>) GroupNameKasaUiActivity.class);
        intent.putExtra("group_name", str);
        activity.startActivityForResult(intent, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void ih() {
        if (this.f50485g) {
            kh();
        } else {
            jh();
        }
    }

    private void initView() {
        setToolbarTitle(R.string.set_group_name);
        EditText editText = (EditText) findViewById(R.id.edit_device_name);
        this.f50479a = editText;
        editText.requestFocus();
        this.f50479a.addTextChangedListener(this);
        if (this.f50485g) {
            this.f50482d = this.f50481c.K(this.f50483e);
        } else {
            this.f50482d = this.f50484f;
        }
        if (!TextUtils.isEmpty(this.f50482d)) {
            this.f50479a.setText(this.f50482d);
            this.f50479a.setSelection(this.f50482d.length());
        }
        TextView textView = (TextView) findViewById(R.id.button_save);
        this.f50480b = textView;
        textView.setOnClickListener(this);
        this.f50480b.setEnabled(this.f50479a != null && ((TextUtils.isEmpty(this.f50482d) && !TextUtils.isEmpty(this.f50479a.getText())) || !TextUtils.equals(this.f50482d, this.f50479a.getText().toString())));
    }

    private void jh() {
        String strTrim = this.f50479a.getText().toString().trim();
        Intent intent = getIntent();
        intent.putExtra("group_name", strTrim);
        setResult(-1, intent);
        finish();
    }

    private void kh() {
        String strTrim = this.f50479a.getText().toString().trim();
        f0.w(this);
        this.f50481c.V(this.f50483e, strTrim);
    }

    private void lh() {
        this.f50481c.U().observe(this, new a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zEquals = true;
        if (this.f50486i.toString().getBytes().length > 64) {
            editable.delete(this.f50486i.length() - 1, this.f50486i.length());
            this.f50479a.setText(editable);
            this.f50479a.setSelection(editable.length());
        }
        if (this.f50480b != null) {
            if (TextUtils.isEmpty(editable.toString())) {
                zEquals = false;
            } else if (!TextUtils.isEmpty(this.f50482d)) {
                zEquals = true ^ this.f50482d.equals(editable.toString());
            }
            this.f50480b.setEnabled(zEquals);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.button_save) {
            ih();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_name_kasaui);
        fh();
        this.f50481c = (GroupSettingViewModel) ViewModelProviders.of(this).get(GroupSettingViewModel.class);
        initView();
        lh();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f50486i = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
