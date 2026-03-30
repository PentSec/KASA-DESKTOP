package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.videoclassificationpicker.listpicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import x9.a;

/* JADX INFO: compiled from: VideoClassificationPickerListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0019\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/videoclassificationpicker/listpicker/VideoClassificationPickerListAdapter;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lx9/a;", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/videoclassificationpicker/listpicker/VideoClassificationPickerListAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "Landroid/content/Context;", "g", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", "i", "Z", "isSingleSelectionMode", "()Z", "<init>", "(Landroid/content/Context;Z)V", "ViewHolder", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VideoClassificationPickerListAdapter extends AbstractPickerListAdapter<a, ViewHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean isSingleSelectionMode;

    /* JADX INFO: compiled from: VideoClassificationPickerListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/videoclassificationpicker/listpicker/VideoClassificationPickerListAdapter$ViewHolder;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerViewHolder;", "Lx9/a;", "viewModelList", "Lpf0/j;", "n", "Landroid/view/View;", "itemView", "Lwn/a;", "multiSelector", "<init>", "(Landroid/view/View;Lwn/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends AbstractPickerViewHolder<a> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView, wn.a multiSelector) {
            super(itemView, multiSelector);
            j.h(itemView, "itemView");
            j.h(multiSelector, "multiSelector");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
        @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void g(x9.a r4) {
            /*
                r3 = this;
                super.g(r4)
                android.view.View r0 = r3.itemView
                int r1 = u7.i.image_row_start
                android.view.View r0 = r0.findViewById(r1)
                java.lang.String r1 = "itemView.findViewById(R.id.image_row_start)"
                kotlin.jvm.internal.j.g(r0, r1)
                de.hdodenhof.circleimageview.CircleImageView r0 = (de.hdodenhof.circleimageview.CircleImageView) r0
                r1 = 8
                r0.setVisibility(r1)
                android.view.View r0 = r3.itemView
                int r1 = u7.i.checkable
                android.view.View r0 = r0.findViewById(r1)
                java.lang.String r1 = "itemView.findViewById(R.id.checkable)"
                kotlin.jvm.internal.j.g(r0, r1)
                com.tplink.hellotp.ui.CheckableImageView r0 = (com.tplink.hellotp.ui.CheckableImageView) r0
                r1 = 0
                if (r4 == 0) goto L31
                boolean r4 = r4.j()
                r2 = 1
                if (r4 != r2) goto L31
                goto L32
            L31:
                r2 = r1
            L32:
                if (r2 == 0) goto L37
                int r4 = u7.h.selector_check_box_teal
                goto L39
            L37:
                int r4 = u7.h.ic_view_more_lock
            L39:
                r0.setImageResource(r4)
                r0.setVisibility(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.videoclassificationpicker.listpicker.VideoClassificationPickerListAdapter.ViewHolder.g(x9.a):void");
        }
    }

    public VideoClassificationPickerListAdapter(Context context, boolean z11) {
        super(context, z11);
        this.context = context;
        this.isSingleSelectionMode = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.layout_common_picker_item, parent, false);
        j.g(itemView, "itemView");
        wn.a multiSelector = this.f22663b;
        j.g(multiSelector, "multiSelector");
        return new ViewHolder(itemView, multiSelector);
    }
}
