package com.tplink.iot.adapter.camera;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QuickRespListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QuickRespViewModel f23706b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final QuickRespItem f23708d = new QuickRespItem();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23709e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23710f = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<QuickRespItem> f23707c = new ArrayList<>();

    public static class AddViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f23711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f23712b;

        public AddViewHolder(@NonNull View view) {
            super(view);
            this.f23711a = (ImageView) view.findViewById(R.id.iv_add_sound);
            this.f23712b = (TextView) view.findViewById(R.id.tv_add_sound);
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f23713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImageView f23714b;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.f23713a = (TextView) view.findViewById(R.id.tv_response_content);
            this.f23714b = (ImageView) view.findViewById(R.id.iv_edit_sound);
        }
    }

    class a implements f0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23715a;

        a(int i11) {
            this.f23715a = i11;
        }

        @Override // com.tplink.libbaseui.base.utils.f0.h
        public void a() {
            QuickRespListAdapter.this.f23706b.O0(this.f23715a);
        }

        @Override // com.tplink.libbaseui.base.utils.f0.h
        public void b() {
            QuickRespListAdapter.this.I(this.f23715a);
        }
    }

    public QuickRespListAdapter(Context context, QuickRespViewModel quickRespViewModel) {
        this.f23705a = context;
        this.f23706b = quickRespViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A(ViewHolder viewHolder, int i11, View view) {
        J(viewHolder.itemView, i11);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(View view) {
        if (this.f23710f) {
            this.f23706b.T0();
        } else {
            this.f23706b.P0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(int i11, View view) {
        u(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(int i11, View view, int i12) {
        I(i11);
    }

    private void H(int i11) {
        f0.s(this.f23705a, R.string.quick_response_record_again, true, true, new a(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(final int i11) {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this.f23705a);
        final TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.j(this.f23705a.getResources().getString(R.string.quick_response_delete)).l(R.string.common_cancel, R.color.common_text_blue_selector, new TPMaterialDialogV2.d() { // from class: ep.l
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                tPMaterialDialogV2Create.dismiss();
            }
        }).o(R.string.common_delete, R.color.common_text_red_selector, new TPMaterialDialogV2.d() { // from class: ep.m
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f75324a.D(i11, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        tPMaterialDialogV2Create.show();
    }

    private void J(View view, final int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f23705a.getString(R.string.common_delete).toUpperCase());
        c1 c1Var = new c1((Activity) this.f23705a, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f23705a.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: ep.n
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i12) {
                this.f75326a.E(i11, view2, i12);
            }
        });
        c1Var.j(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(int i11, View view) {
        H(i11);
    }

    public void F(List<QuickRespItem> list) {
        this.f23707c.clear();
        this.f23707c.addAll(list);
        if (!this.f23709e) {
            this.f23707c.add(this.f23708d);
        }
        notifyDataSetChanged();
    }

    public void G(boolean z11) {
        this.f23710f = z11;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23707c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f23707c.get(i11).equals(this.f23708d) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        if (!(viewHolder instanceof ViewHolder)) {
            AddViewHolder addViewHolder = (AddViewHolder) viewHolder;
            addViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f75322a.B(view);
                }
            });
            if (this.f23710f) {
                addViewHolder.f23712b.setTextColor(this.f23705a.getResources().getColor(R.color.text_grey));
                addViewHolder.f23711a.setBackgroundResource(2131233098);
                return;
            } else {
                addViewHolder.f23712b.setTextColor(this.f23705a.getResources().getColor(R.color.text_blue));
                addViewHolder.f23711a.setBackgroundResource(2131233094);
                return;
            }
        }
        final ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        QuickRespItem quickRespItem = this.f23707c.get(i11);
        viewHolder2.f23713a.setText(quickRespItem.getName());
        if (this.f23709e) {
            viewHolder2.f23714b.setBackgroundResource(2131232575);
            viewHolder2.f23714b.setVisibility(0);
            viewHolder2.f23714b.setClickable(false);
            viewHolder2.itemView.setLongClickable(false);
            return;
        }
        if ("1".equals(quickRespItem.isReadOnly())) {
            viewHolder2.f23714b.setVisibility(4);
            viewHolder2.f23714b.setClickable(false);
            viewHolder2.itemView.setLongClickable(false);
        }
        if ("0".equals(quickRespItem.isReadOnly())) {
            viewHolder2.f23714b.setBackgroundResource(2131232597);
            viewHolder2.f23714b.setOnClickListener(new View.OnClickListener() { // from class: ep.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f75317a.z(i11, view);
                }
            });
            viewHolder2.f23714b.setVisibility(0);
            viewHolder2.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: ep.j
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.f75319a.A(viewHolder2, i11, view);
                }
            });
            viewHolder2.itemView.setLongClickable(true);
            viewHolder2.f23714b.setClickable(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_custom_response, viewGroup, false)) : new AddViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_add_quick_response, viewGroup, false));
    }

    public void u(int i11) {
        this.f23706b.Y(Collections.singletonList(this.f23707c.get(i11).getId()));
    }

    public void v() {
        this.f23709e = true;
        if (this.f23707c.remove(this.f23708d)) {
            notifyItemRemoved(this.f23707c.size() - 1);
        }
        notifyDataSetChanged();
    }

    public void w(int i11, int i12) {
        String index = this.f23707c.get(i11).getIndex();
        String index2 = this.f23707c.get(i12).getIndex();
        QuickRespItem quickRespItem = this.f23707c.get(i11);
        QuickRespItem quickRespItem2 = this.f23707c.get(i12);
        quickRespItem.setIndex(index2);
        quickRespItem2.setIndex(index);
        this.f23707c.set(i11, quickRespItem2);
        this.f23707c.set(i12, quickRespItem);
        notifyItemMoved(i11, i12);
    }

    public void x() {
        this.f23709e = false;
        if (!this.f23707c.contains(this.f23708d)) {
            this.f23707c.add(this.f23708d);
        }
        notifyDataSetChanged();
    }

    public ArrayList<QuickRespItem> y() {
        return this.f23707c;
    }
}
