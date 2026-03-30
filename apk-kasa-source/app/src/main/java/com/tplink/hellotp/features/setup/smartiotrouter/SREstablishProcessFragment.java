package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.setup.smartiotrouter.SRSetupFailedFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import im.b;
import im.c;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import u7.i;
import u7.j;
import u7.o;

/* JADX INFO: loaded from: classes3.dex */
public class SREstablishProcessFragment extends AbstractMvpFragment<b, im.a> implements b, SRSetupFailedFragment.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextViewPlus f20990i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private VideoView f20991k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f20992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f20993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceContext f20994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f20995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f20996s;

    public interface a {
        void V1();

        void f6();

        void o(DeviceContext deviceContext);
    }

    private void Dd() {
        Bundle arguments = getArguments();
        this.f20995r = arguments.getString("SREstablishProcessFragment.NEW_SSID");
        this.f20996s = arguments.getString("SREstablishProcessFragment.NEW_PWD");
        if (arguments.containsKey("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT")) {
            String string = getArguments().getString("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT");
            JsonUtils.m(DeviceState.class, DeviceState.DeviceStateDeserializer.class);
            this.f20994q = (DeviceContext) JsonUtils.c(string, DeviceContextImpl.class);
        }
        if (this.f20994q == null && (getActivity() instanceof SRQuickSetupActivity)) {
            this.f20994q = ((SRQuickSetupActivity) getActivity()).getDeviceContext();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public im.a i1() {
        return new c(this.f21517a, this.f20994q, this.f20991k);
    }

    public void Ed(a aVar) {
        this.f20993p = aVar;
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRSetupFailedFragment.b
    public void L3() {
        ((im.a) this.f22611g).h2(this.f20995r, this.f20996s);
    }

    @Override // im.b
    public void M8() {
        a aVar = this.f20993p;
        if (aVar != null) {
            aVar.f6();
        }
    }

    @Override // im.b
    public void Me() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (((SRSetupFailedFragment) childFragmentManager.findFragmentByTag("ShowEstablishProcessFragment_test_failed")) == null) {
            SRSetupFailedFragment sRSetupFailedFragment = new SRSetupFailedFragment();
            sRSetupFailedFragment.setCancelable(false);
            sRSetupFailedFragment.Lc(this);
            sRSetupFailedFragment.show(childFragmentManager, "ShowEstablishProcessFragment_test_failed");
            childFragmentManager.executePendingTransactions();
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRSetupFailedFragment.b
    public void R0() {
        getActivity().finish();
        w00.a.i(getActivity());
    }

    @Override // im.b
    public void V1() {
        a aVar = this.f20993p;
        if (aVar != null) {
            aVar.V1();
        }
    }

    @Override // im.b
    public void V8() {
        this.f20992o.setVisibility(0);
    }

    @Override // im.b
    public void W7() {
        this.f20992o.setVisibility(8);
    }

    @Override // im.b
    public void mg(String str) {
        this.f20990i.setText(str);
    }

    @Override // im.b
    public void o(DeviceContext deviceContext) {
        a aVar = this.f20993p;
        if (aVar != null) {
            aVar.o(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_show_estabilsh_process, viewGroup, false);
        this.f21518b = viewInflate;
        this.f20990i = (TextViewPlus) viewInflate.findViewById(i.processTipTextView);
        this.f20991k = (VideoView) this.f21518b.findViewById(i.processVideoView);
        this.f20992o = this.f21518b.findViewById(i.coverView);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = getActivity();
        getActivity();
        ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f20991k.getLayoutParams();
        layoutParams.addRule(12);
        layoutParams.addRule(10);
        layoutParams.addRule(9);
        layoutParams.addRule(11);
        layoutParams.width = i11;
        layoutParams.height = (i11 * 10) / 9;
        this.f20991k.setVideoPath("android.resource://" + getActivity().getPackageName() + MqttTopic.TOPIC_LEVEL_SEPARATOR + o.sr20_onboarding);
        Dd();
        Yc(this.f21518b);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ((im.a) this.f22611g).E2();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((im.a) this.f22611g).O0();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((im.a) this.f22611g).h2(this.f20995r, this.f20996s);
    }
}
