package com.tplink.iot.view.home.alldevice;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.Utils.o0;
import com.tplink.iot.adapter.home.RoomPagerAdapter;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.home.HomeAllDeviceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt.g;

/* JADX INFO: loaded from: classes5.dex */
public class HomeAllDevicesActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager f50704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f50705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f50707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f50708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f50709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f50710g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50711i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f50712k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f50713o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<RoomDevicesFragment> f50714p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f50715q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f50716r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f50717s = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<g> f50718v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HomeAllDeviceViewModel f50719w;

    class a implements Observer<FamilyInfo> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyInfo familyInfo) {
            HomeAllDevicesActivity.this.uh(familyInfo);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f50722a;

        c(int i11) {
            this.f50722a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeAllDevicesActivity.this.lh();
            HomeAllDevicesActivity.this.f50707d.setText(HomeAllDevicesActivity.this.getResources().getString(R.string.home_toolbar_selected_with_number, Integer.valueOf(this.f50722a)));
            HomeAllDevicesActivity homeAllDevicesActivity = HomeAllDevicesActivity.this;
            homeAllDevicesActivity.nh(homeAllDevicesActivity.f50718v);
        }
    }

    private void Ah() {
        this.f50714p.get(this.f50704a.getCurrentItem()).Ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        if (this.f50717s) {
            this.f50708e.setText(getResources().getString(R.string.common_favorite_low_case));
        } else {
            this.f50708e.setText(getResources().getString(R.string.tap_remove_favorite));
        }
    }

    private void mh() {
        this.f50714p.get(this.f50704a.getCurrentItem()).ph();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh(List<g> list) {
        if (list.isEmpty()) {
            this.f50705b.setAlpha(0.8f);
            xh(false);
            return;
        }
        this.f50705b.setAlpha(1.0f);
        xh(true);
        boolean z11 = false;
        boolean z12 = false;
        for (g gVar : list) {
            if (gVar instanceof HomeGroupBean) {
                z12 = true;
            } else if ((gVar instanceof LocalDeviceBean) && ((LocalDeviceBean) gVar).u()) {
                z11 = true;
            }
        }
        if (z11) {
            yh(this.f50710g, false);
        }
        if (z11 || z12) {
            yh(this.f50709f, false);
        }
    }

    private void oh() {
        this.f50714p.get(this.f50704a.getCurrentItem()).qh();
    }

    private void ph() {
        this.f50714p.get(this.f50704a.getCurrentItem()).rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("HomeOfflineDeviceActionSheet.TAG");
        if (fragmentFindFragmentByTag instanceof HomeOfflineDeviceActionSheet) {
            ((HomeOfflineDeviceActionSheet) fragmentFindFragmentByTag).dismissAllowingStateLoss();
        } else if (fragmentFindFragmentByTag instanceof KasaHomeOfflineDeviceActionSheet) {
            ((KasaHomeOfflineDeviceActionSheet) fragmentFindFragmentByTag).dismissAllowingStateLoss();
        }
    }

    private void rh() {
        Iterator<RoomDevicesFragment> it = this.f50714p.iterator();
        while (it.hasNext()) {
            it.next().sh();
        }
    }

    private void th() {
        this.f50714p.get(this.f50704a.getCurrentItem()).Bh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh(FamilyInfo familyInfo) {
        this.f50712k.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add(getString(R.string.all_devices));
        arrayList3.add("room_all");
        List<RoomInfo> rooms = familyInfo != null ? familyInfo.getRooms() : null;
        if (rooms != null && !rooms.isEmpty()) {
            for (RoomInfo roomInfo : rooms) {
                if (!TextUtils.isEmpty(roomInfo.getName())) {
                    arrayList.add(roomInfo.getName());
                    arrayList3.add(roomInfo.getId());
                }
            }
            this.f50712k.setVisibility(0);
        }
        arrayList.add(getString(R.string.share_device_share_device_title));
        arrayList3.add("room_share");
        for (int i11 = 0; i11 < arrayList3.size(); i11++) {
            if (i11 == 0) {
                arrayList2.add(RoomDevicesFragment.wh());
            } else if (i11 == arrayList3.size() - 1) {
                arrayList2.add(RoomDevicesFragment.zh());
            } else {
                arrayList2.add(RoomDevicesFragment.yh((String) arrayList3.get(i11)));
            }
        }
        this.f50714p.clear();
        this.f50713o.clear();
        this.f50714p.addAll(arrayList2);
        this.f50713o.addAll(arrayList);
        this.f50704a.setAdapter(new RoomPagerAdapter(getSupportFragmentManager(), this.f50714p, this.f50713o));
        this.f50704a.addOnPageChangeListener(new b());
        int i12 = this.f50715q;
        if (i12 <= 0 || i12 >= this.f50714p.size()) {
            return;
        }
        this.f50704a.setCurrentItem(this.f50715q);
    }

    private void vh() {
        setTitle(R.string.my_devices);
        TabLayout tabLayout = (TabLayout) findViewById(R.id.tab_layout);
        this.f50704a = (ViewPager) findViewById(R.id.content_view_pager);
        this.f50706c = findViewById(R.id.rl_top_operation);
        this.f50707d = (TextView) findViewById(R.id.tv_top_operation_title);
        View viewFindViewById = findViewById(R.id.view_bottom_operation);
        this.f50705b = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f50708e = (TextView) findViewById(R.id.tv_add_favorite);
        this.f50709f = (TextView) findViewById(R.id.tv_device_share);
        this.f50710g = (TextView) findViewById(R.id.tv_relocate);
        this.f50711i = (TextView) findViewById(R.id.iv_delete_item);
        ImageView imageView = (ImageView) findViewById(R.id.room_all_navigation);
        this.f50712k = imageView;
        imageView.setVisibility(8);
        tabLayout.setupWithViewPager(this.f50704a, false);
        findViewById(R.id.tv_top_operation_save).setVisibility(8);
        this.f50712k.setOnClickListener(this);
        findViewById(R.id.iv_top_operation_close).setOnClickListener(this);
        this.f50711i.setOnClickListener(this);
        this.f50708e.setOnClickListener(this);
        this.f50710g.setOnClickListener(this);
        this.f50709f.setOnClickListener(this);
    }

    private void xh(boolean z11) {
        yh(this.f50711i, z11);
        yh(this.f50708e, z11);
        yh(this.f50710g, z11);
        yh(this.f50709f, z11);
    }

    private void yh(TextView textView, boolean z11) {
        if (z11) {
            textView.setAlpha(1.0f);
            textView.setClickable(true);
        } else {
            textView.setAlpha(0.6f);
            textView.setClickable(false);
        }
    }

    private void zh() {
        if (this.f50719w.p().getValue() == null) {
            uh(null);
        }
        this.f50719w.p().observe(this, new a());
    }

    public void Bh() {
        this.f50716r = true;
        o0.b(this.f50706c);
        this.f50707d.setText(R.string.home_toolbar_selected);
        o0.a(this.f50705b);
        this.f50705b.setAlpha(0.8f);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        int intExtra;
        if (i12 == -1 && i11 == 1 && (intExtra = intent.getIntExtra("select_index", 0)) >= 0 && intExtra < this.f50714p.size() && intExtra != this.f50715q) {
            this.f50715q = intExtra;
            this.f50704a.setCurrentItem(intExtra);
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f50716r) {
            sh();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_delete_item /* 2131365032 */:
                Ah();
                break;
            case R.id.iv_top_operation_close /* 2131365508 */:
                sh();
                break;
            case R.id.room_all_navigation /* 2131367702 */:
                sh();
                startActivityForResult(new Intent(this, (Class<?>) RoomNavigationActivity.class), 1);
                break;
            case R.id.tv_add_favorite /* 2131368916 */:
                if (!this.f50717s) {
                    ph();
                } else {
                    mh();
                }
                break;
            case R.id.tv_device_share /* 2131369183 */:
                th();
                break;
            case R.id.tv_relocate /* 2131369748 */:
                oh();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_all_devices_classified_by_room);
        j.P(this, findViewById(R.id.toolbar));
        j.g(this, findViewById(R.id.view_status_bar_cover));
        this.f50719w = (HomeAllDeviceViewModel) ViewModelProviders.of(this).get(HomeAllDeviceViewModel.class);
        vh();
        zh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332 && this.f50716r) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void sh() {
        View view = this.f50706c;
        if (view == null || this.f50705b == null || !this.f50716r) {
            return;
        }
        o0.c(view);
        rh();
        o0.d(this.f50705b);
        this.f50716r = false;
    }

    public void wh(int i11, boolean z11, List<g> list) {
        this.f50717s = z11;
        this.f50718v = list;
        this.mHandler.post(new c(i11));
    }

    class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            HomeAllDevicesActivity.this.f50715q = i11;
            HomeAllDevicesActivity.this.sh();
            HomeAllDevicesActivity.this.qh();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
