package com.tplink.iot.kasahome;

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
import com.tplink.iot.view.home.alldevice.HomeAllDevicesActivity;
import com.tplink.iot.viewmodel.home.RoomNavigationViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import java.util.List;
import uo.n;

/* JADX INFO: loaded from: classes4.dex */
public class ReorderRoomsActivity extends BaseActivity implements RoomNavigationAdapter.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RoomNavigationAdapter f45670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemTouchHelper f45671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RoomNavigationViewModel f45672c;

    class a implements Observer<List<nt.a>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.a> list) {
            ReorderRoomsActivity.this.f45670a.u(list);
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                ReorderRoomsActivity.this.ih();
                return;
            }
            FamilyDataManager.INSTANCE.reorderCurFamilyRooms(ReorderRoomsActivity.this.f45670a.q());
            f0.j();
            ReorderRoomsActivity.this.finish();
        }
    }

    private void gh() {
        this.f45672c.r().observe(this, new a());
        this.f45672c.s().observe(this, new b());
    }

    private void hh() {
        f0.w(this);
        this.f45672c.u(this.f45670a.q());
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
        this.f45670a = roomNavigationAdapter;
        roomNavigationAdapter.w(this);
        this.f45670a.v(1);
        recyclerView.setAdapter(this.f45670a);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelperCallback2(this.f45670a));
        this.f45671b = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override // com.tplink.iot.adapter.home.RoomNavigationAdapter.c
    public void Wd(RoomNavigationAdapter.ItemViewHolder itemViewHolder) {
        this.f45671b.startDrag(itemViewHolder);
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
        this.f45672c = (RoomNavigationViewModel) ViewModelProviders.of(this).get(RoomNavigationViewModel.class);
        setToolbarTitle(R.string.reorder_rooms);
        initView();
        gh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_reorder_rooms, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_done) {
            hh();
            n.E();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
