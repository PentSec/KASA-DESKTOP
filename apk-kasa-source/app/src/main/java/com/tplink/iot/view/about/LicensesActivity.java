package com.tplink.iot.view.about;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.about.LicenseListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;

/* JADX INFO: loaded from: classes5.dex */
public class LicensesActivity extends BaseActivity {
    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_licenses);
        setToolbarTitle(R.string.about_item_title_license);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.licenses_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new LicenseListAdapter(this));
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
