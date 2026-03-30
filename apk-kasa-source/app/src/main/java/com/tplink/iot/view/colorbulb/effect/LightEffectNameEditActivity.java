package com.tplink.iot.view.colorbulb.effect;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class LightEffectNameEditActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MenuItem f49795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f49796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f49797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f49798d;

    public static void eh(Activity activity, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) LightEffectNameEditActivity.class);
        intent.putExtra("effect_old_name", str);
        activity.startActivityForResult(intent, i11);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zEquals = true;
        if (this.f49798d.toString().getBytes().length > 64) {
            editable.delete(this.f49798d.length() - 1, this.f49798d.length());
            this.f49796b.setText(editable);
            this.f49796b.setSelection(editable.length());
        }
        if (this.f49795a != null) {
            if (TextUtils.isEmpty(editable.toString())) {
                zEquals = false;
            } else if (!TextUtils.isEmpty(this.f49797c)) {
                zEquals = true ^ this.f49797c.equals(editable.toString());
            }
            this.f49795a.setEnabled(zEquals);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_light_effect_name_edit);
        setToolbarTitle(R.string.scene_name_edit_title);
        this.f49797c = getIntent().getStringExtra("effect_old_name");
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_name);
        this.f49796b = drawableEditText;
        drawableEditText.m();
        this.f49796b.f(this);
        if (TextUtils.isEmpty(this.f49797c)) {
            return;
        }
        this.f49796b.setText(this.f49797c);
        this.f49796b.setSelection(this.f49797c.length());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_done, menu);
        this.f49795a = menu.findItem(R.id.action_done);
        this.f49795a.setEnabled(this.f49796b != null && ((TextUtils.isEmpty(this.f49797c) && !TextUtils.isEmpty(this.f49796b.getText())) || !TextUtils.equals(this.f49797c, this.f49796b.getText().toString())));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_done) {
            String string = this.f49796b.getText().toString();
            Intent intent = new Intent();
            intent.putExtra(AppMeasurementSdk.ConditionalUserProperty.NAME, string);
            setResult(-1, intent);
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f49798d = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
