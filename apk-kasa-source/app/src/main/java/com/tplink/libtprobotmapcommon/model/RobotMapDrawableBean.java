package com.tplink.libtprobotmapcommon.model;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotMapResolutionUnitType;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.enumclass.RobotPathPointType;
import com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.w;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: RobotMapDrawableBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 â\u00012\u00020\u0001:\u0001'B7\u0012\u0007\u0010Ç\u0001\u001a\u00020S\u0012\u0007\u0010È\u0001\u001a\u00020\u0005\u0012\b\u0010Ë\u0001\u001a\u00030É\u0001\u0012\u0007\u0010Ì\u0001\u001a\u00020\u0005\u0012\u0007\u0010Í\u0001\u001a\u00020\u0005¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\rH\u0002J\u0018\u0010!\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002J0\u0010'\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0010\u0010(\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0002J(\u0010-\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0002J\u0014\u00100\u001a\u0004\u0018\u00010\u001f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f01H\u0002J\u0010\u00104\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\u0000J\u0006\u00105\u001a\u00020\u0000J\u0006\u00106\u001a\u00020\u001fJ\u0006\u00107\u001a\u00020\u001fJ\u0006\u00108\u001a\u00020\u001fJ\u0014\u0010:\u001a\u00020\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f01J\u0014\u0010;\u001a\u00020\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f01J\u0014\u0010<\u001a\u00020\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001f01J\u0014\u0010>\u001a\u00020\u00022\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001f01J\u0014\u0010?\u001a\u00020\u00022\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001f01J\u0010\u0010B\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010@J\u0006\u0010C\u001a\u00020\u0002J\u0006\u0010D\u001a\u00020\u0002J\u0006\u0010E\u001a\u00020\u0002J\u0010\u0010G\u001a\u00020\u00022\b\u0010F\u001a\u0004\u0018\u00010.J\u000e\u0010J\u001a\u00020\u00022\u0006\u0010I\u001a\u00020HJ\u000e\u0010K\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010L\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010M\u001a\u00020\u0005J\b\u0010N\u001a\u0004\u0018\u00010\u0007J#\u0010Q\u001a\u0004\u0018\u00010\r2\u0006\u0010O\u001a\u00020\u00052\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bQ\u0010RJ\u0010\u0010T\u001a\u0004\u0018\u00010S2\u0006\u0010O\u001a\u00020\u0005J\u0017\u0010U\u001a\u0004\u0018\u00010\r2\u0006\u0010O\u001a\u00020\u0005¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u0004\u0018\u00010\r2\u0006\u0010W\u001a\u00020\u0007¢\u0006\u0004\bX\u0010YJ\u000e\u0010Z\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u0007J\u000e\u0010[\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u0007J\u0016\u0010]\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020\rJ\u0006\u0010^\u001a\u00020\u0002J\u0006\u0010_\u001a\u00020\u0002J\u0016\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00050`2\b\u0010A\u001a\u0004\u0018\u00010@J\u0006\u0010b\u001a\u00020\rJ\u000e\u0010d\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u001fJ\u000e\u0010e\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u001fJ\u000e\u0010f\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u001fJ\u000e\u0010g\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u001fJ\u000e\u0010h\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u001fJ\u0006\u0010i\u001a\u00020\u0002J\u0006\u0010j\u001a\u00020\u0002J\u0010\u0010k\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010.J\u0010\u0010l\u001a\u0004\u0018\u00010S2\u0006\u0010\"\u001a\u00020\u001dJ&\u0010r\u001a\u0004\u0018\u00010q2\b\u0010m\u001a\u0004\u0018\u00010S2\u0006\u0010n\u001a\u00020\r2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010oJ$\u0010s\u001a\n\u0012\u0004\u0012\u00020q\u0018\u0001012\b\b\u0002\u0010n\u001a\u00020\r2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010oJ\u0016\u0010u\u001a\u00020\u00022\u000e\u0010t\u001a\n\u0012\u0004\u0012\u00020q\u0018\u000101J\f\u0010v\u001a\b\u0012\u0004\u0012\u00020S01J \u0010x\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020S0w012\u0006\u0010p\u001a\u00020oJ\u001a\u0010z\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020y0w\u0018\u000101J\u0016\u0010}\u001a\u00020\u00022\u0006\u0010m\u001a\u00020S2\u0006\u0010|\u001a\u00020{J\"\u0010\u007f\u001a\u00020\u00022\u001a\u0010~\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020{0w\u0018\u000101J\u0018\u0010\u0081\u0001\u001a\u00020\u00022\u000f\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020S\u0018\u000101J\u0007\u0010\u0082\u0001\u001a\u00020\u0002J\u0018\u0010\u0084\u0001\u001a\u00020\u00022\u000f\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000101J\u0019\u0010\u0085\u0001\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010\u001b\u001a\u00020\rJ\u0007\u0010\u0086\u0001\u001a\u00020SJ\u0007\u0010\u0087\u0001\u001a\u00020\u0005J\u0007\u0010\u0088\u0001\u001a\u00020\u001fJ\u0007\u0010\u0089\u0001\u001a\u00020\rJ\u0007\u0010\u008a\u0001\u001a\u00020\u0005J\u0007\u0010\u008b\u0001\u001a\u00020\u0005J\u0007\u0010\u008c\u0001\u001a\u00020\u0005J\u0007\u0010\u008d\u0001\u001a\u00020\u0005J\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u001fJ\u001b\u0010\u0091\u0001\u001a\u00020\u00022\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001fJ\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010yJ\u000f\u0010\u0094\u0001\u001a\u00020\u00022\u0006\u0010c\u001a\u00020yJ\u001b\u0010\u0095\u0001\u001a\u00020\u00022\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u000e\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u000101J\u000e\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u000101J\u000e\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u000101J\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001J#\u0010\u009d\u0001\u001a\u00020\u00022\u001a\u0010\u009c\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020y\u0012\u0005\u0012\u00030\u009b\u00010w01J\u0007\u0010\u009e\u0001\u001a\u00020\u0005J\u0016\u0010 \u0001\u001a\u00020\u00022\r\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u001201J\u000f\u0010¡\u0001\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u000101J\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120¢\u0001J\u0013\u0010¤\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020y0101J\u0016\u0010¦\u0001\u001a\u00020\u00022\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u001801J\u000f\u0010§\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000101J\u000e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¢\u0001J\u000e\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¢\u0001J\u000f\u0010ª\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000101J\u000e\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¢\u0001J\u0016\u0010\u00ad\u0001\u001a\u00020\u00022\r\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u000701J\u000f\u0010®\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u000101J\u0007\u0010¯\u0001\u001a\u00020\rJ\u000f\u0010°\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u000101J\u0019\u0010±\u0001\u001a\u00020\u00022\u0007\u0010\u0090\u0001\u001a\u00020\u00052\u0007\u0010\u008e\u0001\u001a\u00020\u0005J\n\u0010²\u0001\u001a\u0005\u0018\u00010\u0096\u0001J\u0007\u0010³\u0001\u001a\u00020HJ\u000f\u0010´\u0001\u001a\u00020\u00022\u0006\u0010I\u001a\u00020HJ\u0007\u0010µ\u0001\u001a\u00020SJ\u000e\u0010·\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u000101J\u0017\u0010¹\u0001\u001a\u00020\u00022\u000e\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u000101J\u0007\u0010º\u0001\u001a\u00020\u0005J\u0010\u0010¼\u0001\u001a\u00020\u00022\u0007\u0010»\u0001\u001a\u00020\u0005J\u0012\u0010¾\u0001\u001a\u00020\u00022\t\u0010½\u0001\u001a\u0004\u0018\u00010SJ\t\u0010¿\u0001\u001a\u0004\u0018\u00010SJ\u0011\u0010À\u0001\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u0012J\u000f\u0010Â\u0001\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012J\u0011\u0010Ã\u0001\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\t\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0018J\u000f\u0010Å\u0001\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018R\u0016\u0010Ç\u0001\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010Æ\u0001R\u0016\u0010È\u0001\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010§\u0001R\u0017\u0010Ë\u0001\u001a\u00030É\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bf\u0010Ê\u0001R\u0016\u0010Ì\u0001\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bk\u0010§\u0001R\u0016\u0010Í\u0001\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\be\u0010§\u0001R\u0018\u0010Î\u0001\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010Æ\u0001R\u001b\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b(\u0010Ð\u0001R\u0018\u0010Ó\u0001\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001a\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0017\u0010§\u0001R\u0018\u0010Õ\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010§\u0001R\u0018\u0010Ö\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010§\u0001R\u0018\u0010×\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010§\u0001R\u0018\u0010Ø\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010§\u0001R\u001a\u0010Ù\u0001\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000e\u0010Æ\u0001R\u001b\u0010Û\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010Ú\u0001R \u0010Ý\u0001\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0006\u0010Ü\u0001R \u0010Þ\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0004\u0010Ü\u0001R \u0010ß\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0003\u0010Ü\u0001R \u0010à\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010Ü\u0001R \u0010ä\u0001\u001a\u00030\u0099\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bi\u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001R \u0010å\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b2\u0010Ü\u0001R\u001c\u0010æ\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010Ú\u0001R\u001f\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030¶\u00010¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010Ü\u0001R\u001b\u0010é\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010è\u0001R\u001b\u0010ë\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010ê\u0001R\u001b\u0010í\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010ì\u0001R\u001b\u0010ï\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010î\u0001R \u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010Ü\u0001R \u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010Ü\u0001R \u0010ò\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010Ü\u0001R \u0010ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010Ü\u0001R\u001f\u0010ô\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010Ü\u0001R!\u0010õ\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010Ü\u0001R \u0010ø\u0001\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010á\u0001\u001a\u0006\bö\u0001\u0010÷\u0001R \u0010û\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b§\u0001\u0010á\u0001\u001a\u0006\bù\u0001\u0010ú\u0001R@\u0010\u0080\u0002\u001a\"\u0012\u0004\u0012\u00020S\u0012\u0005\u0012\u00030\u0096\u00010ü\u0001j\u0010\u0012\u0004\u0012\u00020S\u0012\u0005\u0012\u00030\u0096\u0001`ý\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010á\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R?\u0010\u0082\u0002\u001a\"\u0012\u0004\u0012\u00020S\u0012\u0005\u0012\u00030\u0096\u00010ü\u0001j\u0010\u0012\u0004\u0012\u00020S\u0012\u0005\u0012\u00030\u0096\u0001`ý\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bN\u0010á\u0001\u001a\u0006\b\u0081\u0002\u0010ÿ\u0001R@\u0010\u0084\u0002\u001a\"\u0012\u0004\u0012\u00020S\u0012\u0005\u0012\u00030\u0096\u00010ü\u0001j\u0010\u0012\u0004\u0012\u00020S\u0012\u0005\u0012\u00030\u0096\u0001`ý\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010á\u0001\u001a\u0006\b\u0083\u0002\u0010ÿ\u0001¨\u0006\u0087\u0002"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "", "Lpf0/j;", "r", "q", "", "p", "Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "roomDrawableBean", "E0", "(Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;)Ljava/lang/Integer;", "Lcom/tplink/libtprobotmapcommon/model/viewitem/c;", "divider", "", "n", "H0", "o", "l", "Lcom/tplink/libtprobotmapcommon/model/viewitem/d;", "virtualWall", "m", "I0", "j", "i", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean;", "area", "h", "moveCenter", "F0", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean$Companion$RobotAreaCategory;", "category", "Landroid/graphics/Point;", "center", "b", "areaCategory", "startX", "startY", "endX", "endY", "a", "g", "xA", "yA", "xB", "yB", "f", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "item", "F", "", "u", "oldDrawableBean", "p1", "s", "Y", ExifInterface.LONGITUDE_WEST, "X", "spacePointList", "j1", "m1", "z1", "barrierPointList", "Y0", "s1", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "operation", "w0", "K0", "N0", "J0", "robotMapViewItem", "T0", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", "S0", "j0", "g0", "n0", "K", FirebaseAnalytics.Param.INDEX, "maxSelectNum", "q1", "(ILjava/lang/Integer;)Ljava/lang/Boolean;", "", "p0", "U0", "(I)Ljava/lang/Boolean;", "room", "V0", "(Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;)Ljava/lang/Boolean;", "B0", "z0", "selected", "g1", "M0", "L0", "Lze0/q;", "k", "o1", "point", "C0", "e", "c", "O0", "R0", "t", "Q0", "d", "P0", "roomId", "useRealName", "Landroid/content/Context;", "context", "Lcom/tplink/libtprobotmapcommon/model/e;", "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "roomInfoList", "v1", "l0", "Lkotlin/Pair;", "m0", "Landroid/graphics/PointF;", "h0", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "config", "y1", "cleanRooms", "u1", "roomIdList", "w1", "x1", "areaList", "t1", "G0", "R", ExifInterface.GPS_DIRECTION_TRUE, "b0", "y0", "d0", "a0", "v0", "J", "y", "", "x", "Z0", "f0", "c0", "e1", "d1", "Lcom/tplink/libtprobotmapcommon/model/a;", "q0", "t0", "Lcom/tplink/libtprobotmapcommon/model/viewitem/b;", "Z", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotPathPointType;", "pointList", "c1", "e0", "wallList", "n1", "u0", "", "G", "H", "exclusionAreaList", "b1", "I", ExifInterface.LONGITUDE_EAST, "D", "z", "C", "roomList", "f1", "i0", "A0", "B", "l1", "s0", "v", "W0", ExifInterface.LATITUDE_SOUTH, "Lcom/tplink/libtprobotmapcommon/model/viewitem/a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "list", "a1", "w", "areaUnit", "X0", "pathId", "k1", "r0", "i1", "o0", "D0", "h1", "k0", "x0", "Ljava/lang/String;", "mMapId", "mMapResolution", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;", "mMapResolutionUnit", "mRealOriginX", "mRealOriginY", "mMapName", "Lcom/tplink/libtprobotmapcommon/model/Robot;", "Lcom/tplink/libtprobotmapcommon/model/Robot;", "mRobot", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "mAngle", "mMinX", "mMaxX", "mMinY", "mMaxY", "mAreaUnit", "mTargetPathId", "Lcom/tplink/libtprobotmapcommon/model/a;", "mBaseStationPoint", "Ljava/util/List;", "mVirtualWallList", "mExclusionAreaList", "mDryAreaList", "mCleanAreaList", "Lpf0/f;", "M", "()Lcom/tplink/libtprobotmapcommon/model/viewitem/b;", "mPath", "mRoomList", "mTouchedLocation", "mCleanErrorPointList", "Lcom/tplink/libtprobotmapcommon/model/viewitem/d;", "mSelectedVirtualWall", "Lcom/tplink/libtprobotmapcommon/model/viewitem/AreaDrawableBean;", "mSelectedArea", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "mCurEditViewItem", "Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "mComposedRoomDrawableBean", "mEditVirtualWallList", "mEditExclusionAreaList", "mEditDryAreaList", "mEditCleanAreaList", "mSelectedRoomList", "mCleanRoomList", "O", "()Lcom/tplink/libtprobotmapcommon/model/viewitem/d;", "mRecordEditingVirtualWall", "N", "()Lcom/tplink/libtprobotmapcommon/model/viewitem/c;", "mRecordEditingRoomDivider", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "P", "()Ljava/util/HashMap;", "mSpacePoints", "Q", "mUndefinedPoints", "L", "mBarrierPoints", "<init>", "(Ljava/lang/String;ILcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;II)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapDrawableBean {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private RoomDrawableBean mComposedRoomDrawableBean;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private List<com.tplink.libtprobotmapcommon.model.viewitem.d> mEditVirtualWallList;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private List<AreaDrawableBean> mEditExclusionAreaList;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private List<AreaDrawableBean> mEditDryAreaList;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private List<AreaDrawableBean> mEditCleanAreaList;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private List<RoomDrawableBean> mSelectedRoomList;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private List<RoomDrawableBean> mCleanRoomList;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final f mRecordEditingVirtualWall;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final f mRecordEditingRoomDivider;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final f mSpacePoints;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final f mUndefinedPoints;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final f mBarrierPoints;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mMapId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int mMapResolution;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final RobotMapResolutionUnitType mMapResolutionUnit;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mRealOriginX;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mRealOriginY;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mMapName;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Robot mRobot;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private RobotMapAngle mAngle;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mMinX;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int mMaxX;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mMinY;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int mMaxY;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int mAreaUnit;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String mTargetPathId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private a mBaseStationPoint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private List<com.tplink.libtprobotmapcommon.model.viewitem.d> mVirtualWallList;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private List<AreaDrawableBean> mExclusionAreaList;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private List<AreaDrawableBean> mDryAreaList;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private List<AreaDrawableBean> mCleanAreaList;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final f mPath;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private List<RoomDrawableBean> mRoomList;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private a mTouchedLocation;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final List<com.tplink.libtprobotmapcommon.model.viewitem.a> mCleanErrorPointList;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libtprobotmapcommon.model.viewitem.d mSelectedVirtualWall;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private AreaDrawableBean mSelectedArea;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private RobotMapViewItem mCurEditViewItem;

    /* JADX INFO: compiled from: RobotMapDrawableBean.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f71214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f71215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f71216d;

        static {
            int[] iArr = new int[RobotMapAngle.values().length];
            try {
                iArr[RobotMapAngle.ANGLE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_180.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotMapAngle.ANGLE_270.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f71213a = iArr;
            int[] iArr2 = new int[RobotMapEditOperation.values().length];
            try {
                iArr2[RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_EDIT_CARPET_AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_CUSTOM_AREA_CLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_SPLIT_ROOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_MERGE_ROOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[RobotMapEditOperation.OPERATION_SELECT_POSITION.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            f71214b = iArr2;
            int[] iArr3 = new int[RobotMapViewItem.values().length];
            try {
                iArr3[RobotMapViewItem.VIRTUAL_WALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[RobotMapViewItem.EXCLUSION_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[RobotMapViewItem.DRY_AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[RobotMapViewItem.CLEAN_AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            f71215c = iArr3;
            int[] iArr4 = new int[AreaDrawableBean.Companion.RobotAreaCategory.values().length];
            try {
                iArr4[AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[AreaDrawableBean.Companion.RobotAreaCategory.DRY_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            f71216d = iArr4;
        }
    }

    public RobotMapDrawableBean(String mMapId, int i11, RobotMapResolutionUnitType mMapResolutionUnit, int i12, int i13) {
        j.h(mMapId, "mMapId");
        j.h(mMapResolutionUnit, "mMapResolutionUnit");
        this.mMapId = mMapId;
        this.mMapResolution = i11;
        this.mMapResolutionUnit = mMapResolutionUnit;
        this.mRealOriginX = i12;
        this.mRealOriginY = i13;
        this.mMapName = "";
        this.mAngle = RobotMapAngle.ANGLE_0;
        this.mPath = kotlin.b.b(new yf0.a<com.tplink.libtprobotmapcommon.model.viewitem.b>() { // from class: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean$mPath$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final com.tplink.libtprobotmapcommon.model.viewitem.b invoke() {
                return new com.tplink.libtprobotmapcommon.model.viewitem.b();
            }
        });
        this.mCleanErrorPointList = new ArrayList();
        this.mEditVirtualWallList = new ArrayList();
        this.mEditExclusionAreaList = new ArrayList();
        this.mEditDryAreaList = new ArrayList();
        this.mEditCleanAreaList = new ArrayList();
        this.mSelectedRoomList = new ArrayList();
        this.mRecordEditingVirtualWall = kotlin.b.b(new yf0.a<com.tplink.libtprobotmapcommon.model.viewitem.d>() { // from class: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean$mRecordEditingVirtualWall$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final com.tplink.libtprobotmapcommon.model.viewitem.d invoke() {
                return new com.tplink.libtprobotmapcommon.model.viewitem.d(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
            }
        });
        this.mRecordEditingRoomDivider = kotlin.b.b(new yf0.a<com.tplink.libtprobotmapcommon.model.viewitem.c>() { // from class: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean$mRecordEditingRoomDivider$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final com.tplink.libtprobotmapcommon.model.viewitem.c invoke() {
                return new com.tplink.libtprobotmapcommon.model.viewitem.c();
            }
        });
        this.mSpacePoints = kotlin.b.b(new yf0.a<HashMap<String, a>>() { // from class: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean$mSpacePoints$2
            @Override // yf0.a
            public final HashMap<String, a> invoke() {
                return new HashMap<>();
            }
        });
        this.mUndefinedPoints = kotlin.b.b(new yf0.a<HashMap<String, a>>() { // from class: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean$mUndefinedPoints$2
            @Override // yf0.a
            public final HashMap<String, a> invoke() {
                return new HashMap<>();
            }
        });
        this.mBarrierPoints = kotlin.b.b(new yf0.a<HashMap<String, a>>() { // from class: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean$mBarrierPoints$2
            @Override // yf0.a
            public final HashMap<String, a> invoke() {
                return new HashMap<>();
            }
        });
    }

    private final Integer E0(RoomDrawableBean roomDrawableBean) {
        com.tplink.libtprobotmapcommon.model.viewitem.c mDivider = roomDrawableBean.getMDivider();
        if (mDivider == null) {
            return -8;
        }
        if (n(mDivider)) {
            return -15;
        }
        if (RoomDrawableBean.C(roomDrawableBean, mDivider.a(), null, 0, 6, null) || RoomDrawableBean.C(roomDrawableBean, mDivider.c(), null, 0, 6, null)) {
            return -16;
        }
        boolean z11 = false;
        if (roomDrawableBean.l() != null && (!r9.isEmpty())) {
            z11 = true;
        }
        return z11 ? null : -9;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[LOOP:0: B:14:0x0023->B:69:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[LOOP:2: B:31:0x0071->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[LOOP:4: B:48:0x00be->B:85:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.graphics.Point F(com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem r9) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean.F(com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem):android.graphics.Point");
    }

    private final void F0(AreaDrawableBean areaDrawableBean, boolean z11) {
        int i11 = 4000 / this.mMapResolution;
        int iMax = Math.max(0, (int) Math.ceil((this.mMinX - i11) - areaDrawableBean.getMStartX()));
        int iMax2 = Math.max(0, (int) Math.ceil((this.mMinY - i11) - areaDrawableBean.getMStartY()));
        float f11 = i11;
        int iMax3 = Math.max(0, (int) Math.ceil((areaDrawableBean.getMEndX() - this.mMaxX) - f11));
        int iMax4 = Math.max(0, (int) Math.ceil((areaDrawableBean.getMEndY() - this.mMaxY) - f11));
        if (!z11) {
            AreaDrawableBean.u(areaDrawableBean, iMax, iMax2, -iMax3, -iMax4, null, 16, null);
            return;
        }
        if (iMax > 0) {
            AreaDrawableBean.u(areaDrawableBean, iMax, 0, iMax, 0, null, 16, null);
        }
        if (iMax2 > 0) {
            AreaDrawableBean.u(areaDrawableBean, 0, iMax2, 0, iMax2, null, 16, null);
        }
        if (iMax3 > 0) {
            int i12 = -iMax3;
            AreaDrawableBean.u(areaDrawableBean, i12, 0, i12, 0, null, 16, null);
        }
        if (iMax4 > 0) {
            int i13 = -iMax4;
            AreaDrawableBean.u(areaDrawableBean, 0, i13, 0, i13, null, 16, null);
        }
    }

    private final void H0(com.tplink.libtprobotmapcommon.model.viewitem.c cVar) {
        if (n(cVar)) {
            cVar.e(N());
        } else {
            L0();
        }
    }

    private final void I0(com.tplink.libtprobotmapcommon.model.viewitem.d dVar) {
        if (m(dVar)) {
            dVar.n(O());
        } else {
            M0();
        }
    }

    private final HashMap<String, a> L() {
        return (HashMap) this.mBarrierPoints.getValue();
    }

    private final com.tplink.libtprobotmapcommon.model.viewitem.b M() {
        return (com.tplink.libtprobotmapcommon.model.viewitem.b) this.mPath.getValue();
    }

    private final com.tplink.libtprobotmapcommon.model.viewitem.c N() {
        return (com.tplink.libtprobotmapcommon.model.viewitem.c) this.mRecordEditingRoomDivider.getValue();
    }

    private final com.tplink.libtprobotmapcommon.model.viewitem.d O() {
        return (com.tplink.libtprobotmapcommon.model.viewitem.d) this.mRecordEditingVirtualWall.getValue();
    }

    private final HashMap<String, a> P() {
        return (HashMap) this.mSpacePoints.getValue();
    }

    private final HashMap<String, a> Q() {
        return (HashMap) this.mUndefinedPoints.getValue();
    }

    private final void a(AreaDrawableBean.Companion.RobotAreaCategory robotAreaCategory, int i11, int i12, int i13, int i14) {
        List<AreaDrawableBean> list;
        int i15 = b.f71216d[robotAreaCategory.ordinal()];
        if (i15 == 1) {
            list = this.mEditExclusionAreaList;
        } else if (i15 == 2) {
            list = this.mEditDryAreaList;
        } else {
            if (i15 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            list = this.mEditCleanAreaList;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(robotAreaCategory);
        sb2.append(list.size());
        sb2.append('1');
        AreaDrawableBean areaDrawableBean = new AreaDrawableBean(sb2.toString(), robotAreaCategory, i11, i12, i13, i14);
        list.add(0, areaDrawableBean);
        h1(areaDrawableBean);
    }

    private final void b(AreaDrawableBean.Companion.RobotAreaCategory robotAreaCategory, Point point) {
        int i11 = 1000 / this.mMapResolution;
        int i12 = point.x;
        int i13 = i11 / 2;
        int i14 = point.y;
        a(robotAreaCategory, i12 - i13, i14 - i13, i12 + i13, i14 + i13);
    }

    private final void f(int i11, int i12, int i13, int i14) {
        com.tplink.libtprobotmapcommon.model.viewitem.d dVar = new com.tplink.libtprobotmapcommon.model.viewitem.d(i11, i12, i13, i14);
        this.mEditVirtualWallList.add(0, dVar);
        i1(dVar);
    }

    private final void g(Point point) {
        int i11 = 1000 / this.mMapResolution;
        RobotMapAngle robotMapAngle = this.mAngle;
        boolean z11 = robotMapAngle == RobotMapAngle.ANGLE_90 || robotMapAngle == RobotMapAngle.ANGLE_270;
        int i12 = point.x;
        if (!z11) {
            i12 -= i11 / 2;
        }
        int i13 = point.y;
        if (z11) {
            i13 -= i11 / 2;
        }
        int i14 = point.x;
        if (!z11) {
            i14 += i11 / 2;
        }
        int i15 = point.y;
        if (z11) {
            i15 += i11 / 2;
        }
        f(i12, i13, i14, i15);
    }

    private final boolean h(AreaDrawableBean area) {
        return !va0.a.p((int) area.getMStartX(), (int) area.getMStartY(), (int) area.getMEndX(), (int) area.getMEndY(), this.mMinX, this.mMinY, this.mMaxX, this.mMaxY, 4000 / this.mMapResolution);
    }

    private final int i() {
        AreaDrawableBean areaDrawableBean = this.mSelectedArea;
        if (areaDrawableBean != null) {
            if (!(areaDrawableBean.getMCategory() == AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA)) {
                areaDrawableBean = null;
            }
            if (areaDrawableBean != null && h(areaDrawableBean)) {
                return -15;
            }
        }
        return 0;
    }

    private final int j() {
        Point pointD;
        if (this.mEditExclusionAreaList.isEmpty()) {
            return -12;
        }
        AreaDrawableBean areaDrawableBean = this.mSelectedArea;
        if (areaDrawableBean != null) {
            if (!(areaDrawableBean.getMCategory() == AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA)) {
                areaDrawableBean = null;
            }
            if (areaDrawableBean != null && h(areaDrawableBean)) {
                return -15;
            }
        }
        for (AreaDrawableBean areaDrawableBean2 : this.mEditExclusionAreaList) {
            a aVar = this.mBaseStationPoint;
            if (aVar != null && (pointD = aVar.d()) != null && areaDrawableBean2.a(pointD, 800 / T())) {
                return -2;
            }
        }
        return 0;
    }

    private final int l() {
        Point pointD;
        if (this.mEditVirtualWallList.isEmpty()) {
            return -11;
        }
        com.tplink.libtprobotmapcommon.model.viewitem.d dVar = this.mSelectedVirtualWall;
        if (dVar != null && m(dVar)) {
            return -15;
        }
        for (com.tplink.libtprobotmapcommon.model.viewitem.d dVar2 : this.mEditVirtualWallList) {
            a aVar = this.mBaseStationPoint;
            if (aVar != null && (pointD = aVar.d()) != null && dVar2.a(pointD, 800 / T())) {
                return -2;
            }
        }
        return 0;
    }

    private final boolean m(com.tplink.libtprobotmapcommon.model.viewitem.d virtualWall) {
        int i11 = (int) virtualWall.g().x;
        int i12 = (int) virtualWall.g().y;
        int i13 = (int) virtualWall.i().x;
        int i14 = (int) virtualWall.i().y;
        int i15 = 4000 / this.mMapResolution;
        return (va0.a.l(i11, i12, this.mMinX, this.mMinY, this.mMaxX, this.mMaxY, i15) && va0.a.l(i13, i14, this.mMinX, this.mMinY, this.mMaxX, this.mMaxY, i15)) ? false : true;
    }

    private final boolean n(com.tplink.libtprobotmapcommon.model.viewitem.c divider) {
        int i11 = (int) divider.a().x;
        int i12 = (int) divider.a().y;
        int i13 = (int) divider.c().x;
        int i14 = (int) divider.c().y;
        int i15 = 4000 / this.mMapResolution;
        return (va0.a.l(i11, i12, this.mMinX, this.mMinY, this.mMaxX, this.mMaxY, i15) && va0.a.l(i13, i14, this.mMinX, this.mMinY, this.mMaxX, this.mMaxY, i15)) ? false : true;
    }

    private final int o() {
        this.mComposedRoomDrawableBean = null;
        if (this.mSelectedRoomList.size() < 2) {
            return -14;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mSelectedRoomList);
        boolean z11 = false;
        while (arrayList.size() > 1) {
            int size = arrayList.size();
            int i11 = 0;
            boolean z12 = false;
            while (i11 < size) {
                int i12 = i11 + 1;
                int size2 = arrayList.size();
                for (int i13 = i12; i13 < size2; i13++) {
                    RoomDrawableBean.Companion companion = RoomDrawableBean.INSTANCE;
                    Object obj = arrayList.get(i11);
                    j.g(obj, "checkList[i]");
                    Object obj2 = arrayList.get(i13);
                    j.g(obj2, "checkList[j]");
                    RoomDrawableBean roomDrawableBeanA = companion.a((RoomDrawableBean) obj, (RoomDrawableBean) obj2);
                    if (roomDrawableBeanA != null) {
                        arrayList.remove(i13);
                        arrayList.remove(i11);
                        arrayList.add(roomDrawableBeanA);
                        z12 = true;
                    }
                    if (z12) {
                        break;
                    }
                }
                if (z12) {
                    break;
                }
                i11 = i12;
            }
            z11 = z12;
            if (!z11) {
                break;
            }
        }
        if (arrayList.size() == 1 && z11) {
            this.mComposedRoomDrawableBean = (RoomDrawableBean) arrayList.get(0);
        }
        return z11 ? 0 : -1;
    }

    private final int p() {
        RoomDrawableBean roomDrawableBeanK = K();
        if (roomDrawableBeanK == null) {
            return -8;
        }
        Integer numE0 = E0(roomDrawableBeanK);
        if (numE0 != null) {
            return numE0.intValue();
        }
        com.tplink.libtprobotmapcommon.model.viewitem.c mDivider = roomDrawableBeanK.getMDivider();
        if (mDivider == null) {
            return -8;
        }
        a aVar = this.mBaseStationPoint;
        if (aVar == null) {
            return 0;
        }
        if (!roomDrawableBeanK.B(aVar.getMPosition(), this.mAngle, 1)) {
            aVar = null;
        }
        return (aVar == null || va0.a.f(aVar.getMPosition(), mDivider.a(), mDivider.c()) >= 4.0d) ? 0 : -2;
    }

    private final void q() {
        L().clear();
    }

    private final void r() {
        P().clear();
    }

    public static /* synthetic */ Boolean r1(RobotMapDrawableBean robotMapDrawableBean, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            num = null;
        }
        return robotMapDrawableBean.q1(i11, num);
    }

    private final List<Point> u() {
        int i11 = (this.mMinX + this.mMaxX) / 2;
        int i12 = (this.mMinY + this.mMaxY) / 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Point(i11, i12));
        int i13 = b.f71213a[this.mAngle.ordinal()];
        int i14 = 1;
        if (i13 == 1) {
            while (i14 < 11) {
                arrayList.add(new Point(i11, (i14 * 5) + i12));
                i14++;
            }
        } else if (i13 == 2) {
            while (i14 < 11) {
                arrayList.add(new Point((i14 * 5) + i11, i12));
                i14++;
            }
        } else if (i13 == 3) {
            while (i14 < 11) {
                arrayList.add(new Point(i11, i12 - (i14 * 5)));
                i14++;
            }
        } else if (i13 == 4) {
            while (i14 < 11) {
                arrayList.add(new Point(i11 - (i14 * 5), i12));
                i14++;
            }
        }
        return arrayList;
    }

    public final List<com.tplink.libtprobotmapcommon.model.viewitem.a> A() {
        return this.mCleanErrorPointList;
    }

    public final boolean A0() {
        List<RoomDrawableBean> list = this.mRoomList;
        return list != null && (list.isEmpty() ^ true);
    }

    public final List<RoomDrawableBean> B() {
        return this.mCleanRoomList;
    }

    public final boolean B0(RoomDrawableBean room) {
        j.h(room, "room");
        List<RoomDrawableBean> list = this.mSelectedRoomList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (j.c(room.getMRoomId(), ((RoomDrawableBean) it.next()).getMRoomId())) {
                return true;
            }
        }
        return false;
    }

    public final List<AreaDrawableBean> C() {
        return this.mEditCleanAreaList;
    }

    public final boolean C0(Point point) {
        j.h(point, "point");
        return P().get(va0.a.t(point)) != null;
    }

    public final List<AreaDrawableBean> D() {
        return this.mEditDryAreaList;
    }

    public final boolean D0(com.tplink.libtprobotmapcommon.model.viewitem.d virtualWall) {
        j.h(virtualWall, "virtualWall");
        return j.c(virtualWall, this.mSelectedVirtualWall);
    }

    public final List<AreaDrawableBean> E() {
        return this.mEditExclusionAreaList;
    }

    public final List<com.tplink.libtprobotmapcommon.model.viewitem.d> G() {
        return this.mEditVirtualWallList;
    }

    public final void G0(RobotMapEditOperation robotMapEditOperation, boolean z11) {
        AreaDrawableBean areaDrawableBean;
        com.tplink.libtprobotmapcommon.model.viewitem.c mDivider;
        AreaDrawableBean areaDrawableBean2;
        int i11 = robotMapEditOperation == null ? -1 : b.f71214b[robotMapEditOperation.ordinal()];
        if (i11 == 1) {
            com.tplink.libtprobotmapcommon.model.viewitem.d dVar = this.mSelectedVirtualWall;
            if (dVar != null) {
                I0(dVar);
                return;
            }
            return;
        }
        if (i11 == 2) {
            AreaDrawableBean areaDrawableBean3 = this.mSelectedArea;
            if (areaDrawableBean3 != null) {
                areaDrawableBean = areaDrawableBean3.getMCategory() == AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA ? areaDrawableBean3 : null;
                if (areaDrawableBean != null) {
                    F0(areaDrawableBean, z11);
                    return;
                }
                return;
            }
            return;
        }
        if (i11 == 7) {
            RoomDrawableBean roomDrawableBeanK = K();
            if (roomDrawableBeanK == null || (mDivider = roomDrawableBeanK.getMDivider()) == null) {
                return;
            }
            H0(mDivider);
            return;
        }
        if (i11 == 9 && (areaDrawableBean2 = this.mSelectedArea) != null) {
            areaDrawableBean = areaDrawableBean2.getMCategory() == AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA ? areaDrawableBean2 : null;
            if (areaDrawableBean != null) {
                F0(areaDrawableBean, z11);
            }
        }
    }

    public final List<List<PointF>> H() {
        List<com.tplink.libtprobotmapcommon.model.viewitem.d> list = this.mEditVirtualWallList;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (com.tplink.libtprobotmapcommon.model.viewitem.d dVar : list) {
            arrayList.add(r.l(dVar.g(), dVar.i()));
        }
        return arrayList;
    }

    public final List<AreaDrawableBean> I() {
        return this.mExclusionAreaList;
    }

    public final int J() {
        int i11 = b.f71213a[this.mAngle.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            return d0();
        }
        return a0();
    }

    public final void J0() {
        this.mEditCleanAreaList.clear();
    }

    public final RoomDrawableBean K() {
        List<RoomDrawableBean> list = this.mSelectedRoomList;
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        return null;
    }

    public final void K0() {
        N0();
        this.mTouchedLocation = null;
        this.mEditVirtualWallList.clear();
        this.mEditExclusionAreaList.clear();
        J0();
    }

    public final void L0() {
        com.tplink.libtprobotmapcommon.model.viewitem.c mDivider;
        RoomDrawableBean roomDrawableBeanK = K();
        if (roomDrawableBeanK == null || (mDivider = roomDrawableBeanK.getMDivider()) == null) {
            return;
        }
        N().e(mDivider);
    }

    public final void M0() {
        com.tplink.libtprobotmapcommon.model.viewitem.d dVar = this.mSelectedVirtualWall;
        if (dVar != null) {
            O().n(dVar);
        }
    }

    public final void N0() {
        this.mSelectedRoomList.clear();
    }

    public final void O0(Point point) {
        j.h(point, "point");
        L().remove(va0.a.t(point));
    }

    public final String P0(AreaDrawableBean.Companion.RobotAreaCategory areaCategory) {
        List<AreaDrawableBean> list;
        j.h(areaCategory, "areaCategory");
        int i11 = b.f71216d[areaCategory.ordinal()];
        if (i11 == 1) {
            list = this.mEditExclusionAreaList;
        } else if (i11 == 2) {
            list = this.mEditDryAreaList;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            list = this.mEditCleanAreaList;
        }
        if (!(true ^ list.isEmpty())) {
            list = null;
        }
        if (list != null) {
            return list.remove(0).getId();
        }
        return null;
    }

    public final void Q0() {
        if (this.mEditVirtualWallList.size() > 0) {
            this.mEditVirtualWallList.remove(0);
        }
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final String getMMapId() {
        return this.mMapId;
    }

    public final void R0(Point point) {
        j.h(point, "point");
        P().remove(va0.a.t(point));
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final String getMMapName() {
        return this.mMapName;
    }

    public final void S0(RobotMapAngle angle) {
        j.h(angle, "angle");
        int i11 = b.f71213a[angle.ordinal()];
        if (i11 == 2) {
            this.mAngle = this.mAngle.clockwiseRotate();
        } else if (i11 == 3) {
            this.mAngle = this.mAngle.reverseRotate();
        } else {
            if (i11 != 4) {
                return;
            }
            this.mAngle = this.mAngle.anticlockwiseRotate();
        }
    }

    public final int T() {
        return this.mMapResolutionUnit == RobotMapResolutionUnitType.UNIT_TYPE_MM ? this.mMapResolution : this.mMapResolution * 10;
    }

    public final void T0(RobotMapViewItem robotMapViewItem) {
        int i11 = robotMapViewItem == null ? -1 : b.f71215c[robotMapViewItem.ordinal()];
        if (i11 == 1) {
            Iterator<com.tplink.libtprobotmapcommon.model.viewitem.d> it = this.mEditVirtualWallList.iterator();
            while (it.hasNext()) {
                it.next().k();
            }
            this.mVirtualWallList = this.mEditVirtualWallList;
            this.mEditVirtualWallList = new ArrayList();
            return;
        }
        if (i11 == 2) {
            Iterator<AreaDrawableBean> it2 = this.mEditExclusionAreaList.iterator();
            while (it2.hasNext()) {
                it2.next().q();
            }
            this.mExclusionAreaList = this.mEditExclusionAreaList;
            this.mEditExclusionAreaList = new ArrayList();
            return;
        }
        if (i11 == 3) {
            Iterator<AreaDrawableBean> it3 = this.mEditDryAreaList.iterator();
            while (it3.hasNext()) {
                it3.next().q();
            }
            this.mDryAreaList = this.mEditDryAreaList;
            this.mEditDryAreaList = new ArrayList();
            return;
        }
        if (i11 != 4) {
            return;
        }
        Iterator<AreaDrawableBean> it4 = this.mEditCleanAreaList.iterator();
        while (it4.hasNext()) {
            it4.next().q();
        }
        this.mCleanAreaList = this.mEditCleanAreaList;
        this.mEditCleanAreaList = new ArrayList();
    }

    public final RobotRoomInfo U(String roomId, boolean useRealName, Context context) {
        Object next;
        List<RoomDrawableBean> list = this.mRoomList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j.c(((RoomDrawableBean) next).getMRoomId(), roomId)) {
                break;
            }
        }
        RoomDrawableBean roomDrawableBean = (RoomDrawableBean) next;
        if (roomDrawableBean != null) {
            return RobotRoomInfo.INSTANCE.a(roomDrawableBean, useRealName, context);
        }
        return null;
    }

    public final Boolean U0(int index) {
        RoomDrawableBean roomDrawableBean;
        List<RoomDrawableBean> list = this.mRoomList;
        if (list == null || (roomDrawableBean = (RoomDrawableBean) CollectionsKt___CollectionsKt.O(list, index)) == null) {
            return null;
        }
        return V0(roomDrawableBean);
    }

    public final List<RobotRoomInfo> V(boolean useRealName, Context context) {
        List<RoomDrawableBean> list = this.mRoomList;
        if (list == null) {
            return null;
        }
        List<RoomDrawableBean> list2 = list;
        ArrayList arrayList = new ArrayList(s.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(RobotRoomInfo.INSTANCE.a((RoomDrawableBean) it.next(), useRealName, context));
        }
        return arrayList;
    }

    public final Boolean V0(RoomDrawableBean room) {
        j.h(room, "room");
        List<RoomDrawableBean> list = this.mRoomList;
        boolean z11 = false;
        if (list != null && list.contains(room)) {
            z11 = true;
        }
        if (!z11) {
            return null;
        }
        boolean z12 = !B0(room);
        N0();
        g1(room, z12);
        return Boolean.valueOf(z12);
    }

    public final Point W() {
        int i11 = b.f71213a[this.mAngle.ordinal()];
        if (i11 == 1) {
            return new Point(this.mMaxX, this.mMaxY);
        }
        if (i11 == 2) {
            return new Point(-this.mMinY, -this.mMaxX);
        }
        if (i11 == 3) {
            return new Point(-this.mMinX, -this.mMinY);
        }
        if (i11 == 4) {
            return new Point(this.mMaxY, -this.mMinX);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void W0(RobotMapAngle angle) {
        j.h(angle, "angle");
        this.mAngle = angle;
    }

    public final Point X() {
        return va0.a.E((this.mMinX + this.mMaxX) / 2, (this.mMinY + this.mMaxY) / 2, this.mAngle);
    }

    public final void X0(int i11) {
        this.mAreaUnit = i11;
    }

    public final Point Y() {
        int i11 = b.f71213a[this.mAngle.ordinal()];
        if (i11 == 1) {
            return new Point(this.mMinX, this.mMinY);
        }
        if (i11 == 2) {
            return new Point(-this.mMaxY, this.mMinX);
        }
        if (i11 == 3) {
            return new Point(-this.mMaxX, -this.mMaxY);
        }
        if (i11 == 4) {
            return new Point(this.mMinY, -this.mMaxX);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void Y0(List<? extends Point> barrierPointList) {
        j.h(barrierPointList, "barrierPointList");
        q();
        s1(barrierPointList);
    }

    public final com.tplink.libtprobotmapcommon.model.viewitem.b Z() {
        return M();
    }

    public final void Z0(float f11, float f12) {
        pf0.j jVar;
        a aVar = this.mBaseStationPoint;
        if (aVar != null) {
            a.g(aVar, f11, f12, null, 4, null);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            this.mBaseStationPoint = new a(new PointF(f11, f12));
        }
    }

    public final int a0() {
        return this.mMaxY - this.mMinY;
    }

    public final void a1(List<com.tplink.libtprobotmapcommon.model.viewitem.a> list) {
        j.h(list, "list");
        List<com.tplink.libtprobotmapcommon.model.viewitem.a> list2 = this.mCleanErrorPointList;
        list2.clear();
        list2.addAll(list);
    }

    public final Point b0() {
        return new Point(this.mRealOriginX, this.mRealOriginY);
    }

    public final void b1(List<AreaDrawableBean> exclusionAreaList) {
        j.h(exclusionAreaList, "exclusionAreaList");
        this.mExclusionAreaList = exclusionAreaList;
    }

    public final void c(Point point) {
        j.h(point, "point");
        L().put(va0.a.t(point), new a(point));
        R0(point);
        int i11 = point.x;
        if (i11 < this.mMinX) {
            this.mMinX = i11;
        }
        if (i11 > this.mMaxX) {
            this.mMaxX = i11;
        }
        int i12 = point.y;
        if (i12 < this.mMinY) {
            this.mMinY = i12;
        }
        if (i12 > this.mMaxY) {
            this.mMaxY = i12;
        }
    }

    public final PointF c0() {
        a aVarC;
        Robot robot = this.mRobot;
        if (robot == null || (aVarC = robot.c()) == null) {
            return null;
        }
        return aVarC.getMPosition();
    }

    public final void c1(List<? extends Pair<? extends PointF, ? extends RobotPathPointType>> pointList) {
        j.h(pointList, "pointList");
        Pair pair = (Pair) CollectionsKt___CollectionsKt.O(pointList, r.k(pointList) - 1);
        if (pair != null) {
            e1((PointF) pair.getFirst());
        }
        Pair pair2 = (Pair) CollectionsKt___CollectionsKt.W(pointList);
        if (pair2 != null) {
            e1((PointF) pair2.getFirst());
        }
        M().e(pointList);
    }

    public final void d(RobotMapViewItem robotMapViewItem) {
        Point pointF = F(robotMapViewItem);
        if (pointF != null) {
            int i11 = robotMapViewItem == null ? -1 : b.f71215c[robotMapViewItem.ordinal()];
            if (i11 == 1) {
                g(pointF);
            } else if (i11 == 2) {
                b(AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA, pointF);
            } else {
                if (i11 != 4) {
                    return;
                }
                b(AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA, pointF);
            }
        }
    }

    public final int d0() {
        return this.mMaxX - this.mMinX;
    }

    public final void d1(float f11, float f12) {
        Robot robot = this.mRobot;
        if (robot != null) {
            PointF mPosition = robot.c().getMPosition();
            robot.d((int) va0.a.a(f11, f12, mPosition.x, mPosition.y));
            robot.e(f11, f12);
        } else {
            Robot robot2 = new Robot();
            robot2.e(f11, f12);
            this.mRobot = robot2;
        }
    }

    public final void e(Point point) {
        j.h(point, "point");
        P().put(va0.a.t(point), new a(point));
        O0(point);
        int i11 = point.x;
        if (i11 < this.mMinX) {
            this.mMinX = i11;
        }
        if (i11 > this.mMaxX) {
            this.mMaxX = i11;
        }
        int i12 = point.y;
        if (i12 < this.mMinY) {
            this.mMinY = i12;
        }
        if (i12 > this.mMaxY) {
            this.mMaxY = i12;
        }
    }

    public final int e0() {
        Robot robot = this.mRobot;
        int iA = robot != null ? robot.getMDirectionDegree() : 0;
        return this.mAngle.getMAngle() + iA > 360 ? (iA + this.mAngle.getMAngle()) - 360 : iA + this.mAngle.getMAngle();
    }

    public final void e1(PointF point) {
        j.h(point, "point");
        d1(point.x, point.y);
    }

    public final Point f0() {
        a aVarC;
        Robot robot = this.mRobot;
        if (robot == null || (aVarC = robot.c()) == null) {
            return null;
        }
        return aVarC.b(this.mAngle);
    }

    public final void f1(List<RoomDrawableBean> roomList) {
        j.h(roomList, "roomList");
        this.mRoomList = CollectionsKt___CollectionsKt.q0(roomList);
    }

    public final int g0(RoomDrawableBean roomDrawableBean) {
        j.h(roomDrawableBean, "roomDrawableBean");
        List<RoomDrawableBean> list = this.mCleanRoomList;
        if (list == null) {
            return -1;
        }
        Iterator<RoomDrawableBean> it = list.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (j.c(it.next().getMRoomId(), roomDrawableBean.getMRoomId())) {
                break;
            }
            i11++;
        }
        Integer numValueOf = Integer.valueOf(i11);
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue() + 1;
        }
        return -1;
    }

    public final void g1(final RoomDrawableBean roomDrawableBean, boolean z11) {
        j.h(roomDrawableBean, "roomDrawableBean");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mSelectedRoomList);
        w.B(arrayList, new l<RoomDrawableBean, Boolean>() { // from class: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean$setRoomSelected$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(RoomDrawableBean it) {
                j.h(it, "it");
                return Boolean.valueOf(j.c(it.getMRoomId(), roomDrawableBean.getMRoomId()));
            }
        });
        if (z11) {
            arrayList.add(roomDrawableBean);
        }
        this.mSelectedRoomList = arrayList;
    }

    public final List<Pair<PointF, PointF>> h0() {
        RoomDrawableBean roomDrawableBeanK = K();
        if (roomDrawableBeanK != null) {
            return roomDrawableBeanK.l();
        }
        return null;
    }

    public final void h1(AreaDrawableBean areaDrawableBean) {
        this.mSelectedArea = areaDrawableBean;
    }

    public final List<RoomDrawableBean> i0() {
        return this.mRoomList;
    }

    public final void i1(com.tplink.libtprobotmapcommon.model.viewitem.d dVar) {
        this.mSelectedVirtualWall = dVar;
    }

    public final int j0(RoomDrawableBean roomDrawableBean) {
        j.h(roomDrawableBean, "roomDrawableBean");
        Iterator<RoomDrawableBean> it = this.mSelectedRoomList.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (j.c(it.next().getMRoomId(), roomDrawableBean.getMRoomId())) {
                break;
            }
            i11++;
        }
        Integer numValueOf = Integer.valueOf(i11);
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue() + 1;
        }
        return -1;
    }

    public final void j1(List<? extends Point> spacePointList) {
        j.h(spacePointList, "spacePointList");
        Point point = (Point) CollectionsKt___CollectionsKt.N(spacePointList);
        this.mMinX = point != null ? point.x : 0;
        Point point2 = (Point) CollectionsKt___CollectionsKt.N(spacePointList);
        int i11 = point2 != null ? point2.y : 0;
        this.mMinY = i11;
        this.mMaxX = this.mMinX;
        this.mMaxY = i11;
        r();
        z1(spacePointList);
    }

    public final q<Integer> k(RobotMapEditOperation operation) {
        int iL;
        q<Integer> qVarH0;
        Point pointD;
        Point pointD2;
        a aVarC;
        Point pointD3;
        synchronized (this) {
            int i11 = operation == null ? -1 : b.f71214b[operation.ordinal()];
            if (i11 == 1) {
                iL = l();
            } else if (i11 != 2) {
                iL = 0;
                switch (i11) {
                    case 7:
                        iL = p();
                        break;
                    case 8:
                        iL = o();
                        break;
                    case 9:
                        iL = i();
                        break;
                    case 10:
                        a aVar = this.mTouchedLocation;
                        if (aVar != null && (pointD = aVar.d()) != null) {
                            Robot robot = this.mRobot;
                            if (robot != null && (aVarC = robot.c()) != null && (pointD3 = aVarC.d()) != null) {
                                va0.a.h(pointD, pointD3);
                            }
                            a aVar2 = this.mBaseStationPoint;
                            if (aVar2 != null && (pointD2 = aVar2.d()) != null) {
                                va0.a.h(pointD, pointD2);
                            }
                            List<AreaDrawableBean> list = this.mExclusionAreaList;
                            if (list != null) {
                                for (AreaDrawableBean areaDrawableBean : list) {
                                    va0.a.k(pointD.x, pointD.y, areaDrawableBean.getMStartX(), areaDrawableBean.getMStartY(), areaDrawableBean.getMEndX(), areaDrawableBean.getMEndY(), 4.0f);
                                }
                            }
                            List<com.tplink.libtprobotmapcommon.model.viewitem.d> list2 = this.mVirtualWallList;
                            if (list2 != null) {
                                Iterator<T> it = list2.iterator();
                                while (it.hasNext()) {
                                    ((com.tplink.libtprobotmapcommon.model.viewitem.d) it.next()).a(pointD, 4);
                                }
                            }
                            Collection<a> collectionValues = L().values();
                            j.g(collectionValues, "mBarrierPoints.values");
                            Iterator<T> it2 = collectionValues.iterator();
                            while (it2.hasNext()) {
                                va0.a.h(pointD, ((a) it2.next()).d());
                            }
                            if (va0.a.l(pointD.x, pointD.y, this.mMinX, this.mMinY, this.mMaxX, this.mMaxY, 4)) {
                                Collection<a> collectionValues2 = P().values();
                                j.g(collectionValues2, "mSpacePoints.values");
                                Iterator<T> it3 = collectionValues2.iterator();
                                while (it3.hasNext()) {
                                    va0.a.h(pointD, ((a) it3.next()).d());
                                }
                            }
                            iL = -7;
                        }
                        break;
                }
            } else {
                iL = j();
            }
            qVarH0 = q.h0(Integer.valueOf(iL));
            j.g(qVarH0, "just(validStatus)");
        }
        return qVarH0;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final AreaDrawableBean getMSelectedArea() {
        return this.mSelectedArea;
    }

    public final void k1(String str) {
        this.mTargetPathId = str;
    }

    public final List<String> l0() {
        List<RoomDrawableBean> list = this.mSelectedRoomList;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RoomDrawableBean) it.next()).getMRoomId());
        }
        return arrayList;
    }

    public final void l1(int i11, int i12) {
        a aVar = new a(null, 1, 0 == true ? 1 : 0);
        aVar.f(i11, i12, this.mAngle);
        this.mTouchedLocation = aVar;
    }

    public final List<Pair<String, String>> m0(Context context) {
        j.h(context, "context");
        List<RoomDrawableBean> list = this.mSelectedRoomList;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (RoomDrawableBean roomDrawableBean : list) {
            arrayList.add(new Pair(roomDrawableBean.getMRoomId(), roomDrawableBean.u(context)));
        }
        return arrayList;
    }

    public final void m1(List<? extends Point> spacePointList) {
        j.h(spacePointList, "spacePointList");
        Q().clear();
        for (Point point : spacePointList) {
            Q().put(va0.a.t(point), new a(point));
        }
    }

    public final int n0() {
        return this.mSelectedRoomList.size();
    }

    public final void n1(List<com.tplink.libtprobotmapcommon.model.viewitem.d> wallList) {
        j.h(wallList, "wallList");
        this.mVirtualWallList = CollectionsKt___CollectionsKt.q0(wallList);
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public final com.tplink.libtprobotmapcommon.model.viewitem.d getMSelectedVirtualWall() {
        return this.mSelectedVirtualWall;
    }

    public final boolean o1() {
        RoomDrawableBean roomDrawableBean;
        com.tplink.libtprobotmapcommon.model.viewitem.c mDivider;
        Point point;
        List<RoomDrawableBean> listQ0;
        if (this.mSelectedRoomList.size() == 1 && (mDivider = (roomDrawableBean = this.mSelectedRoomList.get(0)).getMDivider()) != null) {
            PointF pointFA = mDivider.a();
            PointF pointFC = mDivider.c();
            int iD = (int) va0.a.d(pointFA, pointFC);
            if (iD <= 180) {
                point = new Point((int) pointFA.x, (int) pointFA.y);
            } else {
                iD -= 180;
                point = new Point((int) pointFC.x, (int) pointFC.y);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<a> it = roomDrawableBean.y().iterator();
            while (it.hasNext()) {
                Point pointD = it.next().d();
                int iC = (int) va0.a.c(point, pointD);
                if (iC == iD || iC == iD + 180) {
                    arrayList.add(pointD);
                    arrayList2.add(pointD);
                } else if (iC <= iD || iC >= iD + 180.0f) {
                    arrayList2.add(pointD);
                } else {
                    arrayList.add(pointD);
                }
            }
            if (arrayList.size() > 0 && arrayList2.size() > 0) {
                RoomDrawableBean roomDrawableBean2 = new RoomDrawableBean(va0.a.w(null, null, 3, null));
                roomDrawableBean2.H(arrayList);
                RoomDrawableBean roomDrawableBean3 = new RoomDrawableBean(va0.a.w(null, null, 3, null));
                roomDrawableBean3.H(arrayList2);
                if (roomDrawableBean2.z() >= 10 && roomDrawableBean2.m() >= 10 && roomDrawableBean3.z() >= 10 && roomDrawableBean3.m() >= 10) {
                    List<RoomDrawableBean> list = this.mRoomList;
                    if (list != null && (listQ0 = CollectionsKt___CollectionsKt.q0(list)) != null) {
                        listQ0.remove(roomDrawableBean);
                        RoomDrawableBean roomDrawableBean4 = new RoomDrawableBean(va0.a.w(null, null, 3, null));
                        roomDrawableBean4.H(arrayList);
                        listQ0.add(roomDrawableBean4);
                        RoomDrawableBean roomDrawableBean5 = new RoomDrawableBean(va0.a.w(null, null, 3, null));
                        roomDrawableBean5.H(arrayList2);
                        listQ0.add(roomDrawableBean5);
                        this.mRoomList = listQ0;
                    }
                    N0();
                    return true;
                }
            }
        }
        return false;
    }

    public final String p0(int index) {
        RoomDrawableBean roomDrawableBean;
        List<RoomDrawableBean> list = this.mRoomList;
        if (list == null || (roomDrawableBean = (RoomDrawableBean) CollectionsKt___CollectionsKt.O(list, index)) == null) {
            return null;
        }
        return roomDrawableBean.getMRoomId();
    }

    public final void p1(RobotMapDrawableBean robotMapDrawableBean) {
        PointF pointFC0;
        PointF pointFC02;
        Robot robot;
        Object next;
        if (robotMapDrawableBean != null) {
            this.mComposedRoomDrawableBean = robotMapDrawableBean.mComposedRoomDrawableBean;
            this.mCurEditViewItem = robotMapDrawableBean.mCurEditViewItem;
            this.mAreaUnit = robotMapDrawableBean.mAreaUnit;
            this.mCleanAreaList = robotMapDrawableBean.mCleanAreaList;
            this.mCleanRoomList = robotMapDrawableBean.mCleanRoomList;
            this.mSelectedVirtualWall = robotMapDrawableBean.mSelectedVirtualWall;
            this.mSelectedArea = robotMapDrawableBean.mSelectedArea;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(robotMapDrawableBean.mEditVirtualWallList);
            this.mEditVirtualWallList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(robotMapDrawableBean.mEditExclusionAreaList);
            this.mEditExclusionAreaList = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(robotMapDrawableBean.mEditDryAreaList);
            this.mEditDryAreaList = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(robotMapDrawableBean.mEditCleanAreaList);
            this.mEditCleanAreaList = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(robotMapDrawableBean.mSelectedRoomList);
            this.mSelectedRoomList = arrayList5;
            List<RoomDrawableBean> list = robotMapDrawableBean.mRoomList;
            Integer numValueOf = null;
            if (list != null) {
                for (RoomDrawableBean roomDrawableBean : list) {
                    List<RoomDrawableBean> list2 = this.mRoomList;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (j.c(((RoomDrawableBean) next).getMRoomId(), roomDrawableBean.getMRoomId())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        RoomDrawableBean roomDrawableBean2 = (RoomDrawableBean) next;
                        if (roomDrawableBean2 != null) {
                            roomDrawableBean2.E(roomDrawableBean.getMCleanConfig());
                        }
                    }
                }
            }
            if (!M().d() || (pointFC0 = robotMapDrawableBean.c0()) == null || (pointFC02 = c0()) == null || (robot = this.mRobot) == null) {
                return;
            }
            if (j.c(pointFC02, pointFC0)) {
                Robot robot2 = robotMapDrawableBean.mRobot;
                if (robot2 != null) {
                    numValueOf = Integer.valueOf(robot2.getMDirectionDegree());
                }
            } else {
                numValueOf = Integer.valueOf((int) va0.a.a(pointFC02.x, pointFC02.y, pointFC0.x, pointFC0.y));
            }
            if (numValueOf != null) {
                robot.d(numValueOf.intValue());
            }
        }
    }

    public final List<a> q0() {
        Collection<a> collectionValues = P().values();
        j.g(collectionValues, "mSpacePoints.values");
        return CollectionsKt___CollectionsKt.o0(collectionValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean q1(int r4, java.lang.Integer r5) {
        /*
            r3 = this;
            java.util.List<com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean> r0 = r3.mRoomList
            r1 = 0
            if (r0 == 0) goto L42
            java.lang.Object r4 = kotlin.collections.p.O(r0, r4)
            com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean r4 = (com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean) r4
            if (r4 == 0) goto L42
            boolean r0 = r3.B0(r4)
            r0 = r0 ^ 1
            if (r5 == 0) goto L37
            r5.intValue()
            if (r0 == 0) goto L1b
            goto L1c
        L1b:
            r5 = r1
        L1c:
            if (r5 == 0) goto L37
            int r5 = r5.intValue()
            int r1 = r3.n0()
            if (r1 >= r5) goto L2e
            r3.g1(r4, r0)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L30
        L2e:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L30:
            r1 = r5
            pf0.j r5 = pf0.j.f86523a
            r2 = r1
            r1 = r5
            r5 = r2
            goto L38
        L37:
            r5 = r1
        L38:
            if (r1 != 0) goto L41
            r3.g1(r4, r0)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r1 = r4
            goto L42
        L41:
            r1 = r5
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean.q1(int, java.lang.Integer):java.lang.Boolean");
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public final String getMTargetPathId() {
        return this.mTargetPathId;
    }

    public final RobotMapDrawableBean s() {
        ArrayList arrayList;
        RobotMapDrawableBean robotMapDrawableBean = new RobotMapDrawableBean(this.mMapId, this.mMapResolution, this.mMapResolutionUnit, this.mRealOriginX, this.mRealOriginY);
        robotMapDrawableBean.mMapName = this.mMapName;
        robotMapDrawableBean.mRobot = this.mRobot;
        robotMapDrawableBean.mAngle = this.mAngle;
        robotMapDrawableBean.mMinX = this.mMinX;
        robotMapDrawableBean.mMaxX = this.mMaxX;
        robotMapDrawableBean.mMinY = this.mMinY;
        robotMapDrawableBean.mMaxY = this.mMaxY;
        robotMapDrawableBean.mAreaUnit = this.mAreaUnit;
        robotMapDrawableBean.mTargetPathId = this.mTargetPathId;
        robotMapDrawableBean.mBaseStationPoint = this.mBaseStationPoint;
        robotMapDrawableBean.mVirtualWallList = this.mVirtualWallList;
        robotMapDrawableBean.mExclusionAreaList = this.mExclusionAreaList;
        robotMapDrawableBean.mDryAreaList = this.mDryAreaList;
        robotMapDrawableBean.mCleanAreaList = this.mCleanAreaList;
        robotMapDrawableBean.M().e(M().b());
        robotMapDrawableBean.mRoomList = this.mRoomList;
        robotMapDrawableBean.mTouchedLocation = this.mTouchedLocation;
        robotMapDrawableBean.mCleanErrorPointList.addAll(this.mCleanErrorPointList);
        robotMapDrawableBean.mCurEditViewItem = this.mCurEditViewItem;
        robotMapDrawableBean.mComposedRoomDrawableBean = this.mComposedRoomDrawableBean;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.mEditVirtualWallList);
        robotMapDrawableBean.mEditVirtualWallList = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.mEditExclusionAreaList);
        robotMapDrawableBean.mEditExclusionAreaList = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(this.mEditDryAreaList);
        robotMapDrawableBean.mEditDryAreaList = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.addAll(this.mEditCleanAreaList);
        robotMapDrawableBean.mEditCleanAreaList = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(this.mSelectedRoomList);
        robotMapDrawableBean.mSelectedRoomList = arrayList6;
        List<RoomDrawableBean> list = this.mCleanRoomList;
        if (list != null) {
            arrayList = new ArrayList();
            arrayList.addAll(list);
        } else {
            arrayList = null;
        }
        robotMapDrawableBean.mCleanRoomList = arrayList;
        robotMapDrawableBean.P().putAll(P());
        robotMapDrawableBean.Q().putAll(Q());
        robotMapDrawableBean.L().putAll(L());
        robotMapDrawableBean.mSelectedVirtualWall = this.mSelectedVirtualWall;
        robotMapDrawableBean.mSelectedArea = this.mSelectedArea;
        return robotMapDrawableBean;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final a getMTouchedLocation() {
        return this.mTouchedLocation;
    }

    public final void s1(List<? extends Point> barrierPointList) {
        j.h(barrierPointList, "barrierPointList");
        Iterator<T> it = barrierPointList.iterator();
        while (it.hasNext()) {
            c((Point) it.next());
        }
    }

    public final void t() {
        List<RoomDrawableBean> list;
        List<RoomDrawableBean> listQ0;
        RoomDrawableBean roomDrawableBean = this.mComposedRoomDrawableBean;
        if (roomDrawableBean == null || (list = this.mRoomList) == null || (listQ0 = CollectionsKt___CollectionsKt.q0(list)) == null) {
            return;
        }
        Iterator<RoomDrawableBean> it = this.mSelectedRoomList.iterator();
        while (it.hasNext()) {
            listQ0.remove(it.next());
        }
        listQ0.add(roomDrawableBean);
        this.mRoomList = listQ0;
        this.mComposedRoomDrawableBean = null;
        N0();
    }

    public final List<a> t0() {
        Collection<a> collectionValues = Q().values();
        j.g(collectionValues, "mUndefinedPoints.values");
        return CollectionsKt___CollectionsKt.o0(collectionValues);
    }

    public final void t1(List<AreaDrawableBean> list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AreaDrawableBean) obj).getMCategory() == AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        this.mCleanAreaList = arrayList;
    }

    public final List<com.tplink.libtprobotmapcommon.model.viewitem.d> u0() {
        return this.mVirtualWallList;
    }

    public final void u1(List<Pair<String, RobotCleanConfig>> list) {
        Object next;
        List<RoomDrawableBean> list2 = this.mRoomList;
        if (list2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        if (j.c(((RoomDrawableBean) next).getMRoomId(), pair.getFirst())) {
                            break;
                        }
                    }
                }
                RoomDrawableBean roomDrawableBean = (RoomDrawableBean) next;
                if (roomDrawableBean != null) {
                    arrayList.add(roomDrawableBean);
                    roomDrawableBean.E((RobotCleanConfig) pair.getSecond());
                }
            }
        }
        this.mCleanRoomList = arrayList;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final RobotMapAngle getMAngle() {
        return this.mAngle;
    }

    public final int v0() {
        int i11 = b.f71213a[this.mAngle.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            return a0();
        }
        return d0();
    }

    public final void v1(List<RobotRoomInfo> list) {
        Object next;
        if (list != null) {
            for (RobotRoomInfo eVar : list) {
                List<RoomDrawableBean> list2 = this.mRoomList;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (j.c(((RoomDrawableBean) next).getMRoomId(), eVar.getRoomId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    RoomDrawableBean roomDrawableBean = (RoomDrawableBean) next;
                    if (roomDrawableBean != null) {
                        roomDrawableBean.F(eVar.getRoomName());
                        roomDrawableBean.G(eVar.getRoomColor());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getMAreaUnit() {
        return this.mAreaUnit;
    }

    public final void w0(RobotMapEditOperation robotMapEditOperation) {
        int i11 = robotMapEditOperation == null ? -1 : b.f71214b[robotMapEditOperation.ordinal()];
        if (i11 == 1) {
            this.mEditVirtualWallList.clear();
            List<com.tplink.libtprobotmapcommon.model.viewitem.d> list = this.mVirtualWallList;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    this.mEditVirtualWallList.add(((com.tplink.libtprobotmapcommon.model.viewitem.d) it.next()).b());
                }
                return;
            }
            return;
        }
        if (i11 == 2) {
            this.mEditExclusionAreaList.clear();
            List<AreaDrawableBean> list2 = this.mExclusionAreaList;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    this.mEditExclusionAreaList.add(((AreaDrawableBean) it2.next()).c());
                }
                return;
            }
            return;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                N0();
                return;
            } else {
                if (i11 != 6) {
                    return;
                }
                K0();
                return;
            }
        }
        this.mEditDryAreaList.clear();
        List<AreaDrawableBean> list3 = this.mDryAreaList;
        if (list3 != null) {
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                this.mEditDryAreaList.add(((AreaDrawableBean) it3.next()).c());
            }
        }
    }

    public final void w1(List<String> list) {
        Object next;
        N0();
        if (list != null) {
            for (String str : list) {
                List<RoomDrawableBean> list2 = this.mRoomList;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (j.c(((RoomDrawableBean) next).getMRoomId(), str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    RoomDrawableBean roomDrawableBean = (RoomDrawableBean) next;
                    if (roomDrawableBean != null) {
                        g1(roomDrawableBean, true);
                    }
                }
            }
        }
    }

    public final List<a> x() {
        Collection<a> collectionValues = L().values();
        j.g(collectionValues, "mBarrierPoints.values");
        return CollectionsKt___CollectionsKt.o0(collectionValues);
    }

    public final boolean x0(AreaDrawableBean area) {
        j.h(area, "area");
        return j.c(area, this.mSelectedArea);
    }

    public final void x1() {
        Object next;
        N0();
        List<RoomDrawableBean> list = this.mCleanRoomList;
        if (list != null) {
            for (RoomDrawableBean roomDrawableBean : list) {
                List<RoomDrawableBean> list2 = this.mRoomList;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (j.c(((RoomDrawableBean) next).getMRoomId(), roomDrawableBean.getMRoomId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    RoomDrawableBean roomDrawableBean2 = (RoomDrawableBean) next;
                    if (roomDrawableBean2 != null) {
                        g1(roomDrawableBean2, true);
                    }
                }
            }
        }
    }

    public final Point y() {
        a aVar = this.mBaseStationPoint;
        if (aVar != null) {
            return aVar.b(this.mAngle);
        }
        return null;
    }

    public final boolean y0() {
        return (d0() == 0 && a0() == 0) ? false : true;
    }

    public final void y1(String roomId, RobotCleanConfig config) {
        Object next;
        j.h(roomId, "roomId");
        j.h(config, "config");
        List<RoomDrawableBean> list = this.mRoomList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (j.c(((RoomDrawableBean) next).getMRoomId(), roomId)) {
                        break;
                    }
                }
            }
            RoomDrawableBean roomDrawableBean = (RoomDrawableBean) next;
            if (roomDrawableBean != null) {
                roomDrawableBean.E(config);
            }
        }
    }

    public final List<AreaDrawableBean> z() {
        return this.mCleanAreaList;
    }

    public final boolean z0(RoomDrawableBean room) {
        j.h(room, "room");
        List<RoomDrawableBean> list = this.mCleanRoomList;
        if (list == null) {
            return false;
        }
        List<RoomDrawableBean> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (j.c(room.getMRoomId(), ((RoomDrawableBean) it.next()).getMRoomId())) {
                return true;
            }
        }
        return false;
    }

    public final void z1(List<? extends Point> spacePointList) {
        j.h(spacePointList, "spacePointList");
        Iterator<T> it = spacePointList.iterator();
        while (it.hasNext()) {
            e((Point) it.next());
        }
    }
}
