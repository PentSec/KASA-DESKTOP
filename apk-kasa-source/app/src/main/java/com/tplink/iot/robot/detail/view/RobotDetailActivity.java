package com.tplink.iot.robot.detail.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.TPLongThreeMaterialDialog;
import com.tplink.iot.databinding.ActivityRobotDetailBinding;
import com.tplink.iot.databinding.LayoutRobotDetailExtendedPanelBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity;
import com.tplink.iot.robot.detail.adapter.RobotCustomCleanShortcutAdapter;
import com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.detail.model.RobotErrorInfo;
import com.tplink.iot.robot.detail.view.RobotDetailActivity$mMapDrawDoneListener$2;
import com.tplink.iot.robot.detail.view.RobotDetailActivity$mMapDrawingListener$2;
import com.tplink.iot.robot.detail.view.RobotDetailActivity$mMapViewEditOperationListener$2;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity;
import com.tplink.iot.robot.setting.view.RobotDoNotDisturbModeActivity;
import com.tplink.iot.robot.setting.view.RobotMaintenanceActivity;
import com.tplink.iot.robot.setting.view.RobotRemoteControlActivity;
import com.tplink.iot.robot.setting.view.RobotSettingsActivity;
import com.tplink.iot.robot.setting.view.report.RobotReportDetailActivity;
import com.tplink.iot.robot.setting.view.report.RobotReportListActivity;
import com.tplink.iot.robot.setting.view.schedule.RobotScheduleListActivity;
import com.tplink.iot.robot.tab.RobotCloudConnectStateActivity;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.robot.widget.RobotAboutMapBottomFragment;
import com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment;
import com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment;
import com.tplink.iot.robot.widget.RobotBeforeYouStartBottomFragment;
import com.tplink.iot.robot.widget.RobotFAQBottomFragment;
import com.tplink.iot.robot.widget.RobotFirstCleanGuidanceBottomFragment;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.RobotMapExceptionBottomFragment;
import com.tplink.iot.robot.widget.RobotMapShortcutListView;
import com.tplink.iot.robot.widget.RobotMopLevelGuidanceBottomFragment;
import com.tplink.iot.widget.actionsheet.BottomActionSheet;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.AtBaseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapDoneState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapPauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CollectDustState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.GotoChargeState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.StandbyState;
import com.tplink.libtprobotmapcommon.enumclass.RobotIconState;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.model.RobotMapViewLayoutParams;
import com.yinglan.scrolllayout.ScrollLayout;
import cu.RobotPromptInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.libpag.PAGView;
import sa0.RobotCleanRoomInfo;

