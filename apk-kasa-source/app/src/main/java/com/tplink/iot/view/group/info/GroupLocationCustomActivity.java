package com.tplink.iot.view.group.info;

import android.app.Activity;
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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.group.GroupLocationViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.LineBreakLayout;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import java.util.ArrayList;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class GroupLocationCustomActivity extends BaseActivity implements LineBreakLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f50438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f50439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f50440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LineBreakLayout f50441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f50442e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MenuItem f50443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GroupLocationViewModel f50444g;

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
                        f0.A(GroupLocationCustomActivity.this, R.string.operation_failed_try_again);
                        return;
                    } else {
                        GroupLocationCustomActivity.this.nh();
                        return;
                    }
                }
                if (nVar.a() != null) {
                    Intent intent = new Intent();
                    intent.putExtra("extra_new_custom_room_id", nVar.a().getRoomId());
                    GroupLocationCustomActivity.this.setResult(-1, intent);
                }
                GroupLocationCustomActivity.this.finish();
            }
        }
    }

    private void initView() {
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_custom_location);
        this.f50439b = drawableEditText;
        drawableEditText.f(new b());
        this.f50439b.m();
        this.f50441d = (LineBreakLayout) findViewById(R.id.lineBreakLayout);
        this.f50442e.add(getString(R.string.location_living_room));
        this.f50442e.add(getString(R.string.location_bedroom));
        this.f50442e.add(getString(R.string.location_hallway));
        this.f50442e.add(getString(R.string.location_kitchen));
        this.f50442e.add(getString(R.string.location_master_bedroom));
        this.f50442e.add(getString(R.string.location_office));
        this.f50442e.add(getString(R.string.location_study));
        this.f50441d.setSingleSelectionLables(this.f50442e);
        this.f50441d.setListener(this);
    }

    private void lh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50438a = intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        }
    }

    public static void mh(Activity activity, int i11) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) GroupLocationCustomActivity.class), i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.room_num_out_of_range, 32)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void oh() {
        this.f50444g.r().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.widget.LineBreakLayout.b
    public void e5() {
        List<String> selectedLables = this.f50441d.getSelectedLables();
        if (selectedLables == null || selectedLables.size() <= 0) {
            return;
        }
        this.f50439b.setText(selectedLables.get(0));
        this.f50439b.setSelection(selectedLables.get(0).length());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_group_setting_location_custom);
        this.f50444g = (GroupLocationViewModel) ViewModelProviders.of(this).get(GroupLocationViewModel.class);
        lh();
        initView();
        oh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f50443f = menuItemFindItem;
        menuItemFindItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            String strTrim = this.f50439b.getText().toString().trim();
            if (TextUtils.isEmpty(this.f50444g.u(strTrim))) {
                f0.w(this);
                this.f50444g.q(strTrim);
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
                editable.delete(GroupLocationCustomActivity.this.f50440c.length() - 1, GroupLocationCustomActivity.this.f50440c.length());
                GroupLocationCustomActivity.this.f50439b.setText(editable);
                GroupLocationCustomActivity.this.f50439b.setSelection(editable.length());
            }
            if (GroupLocationCustomActivity.this.f50443f != null) {
                GroupLocationCustomActivity.this.f50443f.setEnabled(!TextUtils.isEmpty(editable));
            }
            if (GroupLocationCustomActivity.this.f50442e.contains(editable.toString())) {
                return;
            }
            GroupLocationCustomActivity.this.f50441d.d();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            GroupLocationCustomActivity.this.f50440c = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
