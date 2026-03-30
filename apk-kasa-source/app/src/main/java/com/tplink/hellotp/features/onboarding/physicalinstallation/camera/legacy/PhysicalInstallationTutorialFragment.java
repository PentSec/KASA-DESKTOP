package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy;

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
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import ih.b;
import me.relex.circleindicator.CircleIndicator;
import u7.j;
import u7.p;
import u7.q;
import x7.i;
import zj.c;

/* JADX INFO: loaded from: classes3.dex */
public class PhysicalInstallationTutorialFragment extends DialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19218g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f19219i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager f19220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircleIndicator f19221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f19222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f19223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PhysicalInstallationTutorialAdapter f19224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f19225f = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhysicalInstallationTutorialFragment.this.dismiss();
        }
    }

    static {
        String simpleName = PhysicalInstallationTutorialFragment.class.getSimpleName();
        f19218g = simpleName + "EXTRA_FRAGMENT_TAG";
        f19219i = simpleName + "EXTRA_DEVICE_ID";
    }

    public static PhysicalInstallationTutorialFragment Pc(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f19218g, str);
        bundle.putString(f19219i, str2);
        PhysicalInstallationTutorialFragment physicalInstallationTutorialFragment = new PhysicalInstallationTutorialFragment();
        physicalInstallationTutorialFragment.setArguments(bundle);
        return physicalInstallationTutorialFragment;
    }

    private void Rc() {
        if (this.f19223d.b().size() == 1) {
            this.f19221b.setVisibility(8);
        } else {
            this.f19221b.setViewPager(this.f19220a);
        }
    }

    private void Tc() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        String strLc = Lc();
        DeviceContext deviceContextJc = Jc();
        if (deviceContextJc == null) {
            return;
        }
        b bVarA = c.a(strLc, deviceContextJc, e9.c.d(getActivity()).c());
        this.f19223d = bVarA;
        if (bVarA == null) {
            return;
        }
        PhysicalInstallationTutorialAdapter physicalInstallationTutorialAdapter = new PhysicalInstallationTutorialAdapter(getActivity(), childFragmentManager, this.f19223d);
        this.f19224e = physicalInstallationTutorialAdapter;
        physicalInstallationTutorialAdapter.registerDataSetObserver(this.f19221b.getDataSetObserver());
        this.f19220a.setAdapter(this.f19224e);
    }

    @Nullable
    public DeviceContext Jc() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f19219i;
            if (arguments.containsKey(str)) {
                String string = getArguments().getString(str);
                if (TextUtils.a(string) || getContext() == null) {
                    return null;
                }
                return i.u().c().z(string);
            }
        }
        return null;
    }

    public String Lc() {
        if (getArguments() == null) {
            return "";
        }
        Bundle arguments = getArguments();
        String str = f19218g;
        return arguments.containsKey(str) ? getArguments().getString(str) : "";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.activity_feature_tutorial, viewGroup, false);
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
        this.f19220a = (ViewPager) view.findViewById(u7.i.view_pager);
        this.f19221b = (CircleIndicator) view.findViewById(u7.i.page_indicator);
        TextView textView = (TextView) view.findViewById(u7.i.button_link_text);
        this.f19222c = textView;
        textView.setText(getString(p.button_done));
        this.f19222c.setOnClickListener(this.f19225f);
        Tc();
        Rc();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
