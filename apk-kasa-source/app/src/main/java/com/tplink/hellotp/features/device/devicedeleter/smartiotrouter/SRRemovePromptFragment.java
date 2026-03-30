package com.tplink.hellotp.features.device.devicedeleter.smartiotrouter;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRRemovePromptFragment extends TPFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f14935s = "SRRemovePromptFragment";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f14936v = SRRemovePromptFragment.class.getSimpleName() + "_TAG_ERROR_DIALOG";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ButtonWithProgressView f14937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f14938g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AlertStyleDialogFragment f14939i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f14940k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f14941o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f14942p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f14943q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f14944r = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRRemovePromptFragment.this.getActivity().finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                ((on.a) SRRemovePromptFragment.this.getActivity()).L2(AffectedDevicesFragment.Ad(), AffectedDevicesFragment.f14930k);
            } catch (ClassCastException e11) {
                r.b(SRRemovePromptFragment.f14935s, Log.getStackTraceString(e11));
            }
        }
    }

    private void Gd() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f14940k = this.f21517a.c().z(string);
            }
        }
        if (this.f14940k == null) {
            this.f14940k = new DeviceContextImpl();
        }
    }

    public static SRRemovePromptFragment Ld(DeviceContext deviceContext) {
        SRRemovePromptFragment sRRemovePromptFragment = new SRRemovePromptFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        sRRemovePromptFragment.setArguments(bundle);
        return sRRemovePromptFragment;
    }

    private void Sd() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT);
        List<DeviceContext> listA = this.f21517a.c().A(arrayList);
        if (listA == null) {
            listA = Collections.emptyList();
        }
        this.f14938g.setText(getString(p.smart_router_remove_dialog_tip_2_desc, String.valueOf(listA.size())));
    }

    public void Od(boolean z11) {
        this.f14942p = z11;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f14941o = (d) this.f21517a.h().get(d.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_sr_remove_prompt, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Gd();
        ((Toolbar) view.findViewById(i.toolbar)).setNavigationOnClickListener(new a());
        TextView textView = (TextView) view.findViewById(i.affected_devices_link);
        this.f14938g = textView;
        textView.setOnClickListener(this.f14943q);
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) view.findViewById(i.delete_device_button);
        this.f14937f = buttonWithProgressView;
        buttonWithProgressView.setOnClickListener(this.f14944r);
        Sd();
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRRemovePromptFragment.this.f14940k == null) {
                r.b(SRRemovePromptFragment.f14935s, "Device Context is null");
            } else if (SRRemovePromptFragment.this.f14942p) {
                i00.b.a().c(SRRemovePromptFragment.this.f14940k.getDeviceId());
            } else {
                SRRemovePromptFragment.this.f14937f.c();
                SRRemovePromptFragment.this.f14941o.a(SRRemovePromptFragment.this.f14940k).a(SRRemovePromptFragment.this.f14940k, new a());
            }
        }

        class a implements d.a {
            a() {
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void jc(IOTResponse iOTResponse, Object obj) {
                SRRemovePromptFragment.this.f14937f.a();
                if (SRRemovePromptFragment.this.f14939i == null) {
                    String string = SRRemovePromptFragment.this.getString(p.unable_to_connect_to_server_title);
                    String string2 = SRRemovePromptFragment.this.getString(p.error_server_connection_failed);
                    AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(SRRemovePromptFragment.this.getContext());
                    SRRemovePromptFragment.this.f14939i = AlertStyleDialogFragment.gd(string, string2, builderTc);
                }
                if (SRRemovePromptFragment.this.f14939i.isVisible()) {
                    return;
                }
                SRRemovePromptFragment.this.f14939i.sd(SRRemovePromptFragment.this.getActivity(), SRRemovePromptFragment.f14936v);
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void v1() {
                SRRemovePromptFragment.this.f14937f.a();
                w00.a.i(SRRemovePromptFragment.this.getActivity());
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void N9() {
            }
        }
    }
}
