package com.tplink.hellotp.features.device.detail.smartplug.base;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.countdown.DeviceCountDownActivity;
import com.tplink.hellotp.features.device.DevicePowerButtonView2;
import com.tplink.hellotp.features.device.detail.common.image.DeviceDetailImageResolver;
import com.tplink.hellotp.features.device.deviceportrait.DevicePortraitRepository;
import com.tplink.hellotp.features.device.schedule.list.DeviceScheduleActivity;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.features.powerstats.smartextender.RunTimeActivity;
import com.tplink.hellotp.features.powerstats.smartplug.SmartPlugUsageActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.smarthome.AntiTheftActivity;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import hd.a;
import hd.b;
import java.lang.ref.WeakReference;
import rb.f;
import u7.p;
import u7.q;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSmartPlugDetailFragment<V extends hd.b, P extends hd.a<V>> extends AbstractMvpFragment<V, P> implements f, hd.b, View.OnClickListener {
    private static final String B = AbstractSmartPlugDetailFragment.class.getSimpleName() + "_TAG_ERROR_DIALOG";
    private Runnable A = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private View f14515i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f14516k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    protected TextView f14517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DevicePowerButtonView2 f14518p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SpotlightView f14519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f14520r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f14521s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f14522v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f14523w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f14524x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected DeviceContext f14525y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.tplink.hellotp.features.device.c f14526z;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractSmartPlugDetailFragment.this.re();
            AbstractSmartPlugDetailFragment.this.je();
            AbstractSmartPlugDetailFragment.this.X();
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (AbstractSmartPlugDetailFragment.this.getActivity() != null) {
                dialogInterface.dismiss();
                AbstractSmartPlugDetailFragment.this.getActivity().finish();
            }
        }
    }

    private static class d extends AsyncTask<DeviceContext, Void, StateListDrawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<AbstractSmartPlugDetailFragment> f14530a;

        d(AbstractSmartPlugDetailFragment abstractSmartPlugDetailFragment) {
            this.f14530a = new WeakReference<>(abstractSmartPlugDetailFragment);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StateListDrawable doInBackground(DeviceContext... deviceContextArr) {
            if (deviceContextArr.length < 1) {
                return null;
            }
            DeviceContext deviceContext = deviceContextArr[0];
            AbstractSmartPlugDetailFragment abstractSmartPlugDetailFragment = this.f14530a.get();
            if (abstractSmartPlugDetailFragment == null) {
                return null;
            }
            return abstractSmartPlugDetailFragment.le(abstractSmartPlugDetailFragment.getActivity(), deviceContext);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(StateListDrawable stateListDrawable) {
            AbstractSmartPlugDetailFragment abstractSmartPlugDetailFragment;
            super.onPostExecute(stateListDrawable);
            if (stateListDrawable == null || (abstractSmartPlugDetailFragment = this.f14530a.get()) == null || !((TPFragment) abstractSmartPlugDetailFragment).f21519c) {
                return;
            }
            abstractSmartPlugDetailFragment.Sd(stateListDrawable);
        }
    }

    private void Ld() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.f14516k.setActivated(this.f14518p.w());
        this.f14516k.setImageDrawable(drawable);
    }

    private void Wd() {
        TextView textView = this.f14517o;
        if (textView == null) {
            return;
        }
        textView.setText(this.f14525y.getDeviceAlias());
    }

    private void ce() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f14525y = i.u().c().z(string);
            }
        }
        if (this.f14525y == null) {
            this.f14525y = new DeviceContextImpl();
        }
    }

    private void fe() {
        boolean zW = this.f14518p.w();
        this.f14518p.B(true);
        getPresenter().p(this.f14525y, zW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public StateListDrawable le(Context context, DeviceContext deviceContext) {
        if (context == null) {
            return null;
        }
        if (this.f14526z == null) {
            this.f14526z = new DeviceDetailImageResolver(context, new DevicePortraitRepository(context));
        }
        return this.f14526z.a(deviceContext);
    }

    private void me(DeviceContext deviceContext) {
        if (this.f14524x == null) {
            return;
        }
        if (td0.b.m(deviceContext, "traits.devices.EnergyMonitoring")) {
            this.f14524x.setText(p.usage_energy);
            this.f14524x.setContentDescription(getString(p.talkback_check_usage));
        } else {
            this.f14524x.setText(p.runtime_title);
            this.f14524x.setContentDescription(getString(p.talkback_check_runtime));
        }
    }

    private void pe(DeviceContext deviceContext) {
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.e(deviceContext, SmartPlugDeviceState.class);
        if (smartPlugDeviceState == null) {
            return;
        }
        this.f14519q.setFullScreenLight(Integer.valueOf(Utils.J(smartPlugDeviceState.getRelayState(), 0)).intValue() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.A);
            view.postDelayed(this.A, 60000L);
        }
    }

    @Override // hd.b
    public void E1(DeviceContext deviceContext) {
        this.f14525y = deviceContext;
        if (he.a.d(deviceContext)) {
            N6();
        } else {
            X();
        }
    }

    @Override // hd.b
    public void K1(boolean z11, boolean z12, boolean z13) {
        if (z13) {
            this.f14518p.setPowerState(z11);
        } else {
            this.f14518p.setPowerState(false);
        }
        this.f14518p.B(z12);
        this.f14519q.a(z11);
        this.f14516k.setActivated(this.f14518p.w());
    }

    @Override // hd.b
    public void N6() {
        DialogFragment dialogFragmentB;
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager.findFragmentByTag(he.a.c()) == null && (dialogFragmentB = he.a.b(this.f14525y, getContext(), new c())) != null && this.f21519c) {
            dialogFragmentB.show(childFragmentManager, he.a.c());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public P td() {
        return new hd.c(zd0.a.s(getContext()), this.f21517a.c());
    }

    @Override // on.b
    public void X() {
        Wd();
        ne(this.f14525y);
        pe(this.f14525y);
        new d(this).execute(this.f14525y);
        me(this.f14525y);
    }

    protected abstract int de();

    protected void je() {
        if (getPresenter() != null) {
            getPresenter().W4(this.f14525y);
        }
    }

    @Override // hd.b
    public void l(IOTResponse iOTResponse) {
        if (getActivity() == null || getActivity().getSupportFragmentManager() == null) {
            return;
        }
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        String str = B;
        if (((AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str)) == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
            String string = getResources().getString(p.alert_device_unreachable_title);
            String string2 = getResources().getString(p.alert_device_unreachable_message);
            builderTc.setPositiveButton(p.button_ok_uppercase, new a());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (!this.f21519c || alertStyleDialogFragmentGd.isVisible() || alertStyleDialogFragmentGd.isAdded()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(getActivity(), str);
        }
    }

    protected void ne(DeviceContext deviceContext) {
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.e(deviceContext, SmartPlugDeviceState.class);
        if (smartPlugDeviceState == null) {
            return;
        }
        this.f14518p.setPowerState(Integer.valueOf(Utils.J(smartPlugDeviceState.getRelayState(), 0)).intValue() > 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.button_power) {
            fe();
            return;
        }
        if (id2 == u7.i.button_runtime) {
            if (td0.b.m(this.f14525y, "traits.devices.EnergyMonitoring")) {
                SmartPlugUsageActivity.qh(getActivity(), this.f14525y.getDeviceId());
                return;
            } else {
                RunTimeActivity.rh(getActivity(), this.f14525y.getDeviceId());
                return;
            }
        }
        if (id2 == u7.i.button_schedule) {
            DeviceScheduleActivity.INSTANCE.a(getActivity(), this.f14525y);
            return;
        }
        if (id2 == u7.i.button_away) {
            AntiTheftActivity.ki(getActivity(), this.f14525y.getDeviceId());
        } else if (id2 == u7.i.button_timer) {
            DeviceCountDownActivity.rh(getActivity(), this.f14525y.getDeviceId());
        } else if (id2 == u7.i.image_nav_action_icon) {
            DeviceSettingActivity.Ah(getActivity(), this.f14525y, q.AppTheme2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(de(), viewGroup, false);
        ce();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Ld();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Ld();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        je();
        X();
        re();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(u7.i.image_nav_action_icon);
        this.f14515i = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        this.f14516k = (ImageView) view.findViewById(u7.i.image_device_background);
        this.f14517o = (TextView) view.findViewById(u7.i.text_title);
        DevicePowerButtonView2 devicePowerButtonView2 = (DevicePowerButtonView2) view.findViewById(u7.i.button_device_power);
        this.f14518p = devicePowerButtonView2;
        devicePowerButtonView2.setOnClickListener(this);
        this.f14518p.setImportantForAccessibility(1);
        View viewFindViewById2 = view.findViewById(u7.i.button_schedule);
        this.f14520r = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f14520r.setContentDescription(getString(p.talkback_set_schedule));
        View viewFindViewById3 = view.findViewById(u7.i.button_away);
        this.f14521s = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        this.f14521s.setContentDescription(getString(p.talkback_set_away));
        View viewFindViewById4 = view.findViewById(u7.i.button_timer);
        this.f14522v = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this);
        this.f14522v.setContentDescription(getString(p.talkback_set_timer));
        View viewFindViewById5 = view.findViewById(u7.i.button_runtime);
        this.f14523w = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(this);
        }
        this.f14524x = (TextView) view.findViewById(u7.i.text_energy_runtime);
        this.f14519q = (SpotlightView) view.findViewById(u7.i.view_spotlight);
    }
}