/* JADX INFO: compiled from: RobotDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\t*\u0006Õ\u0001Ú\u0001ß\u0001\u0018\u0000 æ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001xB\t¢\u0006\u0006\bä\u0001\u0010å\u0001J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002J\b\u0010\u0010\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0002J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0018\u001a\u00020\tH\u0002J\b\u0010\u0019\u001a\u00020\tH\u0002J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\tH\u0002J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\b\u0010 \u001a\u00020\tH\u0002J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\"\u001a\u00020\tH\u0002J\b\u0010#\u001a\u00020\tH\u0002J\u0010\u0010$\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010%\u001a\u00020\tH\u0002J\u0010\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0007H\u0002J\b\u0010(\u001a\u00020\tH\u0002J\u0010\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002J\b\u0010,\u001a\u00020\tH\u0002J\b\u0010-\u001a\u00020\tH\u0002J\u0010\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0003J\b\u00101\u001a\u00020\tH\u0002J\u0014\u00104\u001a\u00020\t2\n\b\u0002\u00103\u001a\u0004\u0018\u000102H\u0002J\b\u00105\u001a\u00020\tH\u0002J\b\u00106\u001a\u00020\tH\u0002J\b\u00107\u001a\u00020\tH\u0002J\b\u00108\u001a\u00020\tH\u0002J\b\u00109\u001a\u00020\tH\u0002J\u0010\u0010:\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010;\u001a\u00020\tH\u0002J\b\u0010<\u001a\u00020\tH\u0002J\b\u0010=\u001a\u00020\tH\u0002J\b\u0010>\u001a\u00020\tH\u0002J\b\u0010?\u001a\u00020\tH\u0002J\b\u0010@\u001a\u00020\tH\u0002J\b\u0010A\u001a\u00020\tH\u0002J\b\u0010B\u001a\u00020\tH\u0002J\u0012\u0010E\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010CH\u0002J\b\u0010F\u001a\u00020\tH\u0002J\u0010\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020GH\u0002J\u0016\u0010M\u001a\u00020\t2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0JH\u0002J\b\u0010N\u001a\u00020\tH\u0002J\b\u0010O\u001a\u00020\u0007H\u0002J\b\u0010P\u001a\u00020\tH\u0002J\u0010\u0010Q\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010R\u001a\u00020\u0007H\u0002J\b\u0010S\u001a\u00020\tH\u0002J\b\u0010T\u001a\u00020\u0007H\u0002J\b\u0010U\u001a\u00020\tH\u0002J\b\u0010V\u001a\u00020\u0007H\u0002J\b\u0010W\u001a\u00020\tH\u0002J\u0010\u0010X\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010Y\u001a\u00020\tH\u0002J\b\u0010Z\u001a\u00020\tH\u0002J\b\u0010[\u001a\u00020\tH\u0002J\b\u0010\\\u001a\u00020\tH\u0002J\u0019\u0010^\u001a\u00020\t2\b\u0010]\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b^\u0010_J\b\u0010`\u001a\u00020\tH\u0002J\u0012\u0010c\u001a\u00020\t2\b\u0010b\u001a\u0004\u0018\u00010aH\u0014J\u0012\u0010d\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u000102H\u0014J\"\u0010h\u001a\u00020\t2\u0006\u0010e\u001a\u00020\u00142\u0006\u0010f\u001a\u00020\u00142\b\u0010g\u001a\u0004\u0018\u000102H\u0014J\b\u0010i\u001a\u00020\tH\u0014J\b\u0010j\u001a\u00020\tH\u0014J\b\u0010k\u001a\u00020\tH\u0014J\b\u0010l\u001a\u00020\tH\u0014J\b\u0010m\u001a\u00020\tH\u0014J\u0012\u0010o\u001a\u00020\t2\b\u0010n\u001a\u0004\u0018\u00010.H\u0016J\b\u0010p\u001a\u00020\tH\u0016J\u0010\u0010r\u001a\u00020\t2\u0006\u0010q\u001a\u00020)H\u0016J\b\u0010s\u001a\u00020\tH\u0016J\b\u0010t\u001a\u00020\tH\u0016J\u001e\u0010w\u001a\u00020\t2\u0006\u0010u\u001a\u00020)2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020K0JH\u0016R\u0016\u0010z\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u008c\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0085\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u009c\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0095\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0099\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001a\u0010¬\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010«\u0001R\u0019\u0010¯\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0019\u0010µ\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010®\u0001R\u0019\u0010·\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010®\u0001R\u0019\u0010¹\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010®\u0001R2\u0010½\u0001\u001a\u001b\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010J\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u001c\u0010Á\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010Ã\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010Â\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Â\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Â\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u0095\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010®\u0001R\u0019\u0010Í\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010®\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u008e\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010®\u0001R\u001c\u0010Ô\u0001\u001a\u0005\u0018\u00010Ò\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010Ó\u0001R!\u0010Ù\u0001\u001a\u00030Õ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0001\u0010\u0085\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R!\u0010Þ\u0001\u001a\u00030Ú\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0001\u0010\u0085\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R!\u0010ã\u0001\u001a\u00030ß\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bà\u0001\u0010\u0085\u0001\u001a\u0006\bá\u0001\u0010â\u0001¨\u0006ç\u0001"}, d2 = {"Lcom/tplink/iot/robot/detail/view/RobotDetailActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", "Lcom/tplink/iot/robot/widget/RobotFirstCleanGuidanceBottomFragment$b;", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment$b;", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "", "show", "Lpf0/j;", "Ll", "Fl", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "cleanMode", "kj", "Ak", "Jl", "Kl", "El", "uj", "", FirebaseAnalytics.Param.INDEX, "nj", "(Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "wj", "Ok", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "errorInfo", "ll", "ml", "needShowIntroduce", "Vk", "Zk", "Dl", "Uk", "bl", "Xk", "dl", "pause", "Il", "hl", "", HitTask.PushType.MESSAGE, "Bl", "ql", "sl", "Landroid/view/View;", "view", "tl", "vj", "Landroid/content/Intent;", "intent", "zj", "initView", "Bj", "Fj", "xj", "Ej", "lj", "yj", "rk", "nl", "Dj", "Hl", "jj", "Lk", "Mk", "Landroid/view/ViewGroup;", "container", "Hk", "Gk", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "customRule", "Ik", "", "Lsa0/a;", "cleanRooms", "Pk", "Qk", "sk", "Bk", "Dk", "mj", "zk", "tk", "Ek", "oj", "Ck", "pl", "wk", "Fk", "Nk", "Wk", "needToUpdate", "uk", "(Ljava/lang/Boolean;)V", "Sk", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onNewIntent", "requestCode", "resultCode", "data", "onActivityResult", "onStart", "onRestart", "onResume", "onPause", "onStop", "v", "onClick", "onBackPressed", "mapId", "Ff", "sa", "D8", "ruleName", "cleanRoomList", "fc", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/databinding/ActivityRobotDetailBinding;", "b", "Lcom/tplink/iot/databinding/ActivityRobotDetailBinding;", "mBinding", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "c", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "mCurRobotState", "Lcom/tplink/iot/robot/detail/viewmodel/RobotDetailViewModel;", "d", "Lpf0/f;", "tj", "()Lcom/tplink/iot/robot/detail/viewmodel/RobotDetailViewModel;", "mViewModel", "e", "sj", "()I", "mScrollDownLayoutMinOffset", "f", "I", "mScrollDownLayoutMaxOffset", "Landroid/widget/PopupWindow;", "g", "Landroid/widget/PopupWindow;", "mMorePopupMenu", "i", "Landroid/view/View;", "mMapManagerBtnInPopup", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "mMapManagerBtnTextInPopup", "o", "mRemoteControlBtnInPopup", "p", "mRemoteControlBtnTextInPopup", "Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter;", "q", "Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter;", "mCustomCleanShortcutAdapter", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter;", "r", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter;", "mErrorStatusListAdapter", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView;", "s", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView;", "mMainCleanConfigView", "Ljava/lang/Integer;", "mSelectedCustomCleanRuleId", "w", "Z", "isInAdvancedCleanModeRecord", "Lio/reactivex/disposables/b;", "x", "Lio/reactivex/disposables/b;", "mInitLoadingTimerDisposable", "y", "mShowingInitLoading", "z", "mDrawMapViewDone", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mCurMapRoomFlag", "Lkotlin/Pair;", "B", "Lkotlin/Pair;", "mCleanRoomIdListCache", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment;", "H", "Lcom/tplink/iot/robot/widget/RobotAddCustomCleanBottomFragment;", "mAddCustomCleanFragment", "Landroid/view/ViewGroup;", "mMainMapViewContainer", "L", "mAdvancedCleanOverviewMapViewContainer", "M", "mCustomCleanOverviewMapViewContainer", "P", "mRedPointView", "Q", "showNewFirmwareFound", ExifInterface.LONGITUDE_WEST, "isLoadingDone", "X", "mOpenCustomView", "Y", "mShowBuildMapHint", "Lcom/tplink/iot/robot/widget/RobotAboutMapBottomFragment;", "Lcom/tplink/iot/robot/widget/RobotAboutMapBottomFragment;", "robotAboutMapBottomFragment", "com/tplink/iot/robot/detail/view/RobotDetailActivity$mMapDrawingListener$2$a", "p0", "qj", "()Lcom/tplink/iot/robot/detail/view/RobotDetailActivity$mMapDrawingListener$2$a;", "mMapDrawingListener", "com/tplink/iot/robot/detail/view/RobotDetailActivity$mMapViewEditOperationListener$2$a", "b1", "rj", "()Lcom/tplink/iot/robot/detail/view/RobotDetailActivity$mMapViewEditOperationListener$2$a;", "mMapViewEditOperationListener", "com/tplink/iot/robot/detail/view/RobotDetailActivity$mMapDrawDoneListener$2$a", "i1", "pj", "()Lcom/tplink/iot/robot/detail/view/RobotDetailActivity$mMapDrawDoneListener$2$a;", "mMapDrawDoneListener", "<init>", "()V", "v1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotDetailActivity extends BaseActivity implements View.OnClickListener, RobotMapShortcutListView.c, RobotFirstCleanGuidanceBottomFragment.b, RobotAddCustomCleanBottomFragment.b, RobotMapCleanConfigView.b {

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean mCurMapRoomFlag;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Pair<String, ? extends List<String>> mCleanRoomIdListCache;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private RobotAddCustomCleanBottomFragment mAddCustomCleanFragment;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ViewGroup mMainMapViewContainer;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private ViewGroup mAdvancedCleanOverviewMapViewContainer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private ViewGroup mCustomCleanOverviewMapViewContainer;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private View mRedPointView;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean isLoadingDone;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private boolean mShowBuildMapHint;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private RobotAboutMapBottomFragment robotAboutMapBottomFragment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityRobotDetailBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private RobotState mCurRobotState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mScrollDownLayoutMaxOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private PopupWindow mMorePopupMenu;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private View mMapManagerBtnInPopup;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView mMapManagerBtnTextInPopup;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private View mRemoteControlBtnInPopup;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TextView mRemoteControlBtnTextInPopup;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private RobotCustomCleanShortcutAdapter mCustomCleanShortcutAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private RobotErrorStatusListAdapter mErrorStatusListAdapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private RobotMapCleanConfigView mMainCleanConfigView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Integer mSelectedCustomCleanRuleId;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isInAdvancedCleanModeRecord;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mInitLoadingTimerDisposable;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean mShowingInitLoading;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean mDrawMapViewDone;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public Map<Integer, View> f47020p1 = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<RobotDetailViewModel>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotDetailViewModel invoke() {
            RobotDetailActivity robotDetailActivity = this.this$0;
            RobotDetailActivity robotDetailActivity2 = this.this$0;
            return (RobotDetailViewModel) new ViewModelProvider(robotDetailActivity, new RobotViewModelFactory(robotDetailActivity2, robotDetailActivity2.mDeviceIdMD5)).get(RobotDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mScrollDownLayoutMinOffset = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$mScrollDownLayoutMinOffset$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Integer invoke() {
            return Integer.valueOf(va0.a.r(70, this.this$0) + com.tplink.iot.view.quicksetup.base.j.E(this.this$0));
        }
    });

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private boolean showNewFirmwareFound = true;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private int mOpenCustomView = -1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapDrawingListener = kotlin.b.b(new yf0.a<RobotDetailActivity$mMapDrawingListener$2.a>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$mMapDrawingListener$2

        /* JADX INFO: compiled from: RobotDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$mMapDrawingListener$2$a", "Lua0/e;", "", "mapNotEmpty", "mapRoomFlag", "Lpf0/j;", "v3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotDetailActivity f47037a;

            a(RobotDetailActivity robotDetailActivity) {
                this.f47037a = robotDetailActivity;
            }

            @Override // ua0.e
            public void v3(boolean z11, boolean z12) {
                this.f47037a.tj().q7(Boolean.valueOf(z11));
                this.f47037a.mCurMapRoomFlag = z12;
            }
        }

        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final a invoke() {
            return new a(this.this$0);
        }
    });

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapViewEditOperationListener = kotlin.b.b(new yf0.a<RobotDetailActivity$mMapViewEditOperationListener$2.a>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$mMapViewEditOperationListener$2

        /* JADX INFO: compiled from: RobotDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$mMapViewEditOperationListener$2$a", "Lua0/f;", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "operation", "", "status", "Lpf0/j;", "J7", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotDetailActivity f47038a;

            a(RobotDetailActivity robotDetailActivity) {
                this.f47038a = robotDetailActivity;
            }

            @Override // ua0.f
            public void J7(RobotMapEditOperation robotMapEditOperation, int i11) {
                ViewGroup viewGroup = this.f47038a.mMainMapViewContainer;
                if (viewGroup != null) {
                    if (!(robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA)) {
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        this.f47038a.tj().W6(ra0.b.n(this.f47038a.mDeviceIdMD5, viewGroup, RobotMapViewItem.CLEAN_AREA));
                    }
                }
            }
        }

        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final a invoke() {
            return new a(this.this$0);
        }
    });

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapDrawDoneListener = kotlin.b.b(new yf0.a<RobotDetailActivity$mMapDrawDoneListener$2.a>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$mMapDrawDoneListener$2

        /* JADX INFO: compiled from: RobotDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$mMapDrawDoneListener$2$a", "Lua0/d;", "Landroid/view/ViewGroup;", "container", "", "drawSuccess", "Lpf0/j;", "x7", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotDetailActivity f47036a;

            a(RobotDetailActivity robotDetailActivity) {
                this.f47036a = robotDetailActivity;
            }

            @Override // ua0.d
            public void x7(ViewGroup container, boolean z11) {
                kotlin.jvm.internal.j.h(container, "container");
                if (!z11 || this.f47036a.mDrawMapViewDone) {
                    return;
                }
                this.f47036a.mDrawMapViewDone = true;
                this.f47036a.jj();
                this.f47036a.Hk(container);
                this.f47036a.Lk();
                this.f47036a.Mk();
            }
        }

        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final a invoke() {
            return new a(this.this$0);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.robot.detail.view.RobotDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotDetailActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006J \u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/robot/detail/view/RobotDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "showBuildMapHint", "Lpf0/j;", "a", "", "customMode", "c", "INTENT_FLAG_DELETE_CUSTOM_CLEAN_RULE", "Ljava/lang/String;", "INTENT_REQUEST_CODE_EDIT_ADVANCED_CLEAN_RULE", "I", "INTENT_REQUEST_CODE_EDIT_CUSTOM_CLEAN_RULE", "KEY_OPEN_CUSTOM", "KEY_START_MAPPING_PROCESS", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, Context context, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            companion.a(context, str, z11);
        }

        public final void a(Context context, String deviceIdMD5, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            if (z11) {
                intent.putExtra("KEY_START_MAPPING_PROCESS", z11);
            }
            context.startActivity(intent);
        }

        public final void c(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("KEY_OPEN_CUSTOM", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotDetailActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$c", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RobotMapCleanConfigView.a {
        c() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void C2(RobotCleanConfigType configType, int i11) {
            kotlin.jvm.internal.j.h(configType, "configType");
            RobotDetailActivity.this.tj().y2(configType, i11);
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void ba(RobotCleanConfig cleanConfig) {
            kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        }
    }

    /* JADX INFO: compiled from: RobotDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$d", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements RobotErrorStatusListAdapter.a {
        d() {
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter.a
        public void a(int i11) {
            RobotErrorInfo robotErrorInfo;
            List<RobotErrorInfo> value = RobotDetailActivity.this.tj().i5().getValue();
            if (value == null || (robotErrorInfo = (RobotErrorInfo) CollectionsKt___CollectionsKt.O(value, i11)) == null) {
                return;
            }
            RobotDetailActivity.this.ll(robotErrorInfo);
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter.a
        public void b(int i11) {
            RobotDetailActivity.this.tj().K2(i11);
        }
    }

    /* JADX INFO: compiled from: RobotDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$e", "Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter$b;", "", "mapId", "ruleId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements RobotCustomCleanShortcutAdapter.b {
        e() {
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotCustomCleanShortcutAdapter.b
        public void a(String mapId, String ruleId) {
            kotlin.jvm.internal.j.h(mapId, "mapId");
            kotlin.jvm.internal.j.h(ruleId, "ruleId");
            if (kotlin.jvm.internal.j.c(ruleId, "add_custom")) {
                RobotDetailActivity.this.Uk();
                return;
            }
            if (kotlin.jvm.internal.j.c(ruleId, "room_clean")) {
                RobotDetailActivity.this.mSelectedCustomCleanRuleId = null;
                RobotDetailActivity.this.kj(RobotCleanModeType.RoomType.INSTANCE);
                return;
            }
            Integer numK = kotlin.text.s.k(mapId);
            if (numK != null) {
                RobotDetailActivity robotDetailActivity = RobotDetailActivity.this;
                int iIntValue = numK.intValue();
                Integer numK2 = kotlin.text.s.k(ruleId);
                if (numK2 != null) {
                    int iIntValue2 = numK2.intValue();
                    robotDetailActivity.mSelectedCustomCleanRuleId = Integer.valueOf(iIntValue2);
                    robotDetailActivity.kj(new RobotCleanModeType.CustomType(iIntValue, iIntValue2));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t¸\u0006\n"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lpf0/j;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1"}, k = 1, mv = {1, 7, 1})
    public static final class f implements Animator.AnimatorListener {
        public f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
            ActivityRobotDetailBinding activityRobotDetailBinding = RobotDetailActivity.this.mBinding;
            if (activityRobotDetailBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityRobotDetailBinding = null;
            }
            activityRobotDetailBinding.f29108y.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }
    }

    /* JADX INFO: compiled from: RobotDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$g", "Lcom/tplink/iot/robot/widget/RobotAdvancedCleanGuidanceBottomFragment$b;", "", "Lsa0/a;", "cleanRoomList", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g implements RobotAdvancedCleanGuidanceBottomFragment.b {
        g() {
        }

        @Override // com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment.b
        public void a(List<RobotCleanRoomInfo> cleanRoomList) {
            kotlin.jvm.internal.j.h(cleanRoomList, "cleanRoomList");
            RobotDetailActivity.this.Pk(cleanRoomList);
        }
    }

    static /* synthetic */ void Aj(RobotDetailActivity robotDetailActivity, Intent intent, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            intent = null;
        }
        robotDetailActivity.zj(intent);
    }

    private final void Ak() {
        ViewGroup viewGroup;
        if (!kotlin.jvm.internal.j.c(tj().V4().getValue(), RobotCleanModeType.RoomType.INSTANCE) || (viewGroup = this.mMainMapViewContainer) == null) {
            return;
        }
        this.mCleanRoomIdListCache = new Pair<>(tj().m6().getValue(), ra0.b.l(this.mDeviceIdMD5, viewGroup));
    }

    private final void Bj() {
        final ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        activityRobotDetailBinding.f29107x4.setOnScrollChangedListener(new b(activityRobotDetailBinding, this));
        RobotMapCleanConfigView robotMapCleanConfigView = this.mMainCleanConfigView;
        if (robotMapCleanConfigView != null) {
            robotMapCleanConfigView.setRobotCleanConfigChangedListener(new c());
            robotMapCleanConfigView.setShowMopQuestionIcon(true, this);
        }
        activityRobotDetailBinding.V2.f37912y.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.tplink.iot.robot.detail.view.o0
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
                RobotDetailActivity.Cj(activityRobotDetailBinding, nestedScrollView, i11, i12, i13, i14);
            }
        });
        RobotErrorStatusListAdapter robotErrorStatusListAdapter = this.mErrorStatusListAdapter;
        if (robotErrorStatusListAdapter != null) {
            robotErrorStatusListAdapter.t(new d());
        }
        activityRobotDetailBinding.f29092r4.d(this);
        activityRobotDetailBinding.f29092r4.e(tj());
        RobotCustomCleanShortcutAdapter robotCustomCleanShortcutAdapter = this.mCustomCleanShortcutAdapter;
        if (robotCustomCleanShortcutAdapter != null) {
            robotCustomCleanShortcutAdapter.t(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bk() {
        r10.d.H0().Y0(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bl(String str) {
        new TPMaterialDialogV3.Builder(this).i(str).o(R.string.common_ok, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.detail.view.y0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotDetailActivity.Cl(this.f47117a, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cj(ActivityRobotDetailBinding this_run, NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(nestedScrollView, "<anonymous parameter 0>");
        this_run.f29107x4.setDraggable(i12 == 0);
    }

    private final void Ck() {
        r10.d.H0().U0(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cl(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.tj().k7(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dj() {
        if (kotlin.jvm.internal.j.c(tj().R5().getValue(), Boolean.TRUE)) {
            Hl();
            ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
            if (activityRobotDetailBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityRobotDetailBinding = null;
            }
            activityRobotDetailBinding.f29102w.setVisibility(8);
            activityRobotDetailBinding.f29097v.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dk(int i11) {
        r10.d.H0().Z0(this.mDeviceIdMD5, i11);
    }

    private final void Ej() {
        RobotDetailViewModel robotDetailViewModelTj = tj();
        if (robotDetailViewModelTj.w6() || robotDetailViewModelTj.y6()) {
            return;
        }
        RobotCleanModeType robotCleanModeTypeZ2 = robotDetailViewModelTj.Z2();
        if (robotCleanModeTypeZ2 == null) {
            robotCleanModeTypeZ2 = RobotCleanModeType.StandardType.INSTANCE;
        }
        robotDetailViewModelTj.z2(robotCleanModeTypeZ2);
    }

    private final void Ek() {
        r10.d.H0().c1(this.mDeviceIdMD5);
    }

    private final void El() {
        if (sk()) {
            ml();
            return;
        }
        ViewGroup viewGroup = this.mMainMapViewContainer;
        if (viewGroup != null) {
            tj().v7(viewGroup);
        }
    }

    private final void Fj() {
        RobotDetailViewModel robotDetailViewModelTj = tj();
        LiveData<Boolean> liveDataF6 = robotDetailViewModelTj.F6();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    ActivityRobotDetailBinding activityRobotDetailBinding = this.this$0.mBinding;
                    if (activityRobotDetailBinding == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityRobotDetailBinding = null;
                    }
                    LayoutRobotDetailExtendedPanelBinding layoutRobotDetailExtendedPanelBinding = activityRobotDetailBinding.V2;
                    if (it.booleanValue()) {
                        layoutRobotDetailExtendedPanelBinding.f37908s.setVisibility(0);
                        layoutRobotDetailExtendedPanelBinding.M.setVisibility(8);
                    } else {
                        layoutRobotDetailExtendedPanelBinding.f37908s.setVisibility(8);
                        layoutRobotDetailExtendedPanelBinding.M.setVisibility(0);
                    }
                    this.this$0.Qk();
                }
            }
        };
        liveDataF6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Rj(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataP5 = robotDetailViewModelTj.P5();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.Qk();
            }
        };
        liveDataP5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Sj(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataC6 = robotDetailViewModelTj.c6();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean show) {
                RobotDetailActivity robotDetailActivity = this.this$0;
                kotlin.jvm.internal.j.g(show, "show");
                robotDetailActivity.Ll(show.booleanValue());
            }
        };
        liveDataC6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Tj(lVar3, obj);
            }
        });
        LiveData<RobotState> liveDataB5 = robotDetailViewModelTj.B5();
        final yf0.l<RobotState, pf0.j> lVar4 = new yf0.l<RobotState, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotState robotState) {
                invoke2(robotState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotState robotState) {
                if (!kotlin.jvm.internal.j.c(this.this$0.mCurRobotState, robotState)) {
                    this.this$0.mCurRobotState = robotState;
                    this.this$0.Lk();
                    RobotDetailActivity robotDetailActivity = this.this$0;
                    robotDetailActivity.Hk(robotDetailActivity.mMainMapViewContainer);
                }
                this.this$0.Fk();
                this.this$0.Nk();
            }
        };
        liveDataB5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Uj(lVar4, obj);
            }
        });
        LiveData<String> liveDataM6 = robotDetailViewModelTj.m6();
        final yf0.l<String, pf0.j> lVar5 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                RobotCustomCleanShortcutAdapter robotCustomCleanShortcutAdapter = this.this$0.mCustomCleanShortcutAdapter;
                if (robotCustomCleanShortcutAdapter != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    robotCustomCleanShortcutAdapter.u(it);
                }
                this.this$0.tj().S6(false);
            }
        };
        liveDataM6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Vj(lVar5, obj);
            }
        });
        LiveData<Boolean> liveDataQ5 = robotDetailViewModelTj.Q5();
        final yf0.l<Boolean, pf0.j> lVar6 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                com.tplink.libbaseui.base.utils.f0.A(this.this$0, R.string.home_network_unstable);
            }
        };
        liveDataQ5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Wj(lVar6, obj);
            }
        });
        LiveData<Integer> liveDataJ4 = robotDetailViewModelTj.J4();
        final yf0.l<Integer, pf0.j> lVar7 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                com.tplink.libbaseui.base.utils.f0.C(this.this$0, "Operation Failed: " + num);
            }
        };
        liveDataJ4.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Xj(lVar7, obj);
            }
        });
        LiveData<Boolean> liveDataG6 = robotDetailViewModelTj.G6();
        final yf0.l<Boolean, pf0.j> lVar8 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                RobotMapCleanConfigView robotMapCleanConfigView = this.this$0.mMainCleanConfigView;
                if (robotMapCleanConfigView != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    robotMapCleanConfigView.setRobotSupportMop(it.booleanValue());
                }
            }
        };
        liveDataG6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Yj(lVar8, obj);
            }
        });
        LiveData<Boolean> liveDataX5 = robotDetailViewModelTj.x5();
        final yf0.l<Boolean, pf0.j> lVar9 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                RobotMapCleanConfigView robotMapCleanConfigView = this.this$0.mMainCleanConfigView;
                if (robotMapCleanConfigView != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    robotMapCleanConfigView.setRobotMopEquipped(it.booleanValue());
                }
            }
        };
        liveDataX5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Zj(lVar9, obj);
            }
        });
        LiveData<Boolean> liveDataX6 = robotDetailViewModelTj.x6();
        final yf0.l<Boolean, pf0.j> lVar10 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$10
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean inCleanTask) {
                ViewGroup viewGroup = this.this$0.mMainMapViewContainer;
                if (viewGroup != null) {
                    RobotCleanModeType value = this.this$0.tj().V4().getValue();
                    if (!(kotlin.jvm.internal.j.c(value, RobotCleanModeType.RoomType.INSTANCE) || kotlin.jvm.internal.j.c(value, RobotCleanModeType.CustomType.INSTANCE))) {
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        String str = this.this$0.mDeviceIdMD5;
                        kotlin.jvm.internal.j.g(inCleanTask, "inCleanTask");
                        ra0.b.T(str, viewGroup, inCleanTask.booleanValue());
                    }
                }
                RobotMapCleanConfigView robotMapCleanConfigView = this.this$0.mMainCleanConfigView;
                if (robotMapCleanConfigView != null) {
                    kotlin.jvm.internal.j.g(inCleanTask, "inCleanTask");
                    robotMapCleanConfigView.setRobotInCleanTask(inCleanTask.booleanValue());
                }
                this.this$0.Ok();
                if (this.this$0.mShowingInitLoading) {
                    return;
                }
                this.this$0.tj().g7();
            }
        };
        liveDataX6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.ak(lVar10, obj);
            }
        });
        LiveData<RobotCleanConfig> liveDataN3 = robotDetailViewModelTj.n3();
        final yf0.l<RobotCleanConfig, pf0.j> lVar11 = new yf0.l<RobotCleanConfig, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$11
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanConfig robotCleanConfig) {
                invoke2(robotCleanConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanConfig it) {
                RobotMapCleanConfigView robotMapCleanConfigView = this.this$0.mMainCleanConfigView;
                if (robotMapCleanConfigView != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    robotMapCleanConfigView.setRobotCleanConfig(it);
                }
            }
        };
        liveDataN3.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.bk(lVar11, obj);
            }
        });
        LiveData<List<CustomCleanRuleInfo>> liveDataJ3 = robotDetailViewModelTj.j3();
        final yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j> lVar12 = new yf0.l<List<? extends CustomCleanRuleInfo>, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$12
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends CustomCleanRuleInfo> list) {
                invoke2((List<CustomCleanRuleInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CustomCleanRuleInfo> it) {
                RobotCustomCleanShortcutAdapter robotCustomCleanShortcutAdapter = this.this$0.mCustomCleanShortcutAdapter;
                if (robotCustomCleanShortcutAdapter != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    robotCustomCleanShortcutAdapter.v(it);
                }
            }
        };
        liveDataJ3.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.ck(lVar12, obj);
            }
        });
        LiveData<RobotCleanModeType> liveDataV4 = robotDetailViewModelTj.V4();
        final yf0.l<RobotCleanModeType, pf0.j> lVar13 = new yf0.l<RobotCleanModeType, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$13
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanModeType robotCleanModeType) {
                invoke2(robotCleanModeType);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanModeType it) {
                RobotDetailActivity robotDetailActivity = this.this$0;
                robotDetailActivity.Hk(robotDetailActivity.mMainMapViewContainer);
                RobotCustomCleanShortcutAdapter robotCustomCleanShortcutAdapter = this.this$0.mCustomCleanShortcutAdapter;
                if (robotCustomCleanShortcutAdapter != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    robotCustomCleanShortcutAdapter.n(it);
                }
            }
        };
        liveDataV4.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.dk(lVar13, obj);
            }
        });
        LiveData<Boolean> liveDataV6 = robotDetailViewModelTj.v6();
        final RobotDetailActivity$initSubscribe$1$14 robotDetailActivity$initSubscribe$1$14 = new RobotDetailActivity$initSubscribe$1$14(this);
        liveDataV6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.ek(robotDetailActivity$initSubscribe$1$14, obj);
            }
        });
        LiveData<Pair<Integer, Boolean>> liveDataX2 = robotDetailViewModelTj.X2();
        final yf0.l<Pair<? extends Integer, ? extends Boolean>, pf0.j> lVar14 = new yf0.l<Pair<? extends Integer, ? extends Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$15
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Pair<? extends Integer, ? extends Boolean> pair) {
                invoke2((Pair<Integer, Boolean>) pair);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<Integer, Boolean> pair) {
                ActivityRobotDetailBinding activityRobotDetailBinding = this.this$0.mBinding;
                if (activityRobotDetailBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityRobotDetailBinding = null;
                }
                activityRobotDetailBinding.f29068d5.setBatteryStatus(pair.getFirst().intValue(), pair.getSecond().booleanValue());
                this.this$0.Ok();
            }
        };
        liveDataX2.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.p1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.fk(lVar14, obj);
            }
        });
        LiveData<Boolean> liveDataB6 = robotDetailViewModelTj.b6();
        final yf0.l<Boolean, pf0.j> lVar15 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$16
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.Ok();
            }
        };
        liveDataB6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.q1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.gk(lVar15, obj);
            }
        });
        LiveData<List<RobotErrorInfo>> liveDataI5 = robotDetailViewModelTj.i5();
        final yf0.l<List<? extends RobotErrorInfo>, pf0.j> lVar16 = new yf0.l<List<? extends RobotErrorInfo>, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$17
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends RobotErrorInfo> list) {
                invoke2((List<RobotErrorInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RobotErrorInfo> list) {
                RobotErrorStatusListAdapter robotErrorStatusListAdapter = this.this$0.mErrorStatusListAdapter;
                if (robotErrorStatusListAdapter != null) {
                    robotErrorStatusListAdapter.u(list);
                }
            }
        };
        liveDataI5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.hk(lVar16, obj);
            }
        });
        LiveData<Boolean> liveDataS2 = robotDetailViewModelTj.S2();
        final yf0.l<Boolean, pf0.j> lVar17 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$18
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.j();
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(this.this$0, R.string.home_network_unstable);
                }
            }
        };
        liveDataS2.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.ik(lVar17, obj);
            }
        });
        LiveData<CustomCleanRuleData> liveDataK5 = robotDetailViewModelTj.K5();
        final yf0.l<CustomCleanRuleData, pf0.j> lVar18 = new yf0.l<CustomCleanRuleData, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$19
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CustomCleanRuleData customCleanRuleData) {
                invoke2(customCleanRuleData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomCleanRuleData it) {
                RobotDetailActivity robotDetailActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotDetailActivity.Ik(it);
            }
        };
        liveDataK5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.jk(lVar18, obj);
            }
        });
        LiveData<CustomCleanRuleData> liveDataT2 = robotDetailViewModelTj.T2();
        final yf0.l<CustomCleanRuleData, pf0.j> lVar19 = new yf0.l<CustomCleanRuleData, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$20
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CustomCleanRuleData customCleanRuleData) {
                invoke2(customCleanRuleData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomCleanRuleData customCleanRuleData) {
                this.this$0.Gk();
            }
        };
        liveDataT2.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.kk(lVar19, obj);
            }
        });
        LiveData<List<RobotCleanItemParams>> liveDataU4 = robotDetailViewModelTj.U4();
        final yf0.l<List<? extends RobotCleanItemParams>, pf0.j> lVar20 = new yf0.l<List<? extends RobotCleanItemParams>, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$21
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends RobotCleanItemParams> list) {
                invoke2((List<RobotCleanItemParams>) list);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(java.util.List<com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams> r15) {
                /*
                    Method dump skipped, instruction units count: 290
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$21.invoke2(java.util.List):void");
            }
        };
        liveDataU4.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.lk(lVar20, obj);
            }
        });
        LiveData<List<Integer>> liveDataY4 = robotDetailViewModelTj.Y4();
        final yf0.l<List<? extends Integer>, pf0.j> lVar21 = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$22
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends Integer> list) {
                invoke2((List<Integer>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Integer> list) {
                ViewGroup viewGroup = this.this$0.mMainMapViewContainer;
                if (viewGroup != null) {
                    if (!this.this$0.tj().w6()) {
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        RobotDetailActivity robotDetailActivity = this.this$0;
                        if (list != null) {
                            List<Integer> list2 = list;
                            ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                            }
                            ra0.b.c0(robotDetailActivity.mDeviceIdMD5, viewGroup, arrayList);
                        }
                    }
                }
            }
        };
        liveDataY4.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.mk(lVar21, obj);
            }
        });
        LiveData<Boolean> liveDataL6 = robotDetailViewModelTj.l6();
        final yf0.l<Boolean, pf0.j> lVar22 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$23
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                ra0.b.L(this.this$0.mDeviceIdMD5, !it.booleanValue());
                String str = this.this$0.mDeviceIdMD5;
                kotlin.jvm.internal.j.g(it, "it");
                ra0.b.Q(str, it.booleanValue());
            }
        };
        liveDataL6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.nk(lVar22, obj);
            }
        });
        LiveData<RobotPromptInfo> liveDataO3 = robotDetailViewModelTj.o3();
        final yf0.l<RobotPromptInfo, pf0.j> lVar23 = new yf0.l<RobotPromptInfo, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$24
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotPromptInfo robotPromptInfo) {
                invoke2(robotPromptInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotPromptInfo robotPromptInfo) {
                this.this$0.Bl(robotPromptInfo.getPromptInfo());
            }
        };
        liveDataO3.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.ok(lVar23, obj);
            }
        });
        LiveData<String> liveDataI4 = robotDetailViewModelTj.I4();
        final yf0.l<String, pf0.j> lVar24 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$25
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                RobotUtils robotUtils = RobotUtils.f48893a;
                RobotDetailActivity robotDetailActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                RobotUtils.z(robotUtils, robotDetailActivity, it, false, 4, null);
            }
        };
        liveDataI4.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.pk(lVar24, obj);
            }
        });
        LiveData<String> liveDataH4 = robotDetailViewModelTj.H4();
        final yf0.l<String, pf0.j> lVar25 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$26
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                RobotUtils robotUtils = RobotUtils.f48893a;
                RobotDetailActivity robotDetailActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotUtils.w(robotDetailActivity, it);
            }
        };
        liveDataH4.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.qk(lVar25, obj);
            }
        });
        LiveData<Boolean> liveDataJ6 = robotDetailViewModelTj.j6();
        final RobotDetailActivity$initSubscribe$1$27 robotDetailActivity$initSubscribe$1$27 = new RobotDetailActivity$initSubscribe$1$27(this);
        liveDataJ6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Gj(robotDetailActivity$initSubscribe$1$27, obj);
            }
        });
        LiveData<Boolean> liveDataE6 = robotDetailViewModelTj.E6();
        final RobotDetailActivity$initSubscribe$1$28 robotDetailActivity$initSubscribe$1$28 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$28
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }
        };
        liveDataE6.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Hj(robotDetailActivity$initSubscribe$1$28, obj);
            }
        });
        LiveData<Boolean> liveDataR5 = robotDetailViewModelTj.R5();
        final yf0.l<Boolean, pf0.j> lVar26 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$29
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                ActivityRobotDetailBinding activityRobotDetailBinding = this.this$0.mBinding;
                if (activityRobotDetailBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityRobotDetailBinding = null;
                }
                ConstraintLayout constraintLayout = activityRobotDetailBinding.f29087p3;
                kotlin.jvm.internal.j.g(constraintLayout, "mBinding.layoutRobotDetailInitLoading");
                kotlin.jvm.internal.j.g(it, "it");
                constraintLayout.setVisibility(it.booleanValue() ? 0 : 8);
                if (!this.this$0.mShowingInitLoading || it.booleanValue()) {
                    return;
                }
                this.this$0.mShowingInitLoading = false;
                this.this$0.xj();
            }
        };
        liveDataR5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Ij(lVar26, obj);
            }
        });
        LiveData<RobotIconState> liveDataL5 = robotDetailViewModelTj.l5();
        final yf0.l<RobotIconState, pf0.j> lVar27 = new yf0.l<RobotIconState, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$30
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotIconState robotIconState) {
                invoke2(robotIconState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotIconState robotIconState) {
                this.this$0.Mk();
            }
        };
        liveDataL5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Jj(lVar27, obj);
            }
        });
        LiveData<Boolean> liveDataU3 = robotDetailViewModelTj.u3();
        final yf0.l<Boolean, pf0.j> lVar28 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$31
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    this.this$0.Dj();
                }
            }
        };
        liveDataU3.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Kj(lVar28, obj);
            }
        });
        LiveData<Boolean> liveDataZ5 = robotDetailViewModelTj.z5();
        final yf0.l<Boolean, pf0.j> lVar29 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$32
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    this.this$0.Bk();
                }
                this.this$0.Fk();
            }
        };
        liveDataZ5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Lj(lVar29, obj);
            }
        });
        LiveData<Boolean> liveDataQ3 = robotDetailViewModelTj.q3();
        final yf0.l<Boolean, pf0.j> lVar30 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$33
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                View view = this.this$0.mRedPointView;
                if (view != null) {
                    kotlin.jvm.internal.j.g(it, "it");
                    view.setVisibility(it.booleanValue() ? 0 : 8);
                }
                this.this$0.uk(it);
            }
        };
        liveDataQ3.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Mj(lVar30, obj);
            }
        });
        LiveData<Integer> liveDataW4 = robotDetailViewModelTj.W4();
        final yf0.l<Integer, pf0.j> lVar31 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$34
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                RobotDetailActivity robotDetailActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotDetailActivity.Dk(it.intValue());
            }
        };
        liveDataW4.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Nj(lVar31, obj);
            }
        });
        LiveData<Boolean> liveDataT5 = robotDetailViewModelTj.T5();
        final yf0.l<Boolean, pf0.j> lVar32 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$35
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.w(this.this$0);
                } else {
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        };
        liveDataT5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Oj(lVar32, obj);
            }
        });
        LiveData<String> liveDataP3 = robotDetailViewModelTj.p3();
        final RobotDetailActivity$initSubscribe$1$36 robotDetailActivity$initSubscribe$1$36 = new RobotDetailActivity$initSubscribe$1$36(this);
        liveDataP3.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Pj(robotDetailActivity$initSubscribe$1$36, obj);
            }
        });
        LiveData<Boolean> liveDataN5 = robotDetailViewModelTj.N5();
        final yf0.l<Boolean, pf0.j> lVar33 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$initSubscribe$1$37
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue() || r10.d.H0().q0()) {
                    return;
                }
                ActivityRobotDetailBinding activityRobotDetailBinding = this.this$0.mBinding;
                if (activityRobotDetailBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityRobotDetailBinding = null;
                }
                activityRobotDetailBinding.f29099v2.setVisibility(0);
                this.this$0.Sk();
            }
        };
        liveDataN5.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailActivity.Qj(lVar33, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fk() {
        PopupWindow popupWindow = this.mMorePopupMenu;
        if (popupWindow != null && popupWindow.isShowing()) {
            boolean z11 = !tj().y6() && kotlin.jvm.internal.j.c(tj().z5().getValue(), Boolean.FALSE);
            TextView textView = this.mMapManagerBtnTextInPopup;
            if (textView != null) {
                textView.setTextColor(z11 ? ContextCompat.getColor(this, R.color.black) : ContextCompat.getColor(this, R.color.common_dark_menu_disable));
            }
        }
    }

    private final void Fl() {
        ViewGroup viewGroup = this.mMainMapViewContainer;
        if (viewGroup != null) {
            ra0.b.h(this.mDeviceIdMD5, viewGroup, null, true, kotlin.collections.q.d(qj())).k(new df0.a() { // from class: com.tplink.iot.robot.detail.view.f
                @Override // df0.a
                public final void run() {
                    RobotDetailActivity.Gl(this.f47058a);
                }
            }).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gk() {
        com.tplink.iot.robot.utils.b bVar = com.tplink.iot.robot.utils.b.f48895a;
        List<Pair<String, RobotCleanConfig>> listA = bVar.a(tj().T2().getValue());
        if (listA != null) {
            bVar.g(this.mDeviceIdMD5, this.mAdvancedCleanOverviewMapViewContainer, listA);
            if (kotlin.jvm.internal.j.c(tj().v6().getValue(), Boolean.TRUE)) {
                bVar.g(this.mDeviceIdMD5, this.mMainMapViewContainer, listA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gl(RobotDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ra0.b.W(this$0.mDeviceIdMD5, this$0.qj());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Hk(android.view.ViewGroup r15) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.detail.view.RobotDetailActivity.Hk(android.view.ViewGroup):void");
    }

    private final void Hl() {
        io.reactivex.disposables.b bVar = this.mInitLoadingTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.mInitLoadingTimerDisposable = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ij(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ik(CustomCleanRuleData customCleanRuleData) {
        com.tplink.iot.robot.utils.b bVar = com.tplink.iot.robot.utils.b.f48895a;
        final List<Pair<String, RobotCleanConfig>> listA = bVar.a(customCleanRuleData);
        if (listA == null) {
            listA = kotlin.collections.r.i();
        }
        RobotCleanModeType value = tj().V4().getValue();
        if (value != null) {
            RobotCleanModeType.CustomType customType = value instanceof RobotCleanModeType.CustomType ? (RobotCleanModeType.CustomType) value : null;
            if (!(!(customType != null && customType.getMCustomRuleId() == 0))) {
                value = null;
            }
            if (value != null) {
                bVar.g(this.mDeviceIdMD5, this.mMainMapViewContainer, listA);
            }
        }
        final ViewGroup viewGroup = this.mCustomCleanOverviewMapViewContainer;
        if (viewGroup != null) {
            ze0.a aVarL = ra0.b.i(this.mDeviceIdMD5, viewGroup, false).l(new df0.a() { // from class: com.tplink.iot.robot.detail.view.a1
                @Override // df0.a
                public final void run() {
                    RobotDetailActivity.Jk(this.f47041a, viewGroup, listA);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$refreshMapViewByCustomClean$1$3$2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    this.this$0.pl(false);
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.detail.view.b1
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotDetailActivity.Kk(lVar, obj);
                }
            }).C();
        }
    }

    private final void Il(boolean z11) {
        if (!z11) {
            tj().p8(false).C();
        } else if (tk()) {
            tj().p8(true).C();
        } else {
            hl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jk(RobotDetailActivity this$0, ViewGroup container, List cleanRooms) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(container, "$container");
        kotlin.jvm.internal.j.h(cleanRooms, "$cleanRooms");
        ra0.b.N(this$0.mDeviceIdMD5, container, RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN);
        ra0.b.H(this$0.mDeviceIdMD5, container, false);
        com.tplink.iot.robot.utils.b.f48895a.g(this$0.mDeviceIdMD5, container, cleanRooms);
        this$0.pl(false);
    }

    private final void Jl() {
        RobotCleanModeType customType;
        Integer numK;
        if (tj().v6().getValue() != null ? !r0.booleanValue() : false) {
            String value = tj().m6().getValue();
            customType = (value == null || (numK = kotlin.text.s.k(value)) == null) ? null : new RobotCleanModeType.CustomType(numK.intValue(), 0);
        } else {
            customType = RobotCleanModeType.StandardType.INSTANCE;
        }
        if (customType != null) {
            kj(customType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Kl() {
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        ScrollLayout scrollLayout = activityRobotDetailBinding.f29107x4;
        if (scrollLayout.getCurrentStatus() == ScrollLayout.Status.OPENED) {
            scrollLayout.m();
        } else if (scrollLayout.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
            scrollLayout.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lk() {
        RobotState value = tj().B5().getValue();
        ViewGroup viewGroup = this.mMainMapViewContainer;
        if (viewGroup != null) {
            ra0.b.R(this.mDeviceIdMD5, viewGroup, (value instanceof AtBaseState) || (value instanceof CollectDustState));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ll(boolean z11) {
        lj(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mk() {
        RobotIconState value;
        ViewGroup viewGroup = this.mMainMapViewContainer;
        if (viewGroup == null || (value = tj().l5().getValue()) == null) {
            return;
        }
        ra0.b.S(this.mDeviceIdMD5, viewGroup, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nk() {
        PopupWindow popupWindow = this.mMorePopupMenu;
        if (popupWindow != null && popupWindow.isShowing()) {
            RobotState value = tj().B5().getValue();
            boolean z11 = ((value instanceof BuildMapState) || (value instanceof BuildMapPauseState)) ? false : true;
            TextView textView = this.mRemoteControlBtnTextInPopup;
            if (textView != null) {
                textView.setTextColor(z11 ? ContextCompat.getColor(this, R.color.black) : ContextCompat.getColor(this, R.color.common_dark_menu_disable));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ok() {
        RobotIconState robotIconState;
        RobotDetailViewModel robotDetailViewModelTj = tj();
        Boolean value = robotDetailViewModelTj.b6().getValue();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.j.c(value, bool)) {
            robotIconState = RobotIconState.ROBOT_ERROR_STATE;
        } else if (kotlin.jvm.internal.j.c(robotDetailViewModelTj.x6().getValue(), bool)) {
            robotIconState = RobotIconState.ROBOT_WORKING_STATE;
        } else {
            Pair<Integer, Boolean> value2 = robotDetailViewModelTj.X2().getValue();
            boolean z11 = false;
            if (value2 != null && value2.getSecond().booleanValue()) {
                z11 = true;
            }
            robotIconState = z11 ? RobotIconState.ROBOT_CHARGING_STATE : RobotIconState.ROBOT_DEFAULT_STATE;
        }
        tj().p7(robotIconState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Pk(List<RobotCleanRoomInfo> list) {
        tj().v8(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qk() {
        final ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        final ScrollLayout scrollLayout = activityRobotDetailBinding.f29107x4;
        scrollLayout.post(new Runnable() { // from class: com.tplink.iot.robot.detail.view.q0
            @Override // java.lang.Runnable
            public final void run() {
                RobotDetailActivity.Rk(scrollLayout, this, activityRobotDetailBinding);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rk(ScrollLayout scrollDownLayout, RobotDetailActivity this$0, ActivityRobotDetailBinding this_run) {
        int iR;
        kotlin.jvm.internal.j.h(scrollDownLayout, "$scrollDownLayout");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        scrollDownLayout.setMinOffset(this$0.sj());
        int measuredHeight = this_run.getRoot().getMeasuredHeight() - scrollDownLayout.getScreenHeight();
        int measuredHeight2 = this_run.V2.f37899e.getMeasuredHeight();
        if (kotlin.jvm.internal.j.c(this$0.tj().P5().getValue(), Boolean.TRUE)) {
            iR = this_run.V2.f37898d.getBottom() + this_run.V2.f37910w.getBottom();
        } else {
            iR = va0.a.r(10, this$0) + this_run.V2.f37898d.getBottom();
        }
        if (measuredHeight2 <= 0 || iR <= 0) {
            return;
        }
        int i11 = (measuredHeight2 + iR) - measuredHeight;
        this$0.mScrollDownLayoutMaxOffset = this$0.getResources().getDisplayMetrics().heightPixels - i11;
        scrollDownLayout.setMaxOffset(i11);
        if (scrollDownLayout.getCurrentStatus() == ScrollLayout.Status.OPENED) {
            scrollDownLayout.setToOpen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sk() {
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        activityRobotDetailBinding.f29099v2.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.detail.view.g1
            @Override // java.lang.Runnable
            public final void run() {
                RobotDetailActivity.Tk(this.f47063a);
            }
        }, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tk(RobotDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        AnimatorSet animatorSet = new AnimatorSet();
        ActivityRobotDetailBinding activityRobotDetailBinding = this$0.mBinding;
        ActivityRobotDetailBinding activityRobotDetailBinding2 = null;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        ConstraintLayout constraintLayout = activityRobotDetailBinding.f29099v2;
        kotlin.jvm.internal.j.g(constraintLayout, "mBinding.layoutAboutMap");
        zt.a aVar = new zt.a(constraintLayout);
        int[] iArr = new int[2];
        ActivityRobotDetailBinding activityRobotDetailBinding3 = this$0.mBinding;
        if (activityRobotDetailBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding3 = null;
        }
        iArr[0] = activityRobotDetailBinding3.f29099v2.getWidth();
        iArr[1] = va0.a.r(40, this$0);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(aVar, "trueWidth", iArr);
        objectAnimatorOfInt.setDuration(200L);
        ActivityRobotDetailBinding activityRobotDetailBinding4 = this$0.mBinding;
        if (activityRobotDetailBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding4 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityRobotDetailBinding4.f29111y4, AppEnvironment.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        ActivityRobotDetailBinding activityRobotDetailBinding5 = this$0.mBinding;
        if (activityRobotDetailBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityRobotDetailBinding2 = activityRobotDetailBinding5;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(activityRobotDetailBinding2.f29108y, AppEnvironment.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfInt);
        animatorSet.start();
        animatorSet.addListener(this$0.new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Uk() {
        RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragmentA = RobotAddCustomCleanBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotAddCustomCleanBottomFragmentA.Wd(supportFragmentManager, this.mDeviceIdMD5, !oj(), this, this);
        this.mAddCustomCleanFragment = robotAddCustomCleanBottomFragmentA;
        Ck();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Vk(boolean z11) {
        zk();
        RobotAdvancedCleanGuidanceBottomFragment robotAdvancedCleanGuidanceBottomFragmentA = RobotAdvancedCleanGuidanceBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotAdvancedCleanGuidanceBottomFragmentA.Ad(supportFragmentManager, this.mDeviceIdMD5, z11, new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Wk() {
        RobotBeforeYouStartBottomFragment.Companion aVar = RobotBeforeYouStartBottomFragment.INSTANCE;
        String string = getString(R.string.robot_start_build_map);
        kotlin.jvm.internal.j.g(string, "getString(R.string.robot_start_build_map)");
        RobotBeforeYouStartBottomFragment robotBeforeYouStartBottomFragmentA = aVar.a(string, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$showBuildMapHintFragment$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.tj().q2();
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotBeforeYouStartBottomFragmentA.qd(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Xk(final RobotCleanModeType robotCleanModeType) {
        new TPLongMaterialDialogV2.Builder(this).setTitle(R.string.robot_cleaning).setMessage(R.string.robot_confirm_change_clean_mode_tips).l(R.string.robot_stop_task_to_start_new_one, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.detail.view.l0
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotDetailActivity.Yk(this.f47075a, robotCleanModeType, view);
            }
        }).i(R.string.robot_continue_clean, R.color.common_iot_main_blue, null).setCancelable(true).c(true).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yk(RobotDetailActivity this$0, RobotCleanModeType cleanMode, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(cleanMode, "$cleanMode");
        this$0.tj().S7(cleanMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zj(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Zk() {
        new TPMaterialDialogV3.Builder(this).setMessage(R.string.robot_confirm_start_collect_dust_tips).o(R.string.robot_start_now, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.detail.view.z0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotDetailActivity.al(this.f47119a, view);
            }
        }).k(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ak(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void al(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.tj().z7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void bl() {
        BottomActionSheet.a aVar = new BottomActionSheet.a(this);
        String string = getString(R.string.robot_confirm_finish_clean_tips);
        kotlin.jvm.internal.j.g(string, "getString(R.string.robot…onfirm_finish_clean_tips)");
        BottomActionSheet bottomActionSheetC = aVar.h(string).a(new fz.a(R.string.robot_stop_task_to_goto_charge, R.color.common_iot_main_blue, new View.OnClickListener() { // from class: com.tplink.iot.robot.detail.view.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotDetailActivity.cl(this.f47060a, view);
            }
        })).d(new fz.a(R.string.common_cancel, R.color.common_iot_main_blue, null)).e(true).c();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomActionSheetC.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ck(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cl(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.uj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void dl() {
        new TPLongMaterialDialogV2.Builder(this).setMessage(R.string.robot_confirm_stop_clean_tips).l(R.string.common_stop_now, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.detail.view.l1
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotDetailActivity.el(this.f47077a, view);
            }
        }).j(R.string.common_cancel, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.detail.view.m1
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotDetailActivity.gl(view);
            }
        }).setCancelable(true).c(true).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ek(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void el(final RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.tj().p8(true).l(new df0.a() { // from class: com.tplink.iot.robot.detail.view.n1
            @Override // df0.a
            public final void run() {
                RobotDetailActivity.fl(this.f47082a);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fl(RobotDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RobotRemoteControlActivity.f48088z.a(this$0, this$0.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void hl() {
        new TPLongThreeMaterialDialog.Builder(this).setTitle(R.string.robot_pause_cleaning).g(getString(R.string.robot_pause_cleaning_tips, 10)).m(R.string.robot_pause_task, new TPLongThreeMaterialDialog.e() { // from class: com.tplink.iot.robot.detail.view.c1
            @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
            public final void onClick(View view) {
                RobotDetailActivity.il(this.f47049a, view);
            }
        }).p(R.string.robot_pause_cleaning_confirm_and_ignore, new TPLongThreeMaterialDialog.e() { // from class: com.tplink.iot.robot.detail.view.d1
            @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
            public final void onClick(View view) {
                RobotDetailActivity.jl(this.f47052a, view);
            }
        }).j(R.string.common_cancel, new TPLongThreeMaterialDialog.e() { // from class: com.tplink.iot.robot.detail.view.e1
            @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
            public final void onClick(View view) {
                RobotDetailActivity.kl(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ik(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void il(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.tj().p8(true).C();
    }

    private final void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.layout_toolbar));
        Qk();
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        this.mMainMapViewContainer = activityRobotDetailBinding.f29090q4;
        ConstraintLayout constraintLayout = activityRobotDetailBinding.f29087p3;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop() + com.tplink.iot.view.quicksetup.base.j.E(this), constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        LayoutRobotDetailExtendedPanelBinding layoutRobotDetailExtendedPanelBinding = activityRobotDetailBinding.V2;
        RecyclerView recyclerView = layoutRobotDetailExtendedPanelBinding.f37910w;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext(), 0, false);
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.j.g(context, "context");
        recyclerView.addItemDecoration(new RobotCustomCleanShortcutAdapter.RobotCustomCleanShortcutDecoration(context));
        recyclerView.setLayoutManager(linearLayoutManager);
        Context context2 = recyclerView.getContext();
        kotlin.jvm.internal.j.g(context2, "context");
        RobotCustomCleanShortcutAdapter robotCustomCleanShortcutAdapter = new RobotCustomCleanShortcutAdapter(context2);
        this.mCustomCleanShortcutAdapter = robotCustomCleanShortcutAdapter;
        recyclerView.setAdapter(robotCustomCleanShortcutAdapter);
        layoutRobotDetailExtendedPanelBinding.W.setSettingItemGrayBackground(true);
        this.mAdvancedCleanOverviewMapViewContainer = layoutRobotDetailExtendedPanelBinding.f37903k;
        this.mCustomCleanOverviewMapViewContainer = layoutRobotDetailExtendedPanelBinding.f37904o;
        ConstraintLayout constraintLayout2 = activityRobotDetailBinding.f29080n4;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop() + com.tplink.iot.view.quicksetup.base.j.E(this), constraintLayout2.getPaddingRight(), constraintLayout2.getPaddingBottom());
        RecyclerView recyclerView2 = activityRobotDetailBinding.f29103w4;
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 1, false));
        Context context3 = recyclerView2.getContext();
        kotlin.jvm.internal.j.g(context3, "context");
        RobotErrorStatusListAdapter robotErrorStatusListAdapter = new RobotErrorStatusListAdapter(context3);
        this.mErrorStatusListAdapter = robotErrorStatusListAdapter;
        recyclerView2.setAdapter(robotErrorStatusListAdapter);
        View view = activityRobotDetailBinding.f29070e5;
        view.setAlpha(0.0f);
        view.setClickable(false);
        ViewGroup viewGroup = this.mMainMapViewContainer;
        if (viewGroup != null) {
            ra0.b.P(this.mDeviceIdMD5, viewGroup, new RobotMapViewLayoutParams(new Rect(va0.a.r(20, this), va0.a.r(100, this), va0.a.r(20, this), va0.a.r(BR.playbackViewModel, this)), new Rect(va0.a.r(50, this), va0.a.r(100, this), va0.a.r(50, this), va0.a.r(BR.playbackViewModel, this))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jj() {
        ViewGroup viewGroup = this.mMainMapViewContainer;
        if (viewGroup != null) {
            ra0.b.b(this.mDeviceIdMD5, viewGroup, kotlin.collections.q.d(rj()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jl(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ek();
        this$0.tj().p8(true).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kj(RobotCleanModeType robotCleanModeType) {
        RobotDetailViewModel robotDetailViewModelTj = tj();
        if (!this.mCurMapRoomFlag && ((robotCleanModeType instanceof RobotCleanModeType.RoomType) || (robotCleanModeType instanceof RobotCleanModeType.CustomType))) {
            ql();
            return;
        }
        if (robotDetailViewModelTj.w6()) {
            Xk(robotCleanModeType);
            return;
        }
        Ak();
        tj().z2(robotCleanModeType);
        if ((robotCleanModeType instanceof RobotCleanModeType.CustomType) && ((RobotCleanModeType.CustomType) robotCleanModeType).getMCustomRuleId() == 0 && !mj()) {
            Vk(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void lj(boolean z11) {
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        if (z11) {
            activityRobotDetailBinding.f29082o4.setVisibility(8);
            activityRobotDetailBinding.f29090q4.setVisibility(kotlin.jvm.internal.j.c(tj().z5().getValue(), Boolean.TRUE) ? 8 : 0);
        } else {
            activityRobotDetailBinding.f29082o4.setVisibility(0);
            activityRobotDetailBinding.f29090q4.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ll(RobotErrorInfo robotErrorInfo) {
        String strH = RobotUtils.f48893a.h(robotErrorInfo.getErrorCode());
        if (strH != null) {
            RobotFAQBottomFragment robotFAQBottomFragmentA = RobotFAQBottomFragment.INSTANCE.a();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            robotFAQBottomFragmentA.qd(supportFragmentManager, strH);
        }
    }

    private final boolean mj() {
        return r10.d.H0().I(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ml() {
        Bk();
        RobotFirstCleanGuidanceBottomFragment robotFirstCleanGuidanceBottomFragmentA = RobotFirstCleanGuidanceBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotFirstCleanGuidanceBottomFragmentA.Zc(supportFragmentManager, this);
    }

    private final RobotCleanModeType nj(Integer index) {
        Integer numK;
        Object next;
        String value = tj().m6().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return RobotCleanModeType.StandardType.INSTANCE;
        }
        int iIntValue = numK.intValue();
        if (index == null || index.intValue() != 0) {
            return (index != null && index.intValue() == 2) ? RobotCleanModeType.AreaType.INSTANCE : tj().getLastTimeInAdvancedCleanMode() ? new RobotCleanModeType.CustomType(iIntValue, 0) : RobotCleanModeType.StandardType.INSTANCE;
        }
        Integer num = this.mSelectedCustomCleanRuleId;
        if (num != null) {
            int iIntValue2 = num.intValue();
            List<CustomCleanRuleInfo> customRuleList = tj().j3().getValue();
            RobotCleanModeType.CustomType customType = null;
            if (customRuleList != null) {
                kotlin.jvm.internal.j.g(customRuleList, "customRuleList");
                Iterator<T> it = customRuleList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((CustomCleanRuleInfo) next).getId() == iIntValue2) {
                        break;
                    }
                }
                CustomCleanRuleInfo customCleanRuleInfo = (CustomCleanRuleInfo) next;
                if (customCleanRuleInfo == null) {
                    customCleanRuleInfo = (CustomCleanRuleInfo) CollectionsKt___CollectionsKt.W(customRuleList);
                }
                if (customCleanRuleInfo != null) {
                    int id2 = customCleanRuleInfo.getId();
                    this.mSelectedCustomCleanRuleId = Integer.valueOf(id2);
                    customType = new RobotCleanModeType.CustomType(iIntValue, id2);
                }
            }
            if (customType != null) {
                return customType;
            }
        }
        return RobotCleanModeType.RoomType.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void nl() {
        tj();
        this.mShowingInitLoading = true;
        tj().r7(true);
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        activityRobotDetailBinding.f29110y2.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_robot_common_color));
        activityRobotDetailBinding.f29087p3.setVisibility(0);
        activityRobotDetailBinding.f29102w.setVisibility(0);
        activityRobotDetailBinding.f29097v.setVisibility(8);
        activityRobotDetailBinding.f29090q4.setVisibility(4);
        ze0.q<Long> qVarO0 = ze0.q.f1(30L, TimeUnit.SECONDS).R0(jf0.a.a()).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity$showInitLoading$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.Dj();
            }
        };
        this.mInitLoadingTimerDisposable = qVarO0.G(new df0.g() { // from class: com.tplink.iot.robot.detail.view.p0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailActivity.ol(lVar, obj);
            }
        }).L0();
    }

    private final boolean oj() {
        return r10.d.H0().S(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ok(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ol(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final RobotDetailActivity$mMapDrawDoneListener$2.a pj() {
        return (RobotDetailActivity$mMapDrawDoneListener$2.a) this.mMapDrawDoneListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pl(boolean z11) {
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        CameraLoadingView cameraLoadingView = activityRobotDetailBinding.f29096u4;
        if (z11) {
            cameraLoadingView.b();
        } else {
            cameraLoadingView.a();
        }
    }

    private final RobotDetailActivity$mMapDrawingListener$2.a qj() {
        return (RobotDetailActivity$mMapDrawingListener$2.a) this.mMapDrawingListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ql() {
        new TPLongMaterialDialogV2.Builder(this).setMessage(R.string.robot_map_detail_require_room_tips).m(R.string.view_details, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.detail.view.q
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                RobotDetailActivity.rl(this.f47089a, view);
            }
        }).i(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).create().show();
    }

    private final RobotDetailActivity$mMapViewEditOperationListener$2.a rj() {
        return (RobotDetailActivity$mMapViewEditOperationListener$2.a) this.mMapViewEditOperationListener.getValue();
    }

    private final void rk() {
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        ActivityRobotDetailBinding activityRobotDetailBinding2 = null;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        PAGView pAGView = activityRobotDetailBinding.f29101v4;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagRobotDetailLoading");
        PAGViewFeature.Companion.c(companion, this, pAGView, du.a.b(), null, 8, null);
        ActivityRobotDetailBinding activityRobotDetailBinding3 = this.mBinding;
        if (activityRobotDetailBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityRobotDetailBinding2 = activityRobotDetailBinding3;
        }
        PAGView pAGView2 = activityRobotDetailBinding2.f29094s4;
        kotlin.jvm.internal.j.g(pAGView2, "mBinding.layoutSecondaryControllerAnim");
        PAGViewFeature.Companion.c(companion, this, pAGView2, du.a.a(), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rl(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.sl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int sj() {
        return ((Number) this.mScrollDownLayoutMinOffset.getValue()).intValue();
    }

    private final boolean sk() {
        return r10.d.H0().L0(this.mDeviceIdMD5);
    }

    private final void sl() {
        RobotMapExceptionBottomFragment robotMapExceptionBottomFragmentA = RobotMapExceptionBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotMapExceptionBottomFragmentA.kd(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotDetailViewModel tj() {
        return (RobotDetailViewModel) this.mViewModel.getValue();
    }

    private final boolean tk() {
        return r10.d.H0().M0(this.mDeviceIdMD5);
    }

    @SuppressLint({"InflateParams"})
    private final void tl(View view) {
        PopupWindow popupWindow = this.mMorePopupMenu;
        if (popupWindow != null && popupWindow.isShowing()) {
            return;
        }
        boolean zC = kotlin.jvm.internal.j.c(tj().l6().getValue(), Boolean.TRUE);
        boolean z11 = !tj().getIsOnlyUser();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_robot_detail_more_popup, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.layout_robot_detail_popup_map);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(zC ? 0 : 8);
        }
        PopupWindow popupWindow2 = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow2.setContentView(viewInflate);
        popupWindow2.setElevation(va0.a.r(4, this));
        popupWindow2.setOutsideTouchable(true);
        popupWindow2.setAnimationStyle(R.style.popupAnim);
        this.mMorePopupMenu = popupWindow2;
        final boolean zY6 = tj().y6();
        Boolean value = tj().z5().getValue();
        Boolean bool = Boolean.FALSE;
        final boolean z12 = kotlin.jvm.internal.j.c(value, bool) && !zY6;
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_robot_detail_popup_map);
        textView.setTextColor(z12 ? ContextCompat.getColor(this, R.color.black) : ContextCompat.getColor(this, R.color.common_dark_menu_disable));
        this.mMapManagerBtnTextInPopup = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_robot_detail_popup_remote_control);
        textView2.setTextColor(zY6 ? ContextCompat.getColor(this, R.color.common_dark_menu_disable) : ContextCompat.getColor(this, R.color.black));
        this.mRemoteControlBtnTextInPopup = textView2;
        View viewFindViewById2 = viewInflate.findViewById(R.id.layout_robot_detail_popup_map);
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.detail.view.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RobotDetailActivity.ul(this.f47098a, z12, zY6, view2);
            }
        });
        this.mMapManagerBtnInPopup = viewFindViewById2;
        viewInflate.findViewById(R.id.layout_robot_detail_popup_schedule).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.detail.view.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RobotDetailActivity.wl(this.f47104a, view2);
            }
        });
        viewInflate.findViewById(R.id.layout_robot_detail_popup_report).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.detail.view.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RobotDetailActivity.xl(this.f47107a, view2);
            }
        });
        viewInflate.findViewById(R.id.layout_robot_detail_popup_settings).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.detail.view.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RobotDetailActivity.yl(this.f47110a, view2);
            }
        });
        Boolean value2 = tj().q3().getValue();
        if (value2 != null) {
            bool = value2;
        }
        boolean zBooleanValue = bool.booleanValue();
        View showMorePopupMenu$lambda$53 = viewInflate.findViewById(R.id.iv_red_point);
        kotlin.jvm.internal.j.g(showMorePopupMenu$lambda$53, "showMorePopupMenu$lambda$53");
        showMorePopupMenu$lambda$53.setVisibility(zBooleanValue ? 0 : 8);
        this.mRedPointView = showMorePopupMenu$lambda$53;
        View showMorePopupMenu$lambda$56 = viewInflate.findViewById(R.id.layout_robot_detail_popup_remote_control);
        kotlin.jvm.internal.j.g(showMorePopupMenu$lambda$56, "showMorePopupMenu$lambda$56");
        showMorePopupMenu$lambda$56.setVisibility(z11 ? 0 : 8);
        showMorePopupMenu$lambda$56.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.detail.view.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RobotDetailActivity.zl(this.f47112a, zY6, view2);
            }
        });
        this.mRemoteControlBtnInPopup = showMorePopupMenu$lambda$56;
        PopupWindow popupWindow3 = this.mMorePopupMenu;
        if (popupWindow3 != null) {
            popupWindow3.showAsDropDown(view, va0.a.r(-20, this), va0.a.r(0, this), GravityCompat.END);
        }
    }

    private final void uj() {
        tj().n6().C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ul(RobotDetailActivity this$0, boolean z11, boolean z12, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mMorePopupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        if (z11) {
            this$0.vj();
        } else if (z12) {
            new TPLongMaterialDialogV2.Builder(this$0).setMessage(R.string.robot_creating_map_tips).m(R.string.share_device_share_device_got_it, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.detail.view.k1
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view2) {
                    RobotDetailActivity.vl(view2);
                }
            }).show();
        }
    }

    private final void vj() {
        RobotMapManageActivity.INSTANCE.a(this, this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vk(RobotDetailActivity this$0, View view) {
        ScheduleRule scheduleRule;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List<ScheduleRule> value = this$0.tj().H5().getValue();
        if (value == null || (scheduleRule = value.get(0)) == null) {
            return;
        }
        scheduleRule.setCancel(Boolean.TRUE);
        this$0.tj().u2(scheduleRule);
    }

    private final void wj() {
        RobotDetailViewModel robotDetailViewModelTj = tj();
        if (kotlin.jvm.internal.j.c(robotDetailViewModelTj.D6().getValue(), Boolean.TRUE)) {
            robotDetailViewModelTj.u7(true);
            return;
        }
        List<RobotErrorInfo> value = robotDetailViewModelTj.i5().getValue();
        if (value != null) {
            kotlin.jvm.internal.j.g(value, "value");
            RobotErrorInfo robotErrorInfo = (RobotErrorInfo) CollectionsKt___CollectionsKt.N(value);
            if (robotErrorInfo != null) {
                ll(robotErrorInfo);
            }
        }
    }

    private final void wk() {
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        activityRobotDetailBinding.f29107x4.post(new Runnable() { // from class: com.tplink.iot.robot.detail.view.r0
            @Override // java.lang.Runnable
            public final void run() {
                RobotDetailActivity.xk(this.f47095a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wl(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mMorePopupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        RobotScheduleListActivity.INSTANCE.a(this$0, this$0.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xj() {
        Fl();
        wk();
        if (this.mShowBuildMapHint && kotlin.jvm.internal.j.c(tj().z5().getValue(), Boolean.TRUE)) {
            Wk();
        }
        this.isLoadingDone = true;
        uk(tj().q3().getValue());
        Ej();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xk(final RobotDetailActivity this$0) {
        CustomCleanRuleInfo customCleanRuleInfo;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int i11 = this$0.mOpenCustomView;
        ActivityRobotDetailBinding activityRobotDetailBinding = null;
        numValueOf = null;
        Integer numValueOf = null;
        if (i11 != 1) {
            if (i11 == 0) {
                this$0.tj().z2(this$0.nj(0));
                ActivityRobotDetailBinding activityRobotDetailBinding2 = this$0.mBinding;
                if (activityRobotDetailBinding2 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityRobotDetailBinding = activityRobotDetailBinding2;
                }
                activityRobotDetailBinding.V2.f37910w.post(new Runnable() { // from class: com.tplink.iot.robot.detail.view.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        RobotDetailActivity.yk(this.f47066a);
                    }
                });
                return;
            }
            return;
        }
        ActivityRobotDetailBinding activityRobotDetailBinding3 = this$0.mBinding;
        if (activityRobotDetailBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding3 = null;
        }
        activityRobotDetailBinding3.f29107x4.setToClosed();
        List<CustomCleanRuleInfo> value = this$0.tj().j3().getValue();
        if (value != null && (customCleanRuleInfo = value.get(0)) != null) {
            numValueOf = Integer.valueOf(customCleanRuleInfo.getId());
        }
        this$0.mSelectedCustomCleanRuleId = numValueOf;
        this$0.tj().z2(this$0.nj(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xl(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mMorePopupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        RobotReportListActivity.INSTANCE.a(this$0, this$0.mDeviceIdMD5);
    }

    private final void yj() {
        ActivityRobotDetailBinding activityRobotDetailBinding = this.mBinding;
        if (activityRobotDetailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotDetailBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityRobotDetailBinding.f29076i1, AppEnvironment.ALPHA, 1.0f, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yk(RobotDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Uk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yl(RobotDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mMorePopupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        RobotSettingsActivity.INSTANCE.a(this$0, this$0.mDeviceIdMD5);
    }

    private final void zj(Intent intent) {
        Intent intent2 = intent == null ? getIntent() : intent;
        String stringExtra = intent2 != null ? intent2.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        Intent intent3 = intent == null ? getIntent() : intent;
        this.mOpenCustomView = intent3 != null ? intent3.getIntExtra("KEY_OPEN_CUSTOM", -1) : -1;
        if (intent == null) {
            intent = getIntent();
        }
        this.mShowBuildMapHint = intent != null ? intent.getBooleanExtra("KEY_START_MAPPING_PROCESS", false) : false;
    }

    private final void zk() {
        r10.d.H0().R0(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zl(RobotDetailActivity this$0, boolean z11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.mMorePopupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        if (z11) {
            new TPLongMaterialDialogV2.Builder(this$0).setMessage(R.string.robot_unable_to_remote_control_by_mapping_tips).m(R.string.share_device_share_device_got_it, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.robot.detail.view.j1
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view2) {
                    RobotDetailActivity.Al(view2);
                }
            }).show();
        } else if (this$0.tj().B5().getValue() instanceof CleanState) {
            this$0.dl();
        } else {
            RobotRemoteControlActivity.f48088z.a(this$0, this$0.mDeviceIdMD5);
        }
    }

    @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.b
    public void D8() {
        RobotMopLevelGuidanceBottomFragment robotMopLevelGuidanceBottomFragmentA = RobotMopLevelGuidanceBottomFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        robotMopLevelGuidanceBottomFragmentA.Zc(supportFragmentManager);
    }

    @Override // com.tplink.iot.robot.widget.RobotMapShortcutListView.c
    public void Ff(String mapId) {
        kotlin.jvm.internal.j.h(mapId, "mapId");
    }

    @Override // com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment.b
    public void fc(String ruleName, List<RobotCleanRoomInfo> cleanRoomList) {
        kotlin.jvm.internal.j.h(ruleName, "ruleName");
        kotlin.jvm.internal.j.h(cleanRoomList, "cleanRoomList");
        RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragment = this.mAddCustomCleanFragment;
        if (robotAddCustomCleanBottomFragment != null) {
            robotAddCustomCleanBottomFragment.dismissAllowingStateLoss();
        }
        tj().i2(ruleName, cleanRoomList);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1) {
            if (i11 != 100) {
                if (i11 != 101) {
                    return;
                }
                tj().S6(false);
            } else if (intent != null) {
                Boolean boolValueOf = Boolean.valueOf(intent.getBooleanExtra("intent_flag_delete_custom_clean_rule", false));
                if (!boolValueOf.booleanValue()) {
                    boolValueOf = null;
                }
                if (boolValueOf != null) {
                    boolValueOf.booleanValue();
                    this.mSelectedCustomCleanRuleId = null;
                    kj(RobotCleanModeType.RoomType.INSTANCE);
                }
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RobotDetailViewModel robotDetailViewModelTj = tj();
        if (kotlin.jvm.internal.j.c(robotDetailViewModelTj.a6().getValue(), Boolean.TRUE)) {
            robotDetailViewModelTj.u7(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer mapId;
        String string;
        Integer id2;
        String string2;
        ActivityRobotDetailBinding activityRobotDetailBinding = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_pull_up_down) {
            Kl();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_robot_detail_more) {
            tl(view);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only) {
            if (tj().k6()) {
                RobotCloudConnectStateActivity.INSTANCE.a(this, this.mDeviceIdMD5);
                return;
            }
            return;
        }
        int iIntValue = 0;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_main_controller) {
            RobotState value = tj().B5().getValue();
            if (value instanceof CleanState) {
                Il(true);
                return;
            }
            if (value instanceof BuildMapState) {
                RobotUtils.t(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity.onClick.1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        RobotDetailActivity.this.tj().p8(true).C();
                    }
                });
                return;
            }
            if (value instanceof StandbyState ? true : value instanceof BuildMapDoneState) {
                El();
                return;
            }
            if (value instanceof GotoChargeState ? true : value instanceof AtBaseState) {
                if (tj().w6() && tj().H6()) {
                    Il(false);
                    return;
                } else {
                    El();
                    return;
                }
            }
            if (value instanceof PauseState) {
                Il(false);
                return;
            } else {
                if (value instanceof CollectDustState) {
                    new TPMaterialDialogV3.Builder(this).setMessage(R.string.robot_clean_after_collect_dust_done_tips).m(R.string.common_ok).show();
                    return;
                }
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_secondary_controller) {
            RobotState value2 = tj().B5().getValue();
            if (value2 instanceof StandbyState) {
                uj();
                return;
            }
            if (value2 instanceof CleanState ? true : value2 instanceof PauseState) {
                bl();
                return;
            }
            if (!(value2 instanceof AtBaseState)) {
                if (value2 instanceof GotoChargeState ? true : value2 instanceof BuildMapDoneState) {
                    tj().e8();
                    return;
                }
                return;
            } else {
                if (kotlin.jvm.internal.j.c(tj().E6().getValue(), Boolean.TRUE)) {
                    Zk();
                    return;
                }
                RobotUtils robotUtils = RobotUtils.f48893a;
                String string3 = getString(R.string.robot_already_in_charge_tips);
                kotlin.jvm.internal.j.g(string3, "getString(R.string.robot_already_in_charge_tips)");
                RobotUtils.z(robotUtils, this, string3, false, 4, null);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_init_robot_map) {
            Wk();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_stop_build_map) {
            RobotUtils.f48893a.r(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity.onClick.2
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    RobotDetailActivity.this.tj().M7();
                }
            });
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_pause_build_map) {
            final boolean z11 = tj().B5().getValue() instanceof BuildMapState;
            if (z11) {
                RobotUtils.t(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity.onClick.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        RobotDetailActivity.this.tj().l8(z11);
                    }
                });
                return;
            } else {
                tj().l8(z11);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_add_new_clean_area) {
            ViewGroup viewGroup = this.mMainMapViewContainer;
            if (viewGroup != null) {
                tj().h2(viewGroup, RobotMapViewItem.CLEAN_AREA);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_map_manager_shortcut) {
            Dl(true);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.layout_robot_map_manager_panel_bg) || (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_map_Manager_panel_close)) {
            Dl(false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_map_manager_title) {
            Dl(false);
            vj();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_clean_times_shortcut) {
            RobotCleanConfig value3 = tj().t3().getValue();
            if (value3 != null) {
                tj().y2(RobotCleanConfigType.TYPE_CLEAN_TIMES, (value3.getCleanTimes() % 3) + 1);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_clean_report) {
            CleanRecord cleanRecordF4 = tj().F4();
            if (cleanRecordF4 != null) {
                tj().u6();
                Integer value4 = tj().V2().getValue();
                if (value4 != null) {
                    kotlin.jvm.internal.j.g(value4, "mViewModel.areaUnitLiveData.value ?: 0");
                    iIntValue = value4.intValue();
                }
                cleanRecordF4.setAreaUnit(iIntValue);
                RobotReportDetailActivity.INSTANCE.a(this, this.mDeviceIdMD5, cleanRecordF4);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_home_clean_mode_advanced_switch) {
            Jl();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_advanced_clean_order) {
            RobotAdvancedCleanConfigActivity.INSTANCE.a(this, this.mDeviceIdMD5, 1, 101);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_advanced_clean_preferences) {
            RobotAdvancedCleanConfigActivity.INSTANCE.a(this, this.mDeviceIdMD5, 2, 101);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_edit_custom_clean_rule) {
            CustomCleanRuleData value5 = tj().K5().getValue();
            if (value5 == null || (mapId = value5.getMapId()) == null || (string = mapId.toString()) == null || (id2 = value5.getId()) == null || (string2 = id2.toString()) == null) {
                return;
            }
            RobotCustomCleanDetailActivity.INSTANCE.a(this, this.mDeviceIdMD5, string, string2, 100);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_error_info) {
            wj();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_error_status_close) {
            tj().K2(0);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_show_robot_error_status_back) {
            tj().u7(false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_do_not_disturb_info) {
            RobotDoNotDisturbModeActivity.INSTANCE.a(this, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_do_not_disturb_status_close) {
            tj().J2();
            r10.d.H0().d2(this.mDeviceIdMD5, false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_cancel_cleaning) {
            BottomActionSheet.a aVar = new BottomActionSheet.a(this);
            String string4 = getString(R.string.robot_schedule_cancel_confirm);
            kotlin.jvm.internal.j.g(string4, "getString(R.string.robot_schedule_cancel_confirm)");
            BottomActionSheet bottomActionSheetC = aVar.h(string4).a(new fz.a(R.string.action_yes, R.color.common_iot_main_blue, new View.OnClickListener() { // from class: com.tplink.iot.robot.detail.view.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RobotDetailActivity.vk(this.f47081a, view2);
                }
            })).d(new fz.a(R.string.action_no, R.color.common_iot_main_blue, null)).e(false).f(false).c();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            bottomActionSheetC.showSingle(supportFragmentManager);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_maintenance_info) {
            RobotMaintenanceActivity.INSTANCE.a(this, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_maintenance_close) {
            tj().L2();
            r10.d.H0().e2(this.mDeviceIdMD5, false);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.view_scroll_down_layout_bg) {
            ActivityRobotDetailBinding activityRobotDetailBinding2 = this.mBinding;
            if (activityRobotDetailBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityRobotDetailBinding = activityRobotDetailBinding2;
            }
            activityRobotDetailBinding.f29107x4.o();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_detail_init_failed_try_again) {
            nl();
            tj().d7();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tab_robot_clean_mode_0) {
            kj(nj(0));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tab_robot_clean_mode_1) {
            kj(nj(1));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tab_robot_clean_mode_2) {
            kj(nj(2));
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.layout_about_map) {
            if (numValueOf != null && numValueOf.intValue() == R.id.iv_about_map_close) {
                ActivityRobotDetailBinding activityRobotDetailBinding3 = this.mBinding;
                if (activityRobotDetailBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityRobotDetailBinding = activityRobotDetailBinding3;
                }
                activityRobotDetailBinding.f29099v2.setVisibility(8);
                r10.d.H0().X0();
                return;
            }
            return;
        }
        RobotAboutMapBottomFragment robotAboutMapBottomFragmentA = RobotAboutMapBottomFragment.INSTANCE.a(new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotDetailActivity.onClick.8
            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                r10.d.H0().X0();
            }
        });
        this.robotAboutMapBottomFragment = robotAboutMapBottomFragmentA;
        if (robotAboutMapBottomFragmentA != null) {
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager2, "supportFragmentManager");
            robotAboutMapBottomFragmentA.rd(supportFragmentManager2);
        }
        ActivityRobotDetailBinding activityRobotDetailBinding4 = this.mBinding;
        if (activityRobotDetailBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityRobotDetailBinding = activityRobotDetailBinding4;
        }
        activityRobotDetailBinding.f29099v2.setVisibility(8);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Aj(this, null, 1, null);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_robot_detail);
        ActivityRobotDetailBinding activityRobotDetailBinding = (ActivityRobotDetailBinding) contentView;
        activityRobotDetailBinding.setLifecycleOwner(this);
        activityRobotDetailBinding.d(this);
        activityRobotDetailBinding.e(tj());
        this.mMainCleanConfigView = activityRobotDetailBinding.V2.W;
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityR…MapCleanSetting\n        }");
        this.mBinding = activityRobotDetailBinding;
        initView();
        Bj();
        Fj();
        nl();
        this.mDrawMapViewDone = false;
        tj().q7(null);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        zj(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        tj().d8();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        Fl();
        Ll(kotlin.jvm.internal.j.c(tj().c6().getValue(), Boolean.TRUE));
        Ej();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ViewGroup viewGroup = this.mMainMapViewContainer;
        if (viewGroup != null) {
            ra0.b.V(this.mDeviceIdMD5, viewGroup, pj());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        RobotDetailViewModel robotDetailViewModelTj = tj();
        robotDetailViewModelTj.d7();
        robotDetailViewModelTj.K7();
        robotDetailViewModelTj.F7();
        robotDetailViewModelTj.k7(false);
        yj();
        rk();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ra0.b.Y(this.mDeviceIdMD5);
        ra0.b.X(this.mDeviceIdMD5);
        Ll(false);
        Hl();
    }

    @Override // com.tplink.iot.robot.widget.RobotFirstCleanGuidanceBottomFragment.b
    public void sa() {
        El();
    }

    /* JADX INFO: compiled from: RobotDetailActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/robot/detail/view/RobotDetailActivity$b", "Lcom/yinglan/scrolllayout/ScrollLayout$f;", "Lcom/yinglan/scrolllayout/ScrollLayout$Status;", "currentStatus", "Lpf0/j;", "a", "", "currentProgress", "b", "", "top", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ScrollLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActivityRobotDetailBinding f47029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotDetailActivity f47030b;

        b(ActivityRobotDetailBinding activityRobotDetailBinding, RobotDetailActivity robotDetailActivity) {
            this.f47029a = activityRobotDetailBinding;
            this.f47030b = robotDetailActivity;
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status currentStatus) {
            kotlin.jvm.internal.j.h(currentStatus, "currentStatus");
            if (currentStatus == ScrollLayout.Status.OPENED) {
                this.f47029a.f29070e5.setClickable(false);
            } else if (currentStatus == ScrollLayout.Status.CLOSED) {
                this.f47030b.tj().g7();
                this.f47029a.f29070e5.setClickable(true);
            }
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void b(float f11) {
            ActivityRobotDetailBinding activityRobotDetailBinding = this.f47030b.mBinding;
            if (activityRobotDetailBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityRobotDetailBinding = null;
            }
            RobotDetailActivity robotDetailActivity = this.f47030b;
            activityRobotDetailBinding.f29070e5.setAlpha(1 - f11);
            if (((int) f11) == 1) {
                activityRobotDetailBinding.f29070e5.setClickable(false);
            }
            ImageView imageView = activityRobotDetailBinding.H;
            imageView.setY(((int) (((double) robotDetailActivity.sj()) - (((double) imageView.getHeight()) * 0.6d))) + ((((robotDetailActivity.mScrollDownLayoutMaxOffset - imageView.getHeight()) - va0.a.r(50, robotDetailActivity)) - r2) * f11));
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void c(int i11) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Al(View view) {
    }

    private final void Dl(boolean z11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gl(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kl(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uk(Boolean needToUpdate) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vl(View view) {
    }
}
