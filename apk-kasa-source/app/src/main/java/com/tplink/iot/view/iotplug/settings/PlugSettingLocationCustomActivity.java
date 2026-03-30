package com.tplink.iot.view.iotplug.settings;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.LineBreakLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PlugSettingLocationCustomActivity extends BaseActivity implements TextWatcher, LineBreakLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f51606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MenuItem f51607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LineBreakLayout f51608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f51609d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f51610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f51611f;

    private void eh(String str) {
        Intent intent = new Intent(this, (Class<?>) PlugSettingLocationActivity.class);
        intent.putExtra("custom_location", str);
        setResult(1, intent);
        finish();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f51610e.toString().getBytes().length > 64) {
            editable.delete(this.f51610e.length() - 1, this.f51610e.length());
            this.f51606a.setText(editable);
            this.f51606a.setSelection(editable.length());
        }
        MenuItem menuItem = this.f51607b;
        if (menuItem != null) {
            menuItem.setEnabled((TextUtils.isEmpty(editable) || editable.toString().equals(this.f51611f)) ? false : true);
        }
        if (this.f51609d.contains(editable.toString())) {
            return;
        }
        this.f51608c.d();
    }

    @Override // com.tplink.libbaseui.base.widget.LineBreakLayout.b
    public void e5() {
        List<String> selectedLables = this.f51608c.getSelectedLables();
        if (selectedLables == null || selectedLables.size() <= 0) {
            return;
        }
        this.f51606a.setText(selectedLables.get(0));
        this.f51606a.setSelection(selectedLables.get(0).length());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_setting_location_custom);
        this.f51611f = getIntent().getStringExtra("old_custom_location");
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_custom_location);
        this.f51606a = drawableEditText;
        drawableEditText.f(this);
        this.f51606a.m();
        setToolbarTitle(getString(R.string.custom_location));
        if (!TextUtils.isEmpty(this.f51611f)) {
            q.q(this.f51606a, this.f51611f);
        }
        this.f51608c = (LineBreakLayout) findViewById(R.id.lineBreakLayout);
        this.f51609d.add(getString(R.string.location_living_room));
        this.f51609d.add(getString(R.string.location_bedroom));
        this.f51609d.add(getString(R.string.location_hallway));
        this.f51609d.add(getString(R.string.location_kitchen));
        this.f51609d.add(getString(R.string.location_master_bedroom));
        this.f51609d.add(getString(R.string.location_office));
        this.f51609d.add(getString(R.string.location_study));
        this.f51608c.setSingleSelectionLables(this.f51609d);
        this.f51608c.setListener(this);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f51607b = menu.findItem(R.id.common_save);
        this.f51607b.setEnabled(this.f51606a != null && ((TextUtils.isEmpty(this.f51611f) && !TextUtils.isEmpty(this.f51606a.getText())) || !TextUtils.equals(this.f51611f, this.f51606a.getText().toString())));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            eh(this.f51606a.getText().toString());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f51610e = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
