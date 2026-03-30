package com.tplink.iot.robot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.robot.detail.adapter.RobotMapShortcutAdapter;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMapShortcutListView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0002\t\u0011B'\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0016\u0010\t\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapShortcutListView;", "Landroid/widget/FrameLayout;", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "setRobotMapSelectorListener", "", "Lcu/e;", "mapShortcutList", "b", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter;", "mMapShortcutAdapter", "c", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", "mMapSelectorListener", "", "d", "I", "mShortcutItemMargin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapShortcutListView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView mRecyclerView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RobotMapShortcutAdapter mMapShortcutAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private c mMapSelectorListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mShortcutItemMargin;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f49060e;

    /* JADX INFO: compiled from: RobotMapShortcutListView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/robot/widget/RobotMapShortcutListView$a", "Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter$a;", "", "mapId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements RobotMapShortcutAdapter.a {
        a() {
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotMapShortcutAdapter.a
        public void a(String mapId) {
            kotlin.jvm.internal.j.h(mapId, "mapId");
            c cVar = RobotMapShortcutListView.this.mMapSelectorListener;
            if (cVar != null) {
                cVar.Ff(mapId);
            }
        }
    }

    /* JADX INFO: compiled from: RobotMapShortcutListView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", "", "", "mapId", "Lpf0/j;", "Ff", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void Ff(String str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotMapShortcutListView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void b(List<cu.e> list) {
        RobotMapShortcutAdapter robotMapShortcutAdapter;
        if (list == null || (robotMapShortcutAdapter = this.mMapShortcutAdapter) == null) {
            return;
        }
        int iR = robotMapShortcutAdapter.r(list);
        RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(iR, this.mShortcutItemMargin);
        }
    }

    public final void setRobotMapSelectorListener(c cVar) {
        this.mMapSelectorListener = cVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotMapShortcutListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotMapShortcutListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f49060e = new LinkedHashMap();
        int iR = va0.a.r(20, context);
        this.mShortcutItemMargin = iR;
        LayoutInflater.from(context).inflate(R.layout.layout_robot_map_shortcut_lsit, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.recycler_view_robot_manager_panel_list);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.addItemDecoration(new RobotMapShortcutAdapter.RobotMapShortcutItemDecoration(iR));
        RobotMapShortcutAdapter robotMapShortcutAdapter = new RobotMapShortcutAdapter(context);
        this.mMapShortcutAdapter = robotMapShortcutAdapter;
        robotMapShortcutAdapter.t(new a());
        recyclerView.setAdapter(robotMapShortcutAdapter);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById<RecyclerVie…)\n            }\n        }");
        this.mRecyclerView = recyclerView;
    }

    public /* synthetic */ RobotMapShortcutListView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
