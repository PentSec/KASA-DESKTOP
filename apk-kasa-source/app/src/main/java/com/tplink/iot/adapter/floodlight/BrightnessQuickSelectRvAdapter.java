package com.tplink.iot.adapter.floodlight;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.floodlight.BrightnessQuickSelectRvAdapter;
import com.tplink.kasa_android.R;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import pf0.j;
import yf0.q;

/* JADX INFO: compiled from: BrightnessQuickSelectRvAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0013\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b%\u0010&J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J&\u0010\u0014\u001a\u00020\n2\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\u0010R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R0\u0010$\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/iot/adapter/floodlight/BrightnessQuickSelectRvAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/floodlight/QuickSelectItemViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "n", "getItemCount", "maxBrightNess", "brightNess", "q", "Lkotlin/Function3;", "", "", "action", "r", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "b", "I", "mCurSelected", "", "c", "[D", "mQuickProportions", "d", "Lyf0/q;", "mOnItemSelectListener", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BrightnessQuickSelectRvAdapter extends RecyclerView.Adapter<QuickSelectItemViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mCurSelected;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final double[] mQuickProportions;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private q<? super Double, ? super Integer, ? super Boolean, j> mOnItemSelectListener;

    public BrightnessQuickSelectRvAdapter(Context mContext) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        this.mContext = mContext;
        this.mCurSelected = -1;
        this.mQuickProportions = new double[]{0.05d, 0.25d, 0.5d, 0.75d, 1.0d};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(BrightnessQuickSelectRvAdapter this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        q<? super Double, ? super Integer, ? super Boolean, j> qVar = this$0.mOnItemSelectListener;
        if (qVar != null) {
            qVar.invoke(Double.valueOf(this$0.mQuickProportions[i11]), Integer.valueOf(i11), Boolean.TRUE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mQuickProportions.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(QuickSelectItemViewHolder holder, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        TextView titleView = holder.getTitleView();
        p pVar = p.f81172a;
        String str = String.format(Locale.getDefault(), "%d%%", Arrays.copyOf(new Object[]{Integer.valueOf((int) (this.mQuickProportions[i11] * ((double) 100)))}, 1));
        kotlin.jvm.internal.j.g(str, "format(locale, format, *args)");
        titleView.setText(str);
        if (i11 == this.mCurSelected) {
            holder.getTitleView().setTextColor(this.mContext.getResources().getColor(R.color.common_iot_orange));
        } else {
            holder.getTitleView().setTextColor(this.mContext.getResources().getColor(R.color.color_BDB39F));
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: kp.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrightnessQuickSelectRvAdapter.o(this.f81593a, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public QuickSelectItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_brightness_quick_sel_rv, parent, false);
        kotlin.jvm.internal.j.g(viewInflate, "from(mContext).inflate(R…ick_sel_rv, parent,false)");
        return new QuickSelectItemViewHolder(viewInflate);
    }

    public final void q(int i11, int i12) {
        double[] dArr = this.mQuickProportions;
        int length = dArr.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                i13 = -1;
                break;
            } else {
                if (dArr[i13] == ((double) i12) / ((double) i11)) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.mCurSelected = i13;
        notifyDataSetChanged();
    }

    public final void r(q<? super Double, ? super Integer, ? super Boolean, j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        this.mOnItemSelectListener = action;
    }
}
