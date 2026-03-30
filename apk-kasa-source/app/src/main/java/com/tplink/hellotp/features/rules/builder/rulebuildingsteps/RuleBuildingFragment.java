package com.tplink.hellotp.features.rules.builder.rulebuildingsteps;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.google.gson.JsonSyntaxException;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RulePickerActivity;
import com.tplink.hellotp.features.scene.SceneImageResolver;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.scenes.impl.IOTScene;
import java.util.List;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RuleBuildingFragment extends TPFragment implements yl.a {
    public static final String L = "RuleBuildingFragment";
    private static int M = 2;
    private Schedule B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected zl.a f20340g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<zl.b> f20341i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected RouterRuleType f20342k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Toolbar f20343o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ButtonPlus f20344p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected yl.b f20345q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20346r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected DeviceImageResolver f20347s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.tplink.hellotp.features.scene.d f20348v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.tplink.hellotp.features.rules.d f20349w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected String f20350x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected String f20351y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Long f20352z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ListView f20339f = null;
    private int A = 0;
    private View.OnClickListener H = new b();
    private AdapterView.OnItemClickListener I = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            yl.b bVar = RuleBuildingFragment.this.f20345q;
            if (bVar != null) {
                bVar.L();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            yl.b bVar = RuleBuildingFragment.this.f20345q;
            if (bVar != null) {
                bVar.K();
            }
        }
    }

    class c implements AdapterView.OnItemClickListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (view.isEnabled()) {
                RuleBuildingFragment.this.f20346r = i11;
                RuleBuildingFragment ruleBuildingFragment = RuleBuildingFragment.this;
                ruleBuildingFragment.Wd(((zl.b) ruleBuildingFragment.f20341i.get(i11)).d());
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20357b;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f20357b = iArr;
            try {
                iArr[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20357b[RouterRuleType.TIMER_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[RuleBuildingType.values().length];
            f20356a = iArr2;
            try {
                iArr2[RuleBuildingType.RULE_BUILDING_STEP_SCENE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20356a[RuleBuildingType.RULE_BUILDING_STEP_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20356a[RuleBuildingType.RULE_BUILDING_STEP_DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20356a[RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20356a[RuleBuildingType.RULE_BUILDING_STEP_TIMER.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static RuleBuildingFragment Gd(RouterRuleType routerRuleType) {
        Bundle bundle = new Bundle();
        bundle.putString("RuleCreationStepsFragment.ROUTER_RULE_TYPE_ARG", routerRuleType.getValue());
        RuleBuildingFragment ruleBuildingFragment = new RuleBuildingFragment();
        ruleBuildingFragment.setArguments(bundle);
        return ruleBuildingFragment;
    }

    private void Od() {
        Toolbar toolbar = this.f20343o;
        if (toolbar == null || this.f20342k == null) {
            return;
        }
        toolbar.setNavigationIcon(h.icon_back);
        ((TextView) this.f21518b.findViewById(i.tool_bar_title)).setText(vl.b.d(this.f20342k));
        this.f20343o.setNavigationOnClickListener(new a());
    }

    private void fe(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        Ed(this.f20341i.get(this.f20346r).d(), intent, this.f20341i.get(this.f20346r));
        this.f20340g.a(this.f20341i);
        Ld(this.f20340g.b(M));
    }

    protected void Ad(DeviceContext deviceContext, RuleBuildingType ruleBuildingType) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof vl.d)) {
            return;
        }
        vl.d dVar = (vl.d) this.f20345q.getBuilder();
        int i11 = d.f20356a[ruleBuildingType.ordinal()];
        if (i11 == 2) {
            dVar.o(deviceContext);
            return;
        }
        if (i11 != 3) {
            return;
        }
        int i12 = d.f20357b[this.f20342k.ordinal()];
        if (i12 == 1) {
            dVar.h(deviceContext, this.f20342k);
        } else {
            if (i12 != 2) {
                return;
            }
            dVar.o(deviceContext);
            dVar.h(deviceContext, this.f20342k);
        }
    }

    protected void Cd(Schedule schedule) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof vl.d)) {
            return;
        }
        ((vl.d) this.f20345q.getBuilder()).r(schedule, this.f20349w.l());
    }

    protected void Dd(Long l11) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof vl.d)) {
            return;
        }
        ((vl.d) this.f20345q.getBuilder()).l(l11);
    }

    protected void Ed(RuleBuildingType ruleBuildingType, Intent intent, zl.b bVar) {
        String alias;
        String strB;
        Drawable drawable;
        Drawable drawable2;
        String string;
        DeviceContext deviceContext;
        String string2;
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        int i11 = h.icon_edit_blue;
        int i12 = d.f20356a[ruleBuildingType.ordinal()];
        if (i12 != 1) {
            alias = null;
            alias = null;
            Drawable drawable3 = null;
            alias = null;
            StateListDrawable stateListDrawableA = null;
            if (i12 == 2 || i12 == 3) {
                try {
                    deviceContext = (DeviceContext) JsonUtils.c(intent.getExtras().getString("EXTRA_SELECTED_DEVICE_DATA"), DeviceContextImpl.class);
                    if (ruleBuildingType.equals(RuleBuildingType.RULE_BUILDING_STEP_SENSOR)) {
                        this.f20351y = deviceContext.getDeviceId();
                    } else {
                        this.f20350x = deviceContext.getDeviceId();
                    }
                    string2 = intent.getExtras().getString("EXTRA_RULE_ITEM_TITLE");
                    try {
                        string = getString(intent.getExtras().getInt("EXTRA_RULE_ITEM_DETAIL"));
                    } catch (JsonSyntaxException e11) {
                        e = e11;
                        string = null;
                        drawable2 = null;
                    }
                } catch (JsonSyntaxException e12) {
                    e = e12;
                    string = null;
                    drawable2 = null;
                }
                try {
                    stateListDrawableA = this.f20347s.a(deviceContext);
                    Ad(deviceContext, ruleBuildingType);
                    drawable2 = stateListDrawableA;
                    alias = string2;
                } catch (JsonSyntaxException e13) {
                    e = e13;
                    drawable2 = stateListDrawableA;
                    alias = string2;
                    r.b(L, e.getMessage());
                }
            } else if (i12 == 4) {
                try {
                    Schedule schedule = (Schedule) JsonUtils.c(intent.getExtras().getString("EXTRA_KEY_SCHEDULE"), Schedule.class);
                    this.B = schedule;
                    String strC = zl.c.c(getActivity(), schedule);
                    try {
                        strB = zl.c.d(getActivity(), schedule.getWday());
                        try {
                            drawable3 = ContextCompat.getDrawable(getContext(), h.icon_timer_blue);
                            Cd(schedule);
                            alias = strC;
                            string = strB;
                            drawable2 = drawable3;
                        } catch (JsonSyntaxException e14) {
                            e = e14;
                            Drawable drawable4 = drawable3;
                            alias = strC;
                            drawable = drawable4;
                            r.b(L, e.getMessage());
                            String str = strB;
                            drawable2 = drawable;
                            string = str;
                        }
                    } catch (JsonSyntaxException e15) {
                        e = e15;
                        strB = null;
                        alias = strC;
                        drawable = null;
                    }
                } catch (JsonSyntaxException e16) {
                    e = e16;
                    drawable = null;
                    strB = null;
                }
            } else if (i12 != 5) {
                string = null;
                drawable2 = null;
            } else {
                int i13 = intent.getExtras().getInt("EXTRA_KEY_AUTO_OFF_MINS");
                alias = getResources().getString(p.timer_auto_off);
                this.A = i13;
                string = zl.c.a(getActivity(), i13);
                drawable2 = ContextCompat.getDrawable(getContext(), h.icon_timer_blue);
                yd(i13);
            }
            bVar.m(alias);
            bVar.l(string);
            bVar.j(i11);
            bVar.k(drawable2);
        }
        Long lValueOf = Long.valueOf(intent.getExtras().getLong("EXTRA_SCENE_ID"));
        this.f20352z = lValueOf;
        IOTScene iOTSceneD = this.f20348v.d(lValueOf);
        alias = iOTSceneD.getAlias();
        strB = zl.c.b(getActivity(), iOTSceneD.getControls().size());
        drawable = ContextCompat.getDrawable(getContext(), SceneImageResolver.a(iOTSceneD.getImageUrl()));
        Dd(lValueOf);
        String str2 = strB;
        drawable2 = drawable;
        string = str2;
        bVar.m(alias);
        bVar.l(string);
        bVar.j(i11);
        bVar.k(drawable2);
    }

    @Override // yl.a
    public int K() {
        return i.button_complete;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ld(boolean z11) {
        Resources resources;
        int i11;
        this.f20344p.setEnabled(z11);
        ButtonPlus buttonPlus = this.f20344p;
        if (z11) {
            resources = getResources();
            i11 = f.theme_lt_blue;
        } else {
            resources = getResources();
            i11 = f.pinkish_grey;
        }
        buttonPlus.setBackgroundColor(resources.getColor(i11));
    }

    protected void Sd(String str, RuleBuildingType ruleBuildingType) {
        if (TextUtils.isEmpty(str)) {
            RulePickerActivity.Nh(getActivity(), ruleBuildingType);
        } else {
            RulePickerActivity.Oh(getActivity(), ruleBuildingType, str);
        }
    }

    protected void Wd(RuleBuildingType ruleBuildingType) {
        int i11 = d.f20356a[ruleBuildingType.ordinal()];
        if (i11 == 1) {
            Sd(String.valueOf(this.f20352z), ruleBuildingType);
            return;
        }
        if (i11 == 2) {
            Sd(this.f20351y, ruleBuildingType);
            return;
        }
        if (i11 == 3) {
            Sd(this.f20350x, ruleBuildingType);
            return;
        }
        if (i11 == 4) {
            ce(this.B);
        } else if (i11 == 5 && !TextUtils.isEmpty(this.f20350x)) {
            RulePickerActivity.Lh(getActivity(), ruleBuildingType, this.f20350x, this.A);
        }
    }

    protected void ce(Schedule schedule) {
        if (schedule == null) {
            RulePickerActivity.Qh(getActivity(), RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE);
        } else {
            RulePickerActivity.Rh(getActivity(), RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE, schedule);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void de(int i11) {
        this.f20346r = i11;
    }

    @Override // yl.a
    public String f() {
        return L;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        pn.b.u().n(this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_rule_building_steps, viewGroup, false);
        if (getArguments() != null && getArguments().containsKey("RuleCreationStepsFragment.ROUTER_RULE_TYPE_ARG")) {
            this.f20342k = RouterRuleType.valueOf(getArguments().getString("RuleCreationStepsFragment.ROUTER_RULE_TYPE_ARG"));
        }
        this.f20343o = (Toolbar) this.f21518b.findViewById(i.toolbar);
        Od();
        this.f20347s = new DeviceImageResolver(PortraitManager.D(getActivity()), getResources(), getActivity());
        this.f20348v = this.f21517a.n().a();
        this.f20349w = this.f21517a.m().a();
        this.f20344p = (ButtonPlus) this.f21518b.findViewById(i.button_complete);
        Ld(false);
        this.f20344p.setOnClickListener(this.H);
        ListView listView = (ListView) this.f21518b.findViewById(i.listview);
        this.f20339f = listView;
        listView.setOnItemClickListener(this.I);
        this.f20341i = vl.b.a(this.f20342k, false);
        zl.a aVar = new zl.a(this.f20341i, getActivity());
        this.f20340g = aVar;
        this.f20339f.setAdapter((ListAdapter) aVar);
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pn.b.u().s(this);
    }

    public void onEventMainThread(pn.c cVar) {
        int iB = cVar.b();
        int iC = cVar.c();
        Intent intentA = cVar.a();
        if (iB == RulePickerActivity.f20259r && iC == -1) {
            fe(intentA);
        }
    }

    @Override // yl.a
    public void w3(yl.b bVar) {
        this.f20345q = bVar;
    }

    protected void yd(int i11) {
        yl.b bVar = this.f20345q;
        if (bVar == null || !(bVar.getBuilder() instanceof vl.d)) {
            return;
        }
        vl.d dVar = (vl.d) this.f20345q.getBuilder();
        int i12 = d.f20357b[this.f20342k.ordinal()];
        if (i12 == 1) {
            dVar.i(i11);
        } else {
            if (i12 != 2) {
                return;
            }
            dVar.j(i11);
        }
    }
}
