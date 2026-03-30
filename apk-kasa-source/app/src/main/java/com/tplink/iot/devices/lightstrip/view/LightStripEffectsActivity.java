package com.tplink.iot.devices.lightstrip.view;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.databinding.ActivityLightStripEffectsBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.lightstrip.view.effects.LightStripLightingEffectFragment;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripEffectsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTKasaViewModelFactory;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightStripEffectsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/lightStrip/effects")
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b.\u0010/J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u001cH\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u001eH\u0016R\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripEffectsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityLightStripEffectsBinding;", "Lgr/b;", "", "effectId", "Lpf0/j;", "jh", LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "lh", "", "code", "ph", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lhr/d;", "data", "Ud", "Lhr/a;", "pf", "Lhr/b;", "z3", "Lhr/e;", "n8", "Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "a", "Lpf0/f;", "nh", "()Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "mEffectsFragment", "Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripEffectsViewModel;", "b", "oh", "()Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripEffectsViewModel;", "mViewModel", "c", "Landroid/view/MenuItem;", "mEditMenuBtn", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripEffectsActivity extends IoTMVVMBaseActivity<ActivityLightStripEffectsBinding> implements gr.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MenuItem mEditMenuBtn;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f40232d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mEffectsFragment = kotlin.b.b(new yf0.a<LightStripLightingEffectFragment>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripEffectsActivity$mEffectsFragment$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripLightingEffectFragment invoke() {
            return LightStripLightingEffectFragment.Companion.b(LightStripLightingEffectFragment.INSTANCE, this.this$0.getMDeviceIdMD5(), 0, false, 4, null);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LightStripEffectsViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripEffectsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripEffectsViewModel invoke() {
            LightStripEffectsActivity lightStripEffectsActivity = this.this$0;
            String mDeviceIdMD5 = lightStripEffectsActivity.getMDeviceIdMD5();
            return (LightStripEffectsViewModel) (TPIoTClientManager.W0(mDeviceIdMD5) instanceof ALKasaDevice ? (AndroidViewModel) new ViewModelProvider(lightStripEffectsActivity, new IoTKasaViewModelFactory(lightStripEffectsActivity, mDeviceIdMD5)).get(LightStripEffectsViewModel.class) : (AndroidViewModel) new ViewModelProvider(lightStripEffectsActivity, new IoTViewModelFactory(lightStripEffectsActivity, mDeviceIdMD5)).get(LightStripEffectsViewModel.class));
        }
    });

    private final void jh(String str) {
        ze0.q<CustomizedEffect> qVarA = oh().A(str);
        final yf0.l<CustomizedEffect, ze0.e> lVar = new yf0.l<CustomizedEffect, ze0.e>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripEffectsActivity$applyCustomizedEffect$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(CustomizedEffect it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.oh().G(cr.d.c(it, this.this$0.oh().E(), new LightStripEffectsActivity$applyCustomizedEffect$1$effectData$1(this.this$0.oh())));
            }
        };
        qVarA.T(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.view.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripEffectsActivity.kh(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final void lh(String str) {
        ze0.q<PredefinedEffect> qVarC = oh().C(str);
        final yf0.l<PredefinedEffect, ze0.e> lVar = new yf0.l<PredefinedEffect, ze0.e>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripEffectsActivity$applyPredefinedEffect$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(PredefinedEffect it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.oh().H(cr.d.d(it, this.this$0.oh().E()));
            }
        };
        qVarC.T(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.view.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripEffectsActivity.mh(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final LightStripLightingEffectFragment nh() {
        return (LightStripLightingEffectFragment) this.mEffectsFragment.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightStripEffectsViewModel oh() {
        return (LightStripEffectsViewModel) this.mViewModel.getValue();
    }

    private final void ph(int i11) {
        if (i11 == 100) {
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
        } else if (i11 == 200) {
            com.tplink.iot.Utils.extension.l.o(this, null, 1, null);
        } else {
            if (i11 != 300) {
                return;
            }
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(LightStripEffectsActivity this$0, p20.a aVar) {
        Integer num;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (num = (Integer) aVar.a()) == null) {
            return;
        }
        this$0.ph(num.intValue());
    }

    @Override // gr.b
    public void Ud(NormalColorItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        oh().F(data.getLightStateBean());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40232d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40232d;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_light_strip_effects;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.light_strip_effects);
        getSupportFragmentManager().beginTransaction().add(R.id.fragment_container, nh(), (String) null).commit();
        nh().ve(this);
    }

    @Override // gr.b
    public void n8(PredefinedEffectsItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        if (data.getIsDaylight()) {
            LightStateBean daylightState = data.getDaylightState();
            if (daylightState != null) {
                oh().F(daylightState);
                return;
            }
            return;
        }
        String strF = data.f();
        if (strF != null) {
            lh(strF);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_edit, menu);
        this.mEditMenuBtn = menu != null ? menu.findItem(R.id.item_edit) : null;
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != R.id.item_edit) {
            return super.onOptionsItemSelected(item);
        }
        boolean z11 = !nh().getMInEdit();
        MenuItem menuItem = this.mEditMenuBtn;
        if (menuItem != null) {
            menuItem.setTitle(z11 ? R.string.common_done : R.string.common_edit);
        }
        nh().ne(z11);
        return true;
    }

    @Override // gr.b
    public void pf(ColorPaintingItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strE = data.e();
        if (strE != null) {
            jh(strE);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        oh().z().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripEffectsActivity.qh(this.f40472a, (p20.a) obj);
            }
        });
    }

    @Override // gr.b
    public void z3(CustomizedEffectsItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strE = data.e();
        if (strE != null) {
            jh(strE);
        }
    }
}
