package com.tplink.iot.adapter.smart;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartTemplateMarketing;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.model.smart.e;
import com.tplink.iot.view.about.CommonWebActivity;
import com.tplink.iot.view.smart.model.CameraActionClassifyType;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import df0.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u7.h;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTaskAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<SmartTemplateMarketing> f24740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<e> f24741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Boolean> f24742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FragmentActivity f24743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f24744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SmartActionViewModel f24745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ActionSetupViewModel f24746g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24747i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f24748k;

    public class ActionTaskHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f24749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f24750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f24751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f24752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private TextView f24753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f24754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private View f24755g;

        ActionTaskHolder(View view) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(R.id.iv_item_icon);
            this.f24749a = imageView;
            imageView.setActivated(true);
            this.f24750b = (ImageView) view.findViewById(R.id.iv_item_right_icon);
            this.f24751c = (TextView) view.findViewById(R.id.item_title_hint);
            this.f24752d = (TextView) view.findViewById(R.id.item_info);
            this.f24753e = (TextView) view.findViewById(R.id.tv_item_no_devices_hint);
            z.p(this.f24750b);
            this.f24754f = view.findViewById(R.id.bottom_divider);
            this.f24755g = view.findViewById(R.id.fl_right);
            v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(BaseALIoTDevice baseALIoTDevice, int i11, e eVar, View view) {
            if (SmartTaskAdapter.this.f24744e || SmartTaskAdapter.this.f24748k == null || baseALIoTDevice == null) {
                return;
            }
            SmartTaskAdapter.this.f24748k.Y1(i11, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B(String str, View view) {
            CommonWebActivity.sh(SmartTaskAdapter.this.f24743d, SmartTaskAdapter.this.f24743d.getResources().getString(R.string.device_info), str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void C(SmartThingAction smartThingAction, BaseALIoTDevice baseALIoTDevice, Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                this.itemView.setAlpha(1.0f);
                F(smartThingAction, baseALIoTDevice);
            }
        }

        private void D(TextView textView, String str, SmartThingAction smartThingAction, SmartActionViewModel smartActionViewModel) {
            final String url;
            textView.setVisibility(8);
            if (!SmartTaskAdapter.this.f24744e || SmartTaskAdapter.this.f24740a == null || SmartTaskAdapter.this.f24740a.isEmpty()) {
                return;
            }
            Iterator it = SmartTaskAdapter.this.f24740a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    url = "";
                    break;
                }
                SmartTemplateMarketing smartTemplateMarketing = (SmartTemplateMarketing) it.next();
                if (str.equals(smartTemplateMarketing.getCategory())) {
                    url = smartTemplateMarketing.getUrl();
                    break;
                }
            }
            if (ac0.b.d(url)) {
                return;
            }
            Boolean boolValueOf = (Boolean) SmartTaskAdapter.this.f24742c.get(smartThingAction.getCategory());
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(SmartTaskAdapter.this.y(smartThingAction));
            }
            if (org.apache.commons.lang.b.d(boolValueOf)) {
                this.f24755g.setVisibility(8);
                return;
            }
            SpannableString spannableString = new SpannableString(SmartTaskAdapter.this.f24743d.getResources().getString(R.string.no_valid_devices));
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
            this.f24755g.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(spannableString);
            textView.setOnClickListener(new View.OnClickListener() { // from class: sp.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89413a.B(url, view);
                }
            });
        }

        private void E(@Nullable final SmartThingAction smartThingAction, @Nullable final BaseALIoTDevice baseALIoTDevice) {
            if (smartThingAction == null || baseALIoTDevice == null || !baseALIoTDevice.isCamera()) {
                return;
            }
            CameraActionClassifyType cameraActionClassifyTypeC = com.tplink.iot.view.smart.utils.e.C(smartThingAction);
            boolean zIsOnline = baseALIoTDevice.isOnline();
            if (cameraActionClassifyTypeC != CameraActionClassifyType.PATROL_MODE) {
                if (cameraActionClassifyTypeC == CameraActionClassifyType.PAN_TILT) {
                    this.itemView.setAlpha(zIsOnline ? 1.0f : 0.5f);
                }
            } else {
                if (!zIsOnline) {
                    this.itemView.setAlpha(0.5f);
                    return;
                }
                if (SmartTaskAdapter.this.f24746g.Q0(baseALIoTDevice)) {
                    this.itemView.setAlpha(1.0f);
                    return;
                }
                this.itemView.setAlpha(0.5f);
                this.f24752d.setText(R.string.smart_action_patrol_mode_unavailable);
                this.f24752d.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(SmartTaskAdapter.this.f24743d, R.mipmap.smart_warning_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                SmartTaskAdapter.this.f24746g.E(baseALIoTDevice).o0(bf0.a.a()).G(new g() { // from class: sp.s
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f89423a.C(smartThingAction, baseALIoTDevice, (Boolean) obj);
                    }
                }).L0();
            }
        }

        private void F(@Nullable SmartThingAction smartThingAction, @Nullable BaseALIoTDevice baseALIoTDevice) {
            this.f24752d.setText(SmartTaskAdapter.this.f24745f.o0(smartThingAction, baseALIoTDevice));
            this.f24752d.setCompoundDrawablesWithIntrinsicBounds(w(this.f24752d.getText().toString()) ? ContextCompat.getDrawable(SmartTaskAdapter.this.f24743d, R.mipmap.smart_warning_icon) : null, (Drawable) null, (Drawable) null, (Drawable) null);
        }

        private void r(final e eVar, SmartActionViewModel smartActionViewModel, final int i11) {
            SmartGroupAction smartGroupActionG = eVar.g();
            final GroupInfo groupInfoC = smartActionViewModel.C(smartGroupActionG.getId());
            String name = smartGroupActionG.getName();
            if (TextUtils.isEmpty(name)) {
                name = SmartTaskAdapter.this.f24743d.getString(R.string.common_unknown_group);
            }
            if (groupInfoC != null) {
                name = t.d(SmartTaskAdapter.this.f24743d, groupInfoC.getName());
            }
            this.f24751c.setText(name);
            com.tplink.iot.view.smart.utils.g.c(groupInfoC, this.f24749a);
            this.f24752d.setText(smartActionViewModel.m0(smartGroupActionG, groupInfoC));
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: sp.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89409a.y(groupInfoC, i11, eVar, view);
                }
            });
        }

        private void s(final e eVar, SmartActionViewModel smartActionViewModel, final int i11) {
            SmartInfo smartInfoD = SmartTaskAdapter.this.f24745f.D(eVar.e());
            String name = eVar.h().getName();
            TextView textView = this.f24751c;
            if (smartInfoD != null) {
                name = smartInfoD.getName();
            } else if (ac0.b.d(name)) {
                name = SmartTaskAdapter.this.f24743d.getResources().getString(R.string.common_unknown_action);
            }
            textView.setText(name);
            this.f24752d.setText(SmartTaskAdapter.this.f24745f.n0(eVar.h()));
            String avatarUrl = smartInfoD != null ? smartInfoD.getAvatarUrl() : eVar.h().getAvatarUrl();
            final boolean z11 = smartInfoD == null || smartInfoD.getTriggerSetting().isManual();
            com.tplink.iot.view.smart.utils.g.f(this.f24749a, avatarUrl, z11);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: sp.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89419a.z(z11, i11, eVar, view);
                }
            });
        }

        private void t(e eVar, SmartActionViewModel smartActionViewModel) {
            String strC = eVar.c();
            SmartThingAction smartThingActionI = eVar.i();
            this.f24751c.setText(r.f(strC));
            this.f24752d.setText(SmartTaskAdapter.this.f24745f.p0(smartThingActionI, com.tplink.iot.view.smart.utils.c.c(strC)));
            if (m.i()) {
                this.f24749a.setImageResource(ss.b.b(strC));
            } else {
                this.f24749a.setImageResource(r.d(strC));
            }
            D(this.f24753e, strC, smartThingActionI, SmartTaskAdapter.this.f24745f);
        }

        private void u(final e eVar, SmartActionViewModel smartActionViewModel, final int i11) {
            SmartThingAction smartThingActionI = eVar.i();
            final BaseALIoTDevice baseALIoTDeviceB = SmartTaskAdapter.this.f24745f.B(eVar.j());
            String strF = eVar.f();
            if (TextUtils.isEmpty(strF)) {
                strF = SmartTaskAdapter.this.f24743d.getString(R.string.common_unknown_device);
            }
            TextView textView = this.f24751c;
            if (baseALIoTDeviceB != null) {
                strF = q.f(SmartTaskAdapter.this.f24743d, baseALIoTDeviceB);
            }
            textView.setText(strF);
            q.y(SmartTaskAdapter.this.f24743d, baseALIoTDeviceB, this.f24749a);
            this.f24752d.setText(SmartTaskAdapter.this.f24745f.o0(smartThingActionI, baseALIoTDeviceB));
            E(smartThingActionI, baseALIoTDeviceB);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: sp.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89415a.A(baseALIoTDeviceB, i11, eVar, view);
                }
            });
        }

        private void v() {
            if (m.i()) {
                TextView textView = this.f24753e;
                textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.common_iot_main_blue));
            }
        }

        private boolean w(String str) {
            return SmartTaskAdapter.this.f24743d.getString(R.string.smart_action_has_been_deleted).equals(str) || SmartTaskAdapter.this.f24743d.getString(R.string.tip_device_offline).equals(str) || SmartTaskAdapter.this.f24743d.getString(R.string.live_list_camera_state_local).equals(str) || SmartTaskAdapter.this.f24743d.getString(R.string.smart_action_patrol_mode_unavailable).equals(str) || SmartTaskAdapter.this.f24743d.getString(R.string.live_list_camera_state_local).equals(str) || SmartTaskAdapter.this.f24743d.getString(R.string.tip_device_offline).equals(str) || SmartTaskAdapter.this.f24743d.getString(R.string.smart_action_group_not_exist).equals(str) || SmartTaskAdapter.this.f24743d.getString(R.string.smart_action_group_no_devices).equals(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(int i11, View view) {
            if (SmartTaskAdapter.this.f24744e || SmartTaskAdapter.this.f24748k == null) {
                return;
            }
            SmartTaskAdapter.this.f24748k.Z5(i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(GroupInfo groupInfo, int i11, e eVar, View view) {
            if (SmartTaskAdapter.this.f24748k == null || groupInfo == null) {
                return;
            }
            SmartTaskAdapter.this.f24748k.Y1(i11, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(boolean z11, int i11, e eVar, View view) {
            if (SmartTaskAdapter.this.f24744e || SmartTaskAdapter.this.f24748k == null || z11) {
                return;
            }
            SmartTaskAdapter.this.f24748k.Y1(i11, eVar);
        }

        public void q(e eVar, final int i11) {
            this.itemView.setAlpha(1.0f);
            this.itemView.setEnabled(!SmartTaskAdapter.this.f24747i);
            if (eVar.b() == 0) {
                s(eVar, SmartTaskAdapter.this.f24745f, i11);
            } else if (SmartTaskAdapter.this.f24744e) {
                t(eVar, SmartTaskAdapter.this.f24745f);
            } else if (eVar.b() == 2) {
                r(eVar, SmartTaskAdapter.this.f24745f, i11);
            } else if (eVar.b() == 1) {
                u(eVar, SmartTaskAdapter.this.f24745f, i11);
            }
            TextView textView = this.f24752d;
            textView.setCompoundDrawablesWithIntrinsicBounds(w(textView.getText().toString()) ? SmartTaskAdapter.this.f24743d.getResources().getDrawable(R.mipmap.smart_warning_icon) : null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f24750b.setImageResource(h.icon_close_round);
            this.f24750b.setVisibility((SmartTaskAdapter.this.f24744e || SmartTaskAdapter.this.f24747i) ? 8 : 0);
            this.f24750b.setOnClickListener(new View.OnClickListener() { // from class: sp.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89407a.x(i11, view);
                }
            });
            this.f24754f.setVisibility(i11 == SmartTaskAdapter.this.getItemCount() - 1 ? 8 : 0);
        }
    }

    public interface a {
        void Y1(int i11, e eVar);

        void Z5(int i11);
    }

    public SmartTaskAdapter(FragmentActivity fragmentActivity, boolean z11) {
        this.f24741b = new ArrayList();
        this.f24742c = new HashMap();
        this.f24747i = false;
        this.f24743d = fragmentActivity;
        this.f24744e = z11;
        this.f24745f = (SmartActionViewModel) new ViewModelProvider(fragmentActivity).get(SmartActionViewModel.class);
        this.f24746g = (ActionSetupViewModel) new ViewModelProvider(fragmentActivity).get(ActionSetupViewModel.class);
    }

    private boolean A(@Nullable BaseALIoTDevice baseALIoTDevice, @Nullable SmartThingAction smartThingAction) {
        if (baseALIoTDevice == null || baseALIoTDevice.getThingDevice() == null) {
            return false;
        }
        return this.f24746g.X0(baseALIoTDevice.getThingDevice().getThingModelId(), smartThingAction, baseALIoTDevice.getDeviceId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int B(SmartThingAction smartThingAction, SmartThingAction smartThingAction2) {
        if (smartThingAction == null) {
            return 1;
        }
        if (smartThingAction2 == null) {
            return -1;
        }
        String strM = com.tplink.iot.view.smart.utils.h.m(smartThingAction.getCategory());
        String strM2 = com.tplink.iot.view.smart.utils.h.m(smartThingAction2.getCategory());
        return Boolean.compare(org.apache.commons.lang.b.d(this.f24742c.get(strM2)), org.apache.commons.lang.b.d(this.f24742c.get(strM)));
    }

    private List<SmartThingAction> F(@NonNull List<SmartThingAction> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new Comparator() { // from class: sp.m
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.f89406a.B((SmartThingAction) obj, (SmartThingAction) obj2);
            }
        });
        return arrayList;
    }

    private List<SmartThingAction> x(@NonNull List<SmartThingAction> list) {
        HashMap map = new HashMap();
        for (SmartThingAction smartThingAction : list) {
            String strM = com.tplink.iot.view.smart.utils.h.m(smartThingAction.getCategory());
            if (!TextUtils.isEmpty(strM)) {
                map.put(strM, smartThingAction);
            }
        }
        return new ArrayList(map.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y(SmartThingAction smartThingAction) {
        List<BaseALIoTDevice> listM = this.f24745f.M();
        String category = smartThingAction.getCategory();
        if (listM != null && !listM.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : listM) {
                if (com.tplink.iot.view.smart.utils.c.g(category, baseALIoTDevice) && A(baseALIoTDevice, smartThingAction) && baseALIoTDevice.isSupportIoTCloud()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void z(@NonNull List<SmartThingAction> list) {
        for (SmartThingAction smartThingAction : list) {
            boolean zY = y(smartThingAction);
            String strM = com.tplink.iot.view.smart.utils.h.m(smartThingAction.getCategory());
            if (!TextUtils.isEmpty(strM)) {
                Boolean bool = this.f24742c.get(strM);
                if (bool != null) {
                    this.f24742c.put(strM, Boolean.valueOf(bool.booleanValue() || zY));
                } else {
                    this.f24742c.put(strM, Boolean.valueOf(zY));
                }
            }
        }
    }

    public void C(SmartAction smartAction) {
        this.f24741b.clear();
        this.f24742c.clear();
        ArrayList arrayList = new ArrayList();
        if (smartAction != null) {
            List<SmartThingAction> things = smartAction.getThings();
            if (things != null) {
                if (this.f24744e) {
                    z(things);
                    Iterator<SmartThingAction> it = F(x(things)).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new e(it.next(), 1));
                    }
                } else {
                    Iterator<SmartThingAction> it2 = things.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new e(it2.next(), 1));
                    }
                }
            }
            List<SmartGroupAction> groups = smartAction.getGroups();
            if (groups != null) {
                Iterator<SmartGroupAction> it3 = groups.iterator();
                while (it3.hasNext()) {
                    arrayList.add(new e(it3.next(), 2));
                }
            }
            List<SmartReferAction> smarts = smartAction.getSmarts();
            if (smarts != null) {
                Iterator<SmartReferAction> it4 = smarts.iterator();
                while (it4.hasNext()) {
                    arrayList.add(new e(it4.next(), 0));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.f24741b.addAll(arrayList);
        }
        notifyDataSetChanged();
    }

    public void D(List<SmartTemplateMarketing> list) {
        this.f24740a = list;
    }

    public void E(a aVar) {
        this.f24748k = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<e> list = this.f24741b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((ActionTaskHolder) viewHolder).q(this.f24741b.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ActionTaskHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_item_smart_layout, viewGroup, false));
    }

    public List<e> w() {
        return this.f24741b;
    }

    public SmartTaskAdapter(FragmentActivity fragmentActivity, boolean z11, boolean z12) {
        this(fragmentActivity, z11);
        this.f24747i = z12;
    }
}
