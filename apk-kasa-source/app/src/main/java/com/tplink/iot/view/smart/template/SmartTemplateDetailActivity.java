package com.tplink.iot.view.smart.template;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.bumptech.glide.request.g;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.adapter.smart.SmartTaskAdapter;
import com.tplink.iot.adapter.smart.SmartTriggerAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.smart.SmartFragment;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.view.smart.utils.i;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.SmartTemplateViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import g80.u;
import java.util.Iterator;
import java.util.List;
import uo.w;

/* JADX INFO: loaded from: classes5.dex */
public class SmartTemplateDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Button f57725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f57726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f57727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinearLayout f57728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CollapsingToolbarLayout f57729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartTemplateViewModel f57730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ActionSetupViewModel f57731g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SmartTriggerAdapter f57735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SmartTaskAdapter f57736q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57732i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SmartTemplate f57733k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SmartInfo f57734o = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57737r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f57738s = 100;

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.template_toolbar);
        toolbar.setNavigationIcon(2131234076);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: dy.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f74869a.kh(view);
            }
        });
        this.f57729e = (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar_layout);
        this.f57725a = (Button) findViewById(R.id.btn_template_apply);
        this.f57726b = (Button) findViewById(R.id.btn_template_edit);
        this.f57727c = (Button) findViewById(R.id.btn_template_create);
        this.f57728d = (LinearLayout) findViewById(R.id.ll_multi_buttons);
        vh(false);
        this.f57735p = new SmartTriggerAdapter(this, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cy_template_schedules);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.f57735p);
        recyclerView.setNestedScrollingEnabled(false);
        this.f57736q = new SmartTaskAdapter(this, true);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.cy_template_things_trigger);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        recyclerView2.setAdapter(this.f57736q);
        recyclerView2.setNestedScrollingEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(View view) {
        w.b(this.f57733k.getName());
        startActivityForResult(SmartActionDetailActivity.INSTANCE.e(this, this.f57732i, this.f57737r, true), 234);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(View view) {
        f0.w(this);
        w.a(this.f57733k.getName());
        this.f57734o = this.f57731g.C(this.f57733k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(List list) {
        int i11 = this.f57732i;
        if (i11 >= 0 && i11 < this.f57730f.A().size()) {
            this.f57733k = this.f57730f.A().get(this.f57732i);
        }
        rh(this.f57733k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(IoTDataWrapper ioTDataWrapper) {
        f0.j();
        if (ioTDataWrapper != null && ((Integer) ioTDataWrapper.getData()).intValue() == 0) {
            f0.P(this, null);
            th();
        } else {
            if (ioTDataWrapper == null) {
                h.B(this);
                return;
            }
            int iA = u.a(ioTDataWrapper.getThrowable());
            if (iA == 15015) {
                h.D(this);
            } else {
                i.e(this, iA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.f57731g.L(this.f57734o);
        } else {
            f0.j();
            h.B(this);
        }
    }

    public static Intent qh(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) SmartTemplateDetailActivity.class);
        intent.putExtra("template_item_index", i11);
        return intent;
    }

    private void rh(@Nullable SmartTemplate smartTemplate) {
        if (smartTemplate == null) {
            finish();
            return;
        }
        if (smartTemplate.getTriggerSetting() == null || smartTemplate.getTriggerSetting().isManual()) {
            this.f57737r = 3;
            this.f57738s = 100;
        } else {
            this.f57737r = 4;
            this.f57738s = 200;
        }
        this.f57729e.setTitle(h.r(smartTemplate) ? getString(R.string.smart_automation) : smartTemplate.getTitle());
        ((TextView) findViewById(R.id.tv_sub_toolbar)).setText(smartTemplate.getSubTitle());
        ((TextView) findViewById(R.id.tv_template_name)).setText(smartTemplate.getName());
        ImageView imageView = (ImageView) findViewById(R.id.back_drop);
        c.u(imageView.getContext()).v(smartTemplate.getTitleDetailImgUrl()).d(new g().g0(R.mipmap.smart_bg_shadow_rect).n(R.mipmap.smart_bg_shadow_rect).k().j(com.bumptech.glide.load.engine.h.f2867d)).I0(imageView);
        SmartTrigger smartTriggerB = com.tplink.iot.view.smart.utils.c.b(smartTemplate.getTriggerSetting());
        SmartAction smartActionA = com.tplink.iot.view.smart.utils.c.a(smartTemplate.getActionSetting());
        this.f57735p.E(smartTriggerB);
        this.f57736q.C(smartActionA);
        this.f57736q.D(smartTemplate.getMarketingUrls());
        boolean z11 = false;
        if (smartTemplate.getTriggerSetting() != null && !smartTemplate.getTriggerSetting().isManual()) {
            this.f57731g.M0(false);
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: dy.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f74870a.lh(view);
            }
        };
        this.f57726b.setOnClickListener(onClickListener);
        this.f57727c.setOnClickListener(onClickListener);
        List<ThingInfo> value = this.f57730f.u().getValue();
        if (value != null && !value.isEmpty() && smartTemplate.getActionSetting() != null) {
            boolean z12 = false;
            for (SmartThingAction smartThingAction : smartTemplate.getActionSetting().getThings()) {
                Iterator<ThingInfo> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ThingInfo next = it.next();
                        if (com.tplink.iot.view.smart.utils.c.f(smartThingAction.getCategory(), next) && this.f57731g.X0(next.getThingModelId(), smartThingAction, next.getThingName())) {
                            this.f57725a.setOnClickListener(new View.OnClickListener() { // from class: dy.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    this.f74871a.mh(view);
                                }
                            });
                            z12 = true;
                            break;
                        }
                    }
                }
            }
            z11 = z12;
        }
        vh(z11);
    }

    private void sh() {
        this.f57730f.t();
        this.f57730f.s();
    }

    private void th() {
        setResult(-1, SmartFragment.le(this.f57738s));
        finish();
    }

    private void uh() {
        this.f57730f.B().observe(this, new Observer() { // from class: dy.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74866a.nh((List) obj);
            }
        });
        this.f57731g.c0().observe(this, new Observer() { // from class: dy.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74867a.oh((IoTDataWrapper) obj);
            }
        });
        this.f57731g.u0().observe(this, new Observer() { // from class: dy.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74868a.ph((Boolean) obj);
            }
        });
    }

    private void vh(boolean z11) {
        this.f57728d.setVisibility(z11 ? 0 : 8);
        this.f57727c.setVisibility(z11 ? 8 : 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 234 && i12 == -1) {
            th();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_smart_template_detail);
        j.P(this, findViewById(R.id.template_toolbar));
        this.f57730f = (SmartTemplateViewModel) ViewModelProviders.of(this).get(SmartTemplateViewModel.class);
        this.f57731g = (ActionSetupViewModel) ViewModelProviders.of(this).get(ActionSetupViewModel.class);
        if (getIntent() != null) {
            this.f57732i = getIntent().getIntExtra("template_item_index", 0);
        } else {
            finish();
        }
        initView();
        uh();
        sh();
    }
}
