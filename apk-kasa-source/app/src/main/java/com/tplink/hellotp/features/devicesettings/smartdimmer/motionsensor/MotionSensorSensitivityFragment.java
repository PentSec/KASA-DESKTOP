package com.tplink.hellotp.features.devicesettings.smartdimmer.motionsensor;

import ah.e;
import ah.f;
import ah.g;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import ln.b;
import pn.d;
import u7.i;
import u7.j;
import u7.p;
import zd0.a;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class MotionSensorSensitivityFragment extends AbstractMvpFragment<f, e> implements f, d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f17405q = "MotionSensorSensitivityFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f17406i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f17407k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListItemViewWithCheckBox f17408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f17409p;

    @Nullable
    private DeviceContext Dd() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_KEY_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("EXTRA_KEY_DEVICE_ID"));
    }

    public static MotionSensorSensitivityFragment Ed(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        MotionSensorSensitivityFragment motionSensorSensitivityFragment = new MotionSensorSensitivityFragment();
        motionSensorSensitivityFragment.setArguments(bundle);
        return motionSensorSensitivityFragment;
    }

    private int Gd(int i11) {
        if (i11 == i.far_range) {
            return 0;
        }
        if (i11 == i.mid_range) {
            return 1;
        }
        return i11 == i.close_range ? 2 : 0;
    }

    private void Ld(View view) {
        TextView textView = (TextView) view.findViewById(i.tv_description);
        Context context = getContext();
        zn.d dVarC = new d.b().e("Roboto/Roboto-Bold.ttf").d(Integer.valueOf(u7.f.text_body)).c();
        int i11 = p.dimmer_motion_sensor_sensitivity_description;
        int i12 = p.text_reduce;
        int i13 = p.text_increase;
        textView.setText(zn.c.b(context, dVarC, getString(i11, getString(i12), getString(i13)), getString(i12), getString(i13)));
    }

    private void Od(ListItemViewWithCheckBox listItemViewWithCheckBox) {
        int id2 = listItemViewWithCheckBox.getId();
        listItemViewWithCheckBox.setItemTitle(id2 == i.far_range ? getString(p.dimmer_setting_far_range_title) : id2 == i.mid_range ? getString(p.dimmer_motion_sensor_sens_mid_range) : id2 == i.close_range ? getString(p.dimmer_setting_close_range_title) : "");
    }

    private void Sd(View view) {
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(i.far_range);
        this.f17406i = listItemViewWithCheckBox;
        Od(listItemViewWithCheckBox);
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(i.mid_range);
        this.f17407k = listItemViewWithCheckBox2;
        Od(listItemViewWithCheckBox2);
        ListItemViewWithCheckBox listItemViewWithCheckBox3 = (ListItemViewWithCheckBox) view.findViewById(i.close_range);
        this.f17408o = listItemViewWithCheckBox3;
        Od(listItemViewWithCheckBox3);
        arrayList.add(this.f17406i);
        arrayList.add(this.f17407k);
        arrayList.add(this.f17408o);
        this.f17409p = new c((View[]) arrayList.toArray(new View[0]));
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            b.b((AppCompatActivity) getActivity(), b.f82009a);
        } else {
            b.g((AppCompatActivity) getActivity(), b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public e i1() {
        return new g(a.s(getContext()), Dd());
    }

    @Override // ah.f
    public void Nd(Integer num, List<Integer> list) {
        f1(false);
        this.f17409p.b();
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue == 0) {
            this.f17406i.setChecked(true);
            return;
        }
        if (iIntValue == 1) {
            this.f17407k.setChecked(true);
        } else if (iIntValue == 2) {
            this.f17408o.setChecked(true);
        } else {
            if (iIntValue != 3) {
                return;
            }
            this.f17406i.setChecked(true);
        }
    }

    @Override // ah.f
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (getPresenter() == null) {
            return false;
        }
        getPresenter().i8(Integer.valueOf(Gd(this.f17409p.d())), null);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_motion_sensor_sensitivity, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            f1(true);
            getPresenter().p2();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld(view);
        Sd(view);
    }
}
