package com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.dependencyinjection.m1;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import en.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pn.d;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SmartBulbSelectDefaultStateFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 .2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u0005:\u0001DB\u0007¢\u0006\u0004\bB\u0010CJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\f\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\u0012\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u0017\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u0006H\u0002J&\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010%\u001a\u00020\u0003H\u0016J(\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016J\b\u0010)\u001a\u00020\u0006H\u0016J\b\u0010*\u001a\u00020\u0006H\u0016J$\u0010/\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u00122\b\u0010.\u001a\u0004\u0018\u00010!H\u0016J\u0010\u00100\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u00101\u001a\u00020\rH\u0016R\u0018\u00104\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00103R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>¨\u0006E"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbSelectDefaultStateFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/c;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/b;", "Len/a$d;", "Lpn/d;", "Lpf0/j;", "Sd", "", "Lcom/tplinkra/iot/devices/common/LightState;", "presets", "defaultBehavior", "fe", "", "show", "je", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Od", "Ld", "lightState", "Wd", "ce", "f1", "de", "i", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Gd", "hardOnState", "softOnState", "hf", "T7", "Kd", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "position", "v", "W9", "e", "onBackPressed", "", "Ljava/lang/String;", "deviceId", "k", "Lcom/tplinkra/iot/devices/DeviceContext;", "o", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbLightStatePickerAdapter;", "p", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbLightStatePickerAdapter;", "adapter", "q", "Z", "isHardState", "r", "consumeBackButtonPressed", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartBulbSelectDefaultStateFragment extends AbstractMvpFragment<c, b> implements c, a.d, d {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f17048w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f17049x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f17050y;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private SmartBulbLightStatePickerAdapter adapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isHardState;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f17057s = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean consumeBackButtonPressed = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.SmartBulbSelectDefaultStateFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartBulbSelectDefaultStateFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001f\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbSelectDefaultStateFragment$a;", "", "", "deviceId", "", "isHardState", "Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/SmartBulbSelectDefaultStateFragment;", "d", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "a", "EXTRA_IS_HARD_DEVICE_STATE", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SmartBulbSelectDefaultStateFragment.f17049x;
        }

        public final String b() {
            return SmartBulbSelectDefaultStateFragment.f17050y;
        }

        public final String c() {
            return SmartBulbSelectDefaultStateFragment.f17048w;
        }

        public final SmartBulbSelectDefaultStateFragment d(String deviceId, boolean isHardState) {
            j.h(deviceId, "deviceId");
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceId);
            bundle.putBoolean(b(), isHardState);
            SmartBulbSelectDefaultStateFragment smartBulbSelectDefaultStateFragment = new SmartBulbSelectDefaultStateFragment();
            smartBulbSelectDefaultStateFragment.setArguments(bundle);
            return smartBulbSelectDefaultStateFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SmartBulbSelectDefaultStateFragment.class.getSimpleName();
        f17048w = simpleName;
        f17049x = simpleName + ".EXTRA_DEVICE_ID";
        f17050y = simpleName + ".EXTRA_IS_HARD_DEVICE_STATE";
    }

    private final void Ld() {
        Bundle arguments = getArguments();
        this.deviceId = arguments != null ? arguments.getString(f17049x) : null;
        this.deviceContext = this.f21517a.c().z(this.deviceId);
        Bundle arguments2 = getArguments();
        this.isHardState = arguments2 != null ? arguments2.getBoolean(f17050y) : false;
    }

    private final int Od(DeviceContext deviceContext) {
        if (DeviceRegistry.Light.KL430.equals(deviceContext != null ? deviceContext.getModel() : null)) {
            return 5;
        }
        if (DeviceRegistry.Light.KL400L5.equals(deviceContext != null ? deviceContext.getModel() : null)) {
            return 5;
        }
        if (DeviceRegistry.Light.KL400L10.equals(deviceContext != null ? deviceContext.getModel() : null)) {
            return 5;
        }
        return DeviceRegistry.Light.KL420L5.equals(deviceContext != null ? deviceContext.getModel() : null) ? 5 : 4;
    }

    private final void Sd() {
        if (((LightDeviceState) td0.b.e(this.deviceContext, LightDeviceState.class)) != null) {
            e(true);
            getPresenter().l(this.deviceContext);
        }
    }

    private final boolean Wd(LightState lightState) {
        return ae.f.h(lightState);
    }

    private final boolean ce(LightState lightState) {
        return (lightState != null ? lightState.getMode() : null) == LightMode.LAST_STATUS;
    }

    private final void de() {
        SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter = this.adapter;
        if (smartBulbLightStatePickerAdapter == null) {
            j.y("adapter");
            smartBulbLightStatePickerAdapter = null;
        }
        List<LightStatePickerViewModel> listP = smartBulbLightStatePickerAdapter.p();
        j.g(listP, "adapter.selectedItems");
        if (listP.isEmpty()) {
            i();
            this.consumeBackButtonPressed = false;
        } else {
            LightState lightState = listP.get(0).getLightState();
            if (lightState != null) {
                getPresenter().I1(this.deviceContext, this.isHardState, lightState);
            }
        }
    }

    private final void f1(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                FragmentActivity activity = getActivity();
                j.f(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                ln.b.d((AppCompatActivity) activity, ln.b.f82009a, true);
            } else {
                FragmentActivity activity2 = getActivity();
                j.f(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                ln.b.g((AppCompatActivity) activity2, ln.b.f82009a);
            }
        }
    }

    private final void fe(List<? extends LightState> list, LightState lightState) {
        ArrayList arrayList = new ArrayList();
        if (td0.b.s(this.deviceContext)) {
            LightState lightState2 = new LightState();
            lightState2.setMode(LightMode.CIRCADIAN);
            LightStatePickerViewModel lightStatePickerViewModel = new LightStatePickerViewModel(lightState2);
            lightStatePickerViewModel.b(Wd(lightState));
            arrayList.add(lightStatePickerViewModel);
        }
        LightState lightState3 = new LightState();
        lightState3.setMode(LightMode.LAST_STATUS);
        LightStatePickerViewModel lightStatePickerViewModel2 = new LightStatePickerViewModel(lightState3);
        lightStatePickerViewModel2.b(ce(lightState));
        arrayList.add(lightStatePickerViewModel2);
        int iOd = Od(this.deviceContext);
        SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter = null;
        if (!list.isEmpty()) {
            arrayList.addAll(LightStatePickerViewModel.INSTANCE.a(list, lightState != null ? lightState.getIndex() : null, iOd));
        }
        SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter2 = this.adapter;
        if (smartBulbLightStatePickerAdapter2 == null) {
            j.y("adapter");
            smartBulbLightStatePickerAdapter2 = null;
        }
        smartBulbLightStatePickerAdapter2.t(arrayList);
        SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter3 = this.adapter;
        if (smartBulbLightStatePickerAdapter3 == null) {
            j.y("adapter");
        } else {
            smartBulbLightStatePickerAdapter = smartBulbLightStatePickerAdapter3;
        }
        smartBulbLightStatePickerAdapter.notifyDataSetChanged();
        je(arrayList.size() == 1);
    }

    private final void i() {
        View view = getView();
        if (view != null) {
            Snackbar.make(view, p.text_something_went_wrong, -1).show();
        }
    }

    private final void je(boolean z11) {
        ((TextViewPlus) _$_findCachedViewById(i.tvEmptyPresets)).setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public b i1() {
        m1 m1VarH;
        UserContext userContext = td0.c.o(zd0.a.r());
        x7.i iVarU = x7.i.u();
        com.tplink.hellotp.domain.device.light.preset.b bVar = (iVarU == null || (m1VarH = iVarU.h()) == null) ? null : (com.tplink.hellotp.domain.device.light.preset.b) m1VarH.get(com.tplink.hellotp.domain.device.light.preset.b.class);
        j.g(userContext, "userContext");
        return new SmartBulbSelectDefaultStatePresenter(userContext, bVar);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c
    public void Kd() {
        this.consumeBackButtonPressed = false;
        i();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c
    public void T7() {
        this.consumeBackButtonPressed = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter = this.adapter;
        SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter2 = null;
        if (smartBulbLightStatePickerAdapter == null) {
            j.y("adapter");
            smartBulbLightStatePickerAdapter = null;
        }
        List<LightStatePickerViewModel> listO = smartBulbLightStatePickerAdapter.o();
        j.g(listO, "adapter.items");
        try {
            if (listO.get(i11).getIsSelectable()) {
                SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter3 = this.adapter;
                if (smartBulbLightStatePickerAdapter3 == null) {
                    j.y("adapter");
                } else {
                    smartBulbLightStatePickerAdapter2 = smartBulbLightStatePickerAdapter3;
                }
                smartBulbLightStatePickerAdapter2.s(i11, true);
            }
        } catch (IndexOutOfBoundsException e11) {
            Log.e(f17048w, String.valueOf(e11.getMessage()));
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f17057s.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f17057s;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c
    public void e(boolean z11) {
        f1(z11);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.c
    public void hf(LightState hardOnState, LightState softOnState, List<? extends LightState> list) {
        j.h(hardOnState, "hardOnState");
        j.h(softOnState, "softOnState");
        if (!this.isHardState) {
            hardOnState = softOnState;
        }
        if (list != null) {
            fe(list, hardOnState);
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (this.consumeBackButtonPressed) {
            de();
        }
        return this.consumeBackButtonPressed;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        Ld();
        return inflater.inflate(u7.j.fragment_sb_select_default_state, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView list_view_default_states = (RecyclerView) _$_findCachedViewById(i.list_view_default_states);
        j.g(list_view_default_states, "list_view_default_states");
        this.recyclerView = list_view_default_states;
        ((TextViewPlus) _$_findCachedViewById(i.text_title)).setText(getString(this.isHardState ? p.bulb_default_states_picker_title_on_from_pwr : p.bulb_default_states_picker_title_on_from_app));
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            j.y("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.adapter = new SmartBulbLightStatePickerAdapter(getContext(), true, this.deviceContext);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            j.y("recyclerView");
            recyclerView3 = null;
        }
        SmartBulbLightStatePickerAdapter smartBulbLightStatePickerAdapter = this.adapter;
        if (smartBulbLightStatePickerAdapter == null) {
            j.y("adapter");
            smartBulbLightStatePickerAdapter = null;
        }
        recyclerView3.setAdapter(smartBulbLightStatePickerAdapter);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20);
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            j.y("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addItemDecoration(dividerItemDecoration);
        RecyclerView recyclerView5 = this.recyclerView;
        if (recyclerView5 == null) {
            j.y("recyclerView");
        } else {
            recyclerView2 = recyclerView5;
        }
        en.a.f(recyclerView2).g(this);
        Sd();
    }
}
