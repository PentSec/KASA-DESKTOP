package com.tplink.iot.view.group.info;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.group.GroupLocationViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.LineBreakLayout;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import java.util.ArrayList;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class GroupLocationCustomKasaUiActivity extends BaseActivity implements LineBreakLayout.b, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f50447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditText f50448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f50449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LineBreakLayout f50450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f50451e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f50452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GroupLocationViewModel f50453g;

    class a implements Observer<n<RoomBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<RoomBean> nVar) {
            f0.j();
            if (nVar != null) {
                int iB = nVar.b();
                if (iB != 0) {
                    if (iB != 15009) {
                        f0.A(GroupLocationCustomKasaUiActivity.this, R.string.operation_failed_try_again);
                        return;
                    } else {
                        GroupLocationCustomKasaUiActivity.this.nh();
                        return;
                    }
                }
                if (nVar.a() != null) {
                    Intent intent = new Intent();
                    intent.putExtra("extra_new_custom_room_id", nVar.a().getRoomId());
                    GroupLocationCustomKasaUiActivity.this.setResult(-1, intent);
                }
                GroupLocationCustomKasaUiActivity.this.finish();
            }
        }
    }

    private void initView() {
        setToolbarTitle(R.string.location_set_title);
        EditText editText = (EditText) findViewById(R.id.edit_custom_location);
        this.f50448b = editText;
        editText.addTextChangedListener(new b());
        this.f50448b.requestFocus();
        this.f50450d = (LineBreakLayout) findViewById(R.id.lineBreakLayout);
        this.f50451e.add(getString(R.string.location_living_room));
        this.f50451e.add(getString(R.string.location_bedroom));
        this.f50451e.add(getString(R.string.location_hallway));
        this.f50451e.add(getString(R.string.location_kitchen));
        this.f50451e.add(getString(R.string.location_master_bedroom));
        this.f50451e.add(getString(R.string.location_office));
        this.f50451e.add(getString(R.string.location_study));
        this.f50450d.setSingleSelectionLables(this.f50451e);
        this.f50450d.setListener(this);
        TextView textView = (TextView) findViewById(R.id.button_save);
        this.f50452f = textView;
        textView.setEnabled(false);
        this.f50452f.setOnClickListener(this);
    }

    private void lh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50447a = intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        }
    }

    public static void mh(Activity activity, int i11) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) GroupLocationCustomKasaUiActivity.class), i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void oh() {
        this.f50453g.r().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.widget.LineBreakLayout.b
    public void e5() {
        List<String> selectedLables = this.f50450d.getSelectedLables();
        if (selectedLables == null || selectedLables.size() <= 0) {
            return;
        }
        this.f50448b.setText(selectedLables.get(0));
        this.f50448b.setSelection(selectedLables.get(0).length());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.button_save) {
            String strTrim = this.f50448b.getText().toString().trim();
            if (!TextUtils.isEmpty(this.f50453g.u(strTrim))) {
                f0.C(this, getString(R.string.same_name_home_exist));
            } else {
                f0.w(this);
                this.f50453g.q(strTrim);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_group_setting_location_custom_kasaui);
        this.f50453g = (GroupLocationViewModel) ViewModelProviders.of(this).get(GroupLocationViewModel.class);
        lh();
        initView();
        oh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            String strTrim = this.f50448b.getText().toString().trim();
            if (TextUtils.isEmpty(this.f50453g.u(strTrim))) {
                f0.w(this);
                this.f50453g.q(strTrim);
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
                editable.delete(GroupLocationCustomKasaUiActivity.this.f50449c.length() - 1, GroupLocationCustomKasaUiActivity.this.f50449c.length());
                GroupLocationCustomKasaUiActivity.this.f50448b.setText(editable);
                GroupLocationCustomKasaUiActivity.this.f50448b.setSelection(editable.length());
            }
            if (GroupLocationCustomKasaUiActivity.this.f50452f != null) {
                GroupLocationCustomKasaUiActivity.this.f50452f.setEnabled(!TextUtils.isEmpty(editable));
            }
            if (GroupLocationCustomKasaUiActivity.this.f50451e.contains(editable.toString())) {
                return;
            }
            GroupLocationCustomKasaUiActivity.this.f50450d.d();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            GroupLocationCustomKasaUiActivity.this.f50449c = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
