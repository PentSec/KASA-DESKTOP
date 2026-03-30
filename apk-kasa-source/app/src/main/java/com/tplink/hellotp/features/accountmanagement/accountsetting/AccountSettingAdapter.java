package com.tplink.hellotp.features.accountmanagement.accountsetting;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SectionIndexer;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.CheckableImageView;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang.b;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSettingAdapter extends RecyclerView.Adapter<a> implements SectionIndexer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<AccountSettingCountry> f11430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11431b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<Integer> f11432c;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View f11433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f11434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CheckableImageView f11435c;

        public a(View view) {
            super(view);
            this.f11433a = view;
            this.f11434b = (TextView) view.findViewById(i.offset_text_view);
            this.f11435c = (CheckableImageView) view.findViewById(i.select_indicator);
        }
    }

    public AccountSettingAdapter(List<AccountSettingCountry> list) {
        this.f11430a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f11430a.size();
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i11) {
        return this.f11432c.get(i11).intValue();
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i11) {
        return 0;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        ArrayList arrayList = new ArrayList();
        this.f11432c = new ArrayList<>();
        int size = this.f11430a.size();
        for (int i11 = 0; i11 < size; i11++) {
            String strValueOf = String.valueOf(this.f11430a.get(i11).getName().charAt(0));
            if (!arrayList.contains(strValueOf)) {
                arrayList.add(strValueOf);
                this.f11432c.add(Integer.valueOf(i11));
            }
        }
        return arrayList.toArray(new String[0]);
    }

    public AccountSettingCountry m() {
        int i11 = this.f11431b;
        if (i11 > -1) {
            return this.f11430a.get(i11);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        AccountSettingCountry accountSettingCountry = this.f11430a.get(i11);
        if (aVar.f11434b != null) {
            aVar.f11434b.setText(accountSettingCountry.getName());
        }
        if (aVar.f11435c != null) {
            aVar.f11435c.b(b.d(accountSettingCountry.getSelected()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(j.view_account_setting_item, viewGroup, false));
    }

    public void p(int i11) {
        this.f11430a.get(i11).setSelected(Boolean.TRUE);
        int i12 = this.f11431b;
        if (i12 >= 0 && i12 != i11) {
            this.f11430a.get(i12).setSelected(Boolean.FALSE);
        }
        notifyItemChanged(i11);
        notifyItemChanged(this.f11431b);
        this.f11431b = i11;
    }

    public void q(List<AccountSettingCountry> list) {
        this.f11430a = list;
    }
}
