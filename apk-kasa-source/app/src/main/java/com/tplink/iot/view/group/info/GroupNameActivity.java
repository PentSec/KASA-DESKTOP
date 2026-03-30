package com.tplink.iot.view.group.info;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class GroupNameActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f50468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MenuItem f50469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GroupSettingViewModel f50470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f50472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f50474g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f50475i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f50476k;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                f0.j();
                GroupNameActivity.this.kh();
            } else {
                f0.j();
                GroupNameActivity.this.finish();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GroupNameActivity.this.f50472e.isEnabled()) {
                GroupNameActivity.this.lh();
            }
        }
    }

    private void hh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50473f = intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
            this.f50474g = intent.getStringExtra("group_name");
            this.f50475i = !TextUtils.isEmpty(this.f50473f);
        }
    }

    public static void ih(Activity activity, int i11, String str) {
        Intent intent = new Intent(activity, (Class<?>) GroupNameActivity.class);
        intent.putExtra("group_name", str);
        activity.startActivityForResult(intent, i11);
    }

    private void initView() {
        setToolbarTitle(R.string.set_group_name);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_device_name);
        this.f50468a = drawableEditText;
        drawableEditText.m();
        this.f50468a.f(this);
        if (this.f50475i) {
            this.f50471d = this.f50470c.K(this.f50473f);
        } else {
            this.f50471d = this.f50474g;
        }
        if (TextUtils.isEmpty(this.f50471d)) {
            return;
        }
        this.f50468a.setText(this.f50471d);
        this.f50468a.setSelection(this.f50471d.length());
    }

    public static void jh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) GroupNameActivity.class);
        intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        if (this.f50475i) {
            nh();
        } else {
            mh();
        }
    }

    private void mh() {
        String strTrim = this.f50468a.getText().toString().trim();
        Intent intent = getIntent();
        intent.putExtra("group_name", strTrim);
        setResult(-1, intent);
        finish();
    }

    private void nh() {
        String strTrim = this.f50468a.getText().toString().trim();
        f0.w(this);
        this.f50470c.V(this.f50473f, strTrim);
    }

    private void oh(boolean z11) {
        this.f50469b.setEnabled(z11);
        TextView textView = this.f50472e;
        if (textView == null) {
            return;
        }
        textView.setEnabled(z11);
        if (z11) {
            this.f50472e.setAlpha(1.0f);
        } else {
            this.f50472e.setAlpha(0.5f);
        }
    }

    private void ph() {
        this.f50470c.U().observe(this, new a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zEquals = true;
        if (this.f50476k.toString().getBytes().length > 64) {
            editable.delete(this.f50476k.length() - 1, this.f50476k.length());
            this.f50468a.setText(editable);
            this.f50468a.setSelection(editable.length());
        }
        if (this.f50469b != null) {
            if (TextUtils.isEmpty(editable.toString())) {
                zEquals = false;
            } else if (!TextUtils.isEmpty(this.f50471d)) {
                zEquals = true ^ this.f50471d.equals(editable.toString());
            }
            oh(zEquals);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_name);
        hh();
        this.f50470c = (GroupSettingViewModel) ViewModelProviders.of(this).get(GroupSettingViewModel.class);
        initView();
        ph();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f50469b = menu.findItem(R.id.common_save);
        if (m.i()) {
            this.f50469b.setActionView(R.layout.menu_save_kasa);
            TextView textView = (TextView) this.f50469b.getActionView().findViewById(R.id.menu_save_btn);
            this.f50472e = textView;
            textView.setOnClickListener(new b());
        }
        oh(this.f50468a != null && ((TextUtils.isEmpty(this.f50471d) && !TextUtils.isEmpty(this.f50468a.getText())) || !TextUtils.equals(this.f50471d, this.f50468a.getText().toString())));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            lh();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f50476k = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
