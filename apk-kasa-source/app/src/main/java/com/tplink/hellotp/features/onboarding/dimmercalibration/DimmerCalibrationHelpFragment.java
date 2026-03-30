package com.tplink.hellotp.features.onboarding.dimmercalibration;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.j;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.regex.Pattern;
import u7.f;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DimmerCalibrationHelpFragment extends TPFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f18720r = "DimmerCalibrationHelpFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f18721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ui.a f18722g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f18723i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f18724k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f18725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18726p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f18727q = new b();

    class a implements j.b {
        a() {
        }

        @Override // com.tplink.hellotp.ui.j.b
        public void a(String str) {
            DimmerCalibrationHelpFragment.this.Cd();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DimmerCalibrationHelpFragment.this.getActivity() == null) {
                return;
            }
            DimmerCalibrationHelpFragment.this.getActivity().onBackPressed();
        }
    }

    public static DimmerCalibrationHelpFragment Ad(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        DimmerCalibrationHelpFragment dimmerCalibrationHelpFragment = new DimmerCalibrationHelpFragment();
        dimmerCalibrationHelpFragment.setArguments(bundle);
        return dimmerCalibrationHelpFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        this.f18722g.la();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ud() {
        /*
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 != 0) goto L7
            return
        L7:
            android.os.Bundle r0 = r2.getArguments()
            java.lang.String r1 = "EXTRA_DEVICE_CONTEXT"
            java.io.Serializable r0 = r0.getSerializable(r1)
            com.tplinkra.iot.devices.DeviceContext r0 = (com.tplinkra.iot.devices.DeviceContext) r0
            r2.f18721f = r0
            java.lang.Integer r0 = r0.getMaxThresholdEnable()
            if (r0 == 0) goto L29
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f18721f
            java.lang.Integer r0 = r0.getMaxThresholdEnable()
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L29
            goto L2a
        L29:
            r1 = 0
        L2a:
            r2.f18726p = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.dimmercalibration.DimmerCalibrationHelpFragment.ud():void");
    }

    private void yd() {
        String string;
        String string2;
        if (DeviceRegistry.SmartPlug.KP405.equals(this.f18721f.getModel())) {
            int i11 = p.qig_min_dimmer_brightness_message;
            int i12 = p.device_short_name_kp405;
            string = getString(i11, getString(i12));
            string2 = getString(p.qig_min_max_dimmer_brightness_message, getString(i12));
        } else {
            int i13 = p.qig_min_dimmer_brightness_message;
            int i14 = p.smart_dimmer;
            string = getString(i13, getString(i14));
            string2 = getString(p.qig_min_max_dimmer_brightness_message, getString(i14));
        }
        TextView textView = this.f18723i;
        if (this.f18726p) {
            string = string2;
        }
        textView.setText(string);
        this.f18725o.setText(this.f18726p ? getString(p.maximum_and_minimum_brightness) : getString(p.hs220_qig_min_brightness_title));
        String string3 = getString(p.hs220_qig_visiting_support);
        this.f18724k.setText(String.format(getString(p.hs220_qig_i_need_help_message), string3));
        new j().a(Pattern.compile(string3), ContextCompat.getColor(getContext(), f.text_bullet_body), new a()).d(this.f18724k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ui.a) {
            this.f18722g = (ui.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(u7.j.fragment_dimmer_calibration_help, viewGroup, false);
        ud();
        this.f18723i = (TextView) this.f21518b.findViewById(i.text_bullet_one_text);
        this.f18724k = (TextView) this.f21518b.findViewById(i.text_bullet_two_text);
        this.f18725o = (TextView) this.f21518b.findViewById(i.text_bullet_one_title);
        yd();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f21518b.findViewById(i.image_close).setOnClickListener(this.f18727q);
    }
}
