package com.tplink.iot.view.home;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.DeviceMoveAdapter;
import com.tplink.iot.adapter.home.DeviceMoveSelectMenuAdapter;
import com.tplink.iot.adapter.home.HomeFamilySelectBean;
import com.tplink.iot.viewmodel.home.DeviceMoveViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.DropDownView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import nt.d;
import nt.e;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceMoveActivity extends BaseActivity implements DeviceMoveAdapter.b, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceMoveAdapter f50582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceMoveViewModel f50583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f50584c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f50588g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f50589i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f50591o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f50585d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f50586e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<HomeFamilySelectBean> f50587f = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DropDownView f50590k = null;

    class a implements DropDownView.d {

        /* JADX INFO: renamed from: com.tplink.iot.view.home.DeviceMoveActivity$a$a, reason: collision with other inner class name */
        class C0389a extends AnimatorListenerAdapter {
            C0389a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DeviceMoveActivity.this.f50590k.setVisibility(4);
            }
        }

        a() {
        }

        @Override // com.tplink.libtpcontrols.DropDownView.d
        public void a() {
            DeviceMoveActivity.this.f50590k.setVisibility(0);
            ObjectAnimator.ofFloat(DeviceMoveActivity.this.f50589i, View.ROTATION.getName(), 180.0f).start();
        }

        @Override // com.tplink.libtpcontrols.DropDownView.d
        public void b() {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(DeviceMoveActivity.this.f50589i, View.ROTATION.getName(), -180.0f, 0.0f);
            objectAnimatorOfFloat.addListener(new C0389a());
            objectAnimatorOfFloat.start();
        }
    }

    class b implements DeviceMoveSelectMenuAdapter.b {
        b() {
        }

        @Override // com.tplink.iot.adapter.home.DeviceMoveSelectMenuAdapter.b
        public void c(View view, int i11) {
            if (DeviceMoveActivity.this.f50590k.m()) {
                DeviceMoveActivity.this.f50590k.h();
            }
            DeviceMoveActivity deviceMoveActivity = DeviceMoveActivity.this;
            deviceMoveActivity.jh((HomeFamilySelectBean) deviceMoveActivity.f50587f.get(i11));
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                DeviceMoveActivity.this.sh();
            } else {
                DeviceMoveActivity.this.finish();
            }
        }
    }

    private void initView() {
        this.f50588g = (TextView) findViewById(R.id.toolbar_title);
        this.f50590k = (DropDownView) findViewById(R.id.drop_down_view);
        this.f50589i = (ImageView) findViewById(R.id.collapsed_header_arrow);
        this.f50591o = (TextView) findViewById(R.id.tv_no_room);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        DeviceMoveAdapter deviceMoveAdapter = new DeviceMoveAdapter(this);
        this.f50582a = deviceMoveAdapter;
        deviceMoveAdapter.o(this);
        recyclerView.setAdapter(this.f50582a);
        ph();
        rh(this.f50583b.A());
        qh(this.f50584c.c());
        this.f50588g.setOnClickListener(this);
        this.f50589i.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh(HomeFamilySelectBean homeFamilySelectBean) {
        this.f50584c = this.f50583b.u(homeFamilySelectBean.getFamilyId());
        ph();
        qh(this.f50584c.c());
    }

    private List<HomeFamilySelectBean> kh() {
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.f50583b.s()) {
            HomeFamilySelectBean homeFamilySelectBean = new HomeFamilySelectBean();
            homeFamilySelectBean.setFamilyId(dVar.b());
            if (dVar.a() && TextUtils.isEmpty(dVar.c())) {
                homeFamilySelectBean.setFamilyName(getString(R.string.home_default_family));
            } else {
                homeFamilySelectBean.setFamilyName(dVar.c());
            }
            homeFamilySelectBean.setSelected(nh(dVar));
            if (homeFamilySelectBean.isSelected()) {
                arrayList.add(0, homeFamilySelectBean);
            } else {
                arrayList.add(homeFamilySelectBean);
            }
        }
        return arrayList;
    }

    private void lh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50584c = this.f50583b.u(intent.getStringExtra("family_id"));
            Bundle extras = intent.getExtras();
            if (extras != null) {
                List list = (List) extras.getSerializable("device_id_list");
                if (list != null && !list.isEmpty()) {
                    this.f50585d.addAll(list);
                }
                List list2 = (List) extras.getSerializable("group_id_list");
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                this.f50586e.addAll(list2);
            }
        }
    }

    private void mh() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.home_pop_view_layout, (ViewGroup) null, false);
        viewInflate.findViewById(R.id.layout_home_setting).setVisibility(8);
        this.f50590k.setExpandedView(viewInflate);
        this.f50590k.setDropDownListener(new a());
        this.f50587f = kh();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycle_view);
        DeviceMoveSelectMenuAdapter deviceMoveSelectMenuAdapter = new DeviceMoveSelectMenuAdapter(this, this.f50587f);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(deviceMoveSelectMenuAdapter);
        deviceMoveSelectMenuAdapter.o(new b());
    }

    private boolean nh(d dVar) {
        d dVar2 = this.f50584c;
        if (dVar2 == null || dVar2.b() == null) {
            return false;
        }
        return this.f50584c.b().equals(dVar.b());
    }

    public static void oh(Context context, String str, List<String> list, List<String> list2) {
        Intent intent = new Intent(context, (Class<?>) DeviceMoveActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_id_list", (Serializable) list);
        bundle.putSerializable("group_id_list", (Serializable) list2);
        intent.putExtras(bundle);
        intent.putExtra("family_id", str);
        context.startActivity(intent);
    }

    private void ph() {
        List<e> listD = this.f50584c.d();
        this.f50582a.n(listD);
        if (listD == null || listD.isEmpty()) {
            this.f50591o.setVisibility(0);
        } else {
            this.f50591o.setVisibility(8);
        }
    }

    private void qh(String str) {
        if (TextUtils.isEmpty(str)) {
            setToolbarTitle(getString(R.string.home_default_family));
        } else {
            setToolbarTitle(str);
        }
    }

    private void rh(boolean z11) {
        if (z11) {
            this.f50589i.setVisibility(0);
            this.f50588g.setEnabled(true);
        } else {
            this.f50589i.setVisibility(8);
            this.f50588g.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void th() {
        this.f50583b.y().observe(this, new c());
    }

    @Override // com.tplink.iot.adapter.home.DeviceMoveAdapter.b
    public void hc(e eVar) {
        f0.w(this);
        this.f50583b.F(this.f50584c.b(), eVar.b(), this.f50585d, this.f50586e);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.toolbar_title || view.getId() == R.id.collapsed_header_arrow) {
            if (this.f50590k.m()) {
                this.f50590k.h();
            } else {
                this.f50590k.j();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_device_move);
        this.f50583b = (DeviceMoveViewModel) ViewModelProviders.of(this).get(DeviceMoveViewModel.class);
        lh();
        initView();
        mh();
        th();
    }
}
