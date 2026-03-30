package com.tplink.hellotp.features.devicesettings.smartdimmer.fadeonoff;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.DimmerSettingsHelper;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ln.b;
import u7.j;
import u7.p;
import vg.d;
import vg.e;
import vg.f;

/* JADX INFO: loaded from: classes3.dex */
public class FadeOnOffSettingsFragment extends AbstractMvpFragment<e, d> implements e, pn.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f17279s = "FadeOnOffSettingsFragment";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f17280v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f17281w;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f17282i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f17283k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListItemViewWithCheckBox f17284o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ListItemViewWithCheckBox f17285p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<ListItemViewWithCheckBox> f17286q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f17287r;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            FadeOnOffSettingsFragment.this.Wd();
        }
    }

    static {
        String simpleName = FadeOnOffSettingsFragment.class.getSimpleName();
        f17280v = simpleName + "KEY_DEVICE_ID";
        f17281w = simpleName + "KEY_FADE_SETTINGS_MODE";
    }

    @Nullable
    private DeviceContext Ed() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17280v;
            if (arguments.containsKey(str)) {
                return this.f21517a.c().z(getArguments().getString(str));
            }
        }
        return null;
    }

    @Nullable
    private SetFadeTimeSettingsRequest.Mode Gd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17281w;
            if (arguments.containsKey(str)) {
                return (SetFadeTimeSettingsRequest.Mode) getArguments().getSerializable(str);
            }
        }
        return null;
    }

    public static FadeOnOffSettingsFragment Ld(DeviceContext deviceContext, SetFadeTimeSettingsRequest.Mode mode) {
        FadeOnOffSettingsFragment fadeOnOffSettingsFragment = new FadeOnOffSettingsFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f17280v, deviceContext.getDeviceId());
        bundle.putSerializable(f17281w, mode);
        fadeOnOffSettingsFragment.setArguments(bundle);
        return fadeOnOffSettingsFragment;
    }

    private void Od() {
        if (Ed() == null || Gd() == null) {
            return;
        }
        f1(true);
        getPresenter().u4(Gd());
    }

    private int Sd(int i11) {
        if (i11 == u7.i.instant) {
            return 0;
        }
        if (i11 == u7.i.fast) {
            return 1000;
        }
        return i11 == u7.i.medium ? PlaybackException.ERROR_CODE_IO_UNSPECIFIED : i11 == u7.i.slow ? 3000 : 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        List<ListItemViewWithCheckBox> list = this.f17286q;
        if (list == null || list.size() == 0) {
            return;
        }
        int size = this.f17286q.size();
        for (int i11 = 0; i11 < size; i11++) {
            ListItemViewWithCheckBox listItemViewWithCheckBox = this.f17286q.get(i11);
            if (listItemViewWithCheckBox.getItemTitle() != null) {
                listItemViewWithCheckBox.setContentDescription(getString(listItemViewWithCheckBox.isChecked() ? p.talkback_state_selected : p.talkback_state_unselected, listItemViewWithCheckBox.getItemTitle().toString()));
            }
        }
    }

    private void ce(ListItemViewWithCheckBox listItemViewWithCheckBox) {
        int iSd = Sd(listItemViewWithCheckBox.getId());
        if (getResources() != null) {
            listItemViewWithCheckBox.a(new xn.a(DimmerSettingsHelper.d(getResources(), Integer.valueOf(iSd)), Integer.valueOf(iSd)));
        }
    }

    private void de(View view) {
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(u7.i.instant);
        this.f17282i = listItemViewWithCheckBox;
        ce(listItemViewWithCheckBox);
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(u7.i.fast);
        this.f17283k = listItemViewWithCheckBox2;
        ce(listItemViewWithCheckBox2);
        ListItemViewWithCheckBox listItemViewWithCheckBox3 = (ListItemViewWithCheckBox) view.findViewById(u7.i.medium);
        this.f17284o = listItemViewWithCheckBox3;
        ce(listItemViewWithCheckBox3);
        ListItemViewWithCheckBox listItemViewWithCheckBox4 = (ListItemViewWithCheckBox) view.findViewById(u7.i.slow);
        this.f17285p = listItemViewWithCheckBox4;
        ce(listItemViewWithCheckBox4);
        arrayList.add(this.f17282i);
        arrayList.add(this.f17283k);
        arrayList.add(this.f17284o);
        arrayList.add(this.f17285p);
        this.f17287r = new c((View[]) arrayList.toArray(new View[0]));
        this.f17286q = Arrays.asList(this.f17282i, this.f17283k, this.f17284o, this.f17285p);
        this.f17287r.e(new a());
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            b.b((AppCompatActivity) getActivity(), b.f82009a);
        } else {
            b.g((AppCompatActivity) getActivity(), b.f82009a);
        }
    }

    private void fe(View view) {
        TextView textView = (TextView) view.findViewById(u7.i.text_title);
        TextView textView2 = (TextView) view.findViewById(u7.i.fade_settings_description);
        if (Gd() != null) {
            SetFadeTimeSettingsRequest.Mode modeGd = Gd();
            SetFadeTimeSettingsRequest.Mode mode = SetFadeTimeSettingsRequest.Mode.FADE_ON;
            textView.setText(modeGd == mode ? p.dimmer_settings_fade_on_title : p.dimmer_settings_fade_off_title);
            textView2.setText(Gd() == mode ? p.dimmer_settings_fade_on_description : p.dimmer_settings_fade_off_description);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public d i1() {
        return new f(zd0.a.t(this.f21517a), Ed());
    }

    @Override // vg.e
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // vg.e
    public void j8(int i11) {
        f1(false);
        int iA = DimmerSettingsHelper.a(Integer.valueOf(i11));
        if (iA == 0) {
            this.f17282i.setChecked(true);
        } else if (iA == 1000) {
            this.f17283k.setChecked(true);
        } else if (iA == 2000) {
            this.f17284o.setChecked(true);
        } else if (iA == 3000) {
            this.f17285p.setChecked(true);
        }
        Wd();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (Ed() == null || Gd() == null) {
            return false;
        }
        getPresenter().C(Sd(this.f17287r.d()), Gd());
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_fade_on_off, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Od();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        de(view);
        fe(view);
    }
}
