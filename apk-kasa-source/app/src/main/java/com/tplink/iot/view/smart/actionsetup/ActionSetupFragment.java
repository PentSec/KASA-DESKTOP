package com.tplink.iot.view.smart.actionsetup;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.adapter.smart.SmartTaskAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.databinding.FragmentSmartActionDetailCardUiBinding;
import com.tplink.iot.view.smart.actionsetup.TriggerEffectiveRemindDialogFragment;
import com.tplink.iot.view.smart.adapter.SmartTriggerAdapter2;
import com.tplink.iot.view.smart.model.CameraActionClassifyType;
import com.tplink.iot.view.smart.model.DeleteSmartResult;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.iot.widget.viewgroup.InnerTimeHMSPicker;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ActionSetupFragment extends BaseFragment implements SmartTriggerAdapter2.b, SmartTaskAdapter.a, AdapterView.OnItemSelectedListener, View.OnClickListener, InnerTimeHMSPicker.b, CompoundButton.OnCheckedChangeListener {
    private TextView A;
    private TextView B;
    private ImageView H;
    private Button I;
    private ItemSmartSettingLayout L;
    private ItemSmartSettingLayout M;
    private ImageView P;
    private ImageView Q;
    private SwitchCompat W;
    private TextView X;
    private TextView Y;
    private TextView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private View f56971b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentSmartActionDetailCardUiBinding f56972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SmartActionDetailActivity f56973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ActionSetupViewModel f56974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SmartInfo f56975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SmartTriggerAdapter2 f56976g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SmartTaskAdapter f56977i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private View f56978i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MenuItem f56979k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MenuItem f56980o;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private CardView f56982p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private c f56983p1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SmartInfo f56985r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f56987v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AppCompatSpinner f56988w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f56989x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f56990y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f56991z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f56981p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f56984q = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f56986s = false;

    class a implements TriggerEffectiveRemindDialogFragment.a {
        a() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TriggerEffectiveRemindDialogFragment.a
        public void a() {
            ActionSetupFragment.this.f56974e.K1();
            ActionSetupFragment.this.ud();
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TriggerEffectiveRemindDialogFragment.a
        public void d() {
            ActionSetupFragment.this.ud();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56993a;

        static {
            int[] iArr = new int[DeleteSmartResult.values().length];
            f56993a = iArr;
            try {
                iArr[DeleteSmartResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56993a[DeleteSmartResult.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56993a[DeleteSmartResult.ERROR_DEVICE_OFFLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface c {
        void a();

        void b();

        void c();

        void d(boolean z11);

        void e();

        void f();

        void g();

        void h();

        void i();

        void j();

        void k();

        void l();
    }

    private static class d extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f56994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String[] f56998e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String[] f56999f;

        d(Context context, int i11, int i12, int i13, String[] strArr, String[] strArr2) {
            super(context, i11, i13, strArr);
            this.f56994a = context;
            this.f56995b = i11;
            this.f56996c = i12;
            this.f56997d = i13;
            this.f56998e = strArr;
            this.f56999f = strArr2;
        }

        @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(this.f56994a).inflate(this.f56996c, viewGroup, false);
            }
            ((TextView) view.findViewById(this.f56997d)).setText(this.f56999f[i11]);
            return view;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(this.f56994a).inflate(this.f56995b, viewGroup, false);
            }
            ((TextView) view.findViewById(this.f56997d)).setText(this.f56998e[i11]);
            return view;
        }
    }

    private void Ad() {
        this.f56974e.A1(false);
        this.f56974e.D1(null);
    }

    private void Bf() {
        int i11 = this.f56984q;
        if (i11 == 3 || i11 == 1) {
            zo.a.e();
        } else if (i11 == 4 || i11 == 2) {
            zo.a.f();
        }
    }

    private void Cd() {
        if (this.f56975f == null || !re()) {
            this.f56974e.B1(false);
            return;
        }
        String localEdgeThingName = this.f56975f.getLocalEdgeThingName();
        if (TextUtils.isEmpty(localEdgeThingName)) {
            this.f56974e.B1(false);
        } else {
            this.f56974e.B1(LocalSmartUtils.a(localEdgeThingName));
        }
    }

    private int Dd(int i11) {
        return le() ? Math.max(i11, 60) : i11;
    }

    private void De() {
        MenuItem menuItem = this.f56980o;
        if (menuItem == null) {
            return;
        }
        boolean z11 = false;
        if (this.f56975f == null) {
            menuItem.setEnabled(false);
            return;
        }
        if (re() && !this.f56974e.W0()) {
            this.f56979k.setEnabled(false);
            return;
        }
        SmartTrigger triggerSetting = this.f56975f.getTriggerSetting();
        boolean z12 = triggerSetting == null || (!triggerSetting.isManual() && pe(triggerSetting.getSchedules()) && pe(triggerSetting.getThings()) && pe(triggerSetting.getTerminals()));
        SmartAction actionSetting = this.f56975f.getActionSetting();
        boolean z13 = actionSetting == null || (pe(actionSetting.getSmarts()) && pe(actionSetting.getThings()) && pe(actionSetting.getGroups()));
        if ((ve() || !z12) && !z13) {
            z11 = true;
        }
        this.f56980o.setEnabled(z11);
    }

    private void Ed(@Nullable SmartTrigger smartTrigger) {
        this.f56981p = 0;
        if (smartTrigger != null && smartTrigger.getSchedules() != null) {
            this.f56981p += smartTrigger.getSchedules().size();
        }
        if (smartTrigger != null && smartTrigger.getThings() != null) {
            this.f56981p += com.tplink.iot.view.smart.utils.i.a(smartTrigger.getThings());
        }
        if (smartTrigger == null || smartTrigger.getTerminals() == null) {
            return;
        }
        this.f56981p += smartTrigger.getTerminals().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Fe() {
        /*
            r6 = this;
            android.view.MenuItem r0 = r6.f56979k
            if (r0 != 0) goto L5
            return
        L5:
            com.tplink.iot.cloud.bean.smart.common.SmartInfo r1 = r6.f56975f
            r2 = 0
            if (r1 != 0) goto Le
            r0.setEnabled(r2)
            return
        Le:
            boolean r0 = r6.re()
            if (r0 == 0) goto L22
            com.tplink.iot.viewmodel.smart.ActionSetupViewModel r0 = r6.f56974e
            boolean r0 = r0.W0()
            if (r0 != 0) goto L22
            android.view.MenuItem r0 = r6.f56979k
            r0.setEnabled(r2)
            return
        L22:
            com.tplink.iot.cloud.bean.smart.common.SmartInfo r0 = r6.f56975f
            com.tplink.iot.cloud.bean.smart.common.SmartTrigger r0 = r0.getTriggerSetting()
            r1 = 1
            if (r0 == 0) goto L5e
            boolean r3 = r0.isManual()
            if (r3 == 0) goto L33
        L31:
            r0 = r1
            goto L5f
        L33:
            java.util.List r3 = r0.getSchedules()
            boolean r3 = r6.pe(r3)
            if (r3 == 0) goto L51
            java.util.List r3 = r0.getThings()
            boolean r3 = r6.pe(r3)
            if (r3 == 0) goto L51
            java.util.List r3 = r0.getTerminals()
            boolean r3 = r6.pe(r3)
            if (r3 != 0) goto L5e
        L51:
            androidx.appcompat.widget.AppCompatSpinner r3 = r6.f56988w
            int r3 = r3.getSelectedItemPosition()
            if (r3 != r1) goto L31
            boolean r0 = r6.me(r0)
            goto L5f
        L5e:
            r0 = r2
        L5f:
            com.tplink.iot.cloud.bean.smart.common.SmartInfo r3 = r6.f56975f
            com.tplink.iot.cloud.bean.smart.common.SmartAction r3 = r3.getActionSetting()
            if (r3 == 0) goto L87
            java.util.List r4 = r3.getSmarts()
            boolean r4 = r6.pe(r4)
            if (r4 == 0) goto L85
            java.util.List r4 = r3.getThings()
            boolean r4 = r6.pe(r4)
            if (r4 == 0) goto L85
            java.util.List r3 = r3.getGroups()
            boolean r3 = r6.pe(r3)
            if (r3 != 0) goto L87
        L85:
            r3 = r1
            goto L88
        L87:
            r3 = r2
        L88:
            com.tplink.iot.cloud.bean.smart.common.SmartInfo r4 = r6.f56985r
            com.tplink.iot.cloud.bean.smart.common.SmartInfo r5 = r6.td()
            boolean r4 = com.tplink.iot.view.smart.utils.h.t(r4, r5)
            r4 = r4 ^ r1
            boolean r5 = r6.ne()
            if (r4 == 0) goto L9b
            if (r5 != 0) goto La5
        L9b:
            if (r4 != 0) goto La7
            com.tplink.iot.viewmodel.smart.ActionSetupViewModel r4 = r6.f56974e
            boolean r4 = r4.T0()
            if (r4 == 0) goto La7
        La5:
            r4 = r1
            goto La8
        La7:
            r4 = r2
        La8:
            android.view.MenuItem r5 = r6.f56979k
            if (r0 == 0) goto Lb1
            if (r3 == 0) goto Lb1
            if (r4 == 0) goto Lb1
            r2 = r1
        Lb1:
            r5.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.Fe():void");
    }

    private void Ff() {
        this.f56974e.g0();
    }

    private void Gd(@Nullable List<SmartThingTrigger> list) {
        if (le()) {
            if (list == null || list.isEmpty()) {
                this.f56974e.p1(false);
                this.f56974e.h1(0, true);
                this.f56972c.f34768z.setMinimumSeconds(0);
                SmartInfo smartInfoZ = this.f56974e.Z();
                smartInfoZ.setActionSetting(null);
                this.f56974e.N1(smartInfoZ);
            }
        }
    }

    private void If(@Nullable SmartInfo smartInfo) {
        if ((!this.f56974e.S0()) && this.f56985r == null) {
            this.f56985r = (SmartInfo) xc0.b.d(xc0.b.k(smartInfo), SmartInfo.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke(Boolean bool) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        if (bool.booleanValue()) {
            lg();
        } else {
            ud();
        }
    }

    private void Ld() {
        this.f56982p0.setVisibility(8);
        this.f56971b1.setEnabled(true);
        this.f56971b1.setAlpha(1.0f);
        this.f56978i1.setVisibility(8);
        this.f56978i1.setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le() {
        WssAmazonInstrWebActivity.lh(requireContext(), "https://www.tp-link.com/support/faq/3807/?app=tapo");
    }

    private void Od(@Nullable SmartThingAction smartThingAction, @NonNull BaseALIoTDevice baseALIoTDevice) {
        if (smartThingAction == null) {
            return;
        }
        boolean zIsOnline = baseALIoTDevice.isOnline();
        CameraActionClassifyType cameraActionClassifyTypeC = com.tplink.iot.view.smart.utils.e.C(smartThingAction);
        boolean zD = false;
        if (cameraActionClassifyTypeC == CameraActionClassifyType.PATROL_MODE) {
            if (zIsOnline) {
                zD = org.apache.commons.lang.b.d(Boolean.valueOf(this.f56974e.Q0(baseALIoTDevice)));
            } else {
                com.tplink.iot.view.smart.utils.i.h(this);
            }
        } else if (cameraActionClassifyTypeC != CameraActionClassifyType.PAN_TILT || zIsOnline) {
            zD = true;
        } else {
            com.tplink.iot.view.smart.utils.i.h(this);
        }
        if (zD) {
            this.f56974e.r1(baseALIoTDevice);
            c cVar = this.f56983p1;
            if (cVar != null) {
                cVar.h();
            }
        }
    }

    private boolean Pf(@Nullable SmartTrigger smartTrigger) {
        if (this.f56984q != 4) {
            return true;
        }
        if (smartTrigger == null) {
            return false;
        }
        return Sf(smartTrigger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd(@Nullable IoTDataWrapper<Integer> ioTDataWrapper) {
        if (ioTDataWrapper != null && ioTDataWrapper.getData().intValue() == 0) {
            this.f56974e.G().G(new df0.g() { // from class: com.tplink.iot.view.smart.actionsetup.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f57182a.Ke((Boolean) obj);
                }
            }).L0();
            Bf();
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        if (ioTDataWrapper == null) {
            com.tplink.iot.view.smart.utils.h.B(getActivity());
            return;
        }
        int iA = g80.u.a(ioTDataWrapper.getThrowable());
        if (iA == 15015) {
            com.tplink.iot.view.smart.utils.h.D(getActivity());
            return;
        }
        if (iA == 15006) {
            LocalSmartUtils.c(getActivity());
        } else if (iA == 15014) {
            com.tplink.iot.view.smart.utils.h.E(getActivity());
        } else {
            com.tplink.iot.view.smart.utils.i.e(getActivity(), iA);
        }
    }

    private boolean Sf(@NonNull SmartTrigger smartTrigger) {
        if (smartTrigger.isManual()) {
            return true;
        }
        if ((this.f56974e.G0() != 1 || smartTrigger.getSchedules() == null || smartTrigger.getSchedules().isEmpty()) ? false : true) {
            return true;
        }
        return this.f56974e.U0() || this.f56974e.P0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(View view) {
        com.tplink.libbaseui.base.utils.f0.w(this.f56973d);
        this.f56974e.M(this.f56975f);
    }

    private boolean Vf() {
        int i11 = this.f56984q;
        if (i11 == 4 || i11 == 3) {
            return le();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(@Nullable IoTDataWrapper<Integer> ioTDataWrapper) {
        com.tplink.libbaseui.base.utils.f0.j();
        int i11 = b.f56993a[ay.a.a(ioTDataWrapper).ordinal()];
        if (i11 == 1) {
            c cVar = this.f56983p1;
            if (cVar != null) {
                cVar.d(false);
            }
            wf();
            return;
        }
        if (i11 == 2) {
            com.tplink.iot.view.smart.utils.h.B(getActivity());
        } else {
            if (i11 != 3) {
                return;
            }
            LocalSmartUtils.c(getActivity());
        }
    }

    private boolean Wf(@Nullable SmartTrigger smartTrigger) {
        if (this.f56984q != 2) {
            return true;
        }
        if (smartTrigger == null) {
            return false;
        }
        return Sf(smartTrigger);
    }

    private void X() {
        if (this.f56975f == null) {
            return;
        }
        yd();
        Ad();
        Cd();
        SmartTrigger triggerSetting = this.f56975f.getTriggerSetting();
        SmartAction actionSetting = this.f56975f.getActionSetting();
        this.f56976g.v(triggerSetting);
        this.f56977i.C(actionSetting);
        boolean zVe = ve();
        this.f56974e.v1(zVe);
        ActionSetupViewModel actionSetupViewModel = this.f56974e;
        actionSetupViewModel.F1(actionSetupViewModel.F());
        if (triggerSetting != null && triggerSetting.getCondition() != null) {
            this.f56974e.I1(triggerSetting.getCondition().byteValue());
        }
        int iS = this.f56974e.S();
        this.f56984q = iS;
        this.f56989x.setText(iS == 1 ? getString(R.string.add_smart_shortcut_title) : iS == 2 ? getString(R.string.add_smart_automation_title) : "");
        this.f56990y.setText(this.f56975f.getName());
        xe();
        Ed(triggerSetting);
        if (!zVe) {
            int i11 = this.f56981p;
        }
        this.f56988w.setVisibility(8);
        this.f56974e.G0();
        this.H.setVisibility(8);
        this.A.setVisibility(8);
        this.X.setVisibility(!ve() && this.f56981p > 1 ? 0 : 8);
        this.M.setVisibility(Wf(triggerSetting) ? 8 : 0);
        this.P.setVisibility(Pf(triggerSetting) ? 8 : 0);
        this.L.setVisibility(Xf() ? 8 : 0);
        this.Q.setVisibility(Vf() ? 8 : 0);
        int iDd = Dd(this.f56974e.B0(this.f56975f));
        this.f56974e.h1(iDd, false);
        this.W.setChecked(iDd > 0);
        this.W.setVisibility(0);
        this.W.setVisibility(le() ? 8 : 0);
        this.Y.setVisibility(re() ? 0 : 8);
        this.I.setVisibility((!ne() || this.f56974e.S0() || this.f56974e.T0()) ? false : true ? 0 : 8);
        tg();
    }

    private boolean Xf() {
        int i11 = this.f56984q;
        if (i11 == 2 || i11 == 1) {
            return le();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(SmartInfo smartInfo) {
        qb0.a.f("Smart", "ActionSetupFragment smartActionInfo:\n" + xc0.b.k(smartInfo));
        this.f56975f = smartInfo;
        If(smartInfo);
        X();
    }

    private boolean ag() {
        SmartInfo smartInfoTd = td();
        boolean zT = true;
        if (je()) {
            MenuItem menuItem = this.f56980o;
            if (menuItem == null || !menuItem.isEnabled()) {
                zT = false;
            }
        } else {
            zT = true ^ com.tplink.iot.view.smart.utils.h.t(this.f56985r, smartInfoTd);
        }
        qb0.a.f("Smart", "origin smart: " + xc0.b.k(this.f56985r));
        qb0.a.f("Smart", "new smart: " + xc0.b.k(smartInfoTd));
        return zT;
    }

    private void bg() {
        SmartInfo smartInfo = this.f56975f;
        if (smartInfo == null || smartInfo.getTriggerSetting() == null) {
            return;
        }
        new TPMaterialDialogV2.Builder(getContext()).j(getString(this.f56975f.getTriggerSetting().isManual() ? R.string.smart_action_delete_shortcut : R.string.smart_action_delete_automation)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.smart.actionsetup.c
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f57185a.Ve(view);
            }
        }).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void ce() {
        FragmentSmartActionDetailCardUiBinding fragmentSmartActionDetailCardUiBinding = (FragmentSmartActionDetailCardUiBinding) DataBindingUtil.bind(this.f56987v);
        this.f56972c = fragmentSmartActionDetailCardUiBinding;
        if (fragmentSmartActionDetailCardUiBinding == null) {
            qb0.a.f("tylertest", "initBinding failed!");
            Lc();
        }
        this.f56972c.setLifecycleOwner(this);
        this.f56972c.d(this.f56974e);
    }

    private void cg() {
        this.f56982p0.setVisibility(0);
        this.f56971b1.setEnabled(false);
        this.f56971b1.setAlpha(0.5f);
        this.f56978i1.setVisibility(0);
        this.f56978i1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionSetupFragment.Ye(view);
            }
        });
    }

    private void de() {
        this.f56984q = this.f56974e.S();
    }

    private void dg(boolean z11) {
        if (z11) {
            this.f56972c.f34768z.setTime(this.f56974e.A0());
            if (this.f56974e.A0() == 0) {
                zg(60);
            }
            yg(true);
        } else {
            yg(false);
        }
        this.f56986s = z11;
    }

    private void fe(TextView textView, String str) {
        String string = getString(R.string.wss_function_learn_more);
        com.tplink.iot.Utils.w0.g(textView, str + SSLClient.WHITE_SPACE + string, string, ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.view.smart.actionsetup.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f57179a.Le();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff(Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.j();
            com.tplink.libbaseui.base.utils.f0.A(this.f56973d, R.string.tapo_request_permission_once);
            return;
        }
        if (ne()) {
            if (this.f56974e.L1(this.f56975f)) {
                com.tplink.libbaseui.base.utils.f0.C(this.f56973d, getString(R.string.smart_action_add_limit_tip, 64));
                return;
            } else {
                this.f56974e.N(this.f56975f);
                return;
            }
        }
        if (this.f56974e.L1(this.f56975f)) {
            com.tplink.libbaseui.base.utils.f0.C(this.f56973d, getString(R.string.smart_action_add_limit_tip, 64));
        } else if (this.f56974e.M1()) {
            com.tplink.libbaseui.base.utils.f0.C(this.f56973d, getString(R.string.smart_action_add_limit_tip, 128));
        } else {
            this.f56974e.L(this.f56975f);
        }
    }

    private void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this.f56973d, this.f56987v.findViewById(R.id.toolbar));
        Toolbar toolbar = (Toolbar) this.f56987v.findViewById(R.id.toolbar);
        if (je()) {
            toolbar.inflateMenu(R.menu.menu_next);
        } else {
            toolbar.inflateMenu(R.menu.common_save);
        }
        toolbar.setNavigationIcon(2131231869);
        TextView textView = (TextView) this.f56987v.findViewById(R.id.toolbar_title);
        this.f56989x = textView;
        textView.setText("");
        TextView textView2 = (TextView) this.f56987v.findViewById(R.id.tv_smart_action_name);
        this.f56990y = textView2;
        textView2.setOnClickListener(this);
        TextView textView3 = (TextView) this.f56987v.findViewById(R.id.tv_smart_action_info);
        this.f56991z = textView3;
        textView3.setOnClickListener(this);
        SmartTriggerAdapter2 smartTriggerAdapter2 = new SmartTriggerAdapter2(this.f56973d);
        this.f56976g = smartTriggerAdapter2;
        smartTriggerAdapter2.u(this);
        RecyclerView recyclerView = (RecyclerView) this.f56987v.findViewById(R.id.cy_action_schedules);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f56973d));
        recyclerView.setAdapter(this.f56976g);
        recyclerView.setNestedScrollingEnabled(false);
        SmartTaskAdapter smartTaskAdapter = new SmartTaskAdapter(this.f56973d, false);
        this.f56977i = smartTaskAdapter;
        smartTaskAdapter.E(this);
        RecyclerView recyclerView2 = (RecyclerView) this.f56987v.findViewById(R.id.cy_action_tasks);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f56973d));
        recyclerView2.setAdapter(this.f56977i);
        recyclerView2.setNestedScrollingEnabled(false);
        this.A = (TextView) this.f56987v.findViewById(R.id.tv_condition_met_all_warning);
        this.B = (TextView) this.f56987v.findViewById(R.id.condition_type_tv);
        this.H = (ImageView) this.f56987v.findViewById(R.id.iv_warning);
        String[] stringArray = getResources().getStringArray(R.array.smart_action_condition_item);
        d dVar = new d(this.f56973d, R.layout.smart_action_spinner, R.layout.smart_action_spinner_dropdown, R.id.text1, stringArray, stringArray);
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) this.f56987v.findViewById(R.id.condition_type_spinner);
        this.f56988w = appCompatSpinner;
        appCompatSpinner.setOnItemSelectedListener(this);
        this.f56988w.setAdapter((SpinnerAdapter) dVar);
        ItemSmartSettingLayout itemSmartSettingLayout = (ItemSmartSettingLayout) this.f56987v.findViewById(R.id.rl_add_conditions);
        this.M = itemSmartSettingLayout;
        itemSmartSettingLayout.setOnClickListener(this);
        com.tplink.iot.view.smart.utils.g.d(this.M);
        ImageView imageView = (ImageView) this.f56987v.findViewById(R.id.iv_add_conditions_in_head);
        this.P = imageView;
        imageView.setOnClickListener(this);
        ItemSmartSettingLayout itemSmartSettingLayout2 = (ItemSmartSettingLayout) this.f56987v.findViewById(R.id.rl_add_tasks);
        this.L = itemSmartSettingLayout2;
        itemSmartSettingLayout2.setOnClickListener(this);
        com.tplink.iot.view.smart.utils.g.d(this.L);
        ImageView imageView2 = (ImageView) this.f56987v.findViewById(R.id.iv_add_actions_in_head);
        this.Q = imageView2;
        imageView2.setOnClickListener(this);
        this.f56987v.findViewById(R.id.layout_action_tasks_delay).setOnClickListener(this);
        Button button = (Button) this.f56987v.findViewById(R.id.btn_edit_action_delete);
        this.I = button;
        button.setOnClickListener(this);
        SwitchCompat switchCompat = (SwitchCompat) this.f56987v.findViewById(R.id.switch_action_tasks_delay);
        this.W = switchCompat;
        switchCompat.setOnCheckedChangeListener(this);
        this.X = (TextView) this.f56987v.findViewById(R.id.tv_condition_add_tips);
        yg(false);
        this.f56972c.f34768z.setOnTimePickerChangedListener(this);
        FragmentSmartActionDetailCardUiBinding fragmentSmartActionDetailCardUiBinding = this.f56972c;
        TextView textView4 = fragmentSmartActionDetailCardUiBinding.Q;
        this.Y = textView4;
        this.f56982p0 = fragmentSmartActionDetailCardUiBinding.f34751d;
        this.Z = fragmentSmartActionDetailCardUiBinding.W;
        fe(textView4, getString(R.string.smart_local_sa_work_without_internet_access));
        fe(this.Z, getString(R.string.smart_local_sa_detail_device_offline_hint));
        FragmentSmartActionDetailCardUiBinding fragmentSmartActionDetailCardUiBinding2 = this.f56972c;
        this.f56971b1 = fragmentSmartActionDetailCardUiBinding2.f34764v;
        this.f56978i1 = fragmentSmartActionDetailCardUiBinding2.f34749b1;
    }

    private boolean je() {
        int i11 = this.f56984q;
        return i11 == 1 || i11 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jf(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.j();
            com.tplink.libbaseui.base.utils.f0.C(this.f56973d, "Failed");
        } else if (ne()) {
            this.f56974e.N(this.f56975f);
        } else {
            this.f56974e.L(this.f56975f);
        }
    }

    private boolean le() {
        return this.f56974e.P0();
    }

    private void lg() {
        a aVar = new a();
        TriggerEffectiveRemindDialogFragment triggerEffectiveRemindDialogFragment = new TriggerEffectiveRemindDialogFragment();
        triggerEffectiveRemindDialogFragment.Zc(aVar);
        triggerEffectiveRemindDialogFragment.showSingle(getChildFragmentManager());
    }

    private boolean me(SmartTrigger smartTrigger) {
        int i11;
        if (smartTrigger == null) {
            return true;
        }
        int size = smartTrigger.getSchedules() != null ? smartTrigger.getSchedules().size() + 0 : 0;
        if (smartTrigger.getThings() == null || smartTrigger.getThings().isEmpty()) {
            i11 = 0;
        } else {
            i11 = 0;
            for (SmartThingTrigger smartThingTrigger : smartTrigger.getThings()) {
                if (smartThingTrigger.getEvent() != null) {
                    i11++;
                } else {
                    smartThingTrigger.getStateReported();
                }
            }
        }
        return size + i11 <= 1;
    }

    private boolean ne() {
        int i11 = this.f56984q;
        return i11 == 3 || i11 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(Boolean bool) {
        this.W.setOnCheckedChangeListener(null);
        this.W.setChecked(bool.booleanValue());
        this.W.setOnCheckedChangeListener(this);
    }

    private void ng() {
        this.f56974e.y0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57369a.Ze((SmartInfo) obj);
            }
        });
        this.f56974e.c0().observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57372a.Sd((IoTDataWrapper) obj);
            }
        });
        this.f56974e.k0().observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57372a.Sd((IoTDataWrapper) obj);
            }
        });
        this.f56974e.j0().observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57375a.Wd((IoTDataWrapper) obj);
            }
        });
        this.f56974e.u0().observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57378a.ff((Boolean) obj);
            }
        });
        this.f56974e.f62203o4.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57381a.jf((Boolean) obj);
            }
        });
        this.f56974e.t0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57384a.nf((Boolean) obj);
            }
        });
        this.f56974e.r0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ActionSetupFragment.qf((Boolean) obj);
            }
        });
    }

    private <T> boolean pe(List<T> list) {
        return list == null || list.isEmpty();
    }

    private boolean re() {
        return LocalSmartUtils.b(this.f56975f);
    }

    private void sg() {
        boolean z11 = !this.f56986s;
        if (z11) {
            this.f56974e.D(true);
        }
        dg(z11);
    }

    private SmartInfo td() {
        SmartInfo smartInfoZ = this.f56974e.Z();
        if (smartInfoZ.getTriggerSetting() == null) {
            smartInfoZ.setTriggerSetting(new SmartTrigger());
        }
        if (this.f56974e.R0()) {
            smartInfoZ.getTriggerSetting().setSchedules(null);
            smartInfoZ.getTriggerSetting().setThings(null);
            smartInfoZ.getTriggerSetting().setTerminals(null);
        } else {
            smartInfoZ.getTriggerSetting().setCondition(Byte.valueOf(this.f56974e.G0()));
        }
        return smartInfoZ;
    }

    private void tf() {
        uo.w.d();
        if (this.f56974e.S0()) {
            uo.w.j();
        }
    }

    private void tg() {
        if (re()) {
            if (this.f56974e.W0()) {
                Ld();
            } else {
                cg();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud() {
        c cVar = this.f56983p1;
        if (cVar != null) {
            cVar.f();
        }
    }

    private boolean ve() {
        int i11 = this.f56984q;
        return i11 == 3 || i11 == 1;
    }

    private void vg(SmartInfo smartInfo, List<com.tplink.iot.model.smart.e> list) {
        if (smartInfo == null || smartInfo.getActionSetting() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (com.tplink.iot.model.smart.e eVar : list) {
            if (eVar.b() == 1) {
                arrayList.add(eVar.i());
            } else if (eVar.b() == 2) {
                arrayList2.add(eVar.g());
            } else if (eVar.b() == 0) {
                arrayList3.add(eVar.h());
            }
        }
        SmartAction actionSetting = smartInfo.getActionSetting();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        actionSetting.setThings(arrayList);
        SmartAction actionSetting2 = smartInfo.getActionSetting();
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        actionSetting2.setGroups(arrayList2);
        smartInfo.getActionSetting().setSmarts(arrayList3);
    }

    private void wf() {
        int i11 = this.f56984q;
        if (i11 == 3) {
            zo.a.q();
        } else if (i11 == 4) {
            zo.a.t();
        }
    }

    private void xe() {
        if (je()) {
            De();
        } else {
            Fe();
        }
    }

    private void yd() {
        this.f56974e.p1(false);
    }

    private void yg(boolean z11) {
        if (z11) {
            this.f56972c.f34768z.setVisibility(0);
            this.f56972c.f34754g.setVisibility(0);
        } else {
            this.f56972c.f34768z.setVisibility(8);
            this.f56972c.f34754g.setVisibility(8);
        }
    }

    private void zg(int i11) {
        this.f56974e.h1(i11, true);
    }

    @Override // com.tplink.iot.view.smart.adapter.SmartTriggerAdapter2.b
    public void Ba(@NonNull ay.h hVar, int i11) {
        wb0.a.g(this.f56973d);
        if (hVar instanceof ay.b) {
            this.f56974e.H1(i11);
            this.f56983p1.a();
            return;
        }
        if (hVar instanceof ay.f) {
            if (this.f56974e.U0()) {
                return;
            }
            SmartThingTrigger thingTrigger = ((ay.f) hVar).getThingTrigger();
            this.f56974e.w1(null);
            BaseALIoTDevice baseALIoTDeviceO = this.f56974e.O(thingTrigger.getThingName());
            if (baseALIoTDeviceO == null || baseALIoTDeviceO.getThingDevice() == null) {
                return;
            }
            this.f56974e.r1(baseALIoTDeviceO);
            c cVar = this.f56983p1;
            if (cVar != null) {
                cVar.j();
                return;
            }
            return;
        }
        if (hVar instanceof ay.e) {
            if (this.f56974e.U0()) {
                return;
            }
            ay.e eVar = (ay.e) hVar;
            this.f56974e.w1(eVar.getThingTriggerId());
            BaseALIoTDevice baseALIoTDeviceO2 = this.f56974e.O(eVar.getThingName());
            if (baseALIoTDeviceO2 == null || baseALIoTDeviceO2.getThingDevice() == null) {
                return;
            }
            this.f56974e.r1(baseALIoTDeviceO2);
            c cVar2 = this.f56983p1;
            if (cVar2 != null) {
                cVar2.j();
                return;
            }
            return;
        }
        if (hVar instanceof ay.d) {
            if (!com.tplink.iot.view.smart.actionsetup.conditionterminal.f.j(requireContext())) {
                com.tplink.iot.view.smart.actionsetup.conditionterminal.f.k(requireContext());
                return;
            }
            int size = (i11 - (this.f56975f.getTriggerSetting().getThings() == null ? 0 : this.f56975f.getTriggerSetting().getThings().size())) - (this.f56975f.getTriggerSetting().getSchedules() == null ? 0 : this.f56975f.getTriggerSetting().getSchedules().size());
            this.f56974e.G1(size);
            this.f56974e.m1(false);
            SmartTerminalTrigger smartTerminalTrigger = this.f56975f.getTriggerSetting().getTerminals().get(size);
            Place place = new Place();
            place.setPlaceId(smartTerminalTrigger.getPlaceCondition().getPlaceId());
            place.setName(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getName());
            place.setLongitude(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getLongitude());
            place.setLatitude(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getLatitude());
            place.setRadix(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getRadix());
            place.setVersion(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getVersion());
            this.f56974e.o1(Objects.equals(smartTerminalTrigger.getPlaceCondition().getEventType(), "ENTER"));
            this.f56974e.E1(place);
            this.f56983p1.c();
        }
    }

    @Override // com.tplink.iot.view.smart.adapter.SmartTriggerAdapter2.b
    public void C9(@NonNull ay.h hVar) {
        if (ve()) {
            return;
        }
        wb0.a.g(this.f56973d);
        SmartInfo smartInfoZ = this.f56974e.Z();
        if (smartInfoZ != null && smartInfoZ.getTriggerSetting() != null) {
            if (hVar instanceof ay.b) {
                ay.b bVar = (ay.b) hVar;
                List<SmartScheduleSetting> schedules = smartInfoZ.getTriggerSetting().getSchedules();
                if (schedules != null) {
                    schedules.remove(bVar.getScheduleSetting());
                }
            } else if (hVar instanceof ay.f) {
                ay.f fVar = (ay.f) hVar;
                List<SmartThingTrigger> things = smartInfoZ.getTriggerSetting().getThings();
                if (things != null) {
                    things.remove(fVar.getThingTrigger());
                }
            } else if (hVar instanceof ay.e) {
                ay.e eVar = (ay.e) hVar;
                List<SmartThingTrigger> things2 = smartInfoZ.getTriggerSetting().getThings();
                if (things2 != null) {
                    things2.removeAll(eVar.c());
                }
                Gd(things2);
            } else if (hVar instanceof ay.d) {
                ay.d dVar = (ay.d) hVar;
                List<SmartTerminalTrigger> terminals = smartInfoZ.getTriggerSetting().getTerminals();
                if (terminals != null) {
                    terminals.remove(dVar.getTerminalTrigger());
                }
            }
            this.f56974e.N1(smartInfoZ);
        }
        xe();
    }

    public void Lf(c cVar) {
        this.f56983p1 = cVar;
    }

    @Override // com.tplink.iot.widget.viewgroup.InnerTimeHMSPicker.b
    public void P1(int i11) {
        zg(i11);
    }

    @Override // com.tplink.iot.adapter.smart.SmartTaskAdapter.a
    public void Y1(int i11, com.tplink.iot.model.smart.e eVar) {
        BaseALIoTDevice baseALIoTDeviceO;
        wb0.a.g(this.f56973d);
        if (eVar == null) {
            return;
        }
        if (eVar.b() == 0) {
            SmartInfo smartInfoQ = this.f56974e.Q(eVar.e());
            if (smartInfoQ != null) {
                boolean zIsManual = smartInfoQ.getTriggerSetting().isManual();
                if (this.f56983p1 == null || zIsManual) {
                    return;
                }
                this.f56974e.t1(smartInfoQ, eVar.a() != 0);
                this.f56983p1.k();
                return;
            }
            return;
        }
        if (eVar.b() == 2) {
            GroupInfo groupInfoP = this.f56974e.P(eVar.d());
            if (groupInfoP != null) {
                this.f56974e.z1(groupInfoP);
                c cVar = this.f56983p1;
                if (cVar != null) {
                    cVar.g();
                    return;
                }
                return;
            }
            return;
        }
        if (eVar.b() != 1 || le() || (baseALIoTDeviceO = this.f56974e.O(eVar.j())) == null || baseALIoTDeviceO.getThingDevice() == null) {
            return;
        }
        if (baseALIoTDeviceO.isCamera()) {
            Od(eVar.i(), baseALIoTDeviceO);
            return;
        }
        this.f56974e.r1(baseALIoTDeviceO);
        c cVar2 = this.f56983p1;
        if (cVar2 != null) {
            cVar2.h();
        }
    }

    @Override // com.tplink.iot.adapter.smart.SmartTaskAdapter.a
    public void Z5(int i11) {
        wb0.a.g(this.f56973d);
        SmartInfo smartInfoZ = this.f56974e.Z();
        List<com.tplink.iot.model.smart.e> listW = this.f56977i.w();
        listW.remove(i11);
        vg(smartInfoZ, listW);
        this.f56974e.N1(smartInfoZ);
        ActionSetupViewModel actionSetupViewModel = this.f56974e;
        actionSetupViewModel.F1(actionSetupViewModel.F());
        xe();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        c cVar = this.f56983p1;
        if (cVar == null) {
            return true;
        }
        cVar.d(ag());
        return true;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        if (compoundButton.getId() == R.id.switch_action_tasks_delay) {
            this.f56974e.D(z11);
            dg(z11);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        wb0.a.g(this.f56973d);
        switch (view.getId()) {
            case R.id.btn_edit_action_delete /* 2131362433 */:
                if (ne()) {
                    bg();
                }
                break;
            case R.id.iv_add_actions_in_head /* 2131364926 */:
            case R.id.rl_add_tasks /* 2131367606 */:
                c cVar = this.f56983p1;
                if (cVar != null) {
                    cVar.l();
                }
                break;
            case R.id.iv_add_conditions_in_head /* 2131364927 */:
            case R.id.rl_add_conditions /* 2131367605 */:
                if (this.f56981p < 10) {
                    c cVar2 = this.f56983p1;
                    if (cVar2 != null) {
                        cVar2.e();
                    }
                } else {
                    com.tplink.iot.view.smart.utils.h.E(getActivity());
                }
                break;
            case R.id.layout_action_tasks_delay /* 2131365599 */:
                sg();
                break;
            case R.id.tv_smart_action_info /* 2131369980 */:
                c cVar3 = this.f56983p1;
                if (cVar3 != null) {
                    cVar3.b();
                }
                break;
            case R.id.tv_smart_action_name /* 2131369981 */:
                c cVar4 = this.f56983p1;
                if (cVar4 != null) {
                    cVar4.i();
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (je()) {
            menuInflater.inflate(R.menu.menu_next, menu);
            this.f56980o = menu.findItem(R.id.action_next);
            De();
        } else {
            menuInflater.inflate(R.menu.common_save, menu);
            this.f56979k = menu.findItem(R.id.common_save);
            Fe();
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f56987v = layoutInflater.inflate(R.layout.fragment_smart_action_detail_card_ui, viewGroup, false);
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f56973d = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        this.f56974e = (ActionSetupViewModel) new ViewModelProvider(this.f56973d).get(ActionSetupViewModel.class);
        setHasOptionsMenu(true);
        de();
        ce();
        initView();
        X();
        this.f56974e.M0(false);
        ng();
        return this.f56987v;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i11, long j11) {
        wb0.a.g(this.f56973d);
        SmartInfo smartInfoZ = this.f56974e.Z();
        SmartTrigger triggerSetting = smartInfoZ.getTriggerSetting();
        if (triggerSetting == null || triggerSetting.isManual() || this.f56988w.getVisibility() == 8) {
            return;
        }
        int i12 = i11 == 0 ? 1 : 0;
        if (i12 != 0 || me(triggerSetting)) {
            this.H.setVisibility(8);
            this.A.setVisibility(8);
            triggerSetting.setCondition(Byte.valueOf((i12 ^ 1) == true ? (byte) 1 : (byte) 0));
            smartInfoZ.setTriggerSetting(triggerSetting);
            this.f56974e.N1(smartInfoZ);
        } else {
            this.H.setVisibility(0);
            this.A.setVisibility(0);
        }
        xe();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId == R.id.action_next) {
            c cVar = this.f56983p1;
            if (cVar == null) {
                return true;
            }
            cVar.i();
            return true;
        }
        if (itemId != R.id.common_save) {
            return true;
        }
        com.tplink.libbaseui.base.utils.f0.y(this.f56973d, getString(R.string.smart_apply_settings));
        SmartInfo smartInfoTd = td();
        this.f56974e.C1(smartInfoTd, false);
        this.f56975f = smartInfoTd;
        tf();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ye(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void qf(Boolean bool) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
