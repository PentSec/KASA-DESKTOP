package com.tplink.hellotp.features.devicesettings.smartdimmer.lightsensor;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.NumberSeekBarPlus;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LightSensorAmbianceFragment extends AbstractMvpFragment<yg.b, yg.a> implements yg.b, pn.d {
    public static final String Z = "LightSensorAmbianceFragment";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f17317p0 = LightSensorAmbianceFragment.class.getSimpleName() + "KEY_DIALOG_TAG";
    private View A;
    private View B;
    private View H;
    private View I;
    private View L;
    private NumberSeekBarPlus M;
    private NumberSeekBarPlus P;
    private NumberSeekBarPlus Q;
    private NumberSeekBarPlus W;
    private NumberSeekBarPlus X;
    private NumberSeekBarPlus Y;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f17318i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f17319k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Animation f17320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f17321p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.tplink.hellotp.ui.c f17322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ListItemViewWithCheckBox f17323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ListItemViewWithCheckBox f17324s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ListItemViewWithCheckBox f17325v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ListItemViewWithCheckBox f17326w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ListItemViewWithCheckBox f17327x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ListItemViewWithCheckBox f17328y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f17329z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LightSensorAmbianceFragment.this.Ye();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LightSensorAmbianceFragment.this.getPresenter() == null || LightSensorAmbianceFragment.this.f17321p) {
                return;
            }
            LightSensorAmbianceFragment.this.Ze(true);
            LightSensorAmbianceFragment.this.getPresenter().f8();
        }
    }

    class c implements i {
        c() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            LightSensorAmbianceFragment.this.f17329z.setVisibility(LightSensorAmbianceFragment.this.f17323r.isChecked() ? 0 : 8);
            LightSensorAmbianceFragment.this.A.setVisibility(LightSensorAmbianceFragment.this.f17324s.isChecked() ? 0 : 8);
            LightSensorAmbianceFragment.this.B.setVisibility(LightSensorAmbianceFragment.this.f17325v.isChecked() ? 0 : 8);
            LightSensorAmbianceFragment.this.H.setVisibility(LightSensorAmbianceFragment.this.f17326w.isChecked() ? 0 : 8);
            LightSensorAmbianceFragment.this.I.setVisibility(LightSensorAmbianceFragment.this.f17327x.isChecked() ? 0 : 8);
            LightSensorAmbianceFragment.this.L.setVisibility(LightSensorAmbianceFragment.this.f17328y.isChecked() ? 0 : 8);
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    private void De(NumberSeekBarPlus numberSeekBarPlus) {
        numberSeekBarPlus.setActivated(true);
        numberSeekBarPlus.d(true);
        numberSeekBarPlus.setMinValue(0);
        numberSeekBarPlus.setMax(100);
        numberSeekBarPlus.setMyPadding(0, 14, 0, 0);
    }

    private void Fe(View view) {
        this.f17329z = view.findViewById(u7.i.layout_seek_bar1);
        this.A = view.findViewById(u7.i.layout_seek_bar2);
        this.B = view.findViewById(u7.i.layout_seek_bar3);
        this.H = view.findViewById(u7.i.layout_seek_bar4);
        this.I = view.findViewById(u7.i.layout_seek_bar5);
        this.L = view.findViewById(u7.i.layout_seek_bar6);
        this.M = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus1);
        this.P = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus2);
        this.Q = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus3);
        this.W = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus4);
        this.X = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus5);
        this.Y = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus6);
        De(this.M);
        De(this.P);
        De(this.Q);
        De(this.W);
        De(this.X);
        De(this.Y);
    }

    public static LightSensorAmbianceFragment Ke(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        LightSensorAmbianceFragment lightSensorAmbianceFragment = new LightSensorAmbianceFragment();
        lightSensorAmbianceFragment.setArguments(bundle);
        return lightSensorAmbianceFragment;
    }

    private NumberSeekBarPlus Le(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? this.M : this.Y : this.X : this.W : this.Q : this.P : this.M;
    }

    private int Ve(int i11) {
        if (i11 == u7.i.preset1) {
            return 0;
        }
        if (i11 == u7.i.preset2) {
            return 1;
        }
        if (i11 == u7.i.preset3) {
            return 2;
        }
        if (i11 == u7.i.preset4) {
            return 3;
        }
        if (i11 == u7.i.preset5) {
            return 4;
        }
        return i11 == u7.i.preset6 ? 5 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ye() {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        String str = f17317p0;
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str);
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.dimmer_light_sensor_current_ambiance), getString(p.dimmer_light_sensor_current_ambiance_msg, oc.a.t(getContext(), re())), AlertStyleDialogFragment.Tc(getContext()).setPositiveButton(p.button_ok, new d()));
        }
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ze(boolean z11) {
        if (z11) {
            this.f17321p = true;
            this.f17319k.startAnimation(this.f17320o);
        } else {
            this.f17319k.clearAnimation();
            this.f17321p = false;
        }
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

    @Nullable
    private DeviceContext re() {
        if (getArguments() == null || !getArguments().containsKey("KEY_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("KEY_DEVICE_ID"));
    }

    private void ve(View view) {
        ArrayList arrayList = new ArrayList();
        this.f17323r = (ListItemViewWithCheckBox) view.findViewById(u7.i.preset1);
        this.f17324s = (ListItemViewWithCheckBox) view.findViewById(u7.i.preset2);
        this.f17325v = (ListItemViewWithCheckBox) view.findViewById(u7.i.preset3);
        this.f17326w = (ListItemViewWithCheckBox) view.findViewById(u7.i.preset4);
        this.f17327x = (ListItemViewWithCheckBox) view.findViewById(u7.i.preset5);
        this.f17328y = (ListItemViewWithCheckBox) view.findViewById(u7.i.preset6);
        this.f17323r.setItemTitle(getString(p.dimmer_light_sensor_preset_cloudy));
        this.f17324s.setItemTitle(getString(p.dimmer_light_sensor_preset_overcast));
        this.f17325v.setItemTitle(getString(p.dimmer_light_sensor_preset_dusk_dawn));
        this.f17326w.setItemTitle(getString(p.dimmer_light_sensor_preset_twilight));
        this.f17327x.setItemTitle(getString(p.dimmer_light_sensor_preset_total_darkness));
        this.f17328y.setItemTitle(getString(p.scenes_custom_title));
        arrayList.add(this.f17323r);
        arrayList.add(this.f17324s);
        arrayList.add(this.f17325v);
        arrayList.add(this.f17326w);
        arrayList.add(this.f17327x);
        arrayList.add(this.f17328y);
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c((View[]) arrayList.toArray(new View[0]));
        this.f17322q = cVar;
        cVar.e(new c());
    }

    private void xe(View view) {
        this.f17318i = (TextView) view.findViewById(u7.i.tv_current_ambient);
        ((ImageView) view.findViewById(u7.i.iv_ambiance_tips)).setOnClickListener(new a());
        ImageView imageView = (ImageView) view.findViewById(u7.i.iv_refresh_ambiance);
        this.f17319k = imageView;
        imageView.setOnClickListener(new b());
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), u7.d.anim_rotate);
        this.f17320o = animationLoadAnimation;
        animationLoadAnimation.setDuration(400L);
    }

    @Override // yg.b
    public void T9(LightSensorParameters lightSensorParameters) {
        f1(false);
        this.f17322q.b();
        if (lightSensorParameters == null) {
            return;
        }
        if (lightSensorParameters.getDarkIndex() != null) {
            int iIntValue = lightSensorParameters.getDarkIndex().intValue();
            if (iIntValue == 0) {
                this.f17323r.setChecked(true);
                this.f17329z.setVisibility(0);
            } else if (iIntValue == 1) {
                this.f17324s.setChecked(true);
                this.A.setVisibility(0);
            } else if (iIntValue == 2) {
                this.f17325v.setChecked(true);
                this.B.setVisibility(0);
            } else if (iIntValue == 3) {
                this.f17326w.setChecked(true);
                this.H.setVisibility(0);
            } else if (iIntValue == 4) {
                this.f17327x.setChecked(true);
                this.I.setVisibility(0);
            } else if (iIntValue == 5) {
                this.f17328y.setChecked(true);
                this.L.setVisibility(0);
            }
        }
        if (lightSensorParameters.getLevelArray() != null) {
            for (int i11 = 0; i11 < lightSensorParameters.getLevelArray().size(); i11++) {
                Le(i11).setNumber(lightSensorParameters.getLevelArray().get(i11).getValue().intValue());
            }
        }
    }

    @Override // yg.b
    public void e6(String str, int i11) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        if (i11 == 0) {
            f1(false);
        } else if (i11 == 1) {
            Ze(false);
        }
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // yg.b
    public void od(int i11) {
        Ze(false);
        this.f17318i.setText(i11 + "");
    }

    @Override // pn.d
    public boolean onBackPressed() {
        int iVe = Ve(this.f17322q.d());
        getPresenter().l4(iVe, Le(iVe).getNumber());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_light_sensor_ambiance, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            f1(true);
            Ze(true);
            getPresenter().I();
            getPresenter().f8();
            zd0.a aVarS = zd0.a.s(getContext());
            if (aVarS.b0()) {
                return;
            }
            Ye();
            aVarS.v0();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xe(view);
        Fe(view);
        ve(view);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: pe, reason: merged with bridge method [inline-methods] */
    public yg.a i1() {
        return new yg.c(zd0.a.s(getContext()), re());
    }
}
