package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.model.HostInfo;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class WifiScanListFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager f21536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f21537g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f21538i;

    public interface a {
        void a(HostInfo hostInfo);
    }

    private class b extends PagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f21539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<HostInfo> f21540b;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ HostInfo f21542a;

            a(HostInfo hostInfo) {
                this.f21542a = hostInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WifiScanListFragment.this.td(this.f21542a);
            }
        }

        public b(Context context, List<HostInfo> list) {
            this.f21539a = context;
            this.f21540b = list;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
            viewGroup.removeView((LinearLayout) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f21540b.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            HostInfo hostInfo = this.f21540b.get(i11);
            ViewPager viewPager = (ViewPager) viewGroup;
            View viewInflate = ((LayoutInflater) this.f21539a.getSystemService("layout_inflater")).inflate(j.view_device_scan_row, viewGroup, false);
            ((TextView) viewInflate.findViewById(i.device_mac_addr)).setText(hostInfo.getAnyBSSID());
            ((ImageButton) viewInflate.findViewById(i.button_configure)).setOnClickListener(new a(hostInfo));
            ((TextView) viewInflate.findViewById(i.device_type)).setText(WifiScanListFragment.this.f21517a.c().w(hostInfo));
            viewPager.addView(viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    private void ud() {
        List<HostInfo> newHostList = this.f21517a.c().getNewHostList();
        this.f21536f = (ViewPager) this.f21518b.findViewById(i.devices_listview);
        b bVar = new b(getActivity(), newHostList);
        this.f21537g = bVar;
        this.f21536f.setAdapter(bVar);
        this.f21536f.setCurrentItem(0);
        ((CirclePageIndicator) this.f21518b.findViewById(i.devices_indicator)).setViewPager(this.f21536f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21538i = (a) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_wifi_scan_list, viewGroup, false);
        ud();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21538i = null;
    }

    public void td(HostInfo hostInfo) {
        this.f21538i.a(hostInfo);
    }
}
