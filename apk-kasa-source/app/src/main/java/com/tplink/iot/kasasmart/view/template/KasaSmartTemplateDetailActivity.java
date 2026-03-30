package com.tplink.iot.kasasmart.view.template;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartTaskAdapter;
import com.tplink.iot.adapter.smart.SmartTriggerAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.kasasmart.model.KasaSceneTemplateBean;
import com.tplink.iot.view.smart.SmartFragment;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.SmartTemplateViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import g80.u;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSmartTemplateDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Button f46149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f46150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f46151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinearLayout f46152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartTemplateViewModel f46153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ActionSetupViewModel f46154f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f46156i;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SmartTriggerAdapter f46160q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SmartTaskAdapter f46161r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f46155g = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SmartTemplate f46157k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SmartInfo f46158o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private KasaSceneTemplateBean f46159p = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f46162s = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f46163v = 100;

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f46156i = toolbar;
        toolbar.setNavigationIcon(R.mipmap.back);
        setSupportActionBar(this.f46156i);
        this.f46156i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasasmart.view.template.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46172a.kh(view);
            }
        });
        this.f46149a = (Button) findViewById(R.id.btn_template_apply);
        this.f46150b = (Button) findViewById(R.id.btn_template_edit);
        this.f46151c = (Button) findViewById(R.id.btn_template_create);
        this.f46152d = (LinearLayout) findViewById(R.id.ll_multi_buttons);
        xh(false);
        this.f46160q = new SmartTriggerAdapter(this, true, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cy_template_schedules);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.f46160q);
        recyclerView.setNestedScrollingEnabled(false);
        this.f46161r = new SmartTaskAdapter(this, true, true);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.cy_template_things_trigger);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        recyclerView2.setAdapter(this.f46161r);
        recyclerView2.setNestedScrollingEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(View view) {
        startActivityForResult(SmartActionDetailActivity.INSTANCE.e(this, this.f46155g, this.f46162s, true), 234);
        rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(View view) {
        f0.w(this);
        this.f46158o = this.f46154f.C(this.f46157k);
        qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(List list) {
        int i11 = this.f46155g;
        if (i11 >= 0 && i11 < this.f46153e.A().size()) {
            this.f46157k = this.f46153e.A().get(this.f46155g);
        }
        th(this.f46157k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(IoTDataWrapper ioTDataWrapper) {
        f0.j();
        if (ioTDataWrapper != null && ((Integer) ioTDataWrapper.getData()).intValue() == 0) {
            f0.P(this, null);
            vh();
        } else if (ioTDataWrapper == null) {
            com.tplink.iot.view.smart.utils.h.B(this);
        } else if (u.a(ioTDataWrapper.getThrowable()) == 15015) {
            com.tplink.iot.view.smart.utils.h.D(this);
        } else {
            com.tplink.iot.view.smart.utils.h.B(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.f46154f.L(this.f46158o);
        } else {
            f0.j();
            com.tplink.iot.view.smart.utils.h.B(this);
        }
    }

    private void qh() {
        KasaSceneTemplateBean kasaSceneTemplateBean = this.f46159p;
        if (kasaSceneTemplateBean != null) {
            zo.a.i(kasaSceneTemplateBean.getRecommendName());
        }
    }

    private void rh() {
        KasaSceneTemplateBean kasaSceneTemplateBean = this.f46159p;
        if (kasaSceneTemplateBean != null) {
            zo.a.k(kasaSceneTemplateBean.getRecommendName());
        }
    }

    public static Intent sh(Context context, int i11) {
        Intent intent = new Intent(context, (Class<?>) KasaSmartTemplateDetailActivity.class);
        intent.putExtra("template_item_index", i11);
        return intent;
    }

    private void th(@Nullable SmartTemplate smartTemplate) {
        if (smartTemplate == null) {
            finish();
            return;
        }
        int i11 = this.f46155g;
        if (i11 >= 0 && i11 < this.f46153e.w().size()) {
            this.f46159p = this.f46153e.w().get(this.f46155g);
        }
        if (smartTemplate.getTriggerSetting() == null || smartTemplate.getTriggerSetting().isManual()) {
            this.f46162s = 3;
            this.f46163v = 100;
        } else {
            this.f46162s = 4;
            this.f46163v = 200;
        }
        this.f46156i.setTitle(com.tplink.iot.view.smart.utils.h.r(smartTemplate) ? getString(R.string.smart_automation) : smartTemplate.getTitle());
        ((TextView) findViewById(R.id.tv_description)).setText(smartTemplate.getSubTitle());
        ((TextView) findViewById(R.id.tv_template_name)).setText(smartTemplate.getName());
        SmartTrigger smartTriggerB = com.tplink.iot.view.smart.utils.c.b(smartTemplate.getTriggerSetting());
        SmartAction smartActionA = com.tplink.iot.view.smart.utils.c.a(smartTemplate.getActionSetting());
        this.f46160q.E(smartTriggerB);
        this.f46161r.C(smartActionA);
        this.f46161r.D(smartTemplate.getMarketingUrls());
        boolean z11 = false;
        if (smartTemplate.getTriggerSetting() != null && !smartTemplate.getTriggerSetting().isManual()) {
            this.f46154f.M0(false);
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.kasasmart.view.template.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46176a.lh(view);
            }
        };
        this.f46150b.setOnClickListener(onClickListener);
        this.f46151c.setOnClickListener(onClickListener);
        List<ThingInfo> value = this.f46153e.u().getValue();
        if (value != null && !value.isEmpty() && smartTemplate.getActionSetting() != null) {
            boolean z12 = false;
            for (SmartThingAction smartThingAction : smartTemplate.getActionSetting().getThings()) {
                Iterator<ThingInfo> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ThingInfo next = it.next();
                        if (com.tplink.iot.view.smart.utils.c.f(smartThingAction.getCategory(), next) && this.f46154f.X0(next.getThingModelId(), smartThingAction, next.getThingName())) {
                            this.f46149a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasasmart.view.template.g
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    this.f46177a.mh(view);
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
        xh(z11);
    }

    private void uh() {
        this.f46153e.t();
        this.f46153e.s();
    }

    private void vh() {
        setResult(-1, SmartFragment.le(this.f46163v));
        finish();
    }

    private void wh() {
        this.f46153e.B().observe(this, new Observer() { // from class: com.tplink.iot.kasasmart.view.template.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f46173a.nh((List) obj);
            }
        });
        this.f46154f.c0().observe(this, new Observer() { // from class: com.tplink.iot.kasasmart.view.template.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f46174a.oh((IoTDataWrapper) obj);
            }
        });
        this.f46154f.u0().observe(this, new Observer() { // from class: com.tplink.iot.kasasmart.view.template.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f46175a.ph((Boolean) obj);
            }
        });
    }

    private void xh(boolean z11) {
        this.f46152d.setVisibility(z11 ? 0 : 8);
        this.f46151c.setVisibility(z11 ? 8 : 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 234 && i12 == -1) {
            vh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_smart_template_detail_card_ui);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.toolbar));
        this.f46153e = (SmartTemplateViewModel) ViewModelProviders.of(this).get(SmartTemplateViewModel.class);
        this.f46154f = (ActionSetupViewModel) ViewModelProviders.of(this).get(ActionSetupViewModel.class);
        if (getIntent() != null) {
            this.f46155g = getIntent().getIntExtra("template_item_index", 0);
        } else {
            finish();
        }
        initView();
        wh();
        uh();
    }
}
