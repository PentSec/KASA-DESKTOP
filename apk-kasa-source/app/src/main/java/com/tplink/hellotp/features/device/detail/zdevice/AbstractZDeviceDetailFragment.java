package com.tplink.hellotp.features.device.detail.zdevice;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.TriggeredStateContainerView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractZDeviceDetailFragment<V extends c, P extends com.tplink.hellotp.ui.mvp.b<V>> extends AbstractMvpFragment<V, P> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f14635w = "AbstractZDeviceDetailFragment";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f14636x = AbstractZDeviceDetailFragment.class.getSimpleName() + "KEY_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f14637i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Toolbar f14638k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected TextView f14639o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected View f14640p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected TriggeredStateContainerView f14641q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected ImageView f14642r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected DeviceImageResolver f14643s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f14644v = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractZDeviceDetailFragment.this.getActivity().finish();
            w00.a.i(AbstractZDeviceDetailFragment.this.getActivity());
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!((TPFragment) AbstractZDeviceDetailFragment.this).f21519c || AbstractZDeviceDetailFragment.this.Dd() == null) {
                return;
            }
            DeviceSettingActivity.zh(AbstractZDeviceDetailFragment.this.getActivity(), AbstractZDeviceDetailFragment.this.Dd());
        }
    }

    private void Ld() {
        TextView textView;
        DeviceContext deviceContextDd = Dd();
        if (deviceContextDd != null && (textView = this.f14639o) != null) {
            textView.setText(deviceContextDd.getDeviceAlias());
        } else {
            if (!this.f21519c || getView() == null) {
                return;
            }
            Toast.makeText(getActivity(), "DeviceContext is null or DeviceNameTextView is null", 0).show();
        }
    }

    private void Od() {
        Toolbar toolbar = this.f14638k;
        if (toolbar == null || this.f14640p == null) {
            return;
        }
        toolbar.setNavigationIcon(h.icon_back);
        this.f14640p.setOnClickListener(this.f14644v);
        this.f14638k.setNavigationOnClickListener(new a());
    }

    private void Sd() {
        Ld();
        Wd(this.f21517a.c().z(this.f14637i));
    }

    @Nullable
    protected DeviceContext Dd() {
        if (TextUtils.isEmpty(this.f14637i)) {
            return null;
        }
        return this.f21517a.c().z(this.f14637i);
    }

    protected String Ed() {
        if (getArguments() == null) {
            return "";
        }
        Bundle arguments = getArguments();
        String str = f14636x;
        return arguments.containsKey(str) ? getArguments().getString(str) : "";
    }

    protected abstract int Gd();

    protected abstract void Wd(DeviceContext deviceContext);

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(Gd(), viewGroup, false);
        this.f21518b = viewInflate;
        this.f14638k = (Toolbar) viewInflate.findViewById(i.toolbar);
        this.f14639o = (TextView) this.f21518b.findViewById(i.device_alias_view);
        this.f14640p = this.f21518b.findViewById(i.device_setting);
        this.f14642r = (ImageView) this.f21518b.findViewById(i.device_icon_detail);
        this.f14641q = (TriggeredStateContainerView) this.f21518b.findViewById(i.triggered_container_view);
        this.f14637i = Ed();
        this.f14643s = new DeviceImageResolver(PortraitManager.D(getActivity()), getResources(), getActivity());
        Sd();
        Od();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ld();
    }
}
