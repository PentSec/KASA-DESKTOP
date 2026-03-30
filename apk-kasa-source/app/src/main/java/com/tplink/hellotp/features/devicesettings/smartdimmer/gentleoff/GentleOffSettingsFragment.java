package com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker.GentleOffCircularPicker;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import pn.d;
import u7.j;
import u7.p;
import wg.c;

/* JADX INFO: loaded from: classes3.dex */
public class GentleOffSettingsFragment extends AbstractMvpFragment<c, wg.b> implements c, d {
    private static final String A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f17289y = "GentleOffSettingsFragment";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f17290z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f17291i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f17292k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListItemViewWithCheckBox f17293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ListItemViewWithCheckBox f17294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ListItemViewWithCheckBox f17295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ListItemViewWithCheckBox f17296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.tplink.hellotp.ui.c f17297s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private GentleOffCircularPicker f17298v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private GentleOffTime f17299w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private i f17300x = new a();

    class a implements i<ListItemViewWithCheckBox> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(ListItemViewWithCheckBox listItemViewWithCheckBox, boolean z11) {
            GentleOffTime gentleOffTimeJe = GentleOffSettingsFragment.this.je(GentleOffSettingsFragment.this.f17297s.d());
            if (gentleOffTimeJe == null) {
                return;
            }
            GentleOffSettingsFragment.this.f17299w = gentleOffTimeJe;
            if (gentleOffTimeJe == GentleOffTime.CUSTOM) {
                GentleOffSettingsFragment.this.f17298v.setVisibility(0);
            } else {
                GentleOffSettingsFragment.this.f17298v.setVisibility(8);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17302a;

        static {
            int[] iArr = new int[GentleOffTime.values().length];
            f17302a = iArr;
            try {
                iArr[GentleOffTime.THREE_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17302a[GentleOffTime.TEN_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17302a[GentleOffTime.THIRTY_SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17302a[GentleOffTime.ONE_MINUTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17302a[GentleOffTime.FIVE_MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17302a[GentleOffTime.CUSTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        String simpleName = GentleOffSettingsFragment.class.getSimpleName();
        f17290z = simpleName + "KEY_DEVICE_ID";
        A = simpleName + "KEY_GENTLE_ON_OFF_MODE";
    }

    private int Ld() {
        GentleOffTime gentleOffTime = this.f17299w;
        if (gentleOffTime == null) {
            return -1;
        }
        switch (b.f17302a[gentleOffTime.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return GentleOffTime.resolveGentleOffTime(this.f17299w);
            case 6:
                return this.f17298v.getPickerTimeInMillSecs();
            default:
                return 300000;
        }
    }

    @Nullable
    private DeviceContext Sd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17290z;
            if (arguments.containsKey(str)) {
                return this.f21517a.c().z(getArguments().getString(str));
            }
        }
        return null;
    }

    private boolean Wd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = A;
            if (arguments.containsKey(str)) {
                return getArguments().getBoolean(str);
            }
        }
        return false;
    }

    public static GentleOffSettingsFragment ce(DeviceContext deviceContext) {
        GentleOffSettingsFragment gentleOffSettingsFragment = new GentleOffSettingsFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f17290z, deviceContext.getDeviceId());
        gentleOffSettingsFragment.setArguments(bundle);
        return gentleOffSettingsFragment;
    }

    public static GentleOffSettingsFragment de(DeviceContext deviceContext, boolean z11) {
        GentleOffSettingsFragment gentleOffSettingsFragment = new GentleOffSettingsFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f17290z, deviceContext.getDeviceId());
        bundle.putBoolean(A, z11);
        gentleOffSettingsFragment.setArguments(bundle);
        return gentleOffSettingsFragment;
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

    private void fe(int i11) {
        this.f17296r.setChecked(true);
        this.f17298v.setVisibility(0);
        this.f17298v.setGentleOffTime(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public GentleOffTime je(int i11) {
        if (i11 == u7.i.three_seconds) {
            return GentleOffTime.THREE_SECONDS;
        }
        if (i11 == u7.i.ten_seconds) {
            return GentleOffTime.TEN_SECONDS;
        }
        if (i11 == u7.i.thirty_seconds) {
            return GentleOffTime.THIRTY_SECONDS;
        }
        if (i11 == u7.i.one_minute) {
            return GentleOffTime.ONE_MINUTE;
        }
        if (i11 == u7.i.five_minutes) {
            return GentleOffTime.FIVE_MINUTES;
        }
        if (i11 == u7.i.custom_settings) {
            return GentleOffTime.CUSTOM;
        }
        return null;
    }

    private void le(ListItemViewWithCheckBox listItemViewWithCheckBox) {
        GentleOffTime gentleOffTimeJe = je(listItemViewWithCheckBox.getId());
        if (gentleOffTimeJe == null || getResources() == null) {
            return;
        }
        listItemViewWithCheckBox.a(new wg.a(getResources(), gentleOffTimeJe));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public wg.b i1() {
        return new wg.d(zd0.a.t(this.f21517a), Sd());
    }

    @Override // wg.c
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // wg.c
    public void n5(int i11) {
        f1(false);
        GentleOffTime gentleOffTimeFromValue = GentleOffTime.fromValue(i11);
        this.f17298v.setVisibility(8);
        this.f17299w = gentleOffTimeFromValue;
        switch (b.f17302a[gentleOffTimeFromValue.ordinal()]) {
            case 1:
                this.f17291i.setChecked(true);
                break;
            case 2:
                this.f17292k.setChecked(true);
                break;
            case 3:
                this.f17293o.setChecked(true);
                break;
            case 4:
                this.f17294p.setChecked(true);
                break;
            case 5:
                this.f17295q.setChecked(true);
                break;
            case 6:
                fe(i11);
                break;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        getPresenter().J2(Ld(), Wd());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_settings_gentle_off, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (Sd() != null) {
            f1(true);
            getPresenter().q7(Wd());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (Wd()) {
            ((TextView) view.findViewById(u7.i.text_title)).setText(getString(p.smart_dimmer_configuration_gentle_on));
            ((TextView) view.findViewById(u7.i.gentle_on_off_description)).setText(getString(p.smart_dimmer_configuration_gentle_on_description));
        }
        if (Sd() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(u7.i.three_seconds);
        this.f17291i = listItemViewWithCheckBox;
        le(listItemViewWithCheckBox);
        arrayList.add(this.f17291i);
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(u7.i.ten_seconds);
        this.f17292k = listItemViewWithCheckBox2;
        le(listItemViewWithCheckBox2);
        arrayList.add(this.f17292k);
        ListItemViewWithCheckBox listItemViewWithCheckBox3 = (ListItemViewWithCheckBox) view.findViewById(u7.i.thirty_seconds);
        this.f17293o = listItemViewWithCheckBox3;
        le(listItemViewWithCheckBox3);
        arrayList.add(this.f17293o);
        ListItemViewWithCheckBox listItemViewWithCheckBox4 = (ListItemViewWithCheckBox) view.findViewById(u7.i.one_minute);
        this.f17294p = listItemViewWithCheckBox4;
        le(listItemViewWithCheckBox4);
        arrayList.add(this.f17294p);
        ListItemViewWithCheckBox listItemViewWithCheckBox5 = (ListItemViewWithCheckBox) view.findViewById(u7.i.five_minutes);
        this.f17295q = listItemViewWithCheckBox5;
        le(listItemViewWithCheckBox5);
        arrayList.add(this.f17295q);
        ListItemViewWithCheckBox listItemViewWithCheckBox6 = (ListItemViewWithCheckBox) view.findViewById(u7.i.custom_settings);
        this.f17296r = listItemViewWithCheckBox6;
        le(listItemViewWithCheckBox6);
        arrayList.add(this.f17296r);
        this.f17298v = (GentleOffCircularPicker) view.findViewById(u7.i.gentle_off_picker);
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c((View[]) arrayList.toArray(new View[0]));
        this.f17297s = cVar;
        cVar.e(this.f17300x);
    }
}
