package com.tplink.hellotp.features.devicesettings.smartdimmer.customaction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.DimmerSettingsHelper;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.presetspicker.PresetsPicker;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import java.util.ArrayList;
import java.util.List;
import pn.d;
import sg.f;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CustomActionSettingsFragment extends AbstractMvpFragment<sg.b, sg.a> implements sg.b, d {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f17236v = "CustomActionSettingsFragment";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f17237w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f17238x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f17239i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f17240k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListItemViewWithCheckBox f17241o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ListItemViewWithCheckBox f17242p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PresetsPicker f17243q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<ListItemViewWithCheckBox> f17244r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f17245s;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            CustomActionSettingsFragment customActionSettingsFragment = CustomActionSettingsFragment.this;
            if (customActionSettingsFragment.fe(customActionSettingsFragment.f17245s.d()) == LightMode.CUSTOMIZE_PRESET) {
                CustomActionSettingsFragment.this.f17243q.setVisibility(0);
            } else {
                CustomActionSettingsFragment.this.f17243q.setVisibility(8);
            }
            CustomActionSettingsFragment.this.je();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17247a;

        static {
            int[] iArr = new int[LightMode.values().length];
            f17247a = iArr;
            try {
                iArr[LightMode.INSTANT_ON_OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17247a[LightMode.GENTLE_ON_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17247a[LightMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17247a[LightMode.CUSTOMIZE_PRESET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        String simpleName = CustomActionSettingsFragment.class.getSimpleName();
        f17237w = simpleName + "KEY_DEVICE_ID";
        f17238x = simpleName + "KEY_SPECIAL_ACTION_TYPE";
    }

    @Nullable
    private DeviceContext Od() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17237w;
            if (arguments.containsKey(str)) {
                return this.f21517a.c().z(getArguments().getString(str));
            }
        }
        return null;
    }

    @Nullable
    private CustomAction Sd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17238x;
            if (arguments.containsKey(str)) {
                return (CustomAction) getArguments().getSerializable(str);
            }
        }
        return null;
    }

    public static CustomActionSettingsFragment Wd(DeviceContext deviceContext, CustomAction customAction) {
        CustomActionSettingsFragment customActionSettingsFragment = new CustomActionSettingsFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f17237w, deviceContext.getDeviceId());
        bundle.putSerializable(f17238x, customAction);
        customActionSettingsFragment.setArguments(bundle);
        return customActionSettingsFragment;
    }

    private void ce(Integer num) {
        this.f17242p.setChecked(true);
        this.f17243q.setVisibility(0);
        if (num != null) {
            this.f17243q.f(num.intValue());
        }
    }

    private void de() {
        if (Od() == null || Sd() == null) {
            return;
        }
        f1(true);
        getPresenter().V4(Sd());
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public LightMode fe(int i11) {
        if (i11 == u7.i.none) {
            return LightMode.NONE;
        }
        if (i11 == u7.i.instant_on_off) {
            return LightMode.INSTANT_ON_OFF;
        }
        if (i11 == u7.i.gentle_off) {
            return LightMode.GENTLE_ON_OFF;
        }
        if (i11 == u7.i.preset) {
            return LightMode.CUSTOMIZE_PRESET;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je() {
        List<ListItemViewWithCheckBox> list = this.f17244r;
        if (list == null || list.size() == 0) {
            return;
        }
        int size = this.f17244r.size();
        for (int i11 = 0; i11 < size; i11++) {
            ListItemViewWithCheckBox listItemViewWithCheckBox = this.f17244r.get(i11);
            if (listItemViewWithCheckBox.getItemTitle() != null) {
                listItemViewWithCheckBox.setContentDescription(getString(listItemViewWithCheckBox.isChecked() ? p.talkback_state_selected : p.talkback_state_unselected, listItemViewWithCheckBox.getItemTitle().toString()));
            }
        }
    }

    private void le(ListItemViewWithCheckBox listItemViewWithCheckBox) {
        LightMode lightModeFe = fe(listItemViewWithCheckBox.getId());
        if (lightModeFe == null || getResources() == null) {
            return;
        }
        listItemViewWithCheckBox.a(new xn.a(DimmerSettingsHelper.b(getResources(), lightModeFe), lightModeFe));
    }

    private void me(View view) {
        List<LightState> preferredStates;
        this.f17243q = (PresetsPicker) view.findViewById(u7.i.presets_picker);
        DeviceContext deviceContextOd = Od();
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(deviceContextOd, SmartDimmerDeviceState.class);
        if (deviceContextOd == null || smartDimmerDeviceState == null || (preferredStates = smartDimmerDeviceState.getPreferredStates()) == null) {
            return;
        }
        this.f17243q.b(new tg.a(preferredStates, deviceContextOd));
    }

    private void ne(View view) {
        ArrayList arrayList = new ArrayList();
        this.f17239i = (ListItemViewWithCheckBox) view.findViewById(u7.i.none);
        this.f17240k = (ListItemViewWithCheckBox) view.findViewById(u7.i.instant_on_off);
        this.f17241o = (ListItemViewWithCheckBox) view.findViewById(u7.i.gentle_off);
        this.f17242p = (ListItemViewWithCheckBox) view.findViewById(u7.i.preset);
        arrayList.add(this.f17239i);
        le(this.f17239i);
        arrayList.add(this.f17240k);
        le(this.f17240k);
        arrayList.add(this.f17241o);
        le(this.f17241o);
        arrayList.add(this.f17242p);
        le(this.f17242p);
        this.f17244r.addAll(arrayList);
        c cVar = new c((View[]) arrayList.toArray(new ListItemViewWithCheckBox[0]));
        this.f17245s = cVar;
        cVar.e(new a());
    }

    private void pe(View view) {
        CustomAction customActionSd = Sd();
        if (customActionSd != null) {
            TextView textView = (TextView) view.findViewById(u7.i.text_title);
            TextView textView2 = (TextView) view.findViewById(u7.i.special_action_description);
            if (customActionSd == CustomAction.DOUBLE_TAP) {
                textView.setText(p.device_settings_double_tap);
                textView2.setText(p.dimmer_settings_double_tap_description);
            } else {
                textView.setText(p.device_settings_long_press);
                textView2.setText(p.dimmer_settings_long_press_description);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public sg.a i1() {
        return new f(zd0.a.t(this.f21517a), Od());
    }

    @Override // sg.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // sg.b
    public void ea(LightMode lightMode, @Nullable Integer num) {
        f1(false);
        if (lightMode == null) {
            return;
        }
        this.f17245s.b();
        this.f17243q.setVisibility(8);
        int i11 = b.f17247a[lightMode.ordinal()];
        if (i11 == 1) {
            this.f17240k.setChecked(true);
        } else if (i11 == 2) {
            this.f17241o.setChecked(true);
        } else if (i11 == 3) {
            this.f17239i.setChecked(true);
        } else if (i11 == 4) {
            ce(num);
        }
        je();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        LightMode lightModeFe;
        if (Od() == null || Sd() == null || (lightModeFe = fe(this.f17245s.d())) == null) {
            return false;
        }
        if (lightModeFe != LightMode.CUSTOMIZE_PRESET) {
            getPresenter().z4(Sd(), lightModeFe, null);
        } else if (this.f17243q.getSelectedPresetIndex() != null) {
            getPresenter().z4(Sd(), lightModeFe, this.f17243q.getSelectedPresetIndex());
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_custom_action, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        de();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        me(view);
        ne(view);
        pe(view);
    }
}
