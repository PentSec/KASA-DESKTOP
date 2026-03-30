package com.tplink.hellotp.features.onboarding.placementtutorial;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.featuretutorial.FeatureTutorialPagerAdapter;
import ih.b;
import me.relex.circleindicator.CircleIndicator;
import u7.i;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class PlacementTutorialFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager f19241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircleIndicator f19242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f19243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f19244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FeatureTutorialPagerAdapter f19245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f19247g = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlacementTutorialFragment.this.dismiss();
        }
    }

    private void Jc() {
        if (getArguments() == null || !getArguments().containsKey("ADD_DEVICE_VIEW_TYPE")) {
            return;
        }
        this.f19246f = getArguments().getString("ADD_DEVICE_VIEW_TYPE");
    }

    public static PlacementTutorialFragment Lc(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString("ADD_DEVICE_VIEW_TYPE", addDeviceViewType.getValue());
        PlacementTutorialFragment placementTutorialFragment = new PlacementTutorialFragment();
        placementTutorialFragment.setArguments(bundle);
        return placementTutorialFragment;
    }

    private void Pc() {
        if (this.f19244d.b().size() == 1) {
            this.f19242b.setVisibility(8);
        } else {
            this.f19242b.setViewPager(this.f19241a);
        }
    }

    private void Rc() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        ih.a aVarA = gk.a.a(AddDeviceViewType.fromValue(this.f19246f));
        this.f19244d = aVarA;
        if (aVarA == null) {
            return;
        }
        FeatureTutorialPagerAdapter featureTutorialPagerAdapter = new FeatureTutorialPagerAdapter(getActivity(), childFragmentManager, this.f19244d, null);
        this.f19245e = featureTutorialPagerAdapter;
        featureTutorialPagerAdapter.registerDataSetObserver(this.f19242b.getDataSetObserver());
        this.f19241a.setAdapter(this.f19245e);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.activity_feature_tutorial, viewGroup, false);
        Jc();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19241a = (ViewPager) view.findViewById(i.view_pager);
        this.f19242b = (CircleIndicator) view.findViewById(i.page_indicator);
        TextView textView = (TextView) view.findViewById(i.button_link_text);
        this.f19243c = textView;
        textView.setText(getString(p.button_done));
        this.f19243c.setOnClickListener(this.f19247g);
        Rc();
        Pc();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
