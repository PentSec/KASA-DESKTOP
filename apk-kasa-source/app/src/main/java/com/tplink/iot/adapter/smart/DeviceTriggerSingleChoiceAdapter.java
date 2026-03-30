package com.tplink.iot.adapter.smart;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkViewHolder;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.kasa_android.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceTriggerSingleChoiceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0016\u0010\u000f\u001a\u00020\f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0007J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkAdapter;", "Lcom/tplink/iot/model/smart/a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;", "w", "holder", "data", "position", "Lpf0/j;", "z", "", "C", "", "id", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "g", "Z", "getHideLastDividerLine", "()Z", "B", "(Z)V", "hideLastDividerLine", "Landroid/content/Context;", "context", "itemList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceTriggerSingleChoiceAdapter extends SingleCheckMarkAdapter<DeviceTriggerSingleChoiceBean> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean hideLastDividerLine;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceTriggerSingleChoiceAdapter(Context context, List<DeviceTriggerSingleChoiceBean> itemList) {
        super(context, itemList, 0);
        j.h(context, "context");
        j.h(itemList, "itemList");
    }

    public final void A(String id2, Object obj) {
        j.h(id2, "id");
        Iterator<DeviceTriggerSingleChoiceBean> it = q().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            DeviceTriggerSingleChoiceBean next = it.next();
            if (j.c(next.getTriggerId(), id2) && j.c(next.getData(), obj)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1) {
            y(i11);
        }
    }

    public final void B(boolean z11) {
        this.hideLastDividerLine = z11;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void C(List<DeviceTriggerSingleChoiceBean> data) {
        j.h(data, "data");
        q().clear();
        q().addAll(data);
        notifyDataSetChanged();
    }

    @Override // com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w */
    public SingleCheckMarkViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = getMInflater().inflate(R.layout.item_single_check_mark_with_subtitle, parent, false);
        j.g(viewInflate, "mInflater.inflate(R.layo…_subtitle, parent, false)");
        return new SingleCheckMarkViewHolder(viewInflate);
    }

    @Override // com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void n(SingleCheckMarkViewHolder holder, DeviceTriggerSingleChoiceBean data, int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        holder.getTitleView().setText(data.getTriggerText());
        TextView textView = (TextView) holder.getView(R.id.tv_subtitle);
        if (textView != null) {
            String subTitle = data.getSubTitle();
            textView.setVisibility((subTitle == null || subTitle.length() == 0) ^ true ? 0 : 8);
            String subTitle2 = data.getSubTitle();
            if (subTitle2 == null) {
                subTitle2 = "";
            }
            textView.setText(subTitle2);
        }
        holder.itemView.setEnabled(data.getEnabled());
        holder.itemView.setAlpha(data.getEnabled() ? 1.0f : 0.5f);
        if (this.hideLastDividerLine) {
            View view = holder.getView(R.id.divider_line);
            if (view == null) {
                return;
            }
            view.setVisibility(i11 == getItemCount() - 1 ? 4 : 0);
            return;
        }
        View view2 = holder.getView(R.id.divider_line);
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }
}
