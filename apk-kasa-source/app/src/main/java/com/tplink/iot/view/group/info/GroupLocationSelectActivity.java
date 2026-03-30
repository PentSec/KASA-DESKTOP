package com.tplink.iot.view.group.info;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.adapter.group.GroupRoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.viewmodel.group.GroupLocationViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.f0;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes5.dex */
public class GroupLocationSelectActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f50456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f50457b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<RoomInfo> f50459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50460e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GroupLocationViewModel f50462g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MenuItem f50463i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f50464k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GroupRoomLocationAdapter f50465o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f50458c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f50461f = 0;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (GroupLocationSelectActivity.this.f50459d == null || GroupLocationSelectActivity.this.f50459d.isEmpty() || i11 >= GroupLocationSelectActivity.this.f50459d.size()) {
                GroupLocationSelectActivity.this.oh();
                return;
            }
            GroupLocationSelectActivity.this.f50461f = i11;
            if (GroupLocationSelectActivity.this.f50463i != null) {
                GroupLocationSelectActivity groupLocationSelectActivity = GroupLocationSelectActivity.this;
                groupLocationSelectActivity.vh(groupLocationSelectActivity.lh());
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                f0.j();
                GroupLocationSelectActivity.this.rh();
            } else {
                f0.j();
                GroupLocationSelectActivity.this.finish();
            }
        }
    }

    private void initData() {
        List<RoomInfo> list;
        this.f50459d = this.f50462g.s();
        if (this.f50458c) {
            this.f50460e = this.f50462g.t(this.f50456a);
        } else {
            this.f50460e = this.f50457b;
        }
        if (TextUtils.isEmpty(this.f50460e) || (list = this.f50459d) == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f50459d.size(); i11++) {
            if (this.f50460e.equals(this.f50459d.get(i11).getId())) {
                this.f50461f = i11;
                return;
            }
        }
    }

    private void initView() {
        setToolbarTitle(R.string.set_group_location);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        GroupRoomLocationAdapter groupRoomLocationAdapter = new GroupRoomLocationAdapter(this, this.f50459d, this.f50461f);
        this.f50465o = groupRoomLocationAdapter;
        recyclerView.setAdapter(groupRoomLocationAdapter);
        this.f50465o.r(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lh() {
        List<RoomInfo> list = this.f50459d;
        if (list == null || list.isEmpty()) {
            return false;
        }
        return TextUtils.isEmpty(this.f50460e) || this.f50461f >= this.f50459d.size() || !this.f50460e.equals(this.f50459d.get(this.f50461f).getId());
    }

    private void mh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50456a = intent.getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
            this.f50457b = intent.getStringExtra("room_id");
            this.f50458c = !TextUtils.isEmpty(this.f50456a);
        }
    }

    private int nh() {
        return m.i() ? R.layout.activity_group_location_kasaui : R.layout.activity_group_location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        if (ky.b.a(this.f50465o.q())) {
            ky.b.b(this);
        } else if (m.i()) {
            GroupLocationCustomKasaUiActivity.mh(this, 111);
        } else {
            GroupLocationCustomActivity.mh(this, 111);
        }
    }

    public static void ph(Activity activity, int i11, String str) {
        Intent intent = new Intent(activity, (Class<?>) GroupLocationSelectActivity.class);
        intent.putExtra("room_id", str);
        activity.startActivityForResult(intent, i11);
    }

    public static void qh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) GroupLocationSelectActivity.class);
        intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void sh() {
        if (this.f50458c) {
            uh();
        } else {
            th();
        }
    }

    private void th() {
        List<RoomInfo> list = this.f50459d;
        String name = list != null ? list.get(this.f50461f).getName() : null;
        String strU = this.f50462g.u(name);
        Intent intent = getIntent();
        intent.putExtra("room_id", strU);
        intent.putExtra("room_name", name);
        setResult(-1, intent);
        finish();
    }

    private void uh() {
        List<RoomInfo> list = this.f50459d;
        String name = list != null ? list.get(this.f50461f).getName() : null;
        f0.w(this);
        this.f50462g.w(this.f50456a, name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh(boolean z11) {
        this.f50463i.setEnabled(z11);
        TextView textView = this.f50464k;
        if (textView == null) {
            return;
        }
        textView.setEnabled(z11);
        if (z11) {
            this.f50464k.setAlpha(1.0f);
        } else {
            this.f50464k.setAlpha(0.5f);
        }
    }

    private void wh() {
        this.f50462g.v().observe(this, new b());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        List<RoomInfo> list;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 111 && intent != null) {
            String stringExtra = intent.getStringExtra("extra_new_custom_room_id");
            this.f50459d = this.f50462g.s();
            this.f50465o.notifyDataSetChanged();
            if (TextUtils.isEmpty(stringExtra) || (list = this.f50459d) == null || list.isEmpty()) {
                return;
            }
            for (int i13 = 0; i13 < this.f50459d.size(); i13++) {
                if (stringExtra.equals(this.f50459d.get(i13).getId())) {
                    this.f50461f = i13;
                    if (!TextUtils.equals(this.f50460e, stringExtra) && this.f50463i != null) {
                        vh(lh());
                    }
                    this.f50465o.s(this.f50461f);
                    return;
                }
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(nh());
        this.f50462g = (GroupLocationViewModel) ViewModelProviders.of(this).get(GroupLocationViewModel.class);
        mh();
        initData();
        initView();
        wh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f50463i = menuItemFindItem;
        menuItemFindItem.setEnabled(lh());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            sh();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
