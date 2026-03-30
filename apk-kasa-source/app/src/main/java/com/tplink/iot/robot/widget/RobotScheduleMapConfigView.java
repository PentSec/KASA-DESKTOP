package com.tplink.iot.robot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.LayoutRobotScheduleMapConfigBinding;
import com.tplink.iot.robot.widget.RobotMapShortcutListView;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: RobotScheduleMapConfigView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\u000f\u001a\u00020\u00022\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006*"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotScheduleMapConfigView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpf0/j;", "B", "Lcu/e;", "mapInfo", ExifInterface.LONGITUDE_EAST, "", "deviceIdMd5", "setDeviceIdMd5", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "cleanType", "setRobotCleanMode", "", "mapShortcutList", "setRobotMapShortCuts", "mapId", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "Lcom/tplink/iot/databinding/LayoutRobotScheduleMapConfigBinding;", "a", "Lcom/tplink/iot/databinding/LayoutRobotScheduleMapConfigBinding;", "binding", "b", "Ljava/lang/String;", "Landroid/view/ViewGroup;", "c", "Landroid/view/ViewGroup;", "mMapViewContainer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotScheduleMapConfigView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutRobotScheduleMapConfigBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMd5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ViewGroup mMapViewContainer;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f49106d;

    /* JADX INFO: compiled from: RobotScheduleMapConfigView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/robot/widget/RobotScheduleMapConfigView$b", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", "", "mapId", "Lpf0/j;", "Ff", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotMapShortcutListView.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<cu.e> f49107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotScheduleMapConfigView f49108b;

        b(List<cu.e> list, RobotScheduleMapConfigView robotScheduleMapConfigView) {
            this.f49107a = list;
            this.f49108b = robotScheduleMapConfigView;
        }

        @Override // com.tplink.iot.robot.widget.RobotMapShortcutListView.c
        public void Ff(String mapId) {
            Object next;
            kotlin.jvm.internal.j.h(mapId, "mapId");
            Iterator<T> it = this.f49107a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.j.c(((cu.e) next).getMapId(), mapId)) {
                        break;
                    }
                }
            }
            cu.e eVar = (cu.e) next;
            if (eVar != null) {
                this.f49108b.E(eVar);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotScheduleMapConfigView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void B() {
        this.mMapViewContainer = this.binding.f37988a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(cu.e eVar) {
        this.binding.f37992e.setText(eVar.getMapName());
        A(eVar.getMapId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(RobotScheduleMapConfigView this$0, List mapList, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(mapList, "$mapList");
        RobotMapSelectorBottomFragment robotMapSelectorBottomFragmentA = RobotMapSelectorBottomFragment.INSTANCE.a(this$0.deviceIdMd5);
        Context context = this$0.getContext();
        kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "context as FragmentActiv…y).supportFragmentManager");
        robotMapSelectorBottomFragmentA.jd(supportFragmentManager, mapList, new b(mapList, this$0));
    }

    public final void A(String mapId) {
        kotlin.jvm.internal.j.h(mapId, "mapId");
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            ra0.b.h(this.deviceIdMd5, viewGroup, mapId, false, null).C();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (ev2 == null || ev2.getAction() != 0) {
            return super.onInterceptTouchEvent(ev2);
        }
        return false;
    }

    public final void setDeviceIdMd5(String deviceIdMd5) {
        kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
        this.deviceIdMd5 = deviceIdMd5;
    }

    public final void setRobotCleanMode(RobotCleanModeType cleanType) {
        kotlin.jvm.internal.j.h(cleanType, "cleanType");
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup != null) {
            com.tplink.iot.robot.utils.b bVar = com.tplink.iot.robot.utils.b.f48895a;
            ra0.b.M(this.deviceIdMd5, viewGroup, bVar.b(cleanType));
            ra0.b.N(this.deviceIdMd5, viewGroup, bVar.f(cleanType));
        }
    }

    public final void setRobotMapShortCuts(final List<cu.e> list) {
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                E((cu.e) CollectionsKt___CollectionsKt.L(list));
                this.binding.f37991d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.b0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RobotScheduleMapConfigView.G(this.f49140a, list, view);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotScheduleMapConfigView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotScheduleMapConfigView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f49106d = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_robot_schedule_map_config, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(\n        LayoutI…\n        this, true\n    )");
        this.binding = (LayoutRobotScheduleMapConfigBinding) viewDataBindingInflate;
        this.deviceIdMd5 = "";
        B();
    }

    public /* synthetic */ RobotScheduleMapConfigView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
