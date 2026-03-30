package com.tplink.iot.view.ipcamera.memories;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.databinding.ActivityMemoriesDisplayBinding;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpmediaother.memory.MemoryBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import y70.r;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesDisplayActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<MemoryBean> f51765a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f51766b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MemoriesViewModel f51767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityMemoriesDisplayBinding f51768d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fh(View view) {
        onBackPressed();
    }

    private void gh() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: xv.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f92909a.fh(view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f51768d = (ActivityMemoriesDisplayBinding) DataBindingUtil.setContentView(this, R.layout.activity_memories_display);
        ((ViewGroup.MarginLayoutParams) findViewById(R.id.toolbar).getLayoutParams()).topMargin = j.E(this);
        getWindow().setFlags(128, 128);
        j.f(this);
        j.Q(this);
        gh();
        this.f51765a.clear();
        this.f51765a.addAll(r.w().t());
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            Objects.requireNonNull(extras);
            this.f51766b = ((Integer) extras.get("MemoryBeanListPosition")).intValue();
        } else {
            finish();
        }
        MemoriesViewModel memoriesViewModel = (MemoriesViewModel) ViewModelProviders.of(this).get(MemoriesViewModel.class);
        this.f51767c = memoriesViewModel;
        this.f51768d.d(memoriesViewModel);
        this.f51767c.f58930r.set(false);
        this.f51767c.f58929q.set(getResources().getConfiguration().orientation == 2);
        MemoriesHorizontalVpAdapter memoriesHorizontalVpAdapter = new MemoriesHorizontalVpAdapter(getSupportFragmentManager(), getLifecycle(), this.f51765a);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(R.id.fragment_viewpager);
        View childAt = viewPager2.getChildAt(0);
        if (childAt instanceof RecyclerView) {
            childAt.setOverScrollMode(2);
        }
        viewPager2.setAdapter(memoriesHorizontalVpAdapter);
        viewPager2.setCurrentItem(this.f51766b, false);
        viewPager2.setOffscreenPageLimit(1);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f51765a.clear();
        r.w().q();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return false;
    }
}
