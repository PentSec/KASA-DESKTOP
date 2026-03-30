package com.tplink.iot.view.home.nextevent;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.NextEventListAdapter;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.viewmodel.home.nextevent.NextEventViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.c;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.decoration.CommonDividerItemDecoration;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class NextEventListActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NextEventListAdapter f50937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NextEventViewModel f50938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f50939c = null;

    class a implements Observer<List<ThingNextEvent>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ThingNextEvent> list) {
            f0.j();
            NextEventListActivity.this.f50937a.p(list);
        }
    }

    private void fh() {
        if (getIntent() != null) {
            this.f50939c = getIntent().getStringExtra("family_id");
            qb0.a.f("family_id", this.f50939c + "");
        }
    }

    public static void gh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) NextEventListActivity.class);
        intent.putExtra("family_id", str);
        context.startActivity(intent);
    }

    private void hh() {
        f0.z(this, null, true);
        this.f50938b.v().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_next_event_list);
        this.f50938b = (NextEventViewModel) ViewModelProviders.of(this).get(NextEventViewModel.class);
        setToolbarTitle(R.string.plug_next_event);
        fh();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f50937a = new NextEventListAdapter(this);
        if (m.i()) {
            findViewById(R.id.root_view).setBackgroundColor(getResources().getColor(R.color.kasa_common_background));
            recyclerView.addItemDecoration(new CommonDividerItemDecoration(this, 1, R.drawable.kasa_next_event_divider_grey, false));
            int iA = c.a(this, 16.0f);
            recyclerView.setPadding(0, iA, 0, iA);
            findViewById(R.id.v_divider).setVisibility(4);
        }
        recyclerView.setAdapter(this.f50937a);
        hh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        f0.j();
        this.f50938b.z();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f50938b.u(this.f50939c);
    }
}
