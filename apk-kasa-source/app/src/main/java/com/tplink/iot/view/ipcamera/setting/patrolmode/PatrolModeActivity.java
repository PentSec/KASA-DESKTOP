package com.tplink.iot.view.ipcamera.setting.patrolmode;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.patrol.MarkPositionAdapter;
import com.tplink.iot.databinding.ActivityPatrolModeBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import g80.i;
import org.apache.commons.lang.b;
import uo.h;

/* JADX INFO: loaded from: classes5.dex */
public class PatrolModeActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityPatrolModeBinding f54551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PatrolModeViewModel f54552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MarkPositionAdapter f54553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemTouchHelper f54554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ToastTipBarView f54555g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f54556i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckBox f54557k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.disposables.a f54558o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ItemTouchHelper.Callback f54559p = new a();

    private void initData() {
        this.f54558o = new io.reactivex.disposables.a();
        this.f54549a = getIntent().getStringExtra("device_id_md5");
        this.f54550b = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f54549a;
        if (str == null) {
            str = "";
        }
        PatrolModeViewModel patrolModeViewModel = (PatrolModeViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(PatrolModeViewModel.class);
        this.f54552d = patrolModeViewModel;
        patrolModeViewModel.J(this.f54550b);
        this.f54552d.F();
        MarkPositionAdapter markPositionAdapter = new MarkPositionAdapter(this.f54549a, this, this.f54552d);
        this.f54553e = markPositionAdapter;
        markPositionAdapter.v();
        this.f54554f = new ItemTouchHelper(this.f54559p);
    }

    private void initView() {
        ActivityPatrolModeBinding activityPatrolModeBinding = (ActivityPatrolModeBinding) DataBindingUtil.setContentView(this, R.layout.activity_patrol_mode);
        this.f54551c = activityPatrolModeBinding;
        activityPatrolModeBinding.d(this);
        this.f54551c.e(this.f54552d);
        this.f54551c.f28655o.setNavigationOnClickListener(new View.OnClickListener() { // from class: kw.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81630a.rh(view);
            }
        });
        ActivityPatrolModeBinding activityPatrolModeBinding2 = this.f54551c;
        this.f54557k = activityPatrolModeBinding2.f28653i;
        ToastTipBarView toastTipBarView = activityPatrolModeBinding2.f28654k;
        this.f54555g = toastTipBarView;
        toastTipBarView.setArrowRightVisible(true);
        ImageView imageView = (ImageView) this.f54555g.findViewById(R.id.iv_arrow_right);
        this.f54556i = imageView;
        imageView.setOnClickListener(this);
        this.f54551c.f28657q.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f54551c.f28657q.setAdapter(this.f54553e);
        this.f54554f.attachToRecyclerView(this.f54551c.f28657q);
        this.f54555g.c();
    }

    private void lh() {
        this.f54552d.f61349g.observe(this, new Observer() { // from class: kw.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81631a.mh((Boolean) obj);
            }
        });
        this.f54552d.f61346d.observe(this, new Observer() { // from class: kw.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81632a.nh((Boolean) obj);
            }
        });
        this.f54552d.f61347e.observe(this, new Observer() { // from class: kw.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81633a.oh((Boolean) obj);
            }
        });
        this.f54552d.f61350i.observe(this, new Observer() { // from class: kw.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81634a.ph((String) obj);
            }
        });
        this.f54552d.f61348f.observe(this, new Observer() { // from class: kw.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81635a.qh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        this.f54557k.setChecked(bool.booleanValue());
        this.f54551c.f28652g.setVisibility(b.d(bool) ? 0 : 8);
        this.f54551c.f28646a.setVisibility(b.d(bool) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(Boolean bool) {
        if (bool.booleanValue()) {
            this.f54551c.f28651f.b();
        } else {
            this.f54551c.f28651f.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f54555g.setMessage(str);
        this.f54555g.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(Boolean bool) {
        this.f54552d.f61352o.set(bool.booleanValue());
        if (bool.booleanValue()) {
            this.f54551c.f28650e.setAlpha(0.5f);
            this.f54551c.f28653i.setClickable(false);
            this.f54554f.attachToRecyclerView(this.f54551c.f28657q);
            this.f54551c.f28658r.setText(getString(R.string.common_done));
            this.f54551c.f28648c.setVisibility(4);
            this.f54553e.o();
            return;
        }
        this.f54551c.f28650e.setAlpha(1.0f);
        this.f54551c.f28653i.setClickable(true);
        this.f54554f.attachToRecyclerView(null);
        this.f54551c.f28658r.setText(getString(R.string.patrol_position_recorder));
        this.f54551c.f28648c.setVisibility(0);
        this.f54553e.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(View view) {
        finish();
    }

    public static void sh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) PatrolModeActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void th(boolean z11) {
        h.z(this.f54549a, z11, this.f54552d.E(), this.f54552d.H(), this.f54552d.G());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_arrow_right /* 2131364952 */:
                this.f54555g.c();
                break;
            case R.id.ll_add_mark_point /* 2131366020 */:
                if (!i.j(this.f54552d.f61349g)) {
                    int I = this.f54552d.I();
                    if (I >= 1 && I <= 8) {
                        MarkPositionEditActivity.ih(this, this.f54549a, I, true);
                        break;
                    }
                } else {
                    this.f54552d.f61350i.postValue(getString(R.string.can_not_add_viewpoint_note));
                    break;
                }
                break;
            case R.id.patrol_mode_schedule /* 2131366919 */:
                PatrolModeScheduleActivity.lh(this, this.f54549a, this.f54550b);
                break;
            case R.id.patrol_mode_switch /* 2131366925 */:
                th(!i.j(this.f54552d.f61349g));
                this.f54552d.V();
                break;
            case R.id.tv_sort_or_done /* 2131369996 */:
                this.f54552d.B(this.f54553e.r());
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        lh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f54553e.v();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f54552d.J(this.f54550b);
        this.f54555g.c();
    }

    class a extends ItemTouchHelper.Callback {
        a() {
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
            viewHolder.itemView.setScaleX(1.0f);
            viewHolder.itemView.setScaleY(1.0f);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
            PatrolModeActivity.this.f54553e.p(viewHolder, viewHolder2);
            return true;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(@Nullable RecyclerView.ViewHolder viewHolder, int i11) {
            super.onSelectedChanged(viewHolder, i11);
            if (viewHolder != null) {
                viewHolder.itemView.setScaleX(1.1f);
                viewHolder.itemView.setScaleY(1.1f);
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        }
    }
}
