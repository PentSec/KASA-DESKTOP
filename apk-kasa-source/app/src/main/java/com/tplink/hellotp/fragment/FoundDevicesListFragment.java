package com.tplink.hellotp.fragment;

import android.R;
import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import cn.g;
import com.tplink.hellotp.dialogfragment.PreconfigDeviceInfoFragment;
import com.tplink.hellotp.discovery.DeviceListType;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.device.devicelist.DeviceListDisplayFilter;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class FoundDevicesListFragment extends TPFragment implements PreconfigDeviceInfoFragment.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f21287s = "FoundDevicesListFragment";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f21288v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f21289w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ListView f21290f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f21291g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private zd0.c f21292i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<DeviceContext> f21293k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f21294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SmartREAuthenticationDialogFragment f21295p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceImageResolver f21296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceListDisplayFilter f21297r;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f21298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21299b;

        a(DeviceContext deviceContext, int i11) {
            this.f21298a = deviceContext;
            this.f21299b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (td0.b.b(this.f21298a)) {
                FoundDevicesListFragment.this.ve(this.f21298a);
                return;
            }
            if (td0.b.y(this.f21298a)) {
                DeviceContext parentDeviceContext = this.f21298a.getParentDeviceContext();
                if (parentDeviceContext == null) {
                    return;
                }
                FoundDevicesListFragment.this.f21517a.c().getDiscoveryManager().z(parentDeviceContext);
                for (DeviceContext deviceContext : parentDeviceContext.getChildDevices()) {
                    for (int i11 = 0; i11 < FoundDevicesListFragment.this.f21293k.size(); i11++) {
                        if (deviceContext.getDeviceId().equals(((DeviceContext) FoundDevicesListFragment.this.f21293k.get(i11)).getDeviceId())) {
                            FoundDevicesListFragment.this.f21293k.remove(i11);
                        }
                    }
                }
            } else {
                FoundDevicesListFragment.this.f21517a.c().getDiscoveryManager().z(this.f21298a);
                FoundDevicesListFragment.this.f21293k.remove(this.f21299b);
            }
            FoundDevicesListFragment.this.f21291g.a(FoundDevicesListFragment.this.Wd());
            FoundDevicesListFragment.this.me();
            if (FoundDevicesListFragment.this.f21293k.isEmpty()) {
                FoundDevicesListFragment foundDevicesListFragment = FoundDevicesListFragment.this;
                if (foundDevicesListFragment.f21519c) {
                    foundDevicesListFragment.getActivity().finish();
                }
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f21301a;

        b(DeviceContext deviceContext) {
            this.f21301a = deviceContext;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FoundDevicesListFragment.this.re(this.f21301a);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21303a;

        static {
            int[] iArr = new int[DeviceListEvent.values().length];
            f21303a = iArr;
            try {
                iArr[DeviceListEvent.DEVICE_LIST_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private class d extends um.c<DeviceContext> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f21304b;

        public d(Context context, List<DeviceContext> list) {
            super(list);
            this.f21304b = context;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i11) {
            return "IOT.RANGEEXTENDER".equalsIgnoreCase(getItem(i11).getDeviceType()) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            return FoundDevicesListFragment.this.Sd(i11 > 0 ? getItem(i11 - 1) : null, getItem(i11), i11, view, viewGroup);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 2;
        }
    }

    private class e implements SmartREAuthenticationDialogFragment.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DeviceContext f21306a;

        /* synthetic */ e(FoundDevicesListFragment foundDevicesListFragment, DeviceContext deviceContext, a aVar) {
            this(deviceContext);
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void a() {
            r.g(FoundDevicesListFragment.f21287s, "Could not authenticate with device - " + this.f21306a.getDeviceAlias());
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f21306a;
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword("");
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void b(String str) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f21306a;
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword(str);
            FoundDevicesListFragment.this.Od(deviceContextImpl);
        }

        private e(DeviceContext deviceContext) {
            this.f21306a = deviceContext;
        }
    }

    static {
        String simpleName = FoundDevicesListFragment.class.getSimpleName();
        f21288v = simpleName + ".tag_progress_fragment";
        f21289w = simpleName + ".TAG_PRECONFIG_DEVICE_INFO_DIALOG_FRAGMENT";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od(DeviceContext deviceContext) {
        this.f21517a.c().getDiscoveryManager().z(deviceContext);
        for (int i11 = 0; i11 < this.f21293k.size(); i11++) {
            if (deviceContext.getDeviceId().equals(this.f21293k.get(i11).getDeviceId())) {
                this.f21293k.remove(i11);
            }
        }
        this.f21291g.a(Wd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View Sd(DeviceContext deviceContext, DeviceContext deviceContext2, int i11, View view, ViewGroup viewGroup) {
        View viewCe = "IOT.RANGEEXTENDER".equalsIgnoreCase(deviceContext2.getDeviceType()) ? ce(deviceContext, deviceContext2, i11, view, viewGroup) : de(deviceContext, deviceContext2, i11, view, viewGroup);
        fe(viewCe, i11, deviceContext2);
        je(viewCe, deviceContext2);
        return viewCe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<DeviceContext> Wd() {
        return this.f21297r.filter(this.f21293k);
    }

    private View ce(DeviceContext deviceContext, DeviceContext deviceContext2, int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(j.view_device_re_discovered_item, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(i.header);
        textView.setVisibility(pe(deviceContext, deviceContext2) ? 0 : 8);
        textView.setText(p.range_extenders_uppercase);
        ((TextView) view.findViewById(i.device_name)).setText(deviceContext2.getDeviceAlias());
        ImageView imageView = (ImageView) view.findViewById(i.status_image);
        if (new com.tplink.hellotp.features.device.d(deviceContext2).a()) {
            imageView.setImageResource(h.icon_re_on);
        } else {
            imageView.setImageResource(h.icon_re_off);
        }
        return view;
    }

    private View de(DeviceContext deviceContext, DeviceContext deviceContext2, int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(j.view_device_sp_discovered_item, viewGroup, false);
        }
        int i12 = i.header;
        TextView textView = (TextView) view.findViewById(i12);
        boolean zPe = pe(deviceContext, deviceContext2);
        textView.setVisibility(zPe ? 0 : 8);
        if (zPe) {
            DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext2);
            if (deviceTypeFrom == DeviceType.SMART_BULB) {
                ((TextView) view.findViewById(i12)).setText(p.smart_bulb_uppercase);
            } else if (deviceTypeFrom == DeviceType.SMART_SWITCH) {
                ((TextView) view.findViewById(i12)).setText(p.smart_switches_uppercase);
            } else if (deviceTypeFrom == DeviceType.SMART_PLUG_MINI) {
                ((TextView) view.findViewById(i12)).setText(p.smart_plug_minis_uppercase);
            } else if (deviceTypeFrom == DeviceType.EXTENDER_SMART_PLUG) {
                ((TextView) view.findViewById(i12)).setText(p.wifi_extender_uppercase);
            } else {
                ((TextView) view.findViewById(i12)).setText(p.smart_plugs_uppercase);
            }
        }
        ((TextView) view.findViewById(i.device_name)).setText(deviceContext2.getDeviceAlias());
        le(deviceContext2, (ImageView) view.findViewById(i.status_image));
        return view;
    }

    private void fe(View view, int i11, DeviceContext deviceContext) {
        view.findViewById(i.add_button).setOnClickListener(new a(deviceContext, i11));
    }

    private void je(View view, DeviceContext deviceContext) {
        view.setOnClickListener(new b(deviceContext));
    }

    private void le(DeviceContext deviceContext, ImageView imageView) {
        StateListDrawable stateListDrawableA = this.f21296q.a(deviceContext);
        imageView.setActivated(new com.tplink.hellotp.features.device.d(deviceContext).a());
        imageView.setImageDrawable(stateListDrawableA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        String timezoneId = this.f21517a.d().getTimezoneId();
        if (TextUtils.isEmpty(timezoneId)) {
            AccountManager.getInstance().c(timezoneId);
        }
        if (vm.i.c(this.f21517a.i().a().g())) {
            return;
        }
        this.f21517a.i().b().s().c().b();
    }

    private void ne(View view) {
        r.a(f21287s, "setupUI()");
        List<DeviceContext> listFilter = this.f21297r.filter(this.f21293k);
        this.f21290f = (ListView) view.findViewById(i.listview);
        this.f21291g = new d(getActivity(), listFilter);
        this.f21290f.setEmptyView(view.findViewById(R.id.empty));
        this.f21290f.setAdapter((ListAdapter) this.f21291g);
    }

    private boolean pe(DeviceContext deviceContext, DeviceContext deviceContext2) {
        if (deviceContext == null) {
            return true;
        }
        return DeviceType.getDeviceTypeFrom(deviceContext) != DeviceType.getDeviceTypeFrom(deviceContext2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(DeviceContext deviceContext) {
        r.e(f21287s, "showPreconfigDeviceInfoDialog() - device: " + deviceContext.getDeviceAddress());
        PreconfigDeviceInfoFragment preconfigDeviceInfoFragment = new PreconfigDeviceInfoFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("PreconfigDeviceInfoFragment.ARGS_DEVICE_ID", deviceContext.getDeviceId());
        preconfigDeviceInfoFragment.setArguments(bundle);
        preconfigDeviceInfoFragment.setCancelable(true);
        preconfigDeviceInfoFragment.Rc(this);
        preconfigDeviceInfoFragment.show(getChildFragmentManager(), f21289w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve(DeviceContext deviceContext) {
        if (this.f21295p == null) {
            this.f21295p = SmartREAuthenticationDialogFragment.kd(deviceContext);
        }
        this.f21295p.pd(new e(this, deviceContext, null));
        this.f21295p.qd(deviceContext);
        this.f21295p.sd((AppCompatActivity) getActivity());
    }

    @Override // com.tplink.hellotp.dialogfragment.PreconfigDeviceInfoFragment.b
    public void Hb(DeviceContext deviceContext) {
        if (td0.b.b(deviceContext)) {
            ve(deviceContext);
            return;
        }
        if (td0.b.y(deviceContext)) {
            DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
            if (parentDeviceContext == null) {
                return;
            }
            this.f21517a.c().getDiscoveryManager().z(parentDeviceContext);
            for (DeviceContext deviceContext2 : parentDeviceContext.getChildDevices()) {
                for (int i11 = 0; i11 < this.f21293k.size(); i11++) {
                    if (deviceContext2.getDeviceId().equals(this.f21293k.get(i11).getDeviceId())) {
                        this.f21293k.remove(i11);
                    }
                }
            }
        } else {
            this.f21517a.c().getDiscoveryManager().z(deviceContext);
            for (int i12 = 0; i12 < this.f21293k.size(); i12++) {
                if (deviceContext.getDeviceId().equals(this.f21293k.get(i12).getDeviceId())) {
                    this.f21293k.remove(i12);
                }
            }
        }
        this.f21291g.a(Wd());
        me();
        if (this.f21293k.isEmpty() && this.f21519c) {
            getActivity().finish();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.preconfig_title);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.a(f21287s, "onCreateView()");
        this.f21518b = layoutInflater.inflate(j.layout_list, viewGroup, false);
        if (this.f21294o) {
            this.f21293k = new ArrayList(this.f21517a.c().getNewDevices());
        } else {
            this.f21293k = new ArrayList(this.f21517a.c().getFilteredNewDevices());
        }
        this.f21296q = new DeviceImageResolver(PortraitManager.D(getActivity()), getResources(), getContext());
        this.f21297r = new DeviceListDisplayFilter();
        ne(this.f21518b);
        this.f21292i = zd0.c.i();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        r.a(f21287s, "onDestroyView()");
        this.f21290f = null;
        this.f21291g = null;
    }

    public void onEventMainThread(g gVar) {
        r.e(f21287s, "deviceListChangedEvent: " + gVar.b());
        DeviceListEvent deviceListEventB = gVar.b();
        if (gVar.c() == DeviceListType.NEW && c.f21303a[deviceListEventB.ordinal()] == 1) {
            if (this.f21294o) {
                this.f21293k = new ArrayList(this.f21517a.c().getNewDevices());
            } else {
                this.f21293k = new ArrayList(this.f21517a.c().getFilteredNewDevices());
            }
            this.f21291g.a(Wd());
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        r.a(f21287s, "onPause()");
        if (getActivity().isFinishing()) {
            this.f21517a.c().getDiscoveryManager().E();
            this.f21517a.c().getDiscoveryManager().A();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        r.a(f21287s, "onStart()");
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        r.a(f21287s, "onStop()");
        ve0.c.b().s(this);
    }
}
