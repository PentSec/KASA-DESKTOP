package com.tplink.hellotp.features.device.detail.common.preset_old;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorAdapter;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectorItemViewModel;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.util.r;
import en.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class PresetSelectorView extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f13532f = "PresetSelectorView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PresetSelectorAdapter f13533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f13534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.d f13535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f13536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a.d f13537e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int childAdapterPosition;
            if (PresetSelectorView.this.f13535c != null) {
                try {
                    childAdapterPosition = PresetSelectorView.this.f13534b.getChildAdapterPosition((View) view.getParent());
                } catch (ClassCastException e11) {
                    r.b(PresetSelectorView.f13532f, Log.getStackTraceString(e11));
                    childAdapterPosition = -1;
                }
                PresetSelectorView.this.f13535c.W9(PresetSelectorView.this.f13534b, childAdapterPosition, view);
            }
        }
    }

    class b implements a.d {
        b() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            PresetSelectorAdapter.ViewHolder viewHolder;
            if (PresetSelectorView.this.g(i11) || (viewHolder = (PresetSelectorAdapter.ViewHolder) recyclerView.findViewHolderForAdapterPosition(i11)) == null) {
                return;
            }
            viewHolder.o(view);
            if (PresetSelectorView.this.f13535c != null) {
                PresetSelectorView.this.f13535c.W9(recyclerView, i11, view);
            }
        }
    }

    public PresetSelectorView(Context context) {
        super(context);
        this.f13536d = new a();
        this.f13537e = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(int i11) {
        try {
            return PresetSelectorItemViewModel.Type.EMPTY.equals(getItems().get(i11).f());
        } catch (IndexOutOfBoundsException e11) {
            r.b(f13532f, Log.getStackTraceString(e11));
            return false;
        }
    }

    public void e(int i11, @Nullable a.d dVar) {
        this.f13535c = dVar;
        if (this.f13533a == null) {
            PresetSelectorAdapter presetSelectorAdapter = new PresetSelectorAdapter(getContext(), new ArrayList(), i11);
            this.f13533a = presetSelectorAdapter;
            presetSelectorAdapter.u(this.f13536d);
        }
        this.f13534b.setAdapter(this.f13533a);
        if (dVar != null) {
            en.a.f(this.f13534b).g(this.f13537e);
        }
        this.f13534b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f13534b.addItemDecoration(new DividerItemDecoration(getContext(), 1, h.list_divider_with_margin_20, true));
    }

    public void f(@Nullable a.d dVar) {
        e(j.view_light_preset_selector_item, dVar);
    }

    @NonNull
    public List<PresetSelectorItemViewModel> getItems() {
        PresetSelectorAdapter presetSelectorAdapter = this.f13533a;
        return (presetSelectorAdapter == null || presetSelectorAdapter.p() == null) ? Collections.emptyList() : this.f13533a.p();
    }

    @Nullable
    public PresetSelectorItemViewModel getSelectedItem() {
        PresetSelectorAdapter presetSelectorAdapter = this.f13533a;
        if (presetSelectorAdapter != null) {
            return presetSelectorAdapter.q();
        }
        return null;
    }

    public void h(List<PresetSelectorItemViewModel> list) {
        PresetSelectorAdapter presetSelectorAdapter = this.f13533a;
        if (presetSelectorAdapter != null) {
            presetSelectorAdapter.w(list);
            this.f13533a.notifyDataSetChanged();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13534b = (RecyclerView) findViewById(i.contentView);
    }

    public PresetSelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13536d = new a();
        this.f13537e = new b();
    }

    public PresetSelectorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13536d = new a();
        this.f13537e = new b();
    }
}
