package com.tplink.iot.robot.setting.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.databinding.ItemRobotScheduleBinding;
import com.tplink.iot.robot.setting.adapter.RobotScheduleAdapter;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: RobotScheduleAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000e\b\u0016\u0018\u0000 /2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001c0B-\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010#\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b-\u0010.J\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u001c\u0010\u000e\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u001c\u0010\u0010\u001a\u00020\u00062\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u001c\u0010\u0012\u001a\u00020\u00062\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u001c\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\fH\u0016J\u001c\u0010\u0019\u001a\u00020\u00062\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R$\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotScheduleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/setting/adapter/RobotScheduleAdapter$ViewHolder;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "schedules", "Lpf0/j;", "z", "", "isSupportMap", "t", "Lkotlin/Function1;", "", "onItemClickListener", "w", "onItemRemoveListener", "y", "onItemEnableListener", "x", "Landroid/view/ViewGroup;", "parent", "viewType", "v", "holder", "position", "u", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "b", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "viewModel", "", "c", "Ljava/util/List;", "d", "Lyf0/l;", "e", "f", "g", "Z", "scheduleList", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;)V", "i", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class RobotScheduleAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final RobotScheduleViewModel viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<ScheduleRule> schedules;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, j> onItemClickListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, j> onItemRemoveListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, j> onItemEnableListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMap;

    /* JADX INFO: compiled from: RobotScheduleAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotScheduleAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnLongClickListener;", "", "position", "Lpf0/j;", "l", "Landroid/view/View;", "view", "onClick", "", "onLongClick", "Lcom/tplink/iot/databinding/ItemRobotScheduleBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotScheduleBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemRobotScheduleBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/setting/adapter/RobotScheduleAdapter;Lcom/tplink/iot/databinding/ItemRobotScheduleBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotScheduleBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotScheduleAdapter f47925b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RobotScheduleAdapter robotScheduleAdapter, ItemRobotScheduleBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f47925b = robotScheduleAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(RobotScheduleAdapter this$0, int i11, View view, int i12) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            l lVar = this$0.onItemRemoveListener;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(i11));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0198  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x019c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void l(int r11) {
            /*
                Method dump skipped, instruction units count: 461
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.adapter.RobotScheduleAdapter.ViewHolder.l(int):void");
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l lVar;
            int absoluteAdapterPosition = getAbsoluteAdapterPosition();
            Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
            int id2 = this.binding.f36679c.getId();
            if (numValueOf != null && numValueOf.intValue() == id2) {
                l lVar2 = this.f47925b.onItemEnableListener;
                if (lVar2 != null) {
                    lVar2.invoke(Integer.valueOf(absoluteAdapterPosition));
                    return;
                }
                return;
            }
            int id3 = this.binding.getRoot().getId();
            if (numValueOf == null || numValueOf.intValue() != id3 || (lVar = this.f47925b.onItemClickListener) == null) {
                return;
            }
            lVar.invoke(Integer.valueOf(absoluteAdapterPosition));
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            final int absoluteAdapterPosition = getAbsoluteAdapterPosition();
            if (!kotlin.jvm.internal.j.c(view, this.binding.getRoot())) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            String string = this.f47925b.context.getString(R.string.common_delete);
            kotlin.jvm.internal.j.g(string, "context.getString(R.string.common_delete)");
            Locale ROOT = Locale.ROOT;
            kotlin.jvm.internal.j.g(ROOT, "ROOT");
            String upperCase = string.toUpperCase(ROOT);
            kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
            arrayList.add(upperCase);
            c1 c1Var = new c1((Activity) this.f47925b.context, arrayList);
            c1Var.setAnimationStyle(R.style.popupAnimLeft);
            c1Var.h(ContextCompat.getColor(this.f47925b.context, R.color.color_FF2954));
            final RobotScheduleAdapter robotScheduleAdapter = this.f47925b;
            c1Var.g(new c1.d() { // from class: ju.e
                @Override // com.tplink.iot.Utils.c1.d
                public final void a(View view2, int i11) {
                    RobotScheduleAdapter.ViewHolder.m(robotScheduleAdapter, absoluteAdapterPosition, view2, i11);
                }
            });
            c1Var.j(view);
            return true;
        }
    }

    public /* synthetic */ RobotScheduleAdapter(Context context, List list, RobotScheduleViewModel robotScheduleViewModel, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : robotScheduleViewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.schedules.size();
    }

    public final void t(boolean z11) {
        this.isSupportMap = z11;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.l(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemRobotScheduleBinding binding = (ItemRobotScheduleBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_robot_schedule, parent, false);
        kotlin.jvm.internal.j.g(binding, "binding");
        return new ViewHolder(this, binding);
    }

    public final void w(l<? super Integer, j> lVar) {
        this.onItemClickListener = lVar;
    }

    public final void x(l<? super Integer, j> lVar) {
        this.onItemEnableListener = lVar;
    }

    public final void y(l<? super Integer, j> lVar) {
        this.onItemRemoveListener = lVar;
    }

    public final void z(List<ScheduleRule> list) {
        if (list != null) {
            this.schedules.clear();
            this.schedules.addAll(list);
            notifyDataSetChanged();
        }
    }

    public RobotScheduleAdapter(Context context, List<ScheduleRule> list, RobotScheduleViewModel robotScheduleViewModel) {
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.viewModel = robotScheduleViewModel;
        ArrayList arrayList = new ArrayList();
        this.schedules = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }
}
