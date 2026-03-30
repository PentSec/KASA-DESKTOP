package com.tplink.hellotp.features.setup.quicksetup;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.dialogfragment.CheckYourRouterDialogFragment;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.features.setup.smartre.SmartREReconfigActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.HostAP;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import gm.m;
import gm.n;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;
import u7.k;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class QuickSetupNetWorkListFragment extends AbstractMvpFragment<n, m> implements n, CheckYourRouterDialogFragment.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListView f20924k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h f20925o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Button f20926p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private gm.g f20928r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f20930v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<TPScanResult> f20923i = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f20927q = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<HostAP> f20929s = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f20931w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f20932x = new d();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f20933y = new e();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f20934z = new f();

    public enum ListType {
        HOST_AP_LIST,
        TPSCANRESULT_LIST
    }

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            HostAP item = QuickSetupNetWorkListFragment.this.f20930v.getItem(i11);
            if (QuickSetupNetWorkListFragment.this.getActivity() instanceof SmartREQuickSetupActivity) {
                if (QuickSetupNetWorkListFragment.this.ce() == WirelessBand.BAND_2G) {
                    item.getWireless24().setEnabled(Boolean.TRUE);
                    ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).Uh(item.getWireless24());
                } else {
                    item.getWireless5().setEnabled(Boolean.TRUE);
                    ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).Vh(item.getWireless5());
                }
                ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).Qh(QuickSetupNetWorkListFragment.this.ce() == WirelessBand.BAND_5G);
                return;
            }
            if (QuickSetupNetWorkListFragment.this.getActivity() instanceof SmartREReconfigActivity) {
                if (QuickSetupNetWorkListFragment.this.ce() == WirelessBand.BAND_2G) {
                    item.getWireless24().setEnabled(Boolean.TRUE);
                    ((SmartREReconfigActivity) QuickSetupNetWorkListFragment.this.getActivity()).he(item.getWireless24());
                } else {
                    item.getWireless5().setEnabled(Boolean.TRUE);
                    ((SmartREReconfigActivity) QuickSetupNetWorkListFragment.this.getActivity()).he(item.getWireless5());
                }
            }
        }
    }

    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            TPScanResult item = QuickSetupNetWorkListFragment.this.f20925o.getItem(i11);
            if (QuickSetupNetWorkListFragment.this.f20928r != null) {
                if (item.getKeyType() == 0) {
                    QuickSetupNetWorkListFragment.this.f20928r.b();
                } else {
                    QuickSetupNetWorkListFragment.this.f20928r.d(item);
                }
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickSetupNetWorkListFragment.this.w();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickSetupNetWorkListFragment.this.getActivity().onBackPressed();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickSetupNetWorkListFragment.this.ne("home_network_not_found");
            if (!(QuickSetupNetWorkListFragment.this.getActivity() instanceof SmartREReconfigActivity)) {
                QuickSetupNetWorkListFragment.this.me();
            } else {
                ((SmartREReconfigActivity) QuickSetupNetWorkListFragment.this.getActivity()).Jh("SmartREReconfigActivity.TAG_NETWORK_LIST_FRAGMENT");
                ((SmartREReconfigActivity) QuickSetupNetWorkListFragment.this.getActivity()).f();
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z11;
            boolean z12;
            if (QuickSetupNetWorkListFragment.this.f20928r != null) {
                QuickSetupNetWorkListFragment.this.f20928r.f();
                return;
            }
            if (!(QuickSetupNetWorkListFragment.this.getActivity() instanceof SmartREQuickSetupActivity)) {
                if (QuickSetupNetWorkListFragment.this.getActivity() instanceof SmartREReconfigActivity) {
                    ((SmartREReconfigActivity) QuickSetupNetWorkListFragment.this.getActivity()).j2();
                    return;
                }
                return;
            }
            AccessPoint accessPointGh = ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).Gh();
            AccessPoint accessPointIh = ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).Ih();
            boolean zFh = ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).Fh();
            boolean zHh = ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).Hh();
            boolean z13 = true;
            if (QuickSetupNetWorkListFragment.this.ce() == WirelessBand.BAND_2G) {
                z12 = zHh;
                if (zFh) {
                    z13 = false;
                    z11 = zFh;
                } else {
                    z13 = false;
                    z11 = true;
                }
            } else {
                z11 = zFh;
                z12 = !zHh ? true : zHh;
            }
            ((SmartREQuickSetupActivity) QuickSetupNetWorkListFragment.this.getActivity()).V3(accessPointGh, accessPointIh, z11, z12, z13);
        }
    }

    private class g extends um.c<HostAP> {
        public g(Context context, List<HostAP> list) {
            super(list);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
        @Override // android.widget.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
            /*
                r4 = this;
                java.lang.Object r5 = r4.getItem(r5)
                com.tplink.hellotp.model.HostAP r5 = (com.tplink.hellotp.model.HostAP) r5
                if (r6 != 0) goto L1d
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r6 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                androidx.fragment.app.FragmentActivity r6 = r6.getActivity()
                java.lang.String r0 = "layout_inflater"
                java.lang.Object r6 = r6.getSystemService(r0)
                android.view.LayoutInflater r6 = (android.view.LayoutInflater) r6
                int r0 = u7.j.view_network_list_item
                r1 = 0
                android.view.View r6 = r6.inflate(r0, r7, r1)
            L1d:
                int r7 = u7.i.ssid
                android.view.View r7 = r6.findViewById(r7)
                android.widget.TextView r7 = (android.widget.TextView) r7
                int r0 = u7.i.iv_wifi_signal
                android.view.View r0 = r6.findViewById(r0)
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                int r1 = u7.i.iv_warning
                android.view.View r1 = r6.findViewById(r1)
                android.widget.ImageView r1 = (android.widget.ImageView) r1
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r2 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                com.tplink.hellotp.model.WirelessBand r2 = r2.ce()
                com.tplink.hellotp.model.WirelessBand r3 = com.tplink.hellotp.model.WirelessBand.BAND_2G
                if (r2 != r3) goto L4e
                com.tplinkra.iot.devices.common.AccessPoint r2 = r5.getWireless24()
                if (r2 == 0) goto L5d
                com.tplinkra.iot.devices.common.AccessPoint r5 = r5.getWireless24()
                java.lang.String r5 = r5.getSsid()
                goto L5f
            L4e:
                com.tplinkra.iot.devices.common.AccessPoint r2 = r5.getWireless5()
                if (r2 == 0) goto L5d
                com.tplinkra.iot.devices.common.AccessPoint r5 = r5.getWireless5()
                java.lang.String r5 = r5.getSsid()
                goto L5f
            L5d:
                java.lang.String r5 = ""
            L5f:
                r7.setText(r5)
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r2 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                android.content.res.Resources r2 = r2.getResources()
                int r3 = u7.f.brownish_grey
                int r2 = r2.getColor(r3)
                r7.setTextColor(r2)
                r2 = 8
                r1.setVisibility(r2)
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r1 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                java.lang.String r1 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.Gd(r1)
                if (r1 == 0) goto La7
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r1 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                java.lang.String r1 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.Gd(r1)
                boolean r5 = r1.equals(r5)
                if (r5 == 0) goto La7
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r5 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                android.content.res.Resources r5 = r5.getResources()
                int r1 = u7.f.light_blue
                int r5 = r5.getColor(r1)
                r7.setTextColor(r5)
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r5 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                androidx.fragment.app.FragmentActivity r5 = r5.getActivity()
                int r5 = androidx.core.content.ContextCompat.getColor(r5, r1)
                r0.setColorFilter(r5)
                goto Lc1
            La7:
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r5 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                android.content.res.Resources r5 = r5.getResources()
                int r5 = r5.getColor(r3)
                r7.setTextColor(r5)
                com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment r5 = com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.this
                androidx.fragment.app.FragmentActivity r5 = r5.getActivity()
                int r5 = androidx.core.content.ContextCompat.getColor(r5, r3)
                r0.setColorFilter(r5)
            Lc1:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment.g.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
        }
    }

    private class h extends um.c<TPScanResult> {
        public h(Context context, List<TPScanResult> list) {
            super(list);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            TPScanResult item = getItem(i11);
            if (view == null) {
                view = ((LayoutInflater) QuickSetupNetWorkListFragment.this.getActivity().getSystemService("layout_inflater")).inflate(j.view_network_list_item, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(i.ssid);
            ImageView imageView = (ImageView) view.findViewById(i.iv_wifi_signal);
            ImageView imageView2 = (ImageView) view.findViewById(i.iv_warning);
            textView.setText(item.getSSID());
            if (item.getKeyType() == 0) {
                imageView2.setVisibility(0);
                imageView2.setImageDrawable(ContextCompat.getDrawable(QuickSetupNetWorkListFragment.this.getActivity(), u7.h.icon_warning_yellow));
                imageView2.setColorFilter(ContextCompat.getColor(QuickSetupNetWorkListFragment.this.getActivity(), u7.f.wifi_warning_color));
                textView.setAlpha(0.3f);
                imageView.setAlpha(0.3f);
            } else {
                imageView2.setVisibility(8);
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            if (QuickSetupNetWorkListFragment.this.f20927q == null || !QuickSetupNetWorkListFragment.this.f20927q.equals(item.getSSID())) {
                Resources resources = QuickSetupNetWorkListFragment.this.getResources();
                int i12 = u7.f.brownish_grey;
                textView.setTextColor(resources.getColor(i12));
                imageView.setColorFilter(ContextCompat.getColor(QuickSetupNetWorkListFragment.this.getActivity(), i12));
                if (imageView2.getVisibility() == 0 && item.getKeyType() != 0) {
                    imageView2.setColorFilter(ContextCompat.getColor(QuickSetupNetWorkListFragment.this.getActivity(), i12));
                }
            } else {
                Resources resources2 = QuickSetupNetWorkListFragment.this.getResources();
                int i13 = u7.f.light_blue;
                textView.setTextColor(resources2.getColor(i13));
                imageView.setColorFilter(ContextCompat.getColor(QuickSetupNetWorkListFragment.this.getActivity(), i13));
                if (imageView2.getVisibility() == 0 && item.getKeyType() != 0) {
                    imageView2.setColorFilter(ContextCompat.getColor(QuickSetupNetWorkListFragment.this.getActivity(), i13));
                }
            }
            return view;
        }
    }

    private boolean de() {
        gm.g gVar = this.f20928r;
        if (gVar == null) {
            return true;
        }
        DeviceContext deviceContext = gVar.getDeviceContext();
        DeviceType deviceType = this.f20928r.getDeviceType();
        String softwareVersion = deviceContext.getSoftwareVersion();
        try {
            String strTrim = softwareVersion.substring(0, softwareVersion.indexOf("Build")).trim();
            if (!deviceType.equals(DeviceType.SMART_PLUG) || com.tplink.common.i.e(strTrim, "1.0.9") >= 0) {
                if (!deviceType.equals(DeviceType.SMART_SWITCH)) {
                    return true;
                }
                if (com.tplink.common.i.e(strTrim, "1.0.10") >= 0) {
                    return true;
                }
            }
            return false;
        } catch (IndexOutOfBoundsException e11) {
            e11.printStackTrace();
            return true;
        }
    }

    private void fe() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i11 = 0;
            if (Wd() == ListType.HOST_AP_LIST) {
                int i12 = arguments.getInt("num");
                if (i12 > 0) {
                    while (i11 < i12) {
                        HostAP hostAP = (HostAP) arguments.getSerializable(i11 + "");
                        if (hostAP != null) {
                            this.f20929s.add(hostAP);
                        }
                        i11++;
                    }
                }
            } else {
                int i13 = arguments.getInt("num");
                if (i13 > 0) {
                    while (i11 < i13) {
                        TPScanResult tPScanResult = (TPScanResult) arguments.getSerializable(i11 + "");
                        if (tPScanResult != null) {
                            this.f20923i.add(tPScanResult);
                        }
                        i11++;
                    }
                }
            }
            if (arguments.containsKey("QuickSetupNetWorkListFragment.TAG_CURRENT_SSID")) {
                this.f20927q = arguments.getString("QuickSetupNetWorkListFragment.TAG_CURRENT_SSID");
            }
            if (this.f20923i.size() <= 0 || TextUtils.isEmpty(this.f20927q)) {
                return;
            }
            TPScanResult.sortTPScanResults(this.f20923i, this.f20927q);
        }
    }

    private void je(DeviceType deviceType) {
        TextView textView = (TextView) this.f21518b.findViewById(i.choose_network_desc);
        if (deviceType == DeviceType.IP_CAMERA) {
            textView.setVisibility(8);
        } else {
            textView.setText(String.format(getString(p.choose_network_message), deviceType.getDisplayString(getActivity())));
        }
    }

    private void le() {
        je(Sd());
        this.f20924k = (ListView) this.f21518b.findViewById(i.network_listview);
        if (de()) {
            View viewInflate = LayoutInflater.from(getActivity()).inflate(j.view_manual_wifi_setup, (ViewGroup) this.f20924k, false);
            viewInflate.setOnClickListener(this.f20934z);
            this.f20924k.addFooterView(viewInflate);
        }
        if (Wd() == ListType.HOST_AP_LIST) {
            g gVar = new g(getActivity(), this.f20929s);
            this.f20930v = gVar;
            this.f20924k.setAdapter((ListAdapter) gVar);
            this.f20924k.setOnItemClickListener(new a());
        } else {
            h hVar = new h(getActivity(), this.f20923i);
            this.f20925o = hVar;
            this.f20924k.setAdapter((ListAdapter) hVar);
            this.f20924k.setOnItemClickListener(new b());
        }
        this.f21518b.findViewById(i.choose_network_refresh).setOnClickListener(this.f20931w);
        this.f21518b.findViewById(i.choose_network_exit).setOnClickListener(this.f20932x);
        Button button = (Button) this.f21518b.findViewById(i.can_not_find_button);
        this.f20926p = button;
        button.setOnClickListener(this.f20933y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne(String str) {
        gm.g gVar = this.f20928r;
        AnalyticsUtil.k(gVar != null ? gVar.getDeviceContext() : null, null, str);
    }

    @Override // gm.n
    public void Cf(List list) {
        Rc("QuickSetupNetWorkListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (Wd() == ListType.HOST_AP_LIST) {
            this.f20930v.a(HostAP.getNetworksByBand(list, ce()));
        } else {
            TPScanResult.sortTPScanResults(list, this.f20927q);
            this.f20925o.a(list);
        }
        gm.g gVar = this.f20928r;
        if (gVar != null) {
            gVar.c(list);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public m i1() {
        if (Sd() == DeviceType.EXTENDER_SMART_PLUG) {
            if (getActivity() instanceof SmartREQuickSetupActivity) {
                return new jm.b(zd0.a.t(this.f21517a), ((SmartREQuickSetupActivity) getActivity()).Dh());
            }
            if (getActivity() instanceof SmartREReconfigActivity) {
                return new jm.b(zd0.a.t(this.f21517a), ((SmartREReconfigActivity) getActivity()).yh());
            }
        }
        return new hm.b(this.f20928r.getDeviceContext(), zd0.a.t(this.f21517a));
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    protected void Rc(String str) {
        if (this.f21519c) {
            u.a(getFragmentManager(), str);
        }
    }

    public DeviceType Sd() {
        if (getArguments() != null) {
            return DeviceType.valueOf(getArguments().getString("QuickSetupNetWorkListFragment.ARG_DEVICE_TYPE"));
        }
        return null;
    }

    public ListType Wd() {
        if (getArguments() != null) {
            return ListType.valueOf(getArguments().getString("QuickSetupNetWorkListFragment.ARG_LIST_TYPE", ListType.TPSCANRESULT_LIST.name()));
        }
        return null;
    }

    @Override // gm.n
    public void a(String str) {
        Rc("QuickSetupNetWorkListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        Toast.makeText(getActivity(), str, 0).show();
    }

    public WirelessBand ce() {
        if (getArguments() != null) {
            return WirelessBand.valueOf(getArguments().getString("QuickSetupNetWorkListFragment.ARG_WIRELESS_BAND", WirelessBand.BAND_2G.name()));
        }
        return null;
    }

    protected void me() {
        CheckYourRouterDialogFragment.Vc(Sd(), this).show(getActivity().getSupportFragmentManager(), "QuickSetupNetWorkListFragment.TAG_CHECK_ROUTER_DIALOG_FRAGMENT");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof gm.g) {
            this.f20928r = (gm.g) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(k.menu_sp_setup_network_list, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_choose_network, viewGroup, false);
        this.f21518b = viewInflate;
        Yc(viewInflate);
        fe();
        le();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        r.e("QuickSetupNetWorkListFragment", "onOptionsItemSelected()");
        if (menuItem.getItemId() == i.action_refresh) {
            w();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (sd()) {
            Rc("QuickSetupNetWorkListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
        if (getActivity() != null) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(getView().getWindowToken(), 0);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    protected void qd(String str, String str2) {
        if (this.f21519c) {
            u.b(getActivity(), getFragmentManager(), str, str2);
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.CheckYourRouterDialogFragment.c
    public void w() {
        r.a("QuickSetupNetWorkListFragment", "onRescan");
        qd(getString(p.scanning_for_networks), "QuickSetupNetWorkListFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        getPresenter().p4();
    }
}
