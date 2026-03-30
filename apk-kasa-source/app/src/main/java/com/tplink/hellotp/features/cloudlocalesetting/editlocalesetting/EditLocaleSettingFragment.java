package com.tplink.hellotp.features.cloudlocalesetting.editlocalesetting;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.cloudlocalesetting.model.CloudLocaleModel;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import en.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pn.d;
import qa.a;
import qa.b;
import qa.c;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class EditLocaleSettingFragment extends AbstractMvpFragment<b, a> implements b, d, a.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f12455p = EditLocaleSettingFragment.class.getSimpleName() + "_EXTRA_LOCALE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f12456i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private pa.b f12457k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LocalePickerListAdapter f12458o;

    private String Dd() {
        Bundle arguments = getArguments();
        return arguments != null ? arguments.getString(f12455p, "") : "";
    }

    private List<qa.d> Ed(String str) {
        ArrayList arrayList = new ArrayList();
        List<CloudLocaleModel> listE = this.f12457k.e();
        if (listE == null) {
            return arrayList;
        }
        Iterator<CloudLocaleModel> it = listE.iterator();
        while (it.hasNext()) {
            qa.d dVar = new qa.d(it.next());
            if (dVar.getId().equalsIgnoreCase(str)) {
                dVar.b(true);
            }
            arrayList.add(dVar);
        }
        return arrayList;
    }

    private void Gd() {
        String strDd = Dd();
        if (!TextUtils.isEmpty(strDd)) {
            setData(Ed(strDd));
        } else {
            f1(true);
            getPresenter().T5();
        }
    }

    public static EditLocaleSettingFragment Ld(String str) {
        EditLocaleSettingFragment editLocaleSettingFragment = new EditLocaleSettingFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f12455p, str);
        editLocaleSettingFragment.setArguments(bundle);
        return editLocaleSettingFragment;
    }

    private void Od() {
        LocalePickerListAdapter localePickerListAdapter = this.f12458o;
        if (localePickerListAdapter == null) {
            return;
        }
        List<qa.d> listP = localePickerListAdapter.p();
        if (listP.isEmpty()) {
            return;
        }
        getPresenter().q3(listP.get(0).h().getLocaleId());
    }

    private void f1(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
            }
        }
    }

    private void setData(List<qa.d> list) {
        if (this.f12458o == null) {
            this.f12458o = new LocalePickerListAdapter(getActivity(), true);
        }
        this.f12458o.t(list);
        this.f12456i.setAdapter(this.f12458o);
        this.f12458o.notifyDataSetChanged();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public qa.a i1() {
        return new c(zd0.a.t(this.f21517a));
    }

    @Override // qa.b
    public void O3(String str) {
        f1(false);
        setData(Ed(str));
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        this.f12458o.s(i11, true);
    }

    @Override // qa.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        Od();
        getActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_edit_locale_setting, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f21519c = true;
        this.f12456i = (RecyclerView) view.findViewById(i.locale_list);
        this.f12456i.addItemDecoration(new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20));
        this.f12457k = new pa.b(pa.c.c(getActivity()));
        en.a.f(this.f12456i).g(this);
        Gd();
    }
}
