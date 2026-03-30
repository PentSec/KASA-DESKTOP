package com.tplink.iot.view.smart.myactions;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.o;
import com.tplink.iot.adapter.smart.SmartActionResortTouchHelperCallback;
import com.tplink.iot.adapter.smart.SmartListItemDecoration;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.model.smart.c;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.smart.shortcut.SmartShortcutResortAdapter;
import com.tplink.iot.viewmodel.smart.ShortcutResortViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zo.a;

/* JADX INFO: loaded from: classes5.dex */
public class ShortcutResortActivity extends BaseActivity implements SmartShortcutResortAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ShortcutResortViewModel f57666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemTouchHelper f57667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartShortcutResortAdapter f57668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f57669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MenuItem f57670e;

    private void fh() {
        a.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh(List<SmartInfo> list) {
        boolean z11 = list == null || list.isEmpty();
        this.f57670e.setVisible(!z11);
        this.f57669d.setVisibility(z11 ? 0 : 8);
        ArrayList arrayList = new ArrayList();
        if (!z11) {
            Iterator<SmartInfo> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new c(it.next()));
            }
        }
        if (o.b(list)) {
            return;
        }
        this.f57668c.t(list);
        this.f57668c.notifyDataSetChanged();
    }

    private void hh() {
        this.f57666a.p();
    }

    private void ih() {
        this.f57666a.r().observe(this, new Observer() { // from class: cy.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74073a.gh((List) obj);
            }
        });
    }

    private void initView() {
        ((Toolbar) findViewById(R.id.toolbar)).setNavigationIcon(R.mipmap.close);
        ((TextView) findViewById(R.id.toolbar_title)).setText(R.string.reorder_shortcut_title);
        j.l0(this, R.color.kasa_common_background);
        this.f57669d = (TextView) findViewById(R.id.tv_empty_shortcut);
        SmartShortcutResortAdapter smartShortcutResortAdapter = new SmartShortcutResortAdapter(this);
        this.f57668c = smartShortcutResortAdapter;
        smartShortcutResortAdapter.u(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.shortcut_content);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(new SmartListItemDecoration(this));
        recyclerView.setAdapter(this.f57668c);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new SmartActionResortTouchHelperCallback(this.f57668c));
        this.f57667b = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override // com.tplink.iot.view.smart.shortcut.SmartShortcutResortAdapter.a
    public void m4(SmartShortcutResortAdapter.ViewHolder viewHolder) {
        this.f57667b.startDrag(viewHolder);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_smart_shortcut_resort_card_ui);
        this.f57666a = (ShortcutResortViewModel) ViewModelProviders.of(this).get(ShortcutResortViewModel.class);
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_done, menu);
        this.f57670e = menu.findItem(R.id.common_done);
        ih();
        hh();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) throws Throwable {
        if (menuItem.getItemId() == R.id.common_done) {
            this.f57666a.s(this.f57668c.o());
            fh();
        }
        finish();
        return super.onOptionsItemSelected(menuItem);
    }
}
