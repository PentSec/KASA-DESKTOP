package com.tplink.hellotp.features.devicesettings.camera.patrolsettings;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.nameedittext.SetNameEditTextPlus;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.o;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import rf.c;
import rf.d;
import u7.i;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class SetPresetNameAndDurationFragment extends AbstractMvpFragment<d, c> implements d, pn.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f16486x = "SetPresetNameAndDurationFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.ui.c f16487i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f16488k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f16489o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SetNameEditTextPlus f16490p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected TextInputLayout f16491q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private sf.a f16492r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b f16493s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f16494v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextWatcher f16495w = new a();

    public interface b {
        void K7(sf.a aVar);
    }

    private void Ed() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey("EXTRA_PRESET_ATTRIBUTE")) {
                this.f16492r = (sf.a) o.c(arguments, "EXTRA_PRESET_ATTRIBUTE", sf.a.class);
            }
            if (getArguments().containsKey("EXTRA_KEY_DEVICE_ID")) {
                this.f16489o = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            }
            if (TextUtils.isEmpty(this.f16489o)) {
                return;
            }
            this.f16488k = this.f21517a.c().z(this.f16489o);
        }
    }

    public static SetPresetNameAndDurationFragment Gd(sf.a aVar, String str, b bVar) {
        SetPresetNameAndDurationFragment setPresetNameAndDurationFragment = new SetPresetNameAndDurationFragment();
        Bundle bundle = new Bundle();
        o.g(bundle, "EXTRA_PRESET_ATTRIBUTE", aVar);
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        setPresetNameAndDurationFragment.setArguments(bundle);
        setPresetNameAndDurationFragment.Od(bVar);
        return setPresetNameAndDurationFragment;
    }

    private int Ld(int i11) {
        if (i11 == i.preset_layover_duration_option_one) {
            return 60;
        }
        if (i11 == i.preset_layover_duration_option_two) {
            return 120;
        }
        if (i11 == i.preset_layover_duration_option_three) {
            return 300;
        }
        return i11 == i.preset_layover_duration_option_four ? 600 : 60;
    }

    private void Sd(List<ListItemViewWithCheckBox> list) {
        int iIntValue = this.f16492r.e().intValue();
        if (iIntValue == 60) {
            list.get(0).setChecked(true);
            return;
        }
        if (iIntValue == 120) {
            list.get(1).setChecked(true);
        } else if (iIntValue == 300) {
            list.get(2).setChecked(true);
        } else {
            if (iIntValue != 600) {
                return;
            }
            list.get(3).setChecked(true);
        }
    }

    private void Wd(ListItemViewWithCheckBox listItemViewWithCheckBox) {
        listItemViewWithCheckBox.a(new tf.b(getResources(), Ld(listItemViewWithCheckBox.getId())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ce() {
        this.f16491q.setErrorEnabled(false);
        int iB = com.tplink.common.i.b(this.f16490p.getText().toString().trim());
        if (iB == 4000) {
            this.f16491q.setError(getString(p.viewpoint_name_error_message_not_empty));
            return false;
        }
        TextInputLayout textInputLayout = this.f16491q;
        textInputLayout.setHintTextAppearance(textInputLayout.isErrorEnabled() ? q.TextInputLayout_ErrorAppearance : q.TextInputLayout_HintAppearance);
        return iB == 0;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public c i1() {
        return new com.tplink.hellotp.features.devicesettings.camera.patrolsettings.b(this.f16488k, td0.c.o(zd0.a.t(this.f21517a)));
    }

    public void Od(b bVar) {
        this.f16493s = bVar;
    }

    @Override // rf.d
    public void b(String str) {
        this.f16494v = true;
        if (getActivity() != null) {
            Toast.makeText(getActivity(), str, 0).show();
            getActivity().onBackPressed();
        }
    }

    @Override // rf.d
    public void ob(sf.a aVar) {
        this.f16493s.K7(aVar);
        this.f16494v = true;
        getActivity().onBackPressed();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        a0.i(getView());
        if (!ce()) {
            return true;
        }
        if (this.f16494v) {
            return false;
        }
        this.f16492r.g(Integer.valueOf(Ld(this.f16487i.d())));
        this.f16492r.f(this.f16490p.getText().toString());
        getPresenter().n4(this.f16492r);
        return true;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Ed();
        return layoutInflater.inflate(j.fragment_set_preset_partol_name_and_duration, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(i.preset_layover_duration_option_one);
        arrayList.add(listItemViewWithCheckBox);
        Wd(listItemViewWithCheckBox);
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(i.preset_layover_duration_option_two);
        arrayList.add(listItemViewWithCheckBox2);
        Wd(listItemViewWithCheckBox2);
        ListItemViewWithCheckBox listItemViewWithCheckBox3 = (ListItemViewWithCheckBox) view.findViewById(i.preset_layover_duration_option_three);
        arrayList.add(listItemViewWithCheckBox3);
        Wd(listItemViewWithCheckBox3);
        ListItemViewWithCheckBox listItemViewWithCheckBox4 = (ListItemViewWithCheckBox) view.findViewById(i.preset_layover_duration_option_four);
        arrayList.add(listItemViewWithCheckBox4);
        Wd(listItemViewWithCheckBox4);
        this.f16491q = (TextInputLayout) view.findViewById(i.text_input_layout_name);
        SetNameEditTextPlus setNameEditTextPlus = (SetNameEditTextPlus) view.findViewById(i.text_preset_name);
        this.f16490p = setNameEditTextPlus;
        setNameEditTextPlus.setText(this.f16492r.c());
        this.f16490p.addTextChangedListener(this.f16495w);
        Sd(arrayList);
        this.f16487i = new com.tplink.hellotp.ui.c((View[]) arrayList.toArray(new View[0]));
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SetPresetNameAndDurationFragment.this.ce();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
