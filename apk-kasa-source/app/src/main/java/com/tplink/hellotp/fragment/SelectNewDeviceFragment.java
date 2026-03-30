package com.tplink.hellotp.fragment;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.common.APInfo;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.k;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SelectNewDeviceFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f21443f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceType f21444g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceImageResolver f21445i;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21446a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f21446a = iArr;
            try {
                iArr[DeviceType.SMART_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21446a[DeviceType.SMART_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21446a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21446a[DeviceType.SMART_PLUG_MINI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21446a[DeviceType.IP_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface b {
        void b3(APInfo aPInfo);
    }

    private class c extends um.c<APInfo> {

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ APInfo f21448a;

            a(APInfo aPInfo) {
                this.f21448a = aPInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SelectNewDeviceFragment.this.f21443f.b3(this.f21448a);
            }
        }

        public c(List<APInfo> list) {
            super(list);
        }

        private int b() {
            int iB = SelectNewDeviceFragment.this.f21445i.j(SelectNewDeviceFragment.this.f21444g, null).b(R.attr.state_activated);
            return iB != 0 ? iB : h.icon_sp;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            APInfo item = getItem(i11);
            if (view == null) {
                view = ((LayoutInflater) SelectNewDeviceFragment.this.getActivity().getSystemService("layout_inflater")).inflate(j.view_new_device_item, viewGroup, false);
            }
            ImageView imageView = (ImageView) view.findViewById(i.device_icon);
            imageView.setActivated(true);
            imageView.setImageResource(b());
            ((TextView) view.findViewById(i.device_name)).setText(item.getSSID());
            ((TextView) view.findViewById(i.device_mac)).setText(item.getBSSID());
            view.findViewById(i.choose_button).setOnClickListener(new a(item));
            return view;
        }
    }

    private String Ad(DeviceType deviceType) {
        int i11 = a.f21446a[deviceType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : getString(p.ip_camera) : getResources().getString(p.smart_plug_mini) : getResources().getString(p.smart_extender) : getResources().getString(p.smart_bulb) : getResources().getString(p.smart_plug);
    }

    private String Cd(DeviceType deviceType) {
        int i11 = a.f21446a[deviceType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : getResources().getString(p.ip_cameras) : getResources().getString(p.smart_plug_minis) : getResources().getString(p.smart_extenders) : getResources().getString(p.smart_bulbs) : getResources().getString(p.smart_plugs);
    }

    private String Dd(DeviceType deviceType) {
        int i11 = a.f21446a[deviceType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : getString(p.ip_camera_possessive) : getResources().getString(p.smart_plug_mini_possessive) : getResources().getString(p.smart_extender_possessive) : getResources().getString(p.smart_bulb_possessive) : getResources().getString(p.smart_plug_possessive);
    }

    private void Gd() {
        String string = getResources().getString(p.select_new_device_title, Ad(this.f21444g));
        String string2 = getResources().getString(p.select_new_device_message1, Cd(this.f21444g));
        String string3 = getResources().getString(p.select_new_device_message2, Dd(this.f21444g));
        ((TPActivity) getActivity()).getSupportActionBar().show();
        ((TPActivity) getActivity()).getSupportActionBar().setTitle(string);
        ((TPActivity) getActivity()).getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ((TPActivity) getActivity()).getSupportActionBar().setHomeAsUpIndicator(h.close);
        ((ListView) this.f21518b.findViewById(i.listview)).setAdapter((ListAdapter) new c(this.f21517a.c().C(this.f21444g, (getArguments() == null || !getArguments().containsKey("SoftAPSetupActivity.EXTRA_DEVICE_MODEL")) ? "" : getArguments().getString("SoftAPSetupActivity.EXTRA_DEVICE_MODEL"))));
        ((TextView) this.f21518b.findViewById(i.select_new_device_desc1)).setText(string2);
        ((TextView) this.f21518b.findViewById(i.select_new_device_desc2)).setText(string3);
        this.f21445i = new DeviceImageResolver(PortraitManager.D(this.f21518b.getContext()), this.f21518b.getResources(), this.f21518b.getContext());
    }

    public void Ed(DeviceType deviceType) {
        this.f21444g = deviceType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = x7.i.u();
        this.f21443f = (b) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(k.menu_empty, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_select_new_device, viewGroup, false);
        Gd();
        return this.f21518b;
    }
}
