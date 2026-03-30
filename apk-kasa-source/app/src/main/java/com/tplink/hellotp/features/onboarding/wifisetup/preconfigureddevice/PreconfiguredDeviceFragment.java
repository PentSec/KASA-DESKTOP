package com.tplink.hellotp.features.onboarding.wifisetup.preconfigureddevice;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.IOTRequestSendHelper;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import dl.c;
import java.util.concurrent.ExecutorService;
import u7.i;
import u7.j;
import u7.p;
import yk.d;

/* JADX INFO: loaded from: classes3.dex */
public class PreconfiguredDeviceFragment extends AbstractMvpFragment<c, dl.b> implements c, View.OnClickListener, d {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f19946v = "PreconfiguredDeviceFragment";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f19947w = PreconfiguredDeviceFragment.class.getSimpleName() + ".TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private yk.c f19948i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private yk.b f19949k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f19950o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AddDeviceViewType f19951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ButtonWithProgress f19952q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ButtonWithProgress f19953r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f19954s;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class b extends IOTRequestSendHelper {
        b() {
        }

        @Override // com.tplinkra.iot.IOTRequestSendHelper
        public Object send(Object obj) {
            return x7.b.i().j(obj).b();
        }
    }

    private void Dd() {
        ((TextView) this.f21518b.findViewById(i.tv_subtext_1)).setText(getString(p.preconfigured_device_message1, DeviceType.getDeviceTypeFrom(this.f19950o).getDisplayString(getContext())));
        View viewFindViewById = this.f21518b.findViewById(i.recommended_text);
        View viewFindViewById2 = this.f21518b.findViewById(i.button_no_reset);
        viewFindViewById.setVisibility(4);
        viewFindViewById2.setVisibility(4);
    }

    private void pb(boolean z11) {
        if (z11) {
            ln.b.g((AppCompatActivity) getActivity(), f19947w);
        } else {
            ln.b.b((AppCompatActivity) getActivity(), f19947w);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public dl.b i1() {
        return new dl.d((ExecutorService) this.f21517a.g(), zd0.a.s(getContext()), this.f19950o, this.f21517a.i().a(), new TimeZoneInfo(x7.i.e()));
    }

    @Override // yk.d
    public void Xb(yk.c cVar) {
        this.f19948i = cVar;
    }

    @Override // dl.c
    public void a4(boolean z11) {
        yk.b bVar;
        pb(true);
        if (z11 && (bVar = this.f19949k) != null) {
            bVar.kd();
            return;
        }
        this.f19952q.b();
        this.f19953r.b();
        Toast.makeText(getContext(), getString(p.request_failed_dialog_message), 1).show();
    }

    @Override // yk.d
    public String f() {
        return f19946v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof yk.c) {
            this.f19948i = (yk.c) activity;
        }
        if (activity instanceof yk.b) {
            this.f19949k = (yk.b) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        yk.c cVar;
        int id2 = view.getId();
        if (id2 == i.button_reset) {
            pb(false);
            this.f19952q.c(true);
            getPresenter().reset();
        } else if (id2 == i.button_no_reset) {
            pb(false);
            this.f19953r.c(true);
            getPresenter().z1(this.f19954s);
        } else {
            if (id2 != i.button_exit || (cVar = this.f19948i) == null) {
                return;
            }
            cVar.P2();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_preconfigured_device, viewGroup, false);
        yk.c cVar = this.f19948i;
        if (cVar != null) {
            DeviceContext deviceContext = cVar.getDeviceContext();
            if (deviceContext != null) {
                this.f19950o = deviceContext.m129clone();
            }
            this.f19951p = this.f19948i.e0();
        }
        this.f21518b.setOnTouchListener(new a());
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        boolean zJ = mb.a.j(this.f19950o, zd0.a.s(getActivity()).E());
        this.f19954s = zJ;
        if (!zJ) {
            Dd();
        }
        ((TextView) view.findViewById(i.tv_subtext_1)).setText(getString(p.preconfigured_device_message1, DeviceType.getDeviceTypeFrom(this.f19950o).getDisplayString(getContext(), this.f19950o)));
        this.f19952q = (ButtonWithProgress) view.findViewById(i.button_reset);
        this.f19953r = (ButtonWithProgress) view.findViewById(i.button_no_reset);
        this.f19952q.setOnClickListener(this);
        this.f19953r.setOnClickListener(this);
        this.f21518b.findViewById(i.button_exit).setOnClickListener(this);
        if (td0.b.u(this.f19951p)) {
            ((DeviceContextImpl) this.f19950o).setProtocol(Protocol.BLE);
            ((DeviceContextImpl) this.f19950o).setIOTRequestSendHelper(new b());
        }
    }
}
