package com.tplink.iot.viewmodel.iotbulb;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleLightEffect;
import com.tplink.iot.cloud.bean.thing.result.ThingRuleUpdateResult;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotapi.repository.parent.BulbRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightEffectEnableBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.LightEffectRuleBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.BulbPresetDefine;
import com.tplink.libtpnetwork.enumerate.RuleLightEffectChangeMode;
import df0.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class LightEffectViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MutableLiveData<Boolean> f58589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MutableLiveData<Boolean> f58590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MutableLiveData<Boolean> f58591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<Boolean> f58592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BulbRepository f58593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f58594f;

    class a implements Function<List<ThingRuleLightEffect>, List<LightEffectRuleBean>> {
        a() {
        }

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<LightEffectRuleBean> apply(List<ThingRuleLightEffect> list) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<ThingRuleLightEffect> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new LightEffectRuleBean(it.next()));
                }
            }
            return arrayList;
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            th2.printStackTrace();
        }
    }

    class d implements g<Throwable> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            LightEffectViewModel.this.f58590b.postValue(Boolean.TRUE);
        }
    }

    class e implements df0.a {
        e() {
        }

        @Override // df0.a
        public void run() throws Exception {
            qb0.a.b("setLightEffectEnable success");
            LightEffectViewModel.this.f58592d.postValue(Boolean.TRUE);
        }
    }

    public LightEffectViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f58589a = new MutableLiveData<>();
        this.f58590b = new MutableLiveData<>();
        this.f58591c = new MutableLiveData<>();
        this.f58592d = new MutableLiveData<>();
        this.f58594f = new io.reactivex.disposables.a();
        this.f58593e = (BulbRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, BulbRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(io.reactivex.disposables.b bVar) throws Exception {
        this.f58589a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() throws Exception {
        this.f58589a.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(ThingRuleUpdateResult thingRuleUpdateResult) throws Exception {
        this.f58591c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        this.f58590b.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(io.reactivex.disposables.b bVar) throws Exception {
        this.f58589a.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() throws Exception {
        this.f58589a.postValue(Boolean.FALSE);
    }

    private LightEffectRuleBean u(String str) {
        List<LightStateBean> listAsList;
        LightEffectRuleBean lightEffectRuleBean = new LightEffectRuleBean();
        if ("L2".equals(str)) {
            lightEffectRuleBean.setId("L2");
            lightEffectRuleBean.setChangeMode(RuleLightEffectChangeMode.MODE_BLN.getName());
            listAsList = Arrays.asList(BulbPresetDefine.LIGHT_EFFECT_L2_PRESETS);
        } else {
            lightEffectRuleBean.setId("L1");
            lightEffectRuleBean.setChangeMode(RuleLightEffectChangeMode.MODE_DIRECT.getName());
            listAsList = Arrays.asList(BulbPresetDefine.LIGHT_EFFECT_L1_PRESETS);
        }
        lightEffectRuleBean.setChangeTime(1000L);
        lightEffectRuleBean.setStatusList(listAsList);
        return lightEffectRuleBean;
    }

    private String w(String str, String str2) {
        if (str2 != null) {
            return RuleLightEffectChangeMode.MODE_BLN == RuleLightEffectChangeMode.fromString(str2) ? AppContext.f64084c.getString(R.string.scene_light_effect_breath) : AppContext.f64084c.getString(R.string.scene_light_effect_direct);
        }
        return "L2".equals(str) ? AppContext.f64084c.getString(R.string.scene_light_effect_breath) : AppContext.f64084c.getString(R.string.scene_light_effect_direct);
    }

    public int A(String str) {
        return RuleLightEffectChangeMode.MODE_BLN == RuleLightEffectChangeMode.fromString(z(str).getChangeMode()) ? R.mipmap.ic_le_bln : R.mipmap.ic_le_direct;
    }

    public String B(String str) {
        LightEffectRuleBean lightEffectRuleBeanZ = z(str);
        return TextUtils.isEmpty(lightEffectRuleBeanZ.getSceneName()) ? w(str, lightEffectRuleBeanZ.getChangeMode()) : lightEffectRuleBeanZ.getSceneName();
    }

    public void C() {
        this.f58593e.c2().G(new c()).E(new b()).L0();
    }

    public LiveData<List<LightEffectRuleBean>> D() {
        return Transformations.map(this.f58593e.f2(), new a());
    }

    public void K(String str, boolean z11) {
        LightEffectEnableBean lightEffectEnableBean = new LightEffectEnableBean();
        lightEffectEnableBean.setEnable(z11);
        lightEffectEnableBean.setId(str);
        this.f58593e.B2(lightEffectEnableBean).o(new g() { // from class: ny.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83706a.I((io.reactivex.disposables.b) obj);
            }
        }).k(new df0.a() { // from class: ny.h
            @Override // df0.a
            public final void run() throws Exception {
                this.f83707a.J();
            }
        }).l(new e()).m(new d()).C();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f58594f.dispose();
    }

    public void v(LightEffectRuleBean lightEffectRuleBean) {
        this.f58594f.c(this.f58593e.R1(lightEffectRuleBean).H(new g() { // from class: ny.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83702a.E((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: ny.d
            @Override // df0.a
            public final void run() throws Exception {
                this.f83703a.F();
            }
        }).N0(new g() { // from class: ny.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83704a.G((ThingRuleUpdateResult) obj);
            }
        }, new g() { // from class: ny.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83705a.H((Throwable) obj);
            }
        }));
    }

    public String y(String str, RuleLightEffectChangeMode ruleLightEffectChangeMode) {
        return !TextUtils.isEmpty(str) ? str : RuleLightEffectChangeMode.MODE_BLN == ruleLightEffectChangeMode ? AppContext.f64084c.getString(R.string.scene_light_effect_breath) : AppContext.f64084c.getString(R.string.scene_light_effect_direct);
    }

    public LightEffectRuleBean z(String str) {
        ThingRuleLightEffect thingRuleLightEffectB2 = this.f58593e.b2(str);
        return thingRuleLightEffectB2 != null ? new LightEffectRuleBean(thingRuleLightEffectB2) : u(str);
    }

    class c implements g<List<ThingRuleLightEffect>> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<ThingRuleLightEffect> list) throws Exception {
        }
    }
}
