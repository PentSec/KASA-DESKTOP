package com.tplink.hellotp.features.device.firmwareupdate;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.TextView;
import android.widget.Toast;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.dialogfragment.NewFirmwareInfoDialogFragment;
import com.tplink.hellotp.discovery.c;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.model.BaseDeviceUpdateInfo;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import yd.b;
import yd.e;
import yd.f;

/* JADX INFO: loaded from: classes3.dex */
public class FirmwareUpdateFragment extends AbstractMvpFragment<b, yd.a> implements b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<DeviceContext> f15303k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    List<String> f15304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Map<String, List<DeviceContext>> f15305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ExpandableListView f15306q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Map<String, List<BaseDeviceUpdateInfo>> f15307r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ActionDialogFragment f15308s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f15302i = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    AtomicInteger f15309v = new AtomicInteger(0);

    private class a extends BaseExpandableListAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Activity f15310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<DeviceContext>> f15311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<String> f15312c;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.firmwareupdate.FirmwareUpdateFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0278a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ BaseDeviceUpdateInfo f15314a;

            ViewOnClickListenerC0278a(BaseDeviceUpdateInfo baseDeviceUpdateInfo) {
                this.f15314a = baseDeviceUpdateInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BaseDeviceUpdateInfo baseDeviceUpdateInfo = this.f15314a;
                if (baseDeviceUpdateInfo != null) {
                    FirmwareUpdateFragment.this.Bf(baseDeviceUpdateInfo);
                }
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f15316a;

            /* JADX INFO: renamed from: com.tplink.hellotp.features.device.firmwareupdate.FirmwareUpdateFragment$a$b$a, reason: collision with other inner class name */
            class ViewOnClickListenerC0279a implements View.OnClickListener {
                ViewOnClickListenerC0279a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    b bVar = b.this;
                    FirmwareUpdateFragment.this.If(bVar.f15316a);
                    ((FirmwareUpdateActivity) FirmwareUpdateFragment.this.getActivity()).rh("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_PROGRESS_FRAGMENT", null);
                }
            }

            b(int i11) {
                this.f15316a = i11;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewOnClickListenerC0279a viewOnClickListenerC0279a = new ViewOnClickListenerC0279a();
                FirmwareUpdateFragment firmwareUpdateFragment = FirmwareUpdateFragment.this;
                firmwareUpdateFragment.wf(firmwareUpdateFragment.getString(p.firmware_update_confirm_update_title), FirmwareUpdateFragment.this.getString(p.firmware_update_confirm_update_message), p.button_update_uppercase, viewOnClickListenerC0279a);
            }
        }

        public a(Activity activity, List<String> list, Map<String, List<DeviceContext>> map) {
            this.f15310a = activity;
            this.f15311b = map;
            this.f15312c = list;
        }

        private View a(String str, int i11, boolean z11, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) this.f15310a.getSystemService("layout_inflater")).inflate(j.group_item, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(i.model);
            int iA = f.a(str);
            if (iA <= 0) {
                textView.setText("Unknown");
            } else {
                textView.setText(iA);
            }
            int i12 = i.update_all;
            view.findViewById(i12).setOnClickListener(new b(i11));
            Map<String, List<BaseDeviceUpdateInfo>> map = FirmwareUpdateFragment.this.f15307r;
            if (map == null || map.get(str) == null || FirmwareUpdateFragment.this.f15307r.get(str).isEmpty()) {
                FirmwareUpdateFragment.this.Sd();
                ((TextView) view.findViewById(i.available_count)).setText(FirmwareUpdateFragment.this.getString(p.text_zero) + SSLClient.WHITE_SPACE);
                view.findViewById(i12).setVisibility(4);
                view.findViewById(i.done_indicator).setVisibility(0);
                int childrenCount = 0;
                for (int i13 = 0; i13 < getGroupCount(); i13++) {
                    childrenCount += getChildrenCount(i13);
                }
                if (childrenCount == 0) {
                    FirmwareUpdateFragment.this.nf();
                }
            } else if (FirmwareUpdateFragment.this.f15307r.get(str).get(0) != null) {
                FirmwareUpdateFragment firmwareUpdateFragment = FirmwareUpdateFragment.this;
                firmwareUpdateFragment.f15306q.setGroupIndicator(firmwareUpdateFragment.getResources().getDrawable(h.expandable_icon_selector));
                ((TextView) view.findViewById(i.available_count)).setText(String.valueOf(getChildrenCount(i11)));
            }
            return view;
        }

        private View b(DeviceContext deviceContext, View view, ViewGroup viewGroup, BaseDeviceUpdateInfo baseDeviceUpdateInfo) {
            if (view == null) {
                view = ((LayoutInflater) FirmwareUpdateFragment.this.getActivity().getSystemService("layout_inflater")).inflate(j.child_item, viewGroup, false);
            }
            ((TextView) view.findViewById(i.device_alias)).setText(deviceContext.getDeviceAlias());
            TextView textView = (TextView) view.findViewById(i.firmware_version_number);
            if (baseDeviceUpdateInfo != null) {
                textView.setText(td0.b.h(baseDeviceUpdateInfo.getFwVer()));
            }
            view.findViewById(i.fw_details).setOnClickListener(new ViewOnClickListenerC0278a(baseDeviceUpdateInfo));
            return view;
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getChild(int i11, int i12) {
            return this.f15311b.get(this.f15312c.get(i11)).get(i12);
        }

        @Override // android.widget.ExpandableListAdapter
        public long getChildId(int i11, int i12) {
            return i12;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getChildView(int i11, int i12, boolean z11, View view, ViewGroup viewGroup) {
            DeviceContext deviceContext = (DeviceContext) getChild(i11, i12);
            return b(deviceContext, view, viewGroup, FirmwareUpdateFragment.this.ve(deviceContext, FirmwareUpdateFragment.this.f15307r.get((String) getGroup(i11))));
        }

        @Override // android.widget.ExpandableListAdapter
        public int getChildrenCount(int i11) {
            return this.f15311b.get(this.f15312c.get(i11)).size();
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getGroup(int i11) {
            return this.f15312c.get(i11);
        }

        @Override // android.widget.ExpandableListAdapter
        public int getGroupCount() {
            return this.f15312c.size();
        }

        @Override // android.widget.ExpandableListAdapter
        public long getGroupId(int i11) {
            return i11;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getGroupView(int i11, boolean z11, View view, ViewGroup viewGroup) {
            View viewA = a((String) getGroup(i11), i11, z11, null, viewGroup);
            if (i11 == 0) {
                viewA.findViewById(i.header_divider).setVisibility(8);
            } else {
                viewA.findViewById(i.header_divider).setVisibility(0);
            }
            return viewA;
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean hasStableIds() {
            return true;
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean isChildSelectable(int i11, int i12) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bf(BaseDeviceUpdateInfo baseDeviceUpdateInfo) {
        r.e("FirmwareUpdateFragment", "showNewFirmwareInfoDialog()");
        NewFirmwareInfoDialogFragment newFirmwareInfoDialogFragment = new NewFirmwareInfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("NewFirmwareInfoDialogFragment.ARGS_VERSION", baseDeviceUpdateInfo.getFwVer());
        bundle.putString("NewFirmwareInfoDialogFragment.ARGS_VERSION_LOG", baseDeviceUpdateInfo.getFwReleaseLog());
        bundle.putString("NewFirmwareInfoDialogFragment.ARGS_DATE", baseDeviceUpdateInfo.getReleaseDate());
        DeviceContext deviceContext = baseDeviceUpdateInfo.getDeviceContext();
        bundle.putString("NewFirmwareInfoDialogFragment.ARGS_DEVICE_TYPE", f.c(deviceContext, getActivity()));
        bundle.putString("NewFirmwareInfoDialogFragment.ARGS_CURRENT_VER", deviceContext.getSoftwareVersion());
        newFirmwareInfoDialogFragment.setArguments(bundle);
        newFirmwareInfoDialogFragment.setCancelable(true);
        newFirmwareInfoDialogFragment.show(getChildFragmentManager(), "FirmwareUpdateFragment.TAG_NEW_FIRMWARE_INFO_DIALOG_FRAGMENT");
    }

    private boolean De(DeviceContext deviceContext) {
        return (td0.b.g0(deviceContext) || DeviceRegistry.RangeExtender.RE350K.equalsIgnoreCase(deviceContext.getModel())) ? false : true;
    }

    private int Fe() {
        r.e("FirmwareUpdateFragment", "counter increment num " + (me() + 1));
        return this.f15309v.incrementAndGet();
    }

    private void Ff() {
        Map<String, List<DeviceContext>> map = this.f15305p;
        if (map == null) {
            return;
        }
        Iterator<List<DeviceContext>> it = map.values().iterator();
        while (it.hasNext()) {
            Collections.sort(it.next(), new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void If(int i11) {
        r.e("FirmwareUpdateFragment", "update all devices");
        List<DeviceContext> listRe = re(this.f15304o.get(i11));
        if (listRe.isEmpty()) {
            return;
        }
        Lf(listRe);
    }

    private boolean Ke() {
        boolean z11 = true;
        for (DeviceContext deviceContext : this.f15303k) {
            if (Ye(deviceContext) && De(deviceContext)) {
                z11 = false;
            }
        }
        return z11;
    }

    private boolean Le(DeviceContext deviceContext) {
        return td0.b.y(deviceContext) && !td0.b.Q(deviceContext);
    }

    private void Lf(List<DeviceContext> list) {
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            Pf(it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd() {
        this.f15306q.setGroupIndicator(null);
        Map<String, List<BaseDeviceUpdateInfo>> map = this.f15307r;
        if (map == null) {
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!this.f15307r.get(it.next()).isEmpty()) {
                this.f15306q.setGroupIndicator(getResources().getDrawable(h.expandable_icon_selector));
                return;
            }
        }
    }

    private boolean Ve(DeviceContext deviceContext) {
        return td0.b.z(deviceContext) && !td0.b.Q(deviceContext);
    }

    private void Wd() {
        r.e("FirmwareUpdateFragment", "create Device collection List");
        this.f15305p = new LinkedHashMap();
        this.f15307r = new LinkedHashMap();
        if (this.f15304o.isEmpty()) {
            nf();
            return;
        }
        for (String str : this.f15304o) {
            this.f15305p.put(str, le(str));
            this.f15307r.put(str, xe(str));
        }
        ff(this.f15303k);
    }

    private boolean Ye(DeviceContext deviceContext) {
        return new d(deviceContext).a();
    }

    private boolean Ze(DeviceContext deviceContext) {
        return deviceContext.getDeviceState() != null && Utils.O(deviceContext.getDeviceState().getUpdating(), false);
    }

    private void ce() {
        r.e("FirmwareUpdateFragment", "create Group List");
        TreeSet treeSet = new TreeSet();
        if (this.f15303k.isEmpty()) {
            this.f15304o = new ArrayList();
            nf();
            return;
        }
        for (DeviceContext deviceContext : this.f15303k) {
            if (Ye(deviceContext) && De(deviceContext)) {
                treeSet.add(f.b(deviceContext));
            }
        }
        if (!treeSet.isEmpty()) {
            this.f15304o = new ArrayList(treeSet);
        } else {
            this.f15304o = new ArrayList();
            nf();
        }
    }

    private int fe() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("counter decrement num ");
        sb2.append(me() - 1);
        r.e("FirmwareUpdateFragment", sb2.toString());
        return this.f15309v.decrementAndGet();
    }

    private void ff(List<DeviceContext> list) {
        for (DeviceContext deviceContext : list) {
            if (De(deviceContext) && !Ze(deviceContext) && Ye(deviceContext) && !Le(deviceContext) && !Ve(deviceContext)) {
                pe(deviceContext, le(f.b(deviceContext)), xe(f.b(deviceContext)));
            }
        }
    }

    private List<DeviceContext> je(List<DeviceContext> list) {
        HashMap map = new HashMap();
        for (DeviceContext parentDeviceContext : list) {
            if (Le(parentDeviceContext)) {
                parentDeviceContext = parentDeviceContext.getParentDeviceContext();
            }
            if (parentDeviceContext != null && !map.containsKey(parentDeviceContext.getDeviceId())) {
                map.put(parentDeviceContext.getDeviceId(), parentDeviceContext);
            }
        }
        return new ArrayList(map.values());
    }

    private void jf() {
        Ff();
        this.f15306q = (ExpandableListView) this.f15302i.findViewById(i.firmware_update_list);
        this.f15306q.setAdapter(new a(getActivity(), this.f15304o, this.f15305p));
    }

    private List<DeviceContext> le(String str) {
        String strNe = ne(str);
        return this.f15305p.containsKey(strNe) ? this.f15305p.get(strNe) : new ArrayList();
    }

    private int me() {
        return this.f15309v.get();
    }

    private String ne(String str) {
        String str2 = "Smart Plugs";
        if (!str.equalsIgnoreCase("IOT.SMARTPLUGSWITCH") && !str.equalsIgnoreCase("Smart Plugs")) {
            str2 = "Smart Switches";
            if (!str.equalsIgnoreCase("SW") && !str.equalsIgnoreCase("Smart Switches")) {
                return str;
            }
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nf() {
        if (this.f21519c) {
            ((TextView) this.f15302i.findViewById(i.firmware_update_title)).setText(getString(p.firmware_update_no_updates_available));
            ((TextView) this.f15302i.findViewById(i.firmware_update_text)).setText(getString(p.firmware_update_message2));
        }
    }

    private void qf() {
        if (this.f21519c) {
            ((TextView) this.f15302i.findViewById(i.firmware_update_title)).setText(getString(p.firmware_update_new_updates_available));
            ((TextView) this.f15302i.findViewById(i.firmware_update_text)).setText(getString(p.firmware_update_message1));
        }
    }

    private List<DeviceContext> re(String str) {
        return je(new ArrayList(this.f15305p.get(str)));
    }

    private void tf() {
        if (this.f21519c) {
            ce();
            Wd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseDeviceUpdateInfo ve(DeviceContext deviceContext, List<BaseDeviceUpdateInfo> list) {
        if (list == null || list.isEmpty() || deviceContext == null) {
            return null;
        }
        String strM = Utils.M(deviceContext.getDeviceId(), "");
        for (BaseDeviceUpdateInfo baseDeviceUpdateInfo : list) {
            if (strM.equalsIgnoreCase(baseDeviceUpdateInfo.getDeviceContext().getDeviceId())) {
                return baseDeviceUpdateInfo;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wf(String str, String str2, int i11, View.OnClickListener onClickListener) {
        r.a("FirmwareUpdateFragment", "showActionDialog() - title: " + str);
        this.f15308s = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        this.f15308s.setArguments(bundle);
        this.f15308s.setCancelable(false);
        this.f15308s.Pc(i11);
        this.f15308s.Lc(onClickListener);
        this.f15308s.show(getChildFragmentManager(), "FirmwareUpdateFragment.TAG_ACTION_DIALOG_FRAGMENT");
    }

    private List<BaseDeviceUpdateInfo> xe(String str) {
        String strNe = ne(str);
        Map<String, List<BaseDeviceUpdateInfo>> map = this.f15307r;
        return (map == null || !map.containsKey(strNe)) ? Collections.synchronizedList(new ArrayList()) : this.f15307r.get(strNe);
    }

    @Override // yd.b
    public void A8() {
        r.e("FirmwareUpdateFragment", "unfinished request " + me());
        if (fe() == 0) {
            Rc("FirmwareUpdateFragment.PROGRESS_DIALOG");
            jf();
        }
    }

    @Override // yd.b
    public void Kc() {
        qf();
    }

    void Pf(DeviceContext deviceContext) {
        Fe();
        getPresenter().M3(deviceContext);
    }

    @Override // yd.b
    public void a(String str) {
        if (this.f21519c) {
            Toast.makeText(getActivity(), str, 0).show();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: de, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public yd.a i1() {
        return new e(zd0.a.t(this.f21517a), getActivity().getResources(), this.f21517a.c());
    }

    @Override // yd.b
    public void o5(List<DeviceContext> list) {
        this.f15303k = list;
        if (Zc()) {
            Rc("FirmwareUpdateFragment.PROGRESS_DIALOG");
            if (!this.f15303k.isEmpty() && !Ke()) {
                tf();
            } else {
                nf();
                tf();
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_firmware_update, viewGroup, false);
        this.f15302i = viewInflate;
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        Rc("FirmwareUpdateFragment.PROGRESS_DIALOG");
        super.onPause();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().G6();
        qd(getString(p.toast_waiting), "FirmwareUpdateFragment.PROGRESS_DIALOG");
    }

    void pe(DeviceContext deviceContext, List<DeviceContext> list, List<BaseDeviceUpdateInfo> list2) {
        Fe();
        getPresenter().v1(deviceContext, list, list2);
    }
}
