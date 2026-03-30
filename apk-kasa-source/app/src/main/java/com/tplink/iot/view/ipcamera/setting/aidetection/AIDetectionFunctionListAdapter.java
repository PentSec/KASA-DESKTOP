package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapocameraapi.repo.AIDetectionRepository;
import com.tplink.libtapocameraapi.repo.AlarmDetectionRepository;
import com.tplink.libtapocameraapi.repo.BarkDetectionRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.ExpressionDetectionRepository;
import com.tplink.libtapocameraapi.repo.GlassDetectionRepository;
import com.tplink.libtapocameraapi.repo.HprDetectionRepository;
import com.tplink.libtapocameraapi.repo.MeowDetectionRepository;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameraapi.repo.PackageDetectionRepository;
import com.tplink.libtapocameraapi.repo.PetDetectionRepository;
import com.tplink.libtapocameraapi.repo.VehicleDetectionRepository;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AIDetectionFunctionListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ComponentType> f53821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<h> f53822b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f53823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CommonCameraRepository f53826f;

    public static class FunctionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ItemSettingLayout f53827a;

        public FunctionViewHolder(@NonNull View view) {
            super(view);
            this.f53827a = (ItemSettingLayout) view.findViewById(R.id.item_ai);
        }
    }

    public static class PrivilegeTitleViewHolder extends RecyclerView.ViewHolder {
        public PrivilegeTitleViewHolder(@NonNull View view) {
            super(view);
        }
    }

    class a implements Observer<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FunctionViewHolder f53828a;

        a(FunctionViewHolder functionViewHolder) {
            this.f53828a = functionViewHolder;
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            Context context;
            int i11;
            if (bool != null) {
                if (bool.booleanValue()) {
                    context = AIDetectionFunctionListAdapter.this.f53823c;
                    i11 = R.string.common_on;
                } else {
                    context = AIDetectionFunctionListAdapter.this.f53823c;
                    i11 = R.string.common_off;
                }
                this.f53828a.f53827a.setItemInfo(context.getString(i11));
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53830a;

        static {
            int[] iArr = new int[ComponentType.values().length];
            f53830a = iArr;
            try {
                iArr[ComponentType.PERSON_DETECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53830a[ComponentType.DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53830a[ComponentType.BABY_CRYING_DETECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f53830a[ComponentType.PET_DETECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f53830a[ComponentType.VEHICLE_DETECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f53830a[ComponentType.GLASS_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f53830a[ComponentType.MEOW_DETECTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f53830a[ComponentType.BARK_DETECTION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f53830a[ComponentType.ALARM_DETECTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f53830a[ComponentType.EXPRESSION_DETECTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f53830a[ComponentType.HPR_DETECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f53830a[ComponentType.PACKAGE_DETECTION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public AIDetectionFunctionListAdapter(Context context, int i11, String str) {
        this.f53823c = context;
        this.f53825e = i11;
        this.f53824d = str;
        this.f53826f = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class);
        u(str);
        this.f53821a = s();
    }

    private MutableLiveData<Boolean> q(ComponentType componentType) {
        switch (b.f53830a[componentType.ordinal()]) {
            case 1:
                return ((AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, AIDetectionRepository.class)).I();
            case 2:
                return ((MotionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, MotionDetectionRepository.class)).f66080c;
            case 3:
                return ((AIDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, AIDetectionRepository.class)).G();
            case 4:
                return ((PetDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, PetDetectionRepository.class)).C();
            case 5:
                return ((VehicleDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, VehicleDetectionRepository.class)).D();
            case 6:
                return ((GlassDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, GlassDetectionRepository.class)).C();
            case 7:
                return ((MeowDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, MeowDetectionRepository.class)).C();
            case 8:
                return ((BarkDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, BarkDetectionRepository.class)).B();
            case 9:
                return ((AlarmDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, AlarmDetectionRepository.class)).B();
            case 10:
                return ((ExpressionDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, ExpressionDetectionRepository.class)).C();
            case 11:
                return ((HprDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, HprDetectionRepository.class)).C();
            case 12:
                return ((PackageDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f53824d, PackageDetectionRepository.class)).V1();
            default:
                return new MutableLiveData<>();
        }
    }

    private String r(ComponentType componentType) {
        switch (b.f53830a[componentType.ordinal()]) {
            case 1:
            case 2:
                return this.f53823c.getString(R.string.tapo_care_person_detection);
            case 3:
                return this.f53823c.getString(R.string.ai_detection_baby_crying_detection);
            case 4:
                return vv.c.N(com.tplink.iot.Utils.iot.m.p(this.f53824d)) ? this.f53823c.getString(R.string.ai_detection_animal_detection) : this.f53823c.getString(R.string.ai_detection_pet_detection);
            case 5:
                return this.f53823c.getString(R.string.ai_detection_vehicle_detection);
            case 6:
                return this.f53823c.getString(R.string.ai_glass_detection);
            case 7:
                return this.f53823c.getString(R.string.ai_meow_detection);
            case 8:
                return this.f53823c.getString(R.string.ai_bark_detection);
            case 9:
                return this.f53823c.getString(R.string.ai_smoke_alarm_detection);
            case 10:
                return "Expression Detection";
            case 11:
                return "Hpr Detection";
            case 12:
                return this.f53823c.getString(R.string.package_detection_title);
            default:
                return "";
        }
    }

    public static List<ComponentType> s() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ComponentType.PET_DETECTION);
        arrayList.add(ComponentType.VEHICLE_DETECTION);
        arrayList.add(ComponentType.BABY_CRYING_DETECTION);
        arrayList.add(ComponentType.GLASS_DETECTION);
        arrayList.add(ComponentType.BARK_DETECTION);
        arrayList.add(ComponentType.MEOW_DETECTION);
        arrayList.add(ComponentType.EXPRESSION_DETECTION);
        arrayList.add(ComponentType.HPR_DETECTION);
        arrayList.add(ComponentType.PACKAGE_DETECTION);
        return arrayList;
    }

    private void t(ComponentType componentType) {
        switch (b.f53830a[componentType.ordinal()]) {
            case 1:
            case 2:
                HumanDetectionSettingActivity.INSTANCE.a(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 3:
                BabyCryDetectionSettingActivity.INSTANCE.a(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 4:
                PetDetectionActivity.Hh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 5:
                VehicleDetectionActivity.Hh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 6:
                GlassDetectionActivity.Hh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 7:
                MeowDetectionActivity.Hh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 8:
                BarkDetectionActivity.Hh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 9:
                AlarmDetectionActivity.Hh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 10:
                ExpressionDetectionActivity.Dh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 11:
                HprDetectionActivity.Dh(this.f53823c, this.f53824d, this.f53825e);
                break;
            case 12:
                PackageDetectionActivity.Dh(this.f53823c, this.f53824d, this.f53825e);
                break;
        }
    }

    @SuppressLint({"CheckResult"})
    private void u(final String str) {
        this.f53826f.V1().R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.j
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54014a.x(str, (CameraComponent) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    private void v(final String str) {
        this.f53826f.V1().R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54019a.y(str, (CameraComponent) obj);
            }
        });
    }

    private boolean w(ComponentType componentType) {
        return ComponentType.EXPRESSION_DETECTION == componentType || ComponentType.HPR_DETECTION == componentType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(String str, CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.isSupportPersonDetection()) {
            ComponentType componentType = ComponentType.PERSON_DETECTION;
            if (com.tplink.iot.Utils.iot.m.g(componentType, str)) {
                this.f53822b.add(new h(componentType, r(componentType), q(componentType), false));
            }
        } else if (cameraComponent.isSupportPersonEnhanced()) {
            ComponentType componentType2 = ComponentType.DETECTION;
            if (com.tplink.iot.Utils.iot.m.g(componentType2, str)) {
                this.f53822b.add(new h(componentType2, r(componentType2), q(componentType2), false));
            }
        }
        for (ComponentType componentType3 : this.f53821a) {
            if (cameraComponent.hasComponent(componentType3) && !w(componentType3) && com.tplink.iot.Utils.iot.m.g(componentType3, str)) {
                this.f53822b.add(new h(componentType3, r(componentType3), q(componentType3), false));
            }
        }
        v(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(String str, CameraComponent cameraComponent) throws Exception {
        boolean z11;
        if (cameraComponent.isSupportPersonDetection()) {
            if (yz.b.f(str)) {
                ComponentType componentType = ComponentType.PERSON_DETECTION;
                if (!com.tplink.iot.Utils.iot.m.g(componentType, str)) {
                    this.f53822b.add(new h(null, null, null, true));
                    this.f53822b.add(new h(componentType, r(componentType), q(componentType), false));
                    z11 = true;
                }
            }
            z11 = false;
        } else {
            if (cameraComponent.isSupportPersonEnhanced() && yz.b.f(str)) {
                ComponentType componentType2 = ComponentType.DETECTION;
                if (!com.tplink.iot.Utils.iot.m.g(componentType2, str)) {
                    this.f53822b.add(new h(null, null, null, true));
                    this.f53822b.add(new h(componentType2, r(componentType2), q(componentType2), false));
                    z11 = true;
                }
            }
            z11 = false;
        }
        for (ComponentType componentType3 : this.f53821a) {
            if (cameraComponent.hasComponent(componentType3) && yz.b.f(str) && !com.tplink.iot.Utils.iot.m.g(componentType3, str)) {
                if (!z11) {
                    this.f53822b.add(new h(null, null, null, true));
                    z11 = true;
                }
                this.f53822b.add(new h(componentType3, r(componentType3), q(componentType3), false));
            }
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(h hVar, View view) {
        hVar.a().removeObservers((LifecycleOwner) this.f53823c);
        t(hVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53822b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f53822b.get(i11).d() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        final h hVar = this.f53822b.get(i11);
        if (hVar.d()) {
            return;
        }
        FunctionViewHolder functionViewHolder = (FunctionViewHolder) viewHolder;
        functionViewHolder.f53827a.setItemTitleHint(hVar.c());
        hVar.a().observe((LifecycleOwner) this.f53823c, new a(functionViewHolder));
        functionViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54008a.z(hVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        if (i11 == 0) {
            return new FunctionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ai_detection_list, viewGroup, false));
        }
        if (i11 == 1) {
            return new PrivilegeTitleViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ai_detection_list_title, viewGroup, false));
        }
        return null;
    }
}
