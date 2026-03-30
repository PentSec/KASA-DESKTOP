package com.tplink.iot.viewmodel.smart;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.gson.Gson;
import com.tplink.hellotp.features.scene.builder.predefined.PredefinedSceneViewModel;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.kasasmart.model.KasaSceneTemplateBean;
import com.tplink.iot.kasasmart.model.KasaSmartActionTemplateBean;
import com.tplink.iot.kasasmart.view.template.j;
import com.tplink.iot.model.smart.SmartTemplateBaseBean;
import com.tplink.iot.model.smart.SmartTemplateEntityBean;
import com.tplink.iot.model.smart.SmartTemplateTitleBean;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.IoTNetwork.bean.smart.SmartShortcutAvatarNames;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kt.d;
import s7.b;

/* JADX INFO: loaded from: classes5.dex */
public class SmartTemplateViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SmartRepository f62271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<SmartTemplate> f62272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediatorLiveData<List<SmartTemplateBaseBean>> f62273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<SmartTemplateBaseBean> f62274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<KasaSceneTemplateBean> f62275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<KasaSmartActionTemplateBean> f62276f;

    class a extends com.google.gson.reflect.a<Map<String, List<SmartTemplate>>> {
        a() {
        }
    }

    public SmartTemplateViewModel(@NonNull Application application) {
        super(application);
        this.f62272b = new ArrayList();
        this.f62273c = new MediatorLiveData<>();
        this.f62274d = new ArrayList();
        this.f62275e = new ArrayList();
        this.f62276f = new ArrayList();
        SmartRepository smartRepository = (SmartRepository) b.a(u10.a.g(), SmartRepository.class);
        this.f62271a = smartRepository;
        this.f62273c.addSource(smartRepository.L0(), new Observer() { // from class: cz.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74104a.D((List) obj);
            }
        });
        this.f62273c.addSource(this.f62271a.u0(), new Observer() { // from class: cz.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74105a.C((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(List list) {
        this.f62273c.postValue(this.f62274d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(List<SmartTemplate> list) {
        this.f62274d.clear();
        this.f62272b.clear();
        if (list == null || list.isEmpty()) {
            list = z();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SmartTemplate smartTemplate : list) {
            if (smartTemplate.getTriggerSetting() != null) {
                if (smartTemplate.getTriggerSetting().isManual()) {
                    arrayList.add(new SmartTemplateEntityBean(smartTemplate));
                } else {
                    arrayList2.add(new SmartTemplateEntityBean(smartTemplate));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f62272b.add(((SmartTemplateEntityBean) ((SmartTemplateBaseBean) it.next())).getEntity());
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                this.f62272b.add(((SmartTemplateEntityBean) ((SmartTemplateBaseBean) it2.next())).getEntity());
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(0, new SmartTemplateTitleBean((m.i() ? getApplication().getString(R.string.text_scenes) : getApplication().getString(R.string.shortcuts_tag)).toUpperCase()));
        }
        if (!arrayList2.isEmpty()) {
            arrayList2.add(0, new SmartTemplateTitleBean((m.i() ? getApplication().getString(R.string.smart_action_title_text_plural) : getApplication().getString(R.string.smart_automation)).toUpperCase()));
        }
        this.f62274d.addAll(arrayList);
        this.f62274d.addAll(arrayList2);
        this.f62273c.postValue(this.f62274d);
    }

    private List<SmartTemplate> q() {
        this.f62275e.clear();
        ArrayList arrayList = new ArrayList();
        PredefinedSceneViewModel predefinedSceneViewModelA = PredefinedSceneViewModel.a(SmartShortcutAvatarNames.SCENE_GOOD_MORNING);
        SmartTemplate smartTemplateH = j.h(getApplication(), predefinedSceneViewModelA);
        if (smartTemplateH != null) {
            this.f62275e.add(new KasaSceneTemplateBean(SmartShortcutAvatarNames.SCENE_GOOD_MORNING, predefinedSceneViewModelA.c(), 2131234361, "good_morning"));
            arrayList.add(smartTemplateH);
        }
        PredefinedSceneViewModel predefinedSceneViewModelA2 = PredefinedSceneViewModel.a("good_night_scene");
        SmartTemplate smartTemplateH2 = j.h(getApplication(), predefinedSceneViewModelA2);
        if (smartTemplateH2 != null) {
            this.f62275e.add(new KasaSceneTemplateBean("good_night_scene", predefinedSceneViewModelA2.c(), 2131234362, "good_night"));
            arrayList.add(smartTemplateH2);
        }
        PredefinedSceneViewModel predefinedSceneViewModelA3 = PredefinedSceneViewModel.a(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT);
        SmartTemplate smartTemplateH3 = j.h(getApplication(), predefinedSceneViewModelA3);
        if (smartTemplateH3 != null) {
            this.f62275e.add(new KasaSceneTemplateBean(SmartShortcutAvatarNames.SCENE_MOVIE_NIGHT, predefinedSceneViewModelA3.c(), 2131234363, "movie_night"));
            arrayList.add(smartTemplateH3);
        }
        qb0.a.q("SmartTemplateVM", "generateKasaSceneTemplates: " + xc0.b.k(arrayList));
        return arrayList;
    }

    private void v() {
        this.f62271a.L0().postValue(q());
        r();
    }

    private List<SmartTemplate> z() {
        StringBuilder sb2;
        BufferedReader bufferedReader;
        ArrayList arrayList = new ArrayList();
        try {
            sb2 = new StringBuilder();
            bufferedReader = new BufferedReader(new InputStreamReader(getApplication().getAssets().open("smart_template_list.json")));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line);
            return arrayList;
        }
        List list = (List) ((Map) new Gson().m(sb2.toString(), new a().getType())).get("templates");
        if (list != null) {
            arrayList.addAll(list);
        }
        String[] stringArray = getApplication().getResources().getStringArray(R.array.smart_template_names);
        String[] stringArray2 = getApplication().getResources().getStringArray(R.array.smart_template_titles);
        String[] stringArray3 = getApplication().getResources().getStringArray(R.array.smart_template_descriptions);
        for (int i11 = 0; i11 < arrayList.size() && i11 < stringArray.length && i11 < stringArray2.length && i11 < stringArray3.length; i11++) {
            ((SmartTemplate) arrayList.get(i11)).setName(stringArray[i11]);
            ((SmartTemplate) arrayList.get(i11)).setTitle(stringArray2[i11]);
            ((SmartTemplate) arrayList.get(i11)).setSubTitle(stringArray3[i11]);
        }
        return arrayList;
    }

    public List<SmartTemplate> A() {
        return this.f62272b;
    }

    public LiveData<List<SmartTemplateBaseBean>> B() {
        return this.f62273c;
    }

    public void r() {
        this.f62276f.clear();
        this.f62276f.add(new KasaSmartActionTemplateBean(SmartActionType.MOTION_SENSING, R.string.smart_action_motion_sensing, 2131234366, "motion_sensing"));
        this.f62276f.add(new KasaSmartActionTemplateBean(SmartActionType.CONTROL_WITH_SWITCH, R.string.smart_action_control_with_switch, 2131234365, "control_with_a_switch"));
        this.f62276f.add(new KasaSmartActionTemplateBean(SmartActionType.SCHEDULE_SCENE, R.string.smart_action_schedule_scene, 2131234367, "schedule_a_scene"));
        this.f62276f.add(new KasaSmartActionTemplateBean(SmartActionType.AUTO_OFF_TIMER, R.string.smart_action_auto_off_timer, 2131234364, "auto_off_timer"));
    }

    public void s() {
        this.f62271a.n0().L0();
    }

    public void t() {
        if (m.i()) {
            v();
        } else {
            this.f62271a.r0(d.g()).L0();
        }
    }

    public MutableLiveData<List<ThingInfo>> u() {
        return this.f62271a.u0();
    }

    public List<KasaSceneTemplateBean> w() {
        return this.f62275e;
    }

    public List<KasaSmartActionTemplateBean> y() {
        return this.f62276f;
    }
}
