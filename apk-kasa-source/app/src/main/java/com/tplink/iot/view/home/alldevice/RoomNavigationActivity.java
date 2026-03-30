package com.tplink.iot.view.home.alldevice;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import com.tplink.iot.adapter.home.RoomNavigationAdapter;
import com.tplink.iot.viewmodel.home.RoomNavigationViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RoomNavigationActivity extends BaseActivity implements RoomNavigationAdapter.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RoomNavigationAdapter f50739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemTouchHelper f50740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuItem f50741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f50742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RoomNavigationViewModel f50743e;

    class a implements Observer<List<nt.a>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.a> list) {
            RoomNavigationActivity.this.f50739a.u(list);
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                RoomNavigationActivity.this.ih();
            } else {
                f0.j();
                RoomNavigationActivity.this.finish();
            }
        }
    }

    private void gh() {
        this.f50743e.r().observe(this, new a());
        this.f50743e.s().observe(this, new b());
    }

    private void hh() {
        f0.w(this);
        this.f50743e.u(this.f50739a.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        f0.j();
        f0.A(this, R.string.common_operation_failed);
    }

    private void initView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RoomNavigationAdapter roomNavigationAdapter = new RoomNavigationAdapter(this);
        this.f50739a = roomNavigationAdapter;
        roomNavigationAdapter.w(this);
        recyclerView.setAdapter(this.f50739a);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelperCallback2(this.f50739a));
        this.f50740b = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override // com.tplink.iot.adapter.home.RoomNavigationAdapter.c
    public void Wd(RoomNavigationAdapter.ItemViewHolder itemViewHolder) {
        this.f50740b.startDrag(itemViewHolder);
    }

    @Override // com.tplink.iot.adapter.home.RoomNavigationAdapter.c
    public void Z7(int i11, nt.a aVar) {
        Intent intent = new Intent(this, (Class<?>) HomeAllDevicesActivity.class);
        intent.putExtra("select_index", i11 + 1);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_room_navigation);
        this.f50743e = (RoomNavigationViewModel) ViewModelProviders.of(this).get(RoomNavigationViewModel.class);
        setToolbarTitle(R.string.my_navigation);
        initView();
        gh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_room_navigation, menu);
        this.f50741c = menu.findItem(R.id.action_sort);
        this.f50742d = menu.findItem(R.id.action_done);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_sort) {
            this.f50739a.v(1);
            this.f50741c.setVisible(false);
            this.f50742d.setVisible(true);
        } else if (menuItem.getItemId() == R.id.action_done) {
            this.f50739a.v(0);
            this.f50741c.setVisible(true);
            this.f50742d.setVisible(false);
            hh();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
