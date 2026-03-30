package com.tplink.iot.robot.tab.adapter;

import a30.d;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.LayoutRobotCustomTaskBinding;
import com.tplink.iot.databinding.LayoutRobotEditBinding;
import com.tplink.iot.databinding.LayoutRobotWholeHomeCleanBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import pf0.j;
import yf0.a;
import yf0.p;

/* JADX INFO: compiled from: RobotCustomTaskAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0010\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u001b456B\u0007¢\u0006\u0004\b1\u00102J\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003JZ\u0010\u000f\u001a\u00020\u00062\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016R\u001c\u0010\u001d\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R*\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.¨\u00067"}, d2 = {"Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "list", "Lpf0/j;", "s", "Lkotlin/Function2;", "", "startCustomTaskListener", "Lkotlin/Function0;", "startWholeHomeCleanListener", "addCustomTaskListener", "editCustomTaskListener", "t", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "getItemCount", "getItemViewType", "", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "addPresetText", "b", "wholeHomeCleanTask", "c", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "addPresetTask", "d", "I", "editTask", "", "", "e", "Ljava/util/List;", "customCleanRuleInfoList", "f", "Lyf0/p;", "g", "Lyf0/a;", "i", "k", "<init>", "()V", "o", "CustomTaskViewHolder", "EditViewHolder", "WholeHomeCleanViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomTaskAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String addPresetText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String wholeHomeCleanTask;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CustomCleanRuleInfo addPresetTask;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int editTask;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<Object> customCleanRuleInfoList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private p<? super Integer, ? super Integer, j> startCustomTaskListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a<j> startWholeHomeCleanListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a<j> addCustomTaskListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private a<j> editCustomTaskListener;

    /* JADX INFO: compiled from: RobotCustomTaskAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter$CustomTaskViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "customCleanRuleInfo", "Lpf0/j;", "k", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/databinding/LayoutRobotCustomTaskBinding;", "a", "Lcom/tplink/iot/databinding/LayoutRobotCustomTaskBinding;", "getBinding", "()Lcom/tplink/iot/databinding/LayoutRobotCustomTaskBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter;Lcom/tplink/iot/databinding/LayoutRobotCustomTaskBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class CustomTaskViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutRobotCustomTaskBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCustomTaskAdapter f48754b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomTaskViewHolder(RobotCustomTaskAdapter robotCustomTaskAdapter, LayoutRobotCustomTaskBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f48754b = robotCustomTaskAdapter;
            this.binding = binding;
        }

        public final void k(CustomCleanRuleInfo customCleanRuleInfo) {
            kotlin.jvm.internal.j.h(customCleanRuleInfo, "customCleanRuleInfo");
            ViewGroup.LayoutParams layoutParams = this.binding.f37888c.getLayoutParams();
            kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (customCleanRuleInfo.getId() == -1 && kotlin.jvm.internal.j.c(customCleanRuleInfo.getMode(), this.f48754b.addPresetText)) {
                this.binding.f37886a.setImageResource(2131231807);
                this.binding.f37888c.setText(customCleanRuleInfo.getMode());
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = d.a(BR.playbackViewModel, this.binding.getRoot().getContext());
            } else {
                this.binding.f37886a.setImageResource(R.drawable.ic_robot_cleaning);
                this.binding.f37888c.setText(customCleanRuleInfo.getRuleName());
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            }
            this.binding.f37888c.setLayoutParams(layoutParams2);
            this.binding.d(this);
            this.binding.f37887b.setOnClickListener(this);
            this.binding.executePendingBindings();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int absoluteAdapterPosition = getAbsoluteAdapterPosition();
            Object obj = this.f48754b.customCleanRuleInfoList.get(absoluteAdapterPosition);
            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo");
            CustomCleanRuleInfo customCleanRuleInfo = (CustomCleanRuleInfo) obj;
            Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
            if (numValueOf != null && numValueOf.intValue() == R.id.layout_custom_task) {
                if (absoluteAdapterPosition == this.f48754b.customCleanRuleInfoList.size() - 1) {
                    a aVar = this.f48754b.addCustomTaskListener;
                    if (aVar != null) {
                        aVar.invoke();
                        return;
                    }
                    return;
                }
                Integer mapId = customCleanRuleInfo.getMapId();
                if (mapId != null) {
                    RobotCustomTaskAdapter robotCustomTaskAdapter = this.f48754b;
                    int iIntValue = mapId.intValue();
                    p pVar = robotCustomTaskAdapter.startCustomTaskListener;
                    if (pVar != null) {
                        pVar.mo6invoke(Integer.valueOf(customCleanRuleInfo.getId()), Integer.valueOf(iIntValue));
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: RobotCustomTaskAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter$EditViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "k", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/databinding/LayoutRobotEditBinding;", "a", "Lcom/tplink/iot/databinding/LayoutRobotEditBinding;", "getBinding", "()Lcom/tplink/iot/databinding/LayoutRobotEditBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter;Lcom/tplink/iot/databinding/LayoutRobotEditBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class EditViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutRobotEditBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCustomTaskAdapter f48756b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditViewHolder(RobotCustomTaskAdapter robotCustomTaskAdapter, LayoutRobotEditBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f48756b = robotCustomTaskAdapter;
            this.binding = binding;
        }

        public final void k() {
            this.binding.d(this);
            this.binding.executePendingBindings();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = this.f48756b.editCustomTaskListener;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: RobotCustomTaskAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter$WholeHomeCleanViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "k", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/databinding/LayoutRobotWholeHomeCleanBinding;", "a", "Lcom/tplink/iot/databinding/LayoutRobotWholeHomeCleanBinding;", "getBinding", "()Lcom/tplink/iot/databinding/LayoutRobotWholeHomeCleanBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/tab/adapter/RobotCustomTaskAdapter;Lcom/tplink/iot/databinding/LayoutRobotWholeHomeCleanBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class WholeHomeCleanViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutRobotWholeHomeCleanBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCustomTaskAdapter f48758b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WholeHomeCleanViewHolder(RobotCustomTaskAdapter robotCustomTaskAdapter, LayoutRobotWholeHomeCleanBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f48758b = robotCustomTaskAdapter;
            this.binding = binding;
        }

        public final void k() {
            this.binding.f38012b.setOnClickListener(this);
            this.binding.d(this);
            this.binding.executePendingBindings();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar;
            int absoluteAdapterPosition = getAbsoluteAdapterPosition();
            Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
            if (numValueOf != null && numValueOf.intValue() == R.id.layout_whole_home_clean && absoluteAdapterPosition == 0 && (aVar = this.f48758b.startWholeHomeCleanListener) != null) {
                aVar.invoke();
            }
        }
    }

    public RobotCustomTaskAdapter() {
        String strB = q.b(R.string.robot_add_custom_clean_title);
        this.addPresetText = strB;
        String wholeHomeCleanTask = q.b(R.string.robot_clean_everywhere);
        this.wholeHomeCleanTask = wholeHomeCleanTask;
        CustomCleanRuleInfo customCleanRuleInfo = new CustomCleanRuleInfo(-1, null, strB, null);
        this.addPresetTask = customCleanRuleInfo;
        this.editTask = -1;
        ArrayList arrayList = new ArrayList();
        this.customCleanRuleInfoList = arrayList;
        kotlin.jvm.internal.j.g(wholeHomeCleanTask, "wholeHomeCleanTask");
        arrayList.add(wholeHomeCleanTask);
        arrayList.add(customCleanRuleInfo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.customCleanRuleInfoList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.customCleanRuleInfoList.get(position) instanceof String) {
            return 0;
        }
        return this.customCleanRuleInfoList.get(position) instanceof CustomCleanRuleInfo ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        if (holder instanceof CustomTaskViewHolder) {
            Object obj = this.customCleanRuleInfoList.get(i11);
            kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo");
            ((CustomTaskViewHolder) holder).k((CustomCleanRuleInfo) obj);
        } else if (holder instanceof WholeHomeCleanViewHolder) {
            ((WholeHomeCleanViewHolder) holder).k();
        } else if (holder instanceof EditViewHolder) {
            ((EditViewHolder) holder).k();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        if (viewType == 0) {
            LayoutRobotWholeHomeCleanBinding binding = (LayoutRobotWholeHomeCleanBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.layout_robot_whole_home_clean, parent, false);
            kotlin.jvm.internal.j.g(binding, "binding");
            return new WholeHomeCleanViewHolder(this, binding);
        }
        if (viewType != 1) {
            LayoutRobotEditBinding binding2 = (LayoutRobotEditBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.layout_robot_edit, parent, false);
            kotlin.jvm.internal.j.g(binding2, "binding");
            return new EditViewHolder(this, binding2);
        }
        LayoutRobotCustomTaskBinding binding3 = (LayoutRobotCustomTaskBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.layout_robot_custom_task, parent, false);
        kotlin.jvm.internal.j.g(binding3, "binding");
        return new CustomTaskViewHolder(this, binding3);
    }

    public final void s(List<CustomCleanRuleInfo> list) {
        this.customCleanRuleInfoList.clear();
        List<Object> list2 = this.customCleanRuleInfoList;
        String wholeHomeCleanTask = this.wholeHomeCleanTask;
        kotlin.jvm.internal.j.g(wholeHomeCleanTask, "wholeHomeCleanTask");
        list2.add(wholeHomeCleanTask);
        List<CustomCleanRuleInfo> list3 = list;
        if (list3 == null || list3.isEmpty()) {
            this.customCleanRuleInfoList.add(this.addPresetTask);
        } else {
            this.customCleanRuleInfoList.addAll(list3);
            this.customCleanRuleInfoList.add(Integer.valueOf(this.editTask));
        }
        notifyDataSetChanged();
    }

    public final void t(p<? super Integer, ? super Integer, j> pVar, a<j> aVar, a<j> aVar2, a<j> aVar3) {
        this.startCustomTaskListener = pVar;
        this.startWholeHomeCleanListener = aVar;
        this.addCustomTaskListener = aVar2;
        this.editCustomTaskListener = aVar3;
    }
}
