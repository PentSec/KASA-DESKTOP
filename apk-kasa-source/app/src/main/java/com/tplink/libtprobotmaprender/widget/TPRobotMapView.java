package com.tplink.libtprobotmaprender.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtprobotmapcommon.enumclass.RobotIconState;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotMapViewLayoutParams;
import com.tplink.libtprobotmapcommon.model.viewitem.AreaDrawableBean;
import com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pf0.f;
import ua0.g;
import ua0.h;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: TPRobotMapView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010!\n\u0002\bl\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010%\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ¿\u00032\u00020\u0001:\u0001sB,\b\u0007\u0012\u0006\u0010w\u001a\u00020r\u0012\f\b\u0002\u0010»\u0003\u001a\u0005\u0018\u00010º\u0003\u0012\t\b\u0002\u0010¼\u0003\u001a\u00020\u0002¢\u0006\u0006\b½\u0003\u0010¾\u0003J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0002J/\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0012\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002J\b\u0010$\u001a\u00020\u0004H\u0002J\u001c\u0010)\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002J\u001a\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002J\u0018\u0010.\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010/\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00102\u001a\u00020\u00042\u0006\u00100\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00103\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00104\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00105\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00106\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00107\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00108\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u00109\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J(\u0010?\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010@\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010A\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010B\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010C\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010D\u001a\u00020\u00042\u0006\u00100\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010E\u001a\u00020\u00042\u0006\u00100\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u0010F\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0018\u0010I\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u0002H\u0014J0\u0010O\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u0002H\u0014J\u0010\u0010P\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0014J\u0012\u0010Q\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010R\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017J\u000e\u0010T\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\u0015J\u0016\u0010X\u001a\u00020\u00042\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010UJ\u0010\u0010[\u001a\u00020\u00042\b\u0010Z\u001a\u0004\u0018\u00010YJ\u000e\u0010]\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020\u0015J\u000e\u0010^\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%J\u000e\u0010_\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%J\u000e\u0010b\u001a\u00020\u00042\u0006\u0010a\u001a\u00020`J\u0010\u0010d\u001a\u00020\u00042\b\b\u0002\u0010c\u001a\u00020\u0015J\u001a\u0010g\u001a\u00020\u00042\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150eJ\u000e\u0010i\u001a\u00020\u00042\u0006\u0010h\u001a\u00020\u0015J\u0016\u0010k\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010j\u001a\u00020\u0015J\u000e\u0010n\u001a\u00020\u00042\u0006\u0010m\u001a\u00020lJ\u000e\u0010p\u001a\u00020\u00042\u0006\u0010o\u001a\u00020\u0015J\b\u0010q\u001a\u0004\u0018\u00010%R\u0017\u0010w\u001a\u00020r8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R+\u0010\u0091\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R+\u0010\u0094\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u008e\u0001\u001a\u0006\b\u0093\u0001\u0010\u0090\u0001R+\u0010\u0097\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u008e\u0001\u001a\u0006\b\u0096\u0001\u0010\u0090\u0001R+\u0010\u009a\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u008e\u0001\u001a\u0006\b\u0099\u0001\u0010\u0090\u0001R+\u0010\u009d\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u008e\u0001\u001a\u0006\b\u009c\u0001\u0010\u0090\u0001R+\u0010 \u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u008e\u0001\u001a\u0006\b\u009f\u0001\u0010\u0090\u0001R+\u0010£\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u008e\u0001\u001a\u0006\b¢\u0001\u0010\u0090\u0001R+\u0010¦\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u008e\u0001\u001a\u0006\b¥\u0001\u0010\u0090\u0001R+\u0010©\u0001\u001a\r \u008c\u0001*\u0005\u0018\u00010\u008b\u00010\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b§\u0001\u0010\u008e\u0001\u001a\u0006\b¨\u0001\u0010\u0090\u0001R(\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0001\u0010\u008e\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R(\u0010±\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010\u008e\u0001\u001a\u0006\b°\u0001\u0010\u00ad\u0001R(\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b²\u0001\u0010\u008e\u0001\u001a\u0006\b³\u0001\u0010\u00ad\u0001R(\u0010·\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010\u008e\u0001\u001a\u0006\b¶\u0001\u0010\u00ad\u0001R(\u0010º\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010\u008e\u0001\u001a\u0006\b¹\u0001\u0010\u00ad\u0001R(\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b»\u0001\u0010\u008e\u0001\u001a\u0006\b¼\u0001\u0010\u00ad\u0001R\u0019\u0010À\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0017\u0010Á\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010¿\u0001R\u0016\u0010Â\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010¿\u0001R\u0016\u0010Ã\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010¿\u0001R\u0017\u0010Å\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010¿\u0001R\u0016\u0010Æ\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010¿\u0001R\u0016\u0010Ç\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010¿\u0001R\u0016\u0010È\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010¿\u0001R\u0017\u0010Ê\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010¿\u0001R\u0017\u0010Ì\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010¿\u0001R\u0017\u0010Î\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010¿\u0001R\u0017\u0010Ð\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010¿\u0001R\u0017\u0010Ò\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010¿\u0001R\u0017\u0010Ô\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010¿\u0001R\u0017\u0010Ö\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010¿\u0001R\u0017\u0010Ø\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010¿\u0001R\u0017\u0010Ú\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010¿\u0001R\u0017\u0010Ü\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010¿\u0001R\u0017\u0010Þ\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010¿\u0001R\u0017\u0010à\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010¿\u0001R\u0017\u0010â\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010¿\u0001R\u0017\u0010ä\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010¿\u0001R\u0017\u0010æ\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010¿\u0001R\u0017\u0010è\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010¿\u0001R\u0017\u0010ê\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010¿\u0001R\u0017\u0010ì\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010¿\u0001R\u0016\u0010î\u0001\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bí\u0001\u0010\u0018R\u0017\u0010ð\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010¿\u0001R\u0017\u0010ò\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010¿\u0001R\u0016\u0010ô\u0001\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bó\u0001\u0010\u0018R\u0016\u0010ö\u0001\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bõ\u0001\u0010\u0018R\u0016\u0010ø\u0001\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b÷\u0001\u0010\u0018R\u0017\u0010ú\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010¿\u0001R\u0017\u0010ü\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010¿\u0001R\u0017\u0010þ\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010¿\u0001R\u0017\u0010\u0080\u0002\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010¿\u0001R\u0017\u0010\u0082\u0002\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0002\u0010¿\u0001R\u0017\u0010\u0084\u0002\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010¿\u0001R\u0017\u0010\u0086\u0002\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010¿\u0001R\u0017\u0010\u0088\u0002\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010¿\u0001R\u0017\u0010\u008a\u0002\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010¿\u0001R\u0017\u0010\u008c\u0002\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010¿\u0001R\u0018\u0010\u008e\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0002\u0010\u0018R \u0010\u0092\u0002\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0002\u0010\u008e\u0001\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0094\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010¿\u0001R\u0019\u0010\u0096\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010¿\u0001R!\u0010\u009b\u0002\u001a\u00030\u0097\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010\u008e\u0001\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R\u0018\u0010\u009d\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0002\u0010\u0018R\u001c\u0010 \u0002\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001c\u0010¢\u0002\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010\u009f\u0002R\u001c\u0010¤\u0002\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010\u009f\u0002R\u001a\u0010¨\u0002\u001a\u00030¥\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010§\u0002R\u001a\u0010¬\u0002\u001a\u00030©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R'\u0010±\u0002\u001a\t\u0012\u0004\u0012\u00020!0\u00ad\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0002\u0010\u008e\u0001\u001a\u0006\b¯\u0002\u0010°\u0002R\u0018\u0010³\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b²\u0002\u0010/R\u0018\u0010µ\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b´\u0002\u0010/R\u0018\u0010·\u0002\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¶\u0002\u0010\u0018R\u0019\u0010¹\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010¿\u0001R\u0019\u0010»\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010¿\u0001R\u0019\u0010½\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0002\u0010¿\u0001R\u0019\u0010¿\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0001R\u0019\u0010Á\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010¿\u0001R\u0019\u0010Ã\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0002\u0010¿\u0001R\u0019\u0010Å\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010¿\u0001R\u0019\u0010Ç\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010¿\u0001R\u0018\u0010É\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÈ\u0002\u0010/R\u001b\u0010Ì\u0002\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010Ë\u0002R\u001a\u0010Ð\u0002\u001a\u00030Í\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010Ï\u0002R\u0019\u0010Ò\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010¿\u0001R\u0019\u0010Ô\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0002\u0010¿\u0001R\u001a\u0010×\u0002\u001a\u00030\u0097\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0002\u0010Ö\u0002R\u001b\u0010Ú\u0002\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010Ù\u0002R\u001b\u0010Ý\u0002\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R\u001b\u0010ß\u0002\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010Ù\u0002R\u0019\u0010á\u0002\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0002\u0010¿\u0001R&\u0010å\u0002\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150â\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0002\u0010ä\u0002R\u0019\u0010è\u0002\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0002\u0010ç\u0002R\u0018\u0010ê\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bé\u0002\u0010/R\u0018\u0010ì\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bë\u0002\u0010/R\u0017\u0010î\u0002\u001a\u00020\u00028\u0002X\u0082D¢\u0006\b\n\u0006\bí\u0002\u0010¿\u0001R\u0018\u0010ð\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bï\u0002\u0010/R\u001a\u0010ò\u0002\u001a\u00030\u0097\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0002\u0010Ö\u0002R\u0019\u0010õ\u0002\u001a\u00030ó\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bô\u0002\u0010XR\u001a\u0010÷\u0002\u001a\u00030\u0097\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0002\u0010Ö\u0002R\u0018\u0010ù\u0002\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bø\u0002\u0010/R!\u0010þ\u0002\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bû\u0002\u0010\u008e\u0001\u001a\u0006\bü\u0002\u0010ý\u0002R!\u0010\u0081\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÿ\u0002\u0010\u008e\u0001\u001a\u0006\b\u0080\u0003\u0010ý\u0002R!\u0010\u0084\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0082\u0003\u0010\u008e\u0001\u001a\u0006\b\u0083\u0003\u0010ý\u0002R!\u0010\u0087\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0003\u0010\u008e\u0001\u001a\u0006\b\u0086\u0003\u0010ý\u0002R!\u0010\u008a\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0003\u0010\u008e\u0001\u001a\u0006\b\u0089\u0003\u0010ý\u0002R!\u0010\u008d\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0003\u0010\u008e\u0001\u001a\u0006\b\u008c\u0003\u0010ý\u0002R!\u0010\u0090\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0003\u0010\u008e\u0001\u001a\u0006\b\u008f\u0003\u0010ý\u0002R!\u0010\u0093\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0003\u0010\u008e\u0001\u001a\u0006\b\u0092\u0003\u0010ý\u0002R!\u0010\u0096\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0003\u0010\u008e\u0001\u001a\u0006\b\u0095\u0003\u0010ý\u0002R!\u0010\u0099\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0003\u0010\u008e\u0001\u001a\u0006\b\u0098\u0003\u0010ý\u0002R!\u0010\u009c\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0003\u0010\u008e\u0001\u001a\u0006\b\u009b\u0003\u0010ý\u0002R!\u0010\u009f\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0003\u0010\u008e\u0001\u001a\u0006\b\u009e\u0003\u0010ý\u0002R!\u0010¢\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0003\u0010\u008e\u0001\u001a\u0006\b¡\u0003\u0010ý\u0002R!\u0010¥\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0003\u0010\u008e\u0001\u001a\u0006\b¤\u0003\u0010ý\u0002R!\u0010¨\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0003\u0010\u008e\u0001\u001a\u0006\b§\u0003\u0010ý\u0002R!\u0010«\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0003\u0010\u008e\u0001\u001a\u0006\bª\u0003\u0010ý\u0002R!\u0010®\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¬\u0003\u0010\u008e\u0001\u001a\u0006\b\u00ad\u0003\u0010ý\u0002R!\u0010±\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0003\u0010\u008e\u0001\u001a\u0006\b°\u0003\u0010ý\u0002R!\u0010´\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b²\u0003\u0010\u008e\u0001\u001a\u0006\b³\u0003\u0010ý\u0002R!\u0010·\u0003\u001a\u00030ú\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0003\u0010\u008e\u0001\u001a\u0006\b¶\u0003\u0010ý\u0002R\u001c\u0010¹\u0003\u001a\u0005\u0018\u00010\u0097\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0003\u0010Ö\u0002¨\u0006À\u0003"}, d2 = {"Lcom/tplink/libtprobotmaprender/widget/TPRobotMapView;", "Landroid/view/View;", "", "operationMode", "Lpf0/j;", "t0", "s0", "", "dx", "dy", "r0", ExifInterface.LATITUDE_SOUTH, "scaleRatio", "q0", "specifiedMinScaleRatio", "specifiedMaxScaleRatio", "O", "(FLjava/lang/Float;Ljava/lang/Float;)F", "N", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "M", "L", "F", "K", ExifInterface.LONGITUDE_EAST, "R", "Q", "n0", "l0", "m0", "o0", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "item", "setViewItemSelected", "x0", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "drawableBean", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "operation", "G", "map", "w0", "Landroid/graphics/Canvas;", "canvas", "h0", "Z", "robotMapDrawableBean", ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LONGITUDE_WEST, "k0", "Y", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "c0", "d0", "e0", "g0", "Lcom/tplink/libtprobotmapcommon/model/viewitem/RoomDrawableBean;", "roomDrawableBean", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "angle", FirebaseAnalytics.Param.INDEX, "f0", "b0", "j0", "a0", "U", "i0", "X", "p0", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "onDraw", "dispatchTouchEvent", "onTouchEvent", "interactive", "setDisplayMapViewInteractive", "", "Lua0/c;", "listeners", "D", "Lua0/h;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setShowErrorPointListener", "colorGray", "setUnselectedRoomColorGray", "setRobotMap", "v0", "Lcom/tplink/libtprobotmapcommon/model/c;", "layoutParams", "setMapLayoutParams", "forceToRefresh", "C", "", "drawableViewItems", "setViewItemDrawable", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "setDisplayRobotPath", "needRefreshData", "u0", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotIconState;", "robotIconState", "setCurRobotIconState", "atBase", "setCurRobotAtBase", "getCurMapDrawableBean", "Landroid/view/ViewGroup;", "a", "Landroid/view/ViewGroup;", "getContainer", "()Landroid/view/ViewGroup;", "container", "Lua0/a;", "b", "Lua0/a;", "mOnRobotViewItemSelectedListener", "Lua0/g;", "c", "Lua0/g;", "mRoomSelectedListener", "Lua0/f;", "d", "Lua0/f;", "mEditOperationListener", "Lua0/b;", "e", "Lua0/b;", "mCustomCleanConfigListener", "f", "Lua0/h;", "mShowErrorPointListener", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "g", "Lpf0/f;", "getMRobotDefaultIconBitmap", "()Landroid/graphics/Bitmap;", "mRobotDefaultIconBitmap", "i", "getMRobotWorkingIconBitmap", "mRobotWorkingIconBitmap", "k", "getMRobotChargingIconBitmap", "mRobotChargingIconBitmap", "o", "getMRobotErrorIconBitmap", "mRobotErrorIconBitmap", "p", "getMBaseStationBitmap", "mBaseStationBitmap", "q", "getMSelectedRoomIconBitmap", "mSelectedRoomIconBitmap", "r", "getMTouchedLocationBitmap", "mTouchedLocationBitmap", "s", "getMDeleteRedIconBitmap", "mDeleteRedIconBitmap", "v", "getMDeleteBlueIconBitmap", "mDeleteBlueIconBitmap", "", "w", "getMCleanTimeIconSelectBitmaps", "()Ljava/util/List;", "mCleanTimeIconSelectBitmaps", "x", "getMCleanTimeIconUnselectBitmaps", "mCleanTimeIconUnselectBitmaps", "y", "getMSuctionLevelSelectBitmaps", "mSuctionLevelSelectBitmaps", "z", "getMSuctionLevelUnselectBitmaps", "mSuctionLevelUnselectBitmaps", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getMMopLevelSelectBitmaps", "mMopLevelSelectBitmaps", "B", "getMMopLevelUnselectBitmaps", "mMopLevelUnselectBitmaps", "H", "I", "mCoordinateUnitSize", "mMapBgBitmapMargin", "mRobotSize", "mRobotMinSize", "P", "mBaseStationSize", "mBaseStationMinSize", "mTouchedLocationSize", "mBarrierWidth", "b1", "mVirtualWallWidth", "i1", "mVirtualWallMaxWidth", "p1", "mVirtualWallDeleteIconMargin", "v1", "mVirtualWallTextMargin", "x1", "mVirtualWallEndpointOuterRadius", "y1", "mVirtualWallEndpointInnerRadius", "M1", "mVirtualWallDeleteIconRadius", "V1", "mRoomDividerWidth", "b2", "mRoomDividerEndpointOuterRadius", "i2", "mRoomDividerEndpointInnerRadius", "p2", "mRoomNameSize", "v2", "mRoomNameMaxSize", "x2", "mRoomNameMinSize", "y2", "mRoomOrderTextPaddingSize", "V2", "mRoomOrderTextSize", "p3", "mRoomOrderTextMaxSize", "v3", "mRoomOrderTextMinSize", "m4", "mRoomInfoMarginSize", "n4", "mPathWidth", "o4", "mPathRegionWidth", "p4", "mAreaOutlineWidth", "q4", "mAreaDeleteIconRadius", "r4", "mAreaCornerPointOuterRadius", "s4", "mAreaCornerPointInnerRadius", "t4", "mDefaultBorderLengthHorizontal", "u4", "mDefaultBorderLengthVertical", "v4", "mCleanErrorPointSize", "w4", "mCleanErrorOrderSize", "x4", "mDefaultMapMarginHorizontal", "y4", "mDefaultMapMarginVertical", "z4", "mCleanConfigIconSize", "A4", "mCleanConfigIconMaxSize", "B4", "mCleanConfigIconMinSize", "C4", "mCleanConfigIconMargin", "D4", "mCompressRatio", "E4", "getMUnselectedRoomGrayColor", "()I", "mUnselectedRoomGrayColor", "F4", "mViewHeight", "G4", "mViewWidth", "Landroid/graphics/PointF;", "H4", "getMViewMiddlePoint", "()Landroid/graphics/PointF;", "mViewMiddlePoint", "I4", "mCurScaleRatio", "J4", "Landroid/graphics/Bitmap;", "mMapBgBitmap", "K4", "mTmpBgBitmap", "L4", "mTrashMapBgBitmap", "Landroid/graphics/Rect;", "M4", "Landroid/graphics/Rect;", "mMapBgBitmapSrcRect", "Landroid/graphics/RectF;", "N4", "Landroid/graphics/RectF;", "mMapBgBitmapDstRect", "Ljava/util/LinkedList;", "O4", "getMItemDrawOrder", "()Ljava/util/LinkedList;", "mItemDrawOrder", "P4", "mUnselectedRoomColorGray", "Q4", "mInteractive", "R4", "mCurMapMinScaleSatio", "S4", "mMapMarginLeft", "T4", "mMapMarginRight", "U4", "mMapMarginTop", "V4", "mMapMarginBottom", "W4", "mBorderLengthLeft", "X4", "mBorderLengthRight", "Y4", "mBorderLengthTop", "Z4", "mBorderLengthBottom", "a5", "mEditItemOverRange", "b5", "Lcom/tplink/libtprobotmapcommon/model/RobotMapDrawableBean;", "mMapDrawableBean", "Landroid/graphics/Matrix;", "c5", "Landroid/graphics/Matrix;", "mRobotMapMatrix", "d5", "mCurMapWidth", "e5", "mCurMapHeight", "f5", "Landroid/graphics/PointF;", "mRobotMapMiddlePointInView", "g5", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "mCurrentEditableItem", "h5", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "mCurEditOperation", "i5", "mCurrentSelectedItem", "j5", "mCurrentOperationMode", "", "k5", "Ljava/util/Map;", "mViewItemDrawableMap", "l5", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotIconState;", "mCurRobotIconState", "m5", "mCurRobotAtBase", "n5", "mCurMapChangedScaleByUser", "o5", "mTouchSlop", "p5", "mTouching", "q5", "mOldPoint", "", "r5", "mOldDist", "s5", "mFingerMiddlePoint", "t5", "mMovingOverflow", "Landroid/graphics/Paint;", "u5", "getMBarrierPaint", "()Landroid/graphics/Paint;", "mBarrierPaint", "v5", "getMSpacePaint", "mSpacePaint", "w5", "getMUndefinedPaint", "mUndefinedPaint", "x5", "getMPathPaint", "mPathPaint", "y5", "getMPathRegionPaint", "mPathRegionPaint", "z5", "getMBitmapPaint", "mBitmapPaint", "A5", "getMCleanConfigBitmapPaint", "mCleanConfigBitmapPaint", "B5", "getMVirtualWallPaint", "mVirtualWallPaint", "C5", "getMRoomDividerPaint", "mRoomDividerPaint", "D5", "getMAreaInnerPaint", "mAreaInnerPaint", "E5", "getMAreaOutlinePaint", "mAreaOutlinePaint", "F5", "getMAreaCornerOuterPointPaint", "mAreaCornerOuterPointPaint", "G5", "getMAreaCornerInnerPointPaint", "mAreaCornerInnerPointPaint", "H5", "getMAreaSizeInfoPaint", "mAreaSizeInfoPaint", "I5", "getMCleanErrorPointPaint", "mCleanErrorPointPaint", "J5", "getMCleanErrorTextPaint", "mCleanErrorTextPaint", "K5", "getMRoomNameBgPaint", "mRoomNameBgPaint", "L5", "getMRoomNamePaint", "mRoomNamePaint", "M5", "getMCleanConfigBgPaint", "mCleanConfigBgPaint", "N5", "getMValidRangePaint", "mValidRangePaint", "O5", "mRecordMapMiddlePointInView", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/view/ViewGroup;Landroid/util/AttributeSet;I)V", "Q5", "libtprobotmaprender_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"ViewConstructor"})
public final class TPRobotMapView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final f mMopLevelSelectBitmaps;

    /* JADX INFO: renamed from: A4, reason: from kotlin metadata */
    private final int mCleanConfigIconMaxSize;

    /* JADX INFO: renamed from: A5, reason: from kotlin metadata */
    private final f mCleanConfigBitmapPaint;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final f mMopLevelUnselectBitmaps;

    /* JADX INFO: renamed from: B4, reason: from kotlin metadata */
    private final int mCleanConfigIconMinSize;

    /* JADX INFO: renamed from: B5, reason: from kotlin metadata */
    private final f mVirtualWallPaint;

    /* JADX INFO: renamed from: C4, reason: from kotlin metadata */
    private final int mCleanConfigIconMargin;

    /* JADX INFO: renamed from: C5, reason: from kotlin metadata */
    private final f mRoomDividerPaint;

    /* JADX INFO: renamed from: D4, reason: from kotlin metadata */
    private float mCompressRatio;

    /* JADX INFO: renamed from: D5, reason: from kotlin metadata */
    private final f mAreaInnerPaint;

    /* JADX INFO: renamed from: E4, reason: from kotlin metadata */
    private final f mUnselectedRoomGrayColor;

    /* JADX INFO: renamed from: E5, reason: from kotlin metadata */
    private final f mAreaOutlinePaint;

    /* JADX INFO: renamed from: F4, reason: from kotlin metadata */
    private int mViewHeight;

    /* JADX INFO: renamed from: F5, reason: from kotlin metadata */
    private final f mAreaCornerOuterPointPaint;

    /* JADX INFO: renamed from: G4, reason: from kotlin metadata */
    private int mViewWidth;

    /* JADX INFO: renamed from: G5, reason: from kotlin metadata */
    private final f mAreaCornerInnerPointPaint;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private int mCoordinateUnitSize;

    /* JADX INFO: renamed from: H4, reason: from kotlin metadata */
    private final f mViewMiddlePoint;

    /* JADX INFO: renamed from: H5, reason: from kotlin metadata */
    private final f mAreaSizeInfoPaint;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final int mMapBgBitmapMargin;

    /* JADX INFO: renamed from: I4, reason: from kotlin metadata */
    private float mCurScaleRatio;

    /* JADX INFO: renamed from: I5, reason: from kotlin metadata */
    private final f mCleanErrorPointPaint;

    /* JADX INFO: renamed from: J4, reason: from kotlin metadata */
    private Bitmap mMapBgBitmap;

    /* JADX INFO: renamed from: J5, reason: from kotlin metadata */
    private final f mCleanErrorTextPaint;

    /* JADX INFO: renamed from: K4, reason: from kotlin metadata */
    private Bitmap mTmpBgBitmap;

    /* JADX INFO: renamed from: K5, reason: from kotlin metadata */
    private final f mRoomNameBgPaint;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final int mRobotSize;

    /* JADX INFO: renamed from: L4, reason: from kotlin metadata */
    private Bitmap mTrashMapBgBitmap;

    /* JADX INFO: renamed from: L5, reason: from kotlin metadata */
    private final f mRoomNamePaint;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final int mRobotMinSize;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final int mVirtualWallDeleteIconRadius;

    /* JADX INFO: renamed from: M4, reason: from kotlin metadata */
    private Rect mMapBgBitmapSrcRect;

    /* JADX INFO: renamed from: M5, reason: from kotlin metadata */
    private final f mCleanConfigBgPaint;

    /* JADX INFO: renamed from: N4, reason: from kotlin metadata */
    private RectF mMapBgBitmapDstRect;

    /* JADX INFO: renamed from: N5, reason: from kotlin metadata */
    private final f mValidRangePaint;

    /* JADX INFO: renamed from: O4, reason: from kotlin metadata */
    private final f mItemDrawOrder;

    /* JADX INFO: renamed from: O5, reason: from kotlin metadata */
    private PointF mRecordMapMiddlePointInView;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final int mBaseStationSize;

    /* JADX INFO: renamed from: P4, reason: from kotlin metadata */
    private boolean mUnselectedRoomColorGray;
    public Map<Integer, View> P5;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final int mBaseStationMinSize;

    /* JADX INFO: renamed from: Q4, reason: from kotlin metadata */
    private boolean mInteractive;

    /* JADX INFO: renamed from: R4, reason: from kotlin metadata */
    private float mCurMapMinScaleSatio;

    /* JADX INFO: renamed from: S4, reason: from kotlin metadata */
    private int mMapMarginLeft;

    /* JADX INFO: renamed from: T4, reason: from kotlin metadata */
    private int mMapMarginRight;

    /* JADX INFO: renamed from: U4, reason: from kotlin metadata */
    private int mMapMarginTop;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final int mRoomDividerWidth;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final int mRoomOrderTextSize;

    /* JADX INFO: renamed from: V4, reason: from kotlin metadata */
    private int mMapMarginBottom;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final int mTouchedLocationSize;

    /* JADX INFO: renamed from: W4, reason: from kotlin metadata */
    private int mBorderLengthLeft;

    /* JADX INFO: renamed from: X4, reason: from kotlin metadata */
    private int mBorderLengthRight;

    /* JADX INFO: renamed from: Y4, reason: from kotlin metadata */
    private int mBorderLengthTop;

    /* JADX INFO: renamed from: Z4, reason: from kotlin metadata */
    private int mBorderLengthBottom;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: a5, reason: collision with root package name and from kotlin metadata */
    private boolean mEditItemOverRange;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ua0.a mOnRobotViewItemSelectedListener;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final int mVirtualWallWidth;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final int mRoomDividerEndpointOuterRadius;

    /* JADX INFO: renamed from: b5, reason: collision with root package name and from kotlin metadata */
    private RobotMapDrawableBean mMapDrawableBean;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private g mRoomSelectedListener;

    /* JADX INFO: renamed from: c5, reason: collision with root package name and from kotlin metadata */
    private Matrix mRobotMapMatrix;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ua0.f mEditOperationListener;

    /* JADX INFO: renamed from: d5, reason: collision with root package name and from kotlin metadata */
    private int mCurMapWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ua0.b mCustomCleanConfigListener;

    /* JADX INFO: renamed from: e5, reason: collision with root package name and from kotlin metadata */
    private int mCurMapHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private h mShowErrorPointListener;

    /* JADX INFO: renamed from: f5, reason: collision with root package name and from kotlin metadata */
    private PointF mRobotMapMiddlePointInView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f mRobotDefaultIconBitmap;

    /* JADX INFO: renamed from: g5, reason: collision with root package name and from kotlin metadata */
    private RobotMapViewItem mCurrentEditableItem;

    /* JADX INFO: renamed from: h5, reason: collision with root package name and from kotlin metadata */
    private RobotMapEditOperation mCurEditOperation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mRobotWorkingIconBitmap;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final int mVirtualWallMaxWidth;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final int mRoomDividerEndpointInnerRadius;

    /* JADX INFO: renamed from: i5, reason: collision with root package name and from kotlin metadata */
    private RobotMapViewItem mCurrentSelectedItem;

    /* JADX INFO: renamed from: j5, reason: collision with root package name and from kotlin metadata */
    private int mCurrentOperationMode;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final f mRobotChargingIconBitmap;

    /* JADX INFO: renamed from: k5, reason: collision with root package name and from kotlin metadata */
    private Map<RobotMapViewItem, Boolean> mViewItemDrawableMap;

    /* JADX INFO: renamed from: l5, reason: collision with root package name and from kotlin metadata */
    private RobotIconState mCurRobotIconState;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final int mRoomInfoMarginSize;

    /* JADX INFO: renamed from: m5, reason: collision with root package name and from kotlin metadata */
    private boolean mCurRobotAtBase;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final float mPathWidth;

    /* JADX INFO: renamed from: n5, reason: collision with root package name and from kotlin metadata */
    private boolean mCurMapChangedScaleByUser;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f mRobotErrorIconBitmap;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final int mPathRegionWidth;

    /* JADX INFO: renamed from: o5, reason: collision with root package name and from kotlin metadata */
    private final int mTouchSlop;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mBaseStationBitmap;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final int mBarrierWidth;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final int mVirtualWallDeleteIconMargin;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final int mRoomNameSize;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final int mRoomOrderTextMaxSize;

    /* JADX INFO: renamed from: p4, reason: collision with root package name and from kotlin metadata */
    private final int mAreaOutlineWidth;

    /* JADX INFO: renamed from: p5, reason: collision with root package name and from kotlin metadata */
    private boolean mTouching;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f mSelectedRoomIconBitmap;

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    private final float mAreaDeleteIconRadius;

    /* JADX INFO: renamed from: q5, reason: collision with root package name and from kotlin metadata */
    private PointF mOldPoint;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final f mTouchedLocationBitmap;

    /* JADX INFO: renamed from: r4, reason: collision with root package name and from kotlin metadata */
    private final float mAreaCornerPointOuterRadius;

    /* JADX INFO: renamed from: r5, reason: collision with root package name and from kotlin metadata */
    private double mOldDist;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final f mDeleteRedIconBitmap;

    /* JADX INFO: renamed from: s4, reason: collision with root package name and from kotlin metadata */
    private final float mAreaCornerPointInnerRadius;

    /* JADX INFO: renamed from: s5, reason: collision with root package name and from kotlin metadata */
    private PointF mFingerMiddlePoint;

    /* JADX INFO: renamed from: t4, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultBorderLengthHorizontal;

    /* JADX INFO: renamed from: t5, reason: collision with root package name and from kotlin metadata */
    private boolean mMovingOverflow;

    /* JADX INFO: renamed from: u4, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultBorderLengthVertical;

    /* JADX INFO: renamed from: u5, reason: collision with root package name and from kotlin metadata */
    private final f mBarrierPaint;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final f mDeleteBlueIconBitmap;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final int mVirtualWallTextMargin;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final int mRoomNameMaxSize;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final int mRoomOrderTextMinSize;

    /* JADX INFO: renamed from: v4, reason: collision with root package name and from kotlin metadata */
    private final int mCleanErrorPointSize;

    /* JADX INFO: renamed from: v5, reason: collision with root package name and from kotlin metadata */
    private final f mSpacePaint;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final f mCleanTimeIconSelectBitmaps;

    /* JADX INFO: renamed from: w4, reason: collision with root package name and from kotlin metadata */
    private final int mCleanErrorOrderSize;

    /* JADX INFO: renamed from: w5, reason: collision with root package name and from kotlin metadata */
    private final f mUndefinedPaint;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final f mCleanTimeIconUnselectBitmaps;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final int mVirtualWallEndpointOuterRadius;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final int mRoomNameMinSize;

    /* JADX INFO: renamed from: x4, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultMapMarginHorizontal;

    /* JADX INFO: renamed from: x5, reason: collision with root package name and from kotlin metadata */
    private final f mPathPaint;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final f mSuctionLevelSelectBitmaps;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final int mVirtualWallEndpointInnerRadius;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final int mRoomOrderTextPaddingSize;

    /* JADX INFO: renamed from: y4, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultMapMarginVertical;

    /* JADX INFO: renamed from: y5, reason: collision with root package name and from kotlin metadata */
    private final f mPathRegionPaint;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final f mSuctionLevelUnselectBitmaps;

    /* JADX INFO: renamed from: z4, reason: collision with root package name and from kotlin metadata */
    private final int mCleanConfigIconSize;

    /* JADX INFO: renamed from: z5, reason: collision with root package name and from kotlin metadata */
    private final f mBitmapPaint;

    /* JADX INFO: compiled from: TPRobotMapView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f71343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f71344c;

        static {
            int[] iArr = new int[RobotMapEditOperation.values().length];
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_CUSTOM_AREA_CLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_CARPET_AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_SPLIT_ROOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_MERGE_ROOM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_DISPLAY_ROOM_ORDER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f71342a = iArr;
            int[] iArr2 = new int[RobotMapViewItem.values().length];
            try {
                iArr2[RobotMapViewItem.VIRTUAL_WALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[RobotMapViewItem.EXCLUSION_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            f71343b = iArr2;
            int[] iArr3 = new int[RobotIconState.values().length];
            try {
                iArr3[RobotIconState.ROBOT_DEFAULT_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[RobotIconState.ROBOT_WORKING_STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[RobotIconState.ROBOT_CHARGING_STATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[RobotIconState.ROBOT_ERROR_STATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            f71344c = iArr3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPRobotMapView(ViewGroup container, AttributeSet attributeSet, int i11) {
        super(container.getContext(), attributeSet, i11);
        j.h(container, "container");
        this.P5 = new LinkedHashMap();
        this.container = container;
        this.mRobotDefaultIconBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mRobotDefaultIconBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.c.robot_default_icon);
            }
        });
        this.mRobotWorkingIconBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mRobotWorkingIconBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.c.robot_working_icon);
            }
        });
        this.mRobotChargingIconBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mRobotChargingIconBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.c.robot_charging_icon);
            }
        });
        this.mRobotErrorIconBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mRobotErrorIconBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.c.robot_error_icon);
            }
        });
        this.mBaseStationBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mBaseStationBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.c.base_station_icon);
            }
        });
        this.mSelectedRoomIconBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mSelectedRoomIconBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.b.selected);
            }
        });
        this.mTouchedLocationBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mTouchedLocationBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.b.icon_edit_location);
            }
        });
        this.mDeleteRedIconBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mDeleteRedIconBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.c.robot_delete_area_red_icon);
            }
        });
        this.mDeleteBlueIconBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mDeleteBlueIconBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getResources(), com.tplink.libtprobotmaprender.c.robot_delete_area_blue_icon);
            }
        });
        this.mCleanTimeIconSelectBitmaps = kotlin.b.b(new yf0.a<List<Bitmap>>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mCleanTimeIconSelectBitmaps$2
            {
                super(0);
            }

            @Override // yf0.a
            public final List<Bitmap> invoke() {
                ArrayList arrayList = new ArrayList();
                TPRobotMapView tPRobotMapView = this.this$0;
                ya0.a aVar = ya0.a.f93186a;
                Context context = tPRobotMapView.getContext();
                j.g(context, "context");
                int i12 = com.tplink.libtprobotmaprender.b.ic_robot_clean_times_1;
                int i13 = com.tplink.libtprobotmaprender.a.white;
                Bitmap bitmapJ = aVar.j(context, i12, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ != null) {
                    arrayList.add(bitmapJ);
                }
                Context context2 = tPRobotMapView.getContext();
                j.g(context2, "context");
                Bitmap bitmapJ2 = aVar.j(context2, com.tplink.libtprobotmaprender.b.ic_robot_clean_times_2, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ2 != null) {
                    arrayList.add(bitmapJ2);
                }
                Context context3 = tPRobotMapView.getContext();
                j.g(context3, "context");
                Bitmap bitmapJ3 = aVar.j(context3, com.tplink.libtprobotmaprender.b.ic_robot_clean_times_3, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ3 != null) {
                    arrayList.add(bitmapJ3);
                }
                return arrayList;
            }
        });
        this.mCleanTimeIconUnselectBitmaps = kotlin.b.b(new yf0.a<List<Bitmap>>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mCleanTimeIconUnselectBitmaps$2
            {
                super(0);
            }

            @Override // yf0.a
            public final List<Bitmap> invoke() {
                ArrayList arrayList = new ArrayList();
                TPRobotMapView tPRobotMapView = this.this$0;
                ya0.a aVar = ya0.a.f93186a;
                Context context = tPRobotMapView.getContext();
                j.g(context, "context");
                int i12 = com.tplink.libtprobotmaprender.b.ic_robot_clean_times_1;
                int i13 = com.tplink.libtprobotmaprender.a.robot_clean_config_unselect_icon;
                Bitmap bitmapJ = aVar.j(context, i12, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ != null) {
                    arrayList.add(bitmapJ);
                }
                Context context2 = tPRobotMapView.getContext();
                j.g(context2, "context");
                Bitmap bitmapJ2 = aVar.j(context2, com.tplink.libtprobotmaprender.b.ic_robot_clean_times_2, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ2 != null) {
                    arrayList.add(bitmapJ2);
                }
                Context context3 = tPRobotMapView.getContext();
                j.g(context3, "context");
                Bitmap bitmapJ3 = aVar.j(context3, com.tplink.libtprobotmaprender.b.ic_robot_clean_times_3, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ3 != null) {
                    arrayList.add(bitmapJ3);
                }
                return arrayList;
            }
        });
        this.mSuctionLevelSelectBitmaps = kotlin.b.b(new yf0.a<List<Bitmap>>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mSuctionLevelSelectBitmaps$2
            {
                super(0);
            }

            @Override // yf0.a
            public final List<Bitmap> invoke() {
                ArrayList arrayList = new ArrayList();
                TPRobotMapView tPRobotMapView = this.this$0;
                ya0.a aVar = ya0.a.f93186a;
                Context context = tPRobotMapView.getContext();
                j.g(context, "context");
                int i12 = com.tplink.libtprobotmaprender.b.ic_robot_suction_level_0;
                int i13 = com.tplink.libtprobotmaprender.a.white;
                Bitmap bitmapJ = aVar.j(context, i12, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ != null) {
                    arrayList.add(bitmapJ);
                }
                Context context2 = tPRobotMapView.getContext();
                j.g(context2, "context");
                Bitmap bitmapJ2 = aVar.j(context2, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_1, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ2 != null) {
                    arrayList.add(bitmapJ2);
                }
                Context context3 = tPRobotMapView.getContext();
                j.g(context3, "context");
                Bitmap bitmapJ3 = aVar.j(context3, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_2, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ3 != null) {
                    arrayList.add(bitmapJ3);
                }
                Context context4 = tPRobotMapView.getContext();
                j.g(context4, "context");
                Bitmap bitmapJ4 = aVar.j(context4, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_3, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ4 != null) {
                    arrayList.add(bitmapJ4);
                }
                Context context5 = tPRobotMapView.getContext();
                j.g(context5, "context");
                Bitmap bitmapJ5 = aVar.j(context5, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_4, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ5 != null) {
                    arrayList.add(bitmapJ5);
                }
                return arrayList;
            }
        });
        this.mSuctionLevelUnselectBitmaps = kotlin.b.b(new yf0.a<List<Bitmap>>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mSuctionLevelUnselectBitmaps$2
            {
                super(0);
            }

            @Override // yf0.a
            public final List<Bitmap> invoke() {
                ArrayList arrayList = new ArrayList();
                TPRobotMapView tPRobotMapView = this.this$0;
                ya0.a aVar = ya0.a.f93186a;
                Context context = tPRobotMapView.getContext();
                j.g(context, "context");
                int i12 = com.tplink.libtprobotmaprender.b.ic_robot_suction_level_0;
                int i13 = com.tplink.libtprobotmaprender.a.robot_clean_config_unselect_icon;
                Bitmap bitmapJ = aVar.j(context, i12, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ != null) {
                    arrayList.add(bitmapJ);
                }
                Context context2 = tPRobotMapView.getContext();
                j.g(context2, "context");
                Bitmap bitmapJ2 = aVar.j(context2, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_1, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ2 != null) {
                    arrayList.add(bitmapJ2);
                }
                Context context3 = tPRobotMapView.getContext();
                j.g(context3, "context");
                Bitmap bitmapJ3 = aVar.j(context3, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_2, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ3 != null) {
                    arrayList.add(bitmapJ3);
                }
                Context context4 = tPRobotMapView.getContext();
                j.g(context4, "context");
                Bitmap bitmapJ4 = aVar.j(context4, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_3, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ4 != null) {
                    arrayList.add(bitmapJ4);
                }
                Context context5 = tPRobotMapView.getContext();
                j.g(context5, "context");
                Bitmap bitmapJ5 = aVar.j(context5, com.tplink.libtprobotmaprender.b.ic_robot_suction_level_4, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ5 != null) {
                    arrayList.add(bitmapJ5);
                }
                return arrayList;
            }
        });
        this.mMopLevelSelectBitmaps = kotlin.b.b(new yf0.a<List<Bitmap>>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mMopLevelSelectBitmaps$2
            {
                super(0);
            }

            @Override // yf0.a
            public final List<Bitmap> invoke() {
                ArrayList arrayList = new ArrayList();
                TPRobotMapView tPRobotMapView = this.this$0;
                ya0.a aVar = ya0.a.f93186a;
                Context context = tPRobotMapView.getContext();
                j.g(context, "context");
                int i12 = com.tplink.libtprobotmaprender.b.ic_robot_mop_level_0;
                int i13 = com.tplink.libtprobotmaprender.a.white;
                Bitmap bitmapJ = aVar.j(context, i12, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ != null) {
                    arrayList.add(bitmapJ);
                }
                Context context2 = tPRobotMapView.getContext();
                j.g(context2, "context");
                Bitmap bitmapJ2 = aVar.j(context2, com.tplink.libtprobotmaprender.b.ic_robot_mop_level_1, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ2 != null) {
                    arrayList.add(bitmapJ2);
                }
                Context context3 = tPRobotMapView.getContext();
                j.g(context3, "context");
                Bitmap bitmapJ3 = aVar.j(context3, com.tplink.libtprobotmaprender.b.ic_robot_mop_level_2, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ3 != null) {
                    arrayList.add(bitmapJ3);
                }
                Context context4 = tPRobotMapView.getContext();
                j.g(context4, "context");
                Bitmap bitmapJ4 = aVar.j(context4, com.tplink.libtprobotmaprender.b.ic_robot_mop_level_3, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ4 != null) {
                    arrayList.add(bitmapJ4);
                }
                return arrayList;
            }
        });
        this.mMopLevelUnselectBitmaps = kotlin.b.b(new yf0.a<List<Bitmap>>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mMopLevelUnselectBitmaps$2
            {
                super(0);
            }

            @Override // yf0.a
            public final List<Bitmap> invoke() {
                ArrayList arrayList = new ArrayList();
                TPRobotMapView tPRobotMapView = this.this$0;
                ya0.a aVar = ya0.a.f93186a;
                Context context = tPRobotMapView.getContext();
                j.g(context, "context");
                int i12 = com.tplink.libtprobotmaprender.b.ic_robot_mop_level_0;
                int i13 = com.tplink.libtprobotmaprender.a.robot_clean_config_unselect_icon;
                Bitmap bitmapJ = aVar.j(context, i12, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ != null) {
                    arrayList.add(bitmapJ);
                }
                Context context2 = tPRobotMapView.getContext();
                j.g(context2, "context");
                Bitmap bitmapJ2 = aVar.j(context2, com.tplink.libtprobotmaprender.b.ic_robot_mop_level_1, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ2 != null) {
                    arrayList.add(bitmapJ2);
                }
                Context context3 = tPRobotMapView.getContext();
                j.g(context3, "context");
                Bitmap bitmapJ3 = aVar.j(context3, com.tplink.libtprobotmaprender.b.ic_robot_mop_level_2, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ3 != null) {
                    arrayList.add(bitmapJ3);
                }
                Context context4 = tPRobotMapView.getContext();
                j.g(context4, "context");
                Bitmap bitmapJ4 = aVar.j(context4, com.tplink.libtprobotmaprender.b.ic_robot_mop_level_3, i13, tPRobotMapView.mCleanConfigIconSize, tPRobotMapView.mCleanConfigIconSize);
                if (bitmapJ4 != null) {
                    arrayList.add(bitmapJ4);
                }
                return arrayList;
            }
        });
        Context context = getContext();
        j.g(context, "context");
        this.mCoordinateUnitSize = va0.a.r(5, context);
        Context context2 = getContext();
        j.g(context2, "context");
        this.mMapBgBitmapMargin = va0.a.r(40, context2);
        Context context3 = getContext();
        j.g(context3, "context");
        this.mRobotSize = va0.a.r(9, context3);
        Context context4 = getContext();
        j.g(context4, "context");
        this.mRobotMinSize = va0.a.r(10, context4);
        Context context5 = getContext();
        j.g(context5, "context");
        this.mBaseStationSize = va0.a.r(9, context5);
        Context context6 = getContext();
        j.g(context6, "context");
        this.mBaseStationMinSize = va0.a.r(10, context6);
        Context context7 = getContext();
        j.g(context7, "context");
        this.mTouchedLocationSize = va0.a.r(40, context7);
        Context context8 = getContext();
        j.g(context8, "context");
        this.mBarrierWidth = va0.a.r(5, context8);
        Context context9 = getContext();
        j.g(context9, "context");
        this.mVirtualWallWidth = va0.a.r(2, context9);
        Context context10 = getContext();
        j.g(context10, "context");
        this.mVirtualWallMaxWidth = va0.a.r(4, context10);
        Context context11 = getContext();
        j.g(context11, "context");
        this.mVirtualWallDeleteIconMargin = va0.a.r(12, context11);
        Context context12 = getContext();
        j.g(context12, "context");
        this.mVirtualWallTextMargin = va0.a.r(8, context12);
        Context context13 = getContext();
        j.g(context13, "context");
        this.mVirtualWallEndpointOuterRadius = va0.a.r(6, context13);
        Context context14 = getContext();
        j.g(context14, "context");
        this.mVirtualWallEndpointInnerRadius = va0.a.r(4, context14);
        Context context15 = getContext();
        j.g(context15, "context");
        this.mVirtualWallDeleteIconRadius = va0.a.r(10, context15);
        Context context16 = getContext();
        j.g(context16, "context");
        this.mRoomDividerWidth = va0.a.r(2, context16);
        Context context17 = getContext();
        j.g(context17, "context");
        this.mRoomDividerEndpointOuterRadius = va0.a.r(7, context17);
        Context context18 = getContext();
        j.g(context18, "context");
        this.mRoomDividerEndpointInnerRadius = va0.a.r(4, context18);
        Context context19 = getContext();
        j.g(context19, "context");
        this.mRoomNameSize = va0.a.r(16, context19);
        Context context20 = getContext();
        j.g(context20, "context");
        this.mRoomNameMaxSize = va0.a.r(24, context20);
        Context context21 = getContext();
        j.g(context21, "context");
        this.mRoomNameMinSize = va0.a.r(12, context21);
        Context context22 = getContext();
        j.g(context22, "context");
        this.mRoomOrderTextPaddingSize = va0.a.r(4, context22);
        Context context23 = getContext();
        j.g(context23, "context");
        this.mRoomOrderTextSize = va0.a.r(16, context23);
        Context context24 = getContext();
        j.g(context24, "context");
        this.mRoomOrderTextMaxSize = va0.a.r(24, context24);
        Context context25 = getContext();
        j.g(context25, "context");
        this.mRoomOrderTextMinSize = va0.a.r(12, context25);
        Context context26 = getContext();
        j.g(context26, "context");
        this.mRoomInfoMarginSize = va0.a.r(2, context26);
        Context context27 = getContext();
        j.g(context27, "context");
        this.mPathWidth = va0.a.q(1.6f, context27);
        Context context28 = getContext();
        j.g(context28, "context");
        this.mPathRegionWidth = va0.a.r(30, context28);
        Context context29 = getContext();
        j.g(context29, "context");
        this.mAreaOutlineWidth = va0.a.r(2, context29);
        Context context30 = getContext();
        j.g(context30, "context");
        this.mAreaDeleteIconRadius = va0.a.r(10, context30);
        Context context31 = getContext();
        j.g(context31, "context");
        this.mAreaCornerPointOuterRadius = va0.a.r(5, context31);
        Context context32 = getContext();
        j.g(context32, "context");
        this.mAreaCornerPointInnerRadius = va0.a.r(3, context32);
        Context context33 = getContext();
        j.g(context33, "context");
        int iR = va0.a.r(40, context33);
        this.mDefaultBorderLengthHorizontal = iR;
        Context context34 = getContext();
        j.g(context34, "context");
        int iR2 = va0.a.r(40, context34);
        this.mDefaultBorderLengthVertical = iR2;
        Context context35 = getContext();
        j.g(context35, "context");
        this.mCleanErrorPointSize = va0.a.r(20, context35);
        Context context36 = getContext();
        j.g(context36, "context");
        this.mCleanErrorOrderSize = va0.a.r(20, context36);
        Context context37 = getContext();
        j.g(context37, "context");
        int iR3 = va0.a.r(40, context37);
        this.mDefaultMapMarginHorizontal = iR3;
        Context context38 = getContext();
        j.g(context38, "context");
        int iR4 = va0.a.r(40, context38);
        this.mDefaultMapMarginVertical = iR4;
        Context context39 = getContext();
        j.g(context39, "context");
        this.mCleanConfigIconSize = va0.a.r(20, context39);
        Context context40 = getContext();
        j.g(context40, "context");
        this.mCleanConfigIconMaxSize = va0.a.r(30, context40);
        Context context41 = getContext();
        j.g(context41, "context");
        this.mCleanConfigIconMinSize = va0.a.r(15, context41);
        Context context42 = getContext();
        j.g(context42, "context");
        this.mCleanConfigIconMargin = va0.a.r(2, context42);
        this.mCompressRatio = 1.0f;
        this.mUnselectedRoomGrayColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mUnselectedRoomGrayColor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.robot_map_unclean_room_space));
            }
        });
        this.mViewMiddlePoint = kotlin.b.b(new yf0.a<PointF>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mViewMiddlePoint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PointF invoke() {
                return new PointF();
            }
        });
        this.mCurScaleRatio = 1.0f;
        this.mMapBgBitmapSrcRect = new Rect();
        this.mMapBgBitmapDstRect = new RectF();
        this.mItemDrawOrder = kotlin.b.b(new yf0.a<LinkedList<RobotMapViewItem>>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mItemDrawOrder$2
            @Override // yf0.a
            public final LinkedList<RobotMapViewItem> invoke() {
                LinkedList<RobotMapViewItem> linkedList = new LinkedList<>();
                linkedList.add(RobotMapViewItem.VIRTUAL_WALL);
                linkedList.add(RobotMapViewItem.EXCLUSION_AREA);
                linkedList.add(RobotMapViewItem.DRY_AREA);
                linkedList.add(RobotMapViewItem.ROOM);
                return linkedList;
            }
        });
        this.mInteractive = true;
        this.mCurMapMinScaleSatio = 0.2f;
        this.mMapMarginLeft = iR3;
        this.mMapMarginRight = iR3;
        this.mMapMarginTop = iR4;
        this.mMapMarginBottom = iR4;
        this.mBorderLengthLeft = iR;
        this.mBorderLengthRight = iR;
        this.mBorderLengthTop = iR2;
        this.mBorderLengthBottom = iR2;
        this.mRobotMapMatrix = new Matrix();
        this.mRobotMapMiddlePointInView = new PointF();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (RobotMapViewItem robotMapViewItem : RobotMapViewItem.values()) {
            linkedHashMap.put(robotMapViewItem, Boolean.TRUE);
        }
        this.mViewItemDrawableMap = linkedHashMap;
        this.mCurRobotIconState = RobotIconState.ROBOT_DEFAULT_STATE;
        this.mTouchSlop = 1;
        this.mOldPoint = new PointF();
        this.mFingerMiddlePoint = new PointF();
        this.mBarrierPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mBarrierPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.robot_map_barrier));
                return paint;
            }
        });
        this.mSpacePaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mSpacePaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.robot_map_space));
                return paint;
            }
        });
        this.mUndefinedPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mUndefinedPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.robot_map_undefined));
                return paint;
            }
        });
        this.mPathPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mPathPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                TPRobotMapView tPRobotMapView = this.this$0;
                paint.setColor(ContextCompat.getColor(tPRobotMapView.getContext(), com.tplink.libtprobotmaprender.a.robot_map_path));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(tPRobotMapView.mPathWidth);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mPathRegionPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mPathRegionPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.robot_map_path_region));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                paint.setStrokeWidth(r1.mPathRegionWidth);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mBitmapPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mBitmapPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mCleanConfigBitmapPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mCleanConfigBitmapPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mVirtualWallPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mVirtualWallPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.STROKE);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mRoomDividerPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mRoomDividerPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.robot_map_room_divider));
                paint.setStyle(Paint.Style.STROKE);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mAreaInnerPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mAreaInnerPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setDither(true);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mAreaOutlinePaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mAreaOutlinePaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                TPRobotMapView tPRobotMapView = this.this$0;
                paint.setDither(true);
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(tPRobotMapView.mAreaOutlineWidth);
                return paint;
            }
        });
        this.mAreaCornerOuterPointPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mAreaCornerOuterPointPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setDither(true);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mAreaCornerInnerPointPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mAreaCornerInnerPointPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                TPRobotMapView tPRobotMapView = this.this$0;
                paint.setDither(true);
                paint.setAntiAlias(true);
                paint.setColor(ContextCompat.getColor(tPRobotMapView.getContext(), com.tplink.libtprobotmaprender.a.white));
                return paint;
            }
        });
        this.mAreaSizeInfoPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mAreaSizeInfoPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.black));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mCleanErrorPointPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mCleanErrorPointPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                TPRobotMapView tPRobotMapView = this.this$0;
                paint.setDither(true);
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(ContextCompat.getColor(tPRobotMapView.getContext(), com.tplink.libtprobotmaprender.a.robot_clean_error_point_bg));
                return paint;
            }
        });
        this.mCleanErrorTextPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mCleanErrorTextPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.white));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mRoomNameBgPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mRoomNameBgPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.white));
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mRoomNamePaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mRoomNamePaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(ContextCompat.getColor(this.this$0.getContext(), com.tplink.libtprobotmaprender.a.text_dark_black));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mCleanConfigBgPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mCleanConfigBgPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.mValidRangePaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$mValidRangePaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                TPRobotMapView tPRobotMapView = this.this$0;
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(ContextCompat.getColor(tPRobotMapView.getContext(), com.tplink.libtprobotmaprender.a.robot_valid_range_color));
                paint.setAntiAlias(true);
                return paint;
            }
        });
        this.container.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tplink.libtprobotmaprender.widget.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                TPRobotMapView.e(this.f71346a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        });
    }

    private final boolean E(MotionEvent event) {
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            if (!(j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ROOM), Boolean.TRUE) && this.mCurEditOperation == RobotMapEditOperation.OPERATION_SPLIT_ROOM)) {
                robotMapDrawableBean = null;
            }
            if (robotMapDrawableBean != null) {
                Integer numA = ya0.b.f93187a.a(robotMapDrawableBean, this.mRobotMapMatrix, this.mCoordinateUnitSize, event, this.mRoomDividerEndpointOuterRadius);
                if (numA != null) {
                    this.mCurrentOperationMode = numA.intValue();
                    robotMapDrawableBean.L0();
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean F(MotionEvent event) {
        RobotMapDrawableBean robotMapDrawableBean;
        Integer numB;
        if (!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.EXCLUSION_AREA), Boolean.TRUE) || this.mCurEditOperation != RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA || (robotMapDrawableBean = this.mMapDrawableBean) == null || (numB = ya0.b.f93187a.b(AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA, robotMapDrawableBean, this.mRobotMapMatrix, this.mCoordinateUnitSize, event, this.mAreaDeleteIconRadius, this.mAreaCornerPointOuterRadius)) == null) {
            return false;
        }
        this.mCurrentOperationMode = numB.intValue();
        return true;
    }

    private final void G(final RobotMapDrawableBean robotMapDrawableBean, final RobotMapEditOperation robotMapEditOperation) {
        if (robotMapDrawableBean != null) {
            q<Integer> qVarK = robotMapDrawableBean.k(robotMapEditOperation);
            final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$checkEditOperationStatus$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                    invoke2(bVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar) {
                    ua0.f fVar = this.this$0.mEditOperationListener;
                    if (fVar != null) {
                        fVar.J7(robotMapEditOperation, 1);
                    }
                }
            };
            q<Integer> qVarO0 = qVarK.H(new df0.g() { // from class: com.tplink.libtprobotmaprender.widget.b
                @Override // df0.g
                public final void accept(Object obj) {
                    TPRobotMapView.H(lVar, obj);
                }
            }).R0(jf0.a.e()).o0(bf0.a.a());
            final l<Integer, pf0.j> lVar2 = new l<Integer, pf0.j>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$checkEditOperationStatus$1$2

                /* JADX INFO: compiled from: TPRobotMapView.kt */
                @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                public /* synthetic */ class a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f71345a;

                    static {
                        int[] iArr = new int[RobotMapEditOperation.values().length];
                        try {
                            iArr[RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        try {
                            iArr[RobotMapEditOperation.OPERATION_SPLIT_ROOM.ordinal()] = 5;
                        } catch (NoSuchFieldError unused5) {
                        }
                        f71345a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke2(num);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Integer status) {
                    Object next;
                    va0.b.f91293a.c("TPRobotMapView", "refreshEditOperationStatus: \noperation = " + robotMapEditOperation + "   checkEditOperationValid = " + status);
                    ua0.f fVar = this.mEditOperationListener;
                    if (fVar != null) {
                        RobotMapEditOperation robotMapEditOperation2 = robotMapEditOperation;
                        j.g(status, "status");
                        fVar.J7(robotMapEditOperation2, status.intValue());
                    }
                    RobotMapEditOperation robotMapEditOperation3 = robotMapEditOperation;
                    int i11 = robotMapEditOperation3 == null ? -1 : a.f71345a[robotMapEditOperation3.ordinal()];
                    boolean z11 = false;
                    if (i11 != 1) {
                        if (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5) {
                            TPRobotMapView tPRobotMapView = this;
                            if (tPRobotMapView.mCurrentOperationMode != 0 && status != null && status.intValue() == -15) {
                                z11 = true;
                            }
                            tPRobotMapView.mEditItemOverRange = z11;
                            return;
                        }
                        return;
                    }
                    ua0.b bVar = this.mCustomCleanConfigListener;
                    if (bVar != null) {
                        RobotMapDrawableBean robotMapDrawableBean2 = robotMapDrawableBean;
                        TPRobotMapView tPRobotMapView2 = this;
                        List<RoomDrawableBean> listI0 = robotMapDrawableBean2.i0();
                        if (listI0 != null) {
                            Iterator<T> it = listI0.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                RoomDrawableBean roomDrawableBean = (RoomDrawableBean) next;
                                if (robotMapDrawableBean2.B0(roomDrawableBean) && roomDrawableBean.getMCleanConfig() != null) {
                                    break;
                                }
                            }
                            RoomDrawableBean roomDrawableBean2 = (RoomDrawableBean) next;
                            if (roomDrawableBean2 != null) {
                                bVar.t4(roomDrawableBean2.getMRoomId(), roomDrawableBean2.u(tPRobotMapView2.getContext()), roomDrawableBean2.getMCleanConfig());
                            }
                        }
                    }
                }
            };
            q<Integer> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtprobotmaprender.widget.c
                @Override // df0.g
                public final void accept(Object obj) {
                    TPRobotMapView.I(lVar2, obj);
                }
            });
            final TPRobotMapView$checkEditOperationStatus$1$3 tPRobotMapView$checkEditOperationStatus$1$3 = new l<Throwable, pf0.j>() { // from class: com.tplink.libtprobotmaprender.widget.TPRobotMapView$checkEditOperationStatus$1$3
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    va0.b.f91293a.e("TPRobotMapView", "refreshEditOperationStatus failed", th2);
                }
            };
            qVarG.E(new df0.g() { // from class: com.tplink.libtprobotmaprender.widget.d
                @Override // df0.g
                public final void accept(Object obj) {
                    TPRobotMapView.J(tPRobotMapView$checkEditOperationStatus$1$3, obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean K(MotionEvent event) {
        RobotMapDrawableBean robotMapDrawableBean;
        Integer numC;
        if (!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ROOM), Boolean.TRUE)) {
            return false;
        }
        RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
        if ((robotMapEditOperation != RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO && robotMapEditOperation != RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER && robotMapEditOperation != RobotMapEditOperation.OPERATION_MERGE_ROOM && robotMapEditOperation != RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN && robotMapEditOperation != RobotMapEditOperation.OPERATION_SPLIT_ROOM) || (robotMapDrawableBean = this.mMapDrawableBean) == null || (numC = ya0.b.f93187a.c(robotMapDrawableBean, this.mRobotMapMatrix, this.mCoordinateUnitSize, event)) == null) {
            return false;
        }
        this.mCurrentOperationMode = numC.intValue();
        return true;
    }

    private final boolean L(MotionEvent event) {
        RobotMapDrawableBean robotMapDrawableBean;
        Integer numB;
        if (!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.CLEAN_AREA), Boolean.TRUE)) {
            return false;
        }
        RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
        if ((robotMapEditOperation != RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA && robotMapEditOperation != RobotMapEditOperation.OPERATION_CUSTOM_AREA_CLEAN) || (robotMapDrawableBean = this.mMapDrawableBean) == null || (numB = ya0.b.f93187a.b(AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA, robotMapDrawableBean, this.mRobotMapMatrix, this.mCoordinateUnitSize, event, this.mAreaDeleteIconRadius, this.mAreaCornerPointOuterRadius)) == null) {
            return false;
        }
        this.mCurrentOperationMode = numB.intValue();
        return true;
    }

    private final boolean M(MotionEvent event) {
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            if (!(j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.VIRTUAL_WALL), Boolean.TRUE) && this.mCurEditOperation == RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL)) {
                robotMapDrawableBean = null;
            }
            if (robotMapDrawableBean != null) {
                Integer numD = ya0.b.f93187a.d(robotMapDrawableBean, this.mRobotMapMatrix, this.mCoordinateUnitSize, event, this.mVirtualWallEndpointOuterRadius, this.mVirtualWallDeleteIconRadius, this.mVirtualWallDeleteIconMargin);
                if (numD != null) {
                    this.mCurrentOperationMode = numD.intValue();
                    robotMapDrawableBean.M0();
                    return true;
                }
            }
        }
        return false;
    }

    private final void N() {
        if (this.mMapDrawableBean != null) {
            PointF pointF = this.mRobotMapMiddlePointInView;
            float fV0 = r0.v0() * this.mCoordinateUnitSize * this.mCurScaleRatio * 0.5f;
            float fJ = r0.J() * this.mCoordinateUnitSize * this.mCurScaleRatio * 0.5f;
            float f11 = pointF.x;
            float f12 = f11 + fV0;
            int i11 = this.mBorderLengthLeft;
            if (f12 < i11) {
                S((i11 - fV0) - f11, 0.0f);
            }
            float f13 = pointF.x;
            float f14 = f13 - fV0;
            int i12 = this.mViewWidth;
            int i13 = this.mBorderLengthRight;
            if (f14 > i12 - i13) {
                S(((i12 - i13) + fV0) - f13, 0.0f);
            }
            float f15 = pointF.y;
            float f16 = f15 + fJ;
            int i14 = this.mBorderLengthTop;
            if (f16 < i14) {
                S(0.0f, (i14 - fJ) - f15);
            }
            float f17 = pointF.y;
            float f18 = f17 - fJ;
            int i15 = this.mViewHeight;
            int i16 = this.mBorderLengthBottom;
            if (f18 > i15 - i16) {
                S(0.0f, ((i15 - i16) + fJ) - f17);
            }
        }
        va0.b.f91293a.c("TPRobotMapView", "checkRobotMapBorderRange: \n mRobotMapMiddlePointInView = " + this.mRobotMapMiddlePointInView);
    }

    private final float O(float scaleRatio, Float specifiedMinScaleRatio, Float specifiedMaxScaleRatio) {
        float fMax = Math.max(specifiedMinScaleRatio != null ? specifiedMinScaleRatio.floatValue() : 0.2f, Math.min(specifiedMaxScaleRatio != null ? specifiedMaxScaleRatio.floatValue() : 2.0f, this.mCurScaleRatio * scaleRatio));
        va0.b.f91293a.c("TPRobotMapView", "checkScaleRatioRange(" + scaleRatio + "): \n mCurrentScaleRatio = " + this.mCurScaleRatio + " \n newScaleRatio = " + fMax + " \n return " + (fMax / this.mCurScaleRatio));
        return fMax / this.mCurScaleRatio;
    }

    static /* synthetic */ float P(TPRobotMapView tPRobotMapView, float f11, Float f12, Float f13, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f12 = null;
        }
        if ((i11 & 4) != 0) {
            f13 = null;
        }
        return tPRobotMapView.O(f11, f12, f13);
    }

    private final boolean Q(MotionEvent event) {
        Integer numE;
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            if (!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ERROR_POINT), Boolean.TRUE)) {
                robotMapDrawableBean = null;
            }
            RobotMapDrawableBean robotMapDrawableBean2 = robotMapDrawableBean;
            if (robotMapDrawableBean2 != null && (numE = ya0.b.f93187a.e(robotMapDrawableBean2, this.mRobotMapMatrix, this.mCoordinateUnitSize, event, this.mCleanErrorPointSize)) != null) {
                this.mCurrentOperationMode = numE.intValue();
                return true;
            }
        }
        return false;
    }

    private final boolean R() {
        boolean z11 = this.mCurEditOperation == RobotMapEditOperation.OPERATION_SELECT_POSITION;
        if (z11) {
            this.mCurrentOperationMode = 20;
        }
        return z11;
    }

    private final void S(float f11, float f12) {
        this.mRobotMapMatrix.postTranslate(f11, f12);
        this.mRobotMapMiddlePointInView.offset(f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        ya0.a.f93186a.c(robotMapDrawableBean.x(), this.mBarrierWidth, this.mCoordinateUnitSize, robotMapDrawableBean.Y(), robotMapDrawableBean.getMAngle(), this.mMapBgBitmapMargin, this.mCompressRatio, canvas, getMBarrierPaint());
    }

    private final void U(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        Point pointY;
        if (!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.BASE_STATION), Boolean.TRUE) || (pointY = robotMapDrawableBean.y()) == null) {
            return;
        }
        int iT = robotMapDrawableBean.T();
        int i11 = pointY.x;
        int i12 = this.mCoordinateUnitSize;
        int i13 = i11 * i12;
        int i14 = pointY.y * i12;
        int iMax = (int) (Math.max((this.mBaseStationSize * 300) / iT, this.mBaseStationMinSize / this.mCurScaleRatio) / 2);
        int width = (int) (iMax * (getMBaseStationBitmap().getWidth() / getMBaseStationBitmap().getHeight()));
        canvas.drawBitmap(getMBaseStationBitmap(), new Rect(0, 0, getMBaseStationBitmap().getWidth(), getMBaseStationBitmap().getHeight()), new Rect(i13 - width, i14 - iMax, i13 + width, i14 + iMax), getMBitmapPaint());
        va0.b.f91293a.c("TPRobotMapView", "drawBaseStation: \n x = " + pointY.x + "  y = " + pointY.y);
    }

    private final void V(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        if (j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.CLEAN_AREA), Boolean.TRUE)) {
            getMAreaInnerPaint().setColor(ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.temp_area_inner_color));
            Paint mAreaOutlinePaint = getMAreaOutlinePaint();
            Context context = getContext();
            int i11 = com.tplink.libtprobotmaprender.a.temp_area_outline_color;
            mAreaOutlinePaint.setColor(ContextCompat.getColor(context, i11));
            getMAreaCornerOuterPointPaint().setColor(ContextCompat.getColor(getContext(), i11));
            RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
            boolean z11 = robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA || robotMapEditOperation == RobotMapEditOperation.OPERATION_CUSTOM_AREA_CLEAN;
            List<AreaDrawableBean> listC = z11 ? robotMapDrawableBean.C() : robotMapDrawableBean.z();
            boolean z12 = !z11;
            Context context2 = getContext();
            j.g(context2, "context");
            Context context3 = getContext();
            j.g(context3, "context");
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{va0.a.r(4, context2) / this.mCurScaleRatio, va0.a.r(2, context3) / this.mCurScaleRatio}, 0.0f);
            if (listC != null) {
                ya0.a aVar = ya0.a.f93186a;
                int i12 = this.mCoordinateUnitSize;
                float f11 = 1 / this.mCurScaleRatio;
                Paint mBitmapPaint = getMBitmapPaint();
                Bitmap mDeleteBlueIconBitmap = getMDeleteBlueIconBitmap();
                float f12 = this.mAreaDeleteIconRadius;
                Paint mAreaOutlinePaint2 = getMAreaOutlinePaint();
                float f13 = this.mAreaOutlineWidth;
                Paint mAreaInnerPaint = getMAreaInnerPaint();
                Paint mAreaCornerOuterPointPaint = getMAreaCornerOuterPointPaint();
                float f14 = this.mAreaCornerPointOuterRadius;
                Paint mAreaCornerInnerPointPaint = getMAreaCornerInnerPointPaint();
                float f15 = this.mAreaCornerPointInnerRadius;
                Paint mAreaSizeInfoPaint = getMAreaSizeInfoPaint();
                int i13 = this.mRoomNameSize;
                Context context4 = getContext();
                j.g(context4, "context");
                ya0.a.b(aVar, listC, robotMapDrawableBean, i12, z12, z11, false, f11, 0, null, mBitmapPaint, mDeleteBlueIconBitmap, f12, mAreaOutlinePaint2, f13, dashPathEffect, mAreaInnerPaint, mAreaCornerOuterPointPaint, f14, mAreaCornerInnerPointPaint, f15, mAreaSizeInfoPaint, i13, canvas, context4, 384, null);
            }
        }
    }

    private final void W(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        RobotMapViewItem robotMapViewItem = this.mCurrentEditableItem;
        if (robotMapViewItem != null) {
            int size = getMItemDrawOrder().size();
            for (int i11 = 0; i11 < size; i11++) {
                if (getMItemDrawOrder().get(i11) == robotMapViewItem) {
                    getMItemDrawOrder().remove(i11);
                    getMItemDrawOrder().add(0, robotMapViewItem);
                }
            }
        }
        for (int size2 = getMItemDrawOrder().size() - 1; -1 < size2; size2--) {
            int i12 = b.f71343b[getMItemDrawOrder().get(size2).ordinal()];
            if (i12 == 1) {
                k0(robotMapDrawableBean, canvas);
            } else if (i12 == 2) {
                Y(robotMapDrawableBean, canvas);
            }
        }
        c0(robotMapDrawableBean, canvas);
    }

    private final void X(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        if (j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ERROR_POINT), Boolean.TRUE)) {
            Iterator<com.tplink.libtprobotmapcommon.model.viewitem.a> it = robotMapDrawableBean.A().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                float f11 = it.next().b(robotMapDrawableBean.getMAngle()).x;
                int i12 = this.mCoordinateUnitSize;
                float f12 = f11 * i12;
                float f13 = r3.y * i12;
                float f14 = this.mCleanErrorPointSize;
                float f15 = this.mCurScaleRatio;
                float f16 = this.mCleanErrorOrderSize / f15;
                getMCleanErrorTextPaint().setTextSize(f16);
                canvas.drawCircle(f12, f13, (f14 / f15) / 2, getMCleanErrorPointPaint());
                canvas.drawText(String.valueOf(i11), f12, f13 + (f16 * 0.36f), getMCleanErrorTextPaint());
                i11++;
            }
        }
    }

    private final void Y(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        if (j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.EXCLUSION_AREA), Boolean.TRUE)) {
            RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
            boolean z11 = robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA;
            boolean z12 = robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL;
            List<AreaDrawableBean> listE = z11 ? robotMapDrawableBean.E() : robotMapDrawableBean.I();
            getMAreaInnerPaint().setColor(z12 ? ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.exclusion_area_inner_disable_color) : ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.exclusion_area_inner_color));
            getMAreaOutlinePaint().setColor(z12 ? ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.exclusion_area_outline_disable_color) : ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.exclusion_area_outline_color));
            getMAreaCornerOuterPointPaint().setColor(ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.exclusion_area_outline_color));
            Context context = getContext();
            j.g(context, "context");
            Context context2 = getContext();
            j.g(context2, "context");
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{va0.a.r(4, context) / this.mCurScaleRatio, va0.a.r(2, context2) / this.mCurScaleRatio}, 0.0f);
            if (listE != null) {
                ya0.a aVar = ya0.a.f93186a;
                int i11 = this.mCoordinateUnitSize;
                float f11 = 1 / this.mCurScaleRatio;
                Paint mBitmapPaint = getMBitmapPaint();
                Bitmap mDeleteRedIconBitmap = getMDeleteRedIconBitmap();
                float f12 = this.mAreaDeleteIconRadius;
                Paint mAreaOutlinePaint = getMAreaOutlinePaint();
                float f13 = this.mAreaOutlineWidth;
                Paint mAreaInnerPaint = getMAreaInnerPaint();
                Paint mAreaCornerOuterPointPaint = getMAreaCornerOuterPointPaint();
                float f14 = this.mAreaCornerPointOuterRadius;
                Paint mAreaCornerInnerPointPaint = getMAreaCornerInnerPointPaint();
                float f15 = this.mAreaCornerPointInnerRadius;
                Paint mAreaSizeInfoPaint = getMAreaSizeInfoPaint();
                int i12 = this.mRoomNameSize;
                Context context3 = getContext();
                j.g(context3, "context");
                ya0.a.b(aVar, listE, robotMapDrawableBean, i11, false, z11, z12, f11, 0, null, mBitmapPaint, mDeleteRedIconBitmap, f12, mAreaOutlinePaint, f13, dashPathEffect, mAreaInnerPaint, mAreaCornerOuterPointPaint, f14, mAreaCornerInnerPointPaint, f15, mAreaSizeInfoPaint, i12, canvas, context3, 384, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        com.tplink.libtprobotmapcommon.model.viewitem.b bVarZ = robotMapDrawableBean.Z();
        if (!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.PATH), Boolean.TRUE)) {
            bVarZ = null;
        }
        com.tplink.libtprobotmapcommon.model.viewitem.b bVar = bVarZ;
        if (bVar != null) {
            ya0.a.f93186a.d(bVar, this.mCoordinateUnitSize, robotMapDrawableBean.Y(), robotMapDrawableBean.getMAngle(), this.mMapBgBitmapMargin, this.mCompressRatio, canvas, getMPathPaint(), getMPathRegionPaint());
        }
    }

    private final void a0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        Bitmap mRobotDefaultIconBitmap;
        Point pointF0;
        if (j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ROBOT), Boolean.TRUE)) {
            int i11 = b.f71344c[this.mCurRobotIconState.ordinal()];
            if (i11 == 1) {
                mRobotDefaultIconBitmap = getMRobotDefaultIconBitmap();
            } else if (i11 == 2) {
                mRobotDefaultIconBitmap = getMRobotWorkingIconBitmap();
            } else if (i11 == 3) {
                mRobotDefaultIconBitmap = getMRobotChargingIconBitmap();
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                mRobotDefaultIconBitmap = getMRobotErrorIconBitmap();
            }
            if (!this.mCurRobotAtBase || (pointF0 = robotMapDrawableBean.y()) == null) {
                pointF0 = robotMapDrawableBean.f0();
            }
            if (pointF0 != null) {
                Matrix matrix = new Matrix();
                float width = mRobotDefaultIconBitmap.getWidth() / 2;
                float fMax = Math.max((this.mRobotSize * 300) / robotMapDrawableBean.T(), this.mRobotMinSize / this.mCurScaleRatio) / 2.0f;
                matrix.setRotate(robotMapDrawableBean.e0() - 90, width, width);
                float f11 = fMax / width;
                matrix.postScale(f11, f11, width, width);
                int i12 = pointF0.x;
                int i13 = this.mCoordinateUnitSize;
                matrix.postTranslate((i12 * i13) - width, (pointF0.y * i13) - width);
                canvas.drawBitmap(mRobotDefaultIconBitmap, matrix, getMBitmapPaint());
                va0.b.f91293a.c("TPRobotMapView", "drawRobot: \n x = " + pointF0.x + "  y = " + pointF0.y);
            }
        }
    }

    private final void b0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        RobotMapEditOperation robotMapEditOperation;
        float f11;
        Iterator it;
        RobotMapAngle robotMapAngle;
        int i11;
        float f12;
        float f13;
        int color;
        RobotMapEditOperation robotMapEditOperation2;
        if ((!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ROOM_CLEAN_CONFIG), Boolean.TRUE) && (robotMapEditOperation2 = this.mCurEditOperation) != RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN && robotMapEditOperation2 != RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN) || (robotMapEditOperation = this.mCurEditOperation) == RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER || robotMapEditOperation == RobotMapEditOperation.OPERATION_DISPLAY_ROOM_ORDER) {
            return;
        }
        float fMax = Math.max(this.mRoomNameMinSize, Math.min(this.mRoomNameMaxSize, this.mRoomNameSize * this.mCurScaleRatio));
        float f14 = this.mCurScaleRatio;
        float f15 = fMax / f14;
        float fMax2 = Math.max(this.mRoomOrderTextMinSize, Math.min(this.mRoomOrderTextMaxSize, this.mRoomOrderTextSize * f14)) / this.mCurScaleRatio;
        RobotMapAngle mAngle = robotMapDrawableBean.getMAngle();
        int i12 = this.mCoordinateUnitSize;
        float fMax3 = Math.max(this.mCleanConfigIconMinSize, Math.min(this.mCleanConfigIconMaxSize, this.mCleanConfigIconSize * this.mCurScaleRatio));
        float f16 = this.mCurScaleRatio;
        float f17 = fMax3 / f16;
        float f18 = this.mCleanConfigIconMargin / f16;
        float f19 = 2;
        float f21 = f18 * f19;
        float f22 = (3 * f17) + f21;
        float f23 = f21 + f17;
        float f24 = this.mCurEditOperation == RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN ? -(f15 + (f23 / 2.0f)) : -(((this.mRoomOrderTextPaddingSize + (this.mRoomInfoMarginSize * 2)) / f16) + f15 + fMax2 + (f23 / 2.0f));
        List<RoomDrawableBean> listB = robotMapDrawableBean.B();
        if (listB != null) {
            Iterator it2 = listB.iterator();
            while (it2.hasNext()) {
                RoomDrawableBean roomDrawableBean = (RoomDrawableBean) it2.next();
                RobotCleanConfig mCleanConfig = roomDrawableBean.getMCleanConfig();
                if (mCleanConfig != null) {
                    boolean zB0 = robotMapDrawableBean.B0(roomDrawableBean);
                    float f25 = roomDrawableBean.j(mAngle).x * i12;
                    float f26 = (roomDrawableBean.j(mAngle).y * i12) + f24;
                    float f27 = f22 / f19;
                    f11 = f24;
                    it = it2;
                    Path path = new Path();
                    path.moveTo(f25 - f27, f26);
                    path.lineTo(f27 + f25, f26);
                    Paint mCleanConfigBgPaint = getMCleanConfigBgPaint();
                    mCleanConfigBgPaint.setStrokeWidth(f23);
                    if (zB0) {
                        robotMapAngle = mAngle;
                        color = ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.robot_clean_config_select_bg);
                    } else {
                        robotMapAngle = mAngle;
                        color = ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.white);
                    }
                    mCleanConfigBgPaint.setColor(color);
                    canvas.drawPath(path, getMCleanConfigBgPaint());
                    List<Bitmap> mCleanTimeIconSelectBitmaps = zB0 ? getMCleanTimeIconSelectBitmaps() : getMCleanTimeIconUnselectBitmaps();
                    int cleanTimes = mCleanConfig.getCleanTimes() - 1;
                    Bitmap bitmap = (cleanTimes < 0 || cleanTimes > r.k(mCleanTimeIconSelectBitmaps)) ? (Bitmap) CollectionsKt___CollectionsKt.N(getMCleanTimeIconSelectBitmaps()) : mCleanTimeIconSelectBitmaps.get(cleanTimes);
                    if (bitmap != null) {
                        float f28 = (f25 - f17) - f18;
                        i11 = i12;
                        f12 = f22;
                        float f29 = f17 / f19;
                        f13 = f23;
                        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new RectF(f28 - f29, f26 - f29, f28 + f29, f29 + f26), getMCleanConfigBitmapPaint());
                    } else {
                        i11 = i12;
                        f12 = f22;
                        f13 = f23;
                    }
                    List<Bitmap> mSuctionLevelSelectBitmaps = zB0 ? getMSuctionLevelSelectBitmaps() : getMSuctionLevelUnselectBitmaps();
                    int sweepLevel = mCleanConfig.getSweepLevel();
                    Bitmap bitmap2 = (sweepLevel < 0 || sweepLevel > r.k(mSuctionLevelSelectBitmaps)) ? (Bitmap) CollectionsKt___CollectionsKt.N(getMSuctionLevelSelectBitmaps()) : mSuctionLevelSelectBitmaps.get(sweepLevel);
                    if (bitmap2 != null) {
                        float f31 = f17 / f19;
                        canvas.drawBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), new RectF(f25 - f31, f26 - f31, f25 + f31, f31 + f26), getMCleanConfigBitmapPaint());
                    }
                    List<Bitmap> mMopLevelSelectBitmaps = zB0 ? getMMopLevelSelectBitmaps() : getMMopLevelUnselectBitmaps();
                    int mopLevel = mCleanConfig.getMopLevel();
                    Bitmap bitmap3 = (mopLevel < 0 || mopLevel > r.k(mMopLevelSelectBitmaps)) ? (Bitmap) CollectionsKt___CollectionsKt.N(getMMopLevelSelectBitmaps()) : mMopLevelSelectBitmaps.get(mopLevel);
                    if (bitmap3 != null) {
                        float f32 = f25 + f17 + f18;
                        float f33 = f17 / f19;
                        canvas.drawBitmap(bitmap3, new Rect(0, 0, bitmap3.getWidth(), bitmap3.getHeight()), new RectF(f32 - f33, f26 - f33, f32 + f33, f26 + f33), getMCleanConfigBitmapPaint());
                    }
                } else {
                    f11 = f24;
                    it = it2;
                    robotMapAngle = mAngle;
                    i11 = i12;
                    f12 = f22;
                    f13 = f23;
                }
                f24 = f11;
                it2 = it;
                mAngle = robotMapAngle;
                i12 = i11;
                f22 = f12;
                f23 = f13;
            }
        }
    }

    private final void c0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        if (j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ROOM), Boolean.TRUE) && this.mCurEditOperation == RobotMapEditOperation.OPERATION_SPLIT_ROOM) {
            Context context = getContext();
            j.g(context, "context");
            Context context2 = getContext();
            j.g(context2, "context");
            float fR = va0.a.r(2, context2);
            float f11 = this.mCurScaleRatio;
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{va0.a.r(4, context) / this.mCurScaleRatio, fR / f11}, (this.mVirtualWallEndpointOuterRadius * 2) / f11);
            ya0.a aVar = ya0.a.f93186a;
            int i11 = this.mCoordinateUnitSize;
            float f12 = 1 / this.mCurScaleRatio;
            Paint mRoomDividerPaint = getMRoomDividerPaint();
            int i12 = this.mRoomDividerWidth;
            Paint mAreaCornerOuterPointPaint = getMAreaCornerOuterPointPaint();
            int i13 = this.mRoomDividerEndpointOuterRadius;
            Paint mAreaCornerInnerPointPaint = getMAreaCornerInnerPointPaint();
            int i14 = this.mRoomDividerEndpointInnerRadius;
            Context context3 = getContext();
            j.g(context3, "context");
            aVar.e(robotMapDrawableBean, i11, f12, mRoomDividerPaint, i12, dashPathEffect, mAreaCornerOuterPointPaint, i13, mAreaCornerInnerPointPaint, i14, canvas, context3);
        }
    }

    private final void d0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        int color;
        if (j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ROOM), Boolean.TRUE)) {
            RobotMapAngle mAngle = robotMapDrawableBean.getMAngle();
            List<RoomDrawableBean> listI0 = robotMapDrawableBean.i0();
            if (listI0 != null) {
                for (RoomDrawableBean roomDrawableBean : listI0) {
                    float fMax = Math.max(this.mRoomNameMinSize, Math.min(this.mRoomNameMaxSize, this.mRoomNameSize * this.mCurScaleRatio)) / this.mCurScaleRatio;
                    float f11 = roomDrawableBean.j(mAngle).x * this.mCoordinateUnitSize;
                    float f12 = roomDrawableBean.j(mAngle).y * this.mCoordinateUnitSize;
                    RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
                    switch (robotMapEditOperation == null ? -1 : b.f71342a[robotMapEditOperation.ordinal()]) {
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            color = robotMapDrawableBean.B0(roomDrawableBean) ? ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.text_dark_black) : ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.text_black_24);
                            break;
                        case 7:
                        default:
                            color = ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.text_black_64);
                            break;
                        case 8:
                        case 12:
                            color = robotMapDrawableBean.B0(roomDrawableBean) ? ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.text_black_64) : ContextCompat.getColor(getContext(), com.tplink.libtprobotmaprender.a.text_black_24);
                            break;
                    }
                    Paint paint = new Paint();
                    paint.setColor(color);
                    paint.setTextAlign(Paint.Align.CENTER);
                    paint.setTextSize(fMax);
                    paint.setAntiAlias(true);
                    canvas.drawText(roomDrawableBean.u(getContext()), f11, f12, paint);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(TPRobotMapView this$0, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        j.h(this$0, "this$0");
        boolean z11 = false;
        if (view != null && view.getMeasuredWidth() == this$0.container.getMeasuredWidth()) {
            z11 = true;
        }
        if (z11 && view.getMeasuredHeight() == this$0.container.getMeasuredHeight()) {
            return;
        }
        va0.b bVar = va0.b.f91293a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("OnLayoutChangeListener: \n v = ");
        sb2.append(view);
        sb2.append(" \n container = ");
        sb2.append(this$0.container);
        sb2.append(" \n v.measuredWidth = ");
        sb2.append(view != null ? Integer.valueOf(view.getMeasuredWidth()) : null);
        sb2.append("  v.measuredHeight = ");
        sb2.append(view != null ? Integer.valueOf(view.getMeasuredHeight()) : null);
        sb2.append(" \n container.measuredWidth = ");
        sb2.append(this$0.container.getMeasuredWidth());
        sb2.append("  container.measuredHeight = ");
        sb2.append(this$0.container.getMeasuredHeight());
        sb2.append(" \n this.measuredWidth = ");
        sb2.append(this$0.getMeasuredWidth());
        sb2.append("  this.measuredHeight = ");
        sb2.append(this$0.getMeasuredHeight());
        bVar.c("TPRobotMapView", sb2.toString());
        this$0.requestLayout();
    }

    private final void e0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        List<RoomDrawableBean> listI0;
        RobotMapEditOperation robotMapEditOperation;
        Boolean bool = this.mViewItemDrawableMap.get(RobotMapViewItem.ROOM);
        Boolean bool2 = Boolean.TRUE;
        if (!j.c(bool, bool2) || (listI0 = robotMapDrawableBean.i0()) == null) {
            return;
        }
        if (!((j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ROOM_CLEAN_ORDER), bool2) || (robotMapEditOperation = this.mCurEditOperation) == RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER || robotMapEditOperation == RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN) && this.mCurEditOperation != RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN)) {
            listI0 = null;
        }
        if (listI0 != null) {
            if (this.mCurEditOperation == RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN) {
                ArrayList<RoomDrawableBean> arrayList = new ArrayList();
                for (Object obj : listI0) {
                    if (((RoomDrawableBean) obj).getMCleanConfig() != null) {
                        arrayList.add(obj);
                    }
                }
                for (RoomDrawableBean roomDrawableBean : arrayList) {
                    Integer numValueOf = Integer.valueOf(robotMapDrawableBean.g0(roomDrawableBean));
                    if (!(numValueOf.intValue() >= 0)) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        f0(roomDrawableBean, robotMapDrawableBean.getMAngle(), numValueOf.intValue(), canvas);
                    }
                }
                return;
            }
            ArrayList<RoomDrawableBean> arrayList2 = new ArrayList();
            for (Object obj2 : listI0) {
                if (robotMapDrawableBean.B0((RoomDrawableBean) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            for (RoomDrawableBean roomDrawableBean2 : arrayList2) {
                Integer numValueOf2 = Integer.valueOf(robotMapDrawableBean.j0(roomDrawableBean2));
                if (!(numValueOf2.intValue() >= 0)) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    f0(roomDrawableBean2, robotMapDrawableBean.getMAngle(), numValueOf2.intValue(), canvas);
                }
            }
        }
    }

    private final void f0(RoomDrawableBean roomDrawableBean, RobotMapAngle robotMapAngle, int i11, Canvas canvas) {
        if (i11 > 0) {
            Point pointJ = roomDrawableBean.j(robotMapAngle);
            float fMax = Math.max(this.mRoomNameMinSize, Math.min(this.mRoomNameMaxSize, this.mRoomNameSize * this.mCurScaleRatio));
            float f11 = this.mCurScaleRatio;
            float f12 = fMax / f11;
            float fMax2 = Math.max(this.mRoomOrderTextMinSize, Math.min(this.mRoomOrderTextMaxSize, this.mRoomOrderTextSize * f11));
            float f13 = this.mCurScaleRatio;
            float f14 = fMax2 / f13;
            float f15 = ((this.mRoomOrderTextPaddingSize / f13) + f14) / 2;
            float f16 = pointJ.x;
            int i12 = this.mCoordinateUnitSize;
            float f17 = f16 * i12;
            float f18 = ((pointJ.y * i12) - f12) - f15;
            canvas.drawCircle(f17, f18, f15, getMRoomNameBgPaint());
            getMRoomNamePaint().setTextSize(f14);
            canvas.drawText(String.valueOf(i11), f17, f18 + (f14 / 2.4f), getMRoomNamePaint());
        }
    }

    private final void g0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        List<RoomDrawableBean> listI0 = robotMapDrawableBean.i0();
        if (listI0 != null) {
            if (!(this.mCurEditOperation == RobotMapEditOperation.OPERATION_MERGE_ROOM)) {
                listI0 = null;
            }
            if (listI0 != null) {
                ArrayList<RoomDrawableBean> arrayList = new ArrayList();
                for (Object obj : listI0) {
                    if (robotMapDrawableBean.B0((RoomDrawableBean) obj)) {
                        arrayList.add(obj);
                    }
                }
                for (RoomDrawableBean roomDrawableBean : arrayList) {
                    ya0.a aVar = ya0.a.f93186a;
                    int i11 = this.mCoordinateUnitSize;
                    RobotMapAngle mAngle = robotMapDrawableBean.getMAngle();
                    float f11 = 1 / this.mCurScaleRatio;
                    Paint mBitmapPaint = getMBitmapPaint();
                    Bitmap mSelectedRoomIconBitmap = getMSelectedRoomIconBitmap();
                    j.g(mSelectedRoomIconBitmap, "mSelectedRoomIconBitmap");
                    aVar.f(roomDrawableBean, i11, mAngle, f11, mBitmapPaint, mSelectedRoomIconBitmap, this.mRoomNameSize, canvas);
                }
            }
        }
    }

    private final Paint getMAreaCornerInnerPointPaint() {
        return (Paint) this.mAreaCornerInnerPointPaint.getValue();
    }

    private final Paint getMAreaCornerOuterPointPaint() {
        return (Paint) this.mAreaCornerOuterPointPaint.getValue();
    }

    private final Paint getMAreaInnerPaint() {
        return (Paint) this.mAreaInnerPaint.getValue();
    }

    private final Paint getMAreaOutlinePaint() {
        return (Paint) this.mAreaOutlinePaint.getValue();
    }

    private final Paint getMAreaSizeInfoPaint() {
        return (Paint) this.mAreaSizeInfoPaint.getValue();
    }

    private final Paint getMBarrierPaint() {
        return (Paint) this.mBarrierPaint.getValue();
    }

    private final Bitmap getMBaseStationBitmap() {
        return (Bitmap) this.mBaseStationBitmap.getValue();
    }

    private final Paint getMBitmapPaint() {
        return (Paint) this.mBitmapPaint.getValue();
    }

    private final Paint getMCleanConfigBgPaint() {
        return (Paint) this.mCleanConfigBgPaint.getValue();
    }

    private final Paint getMCleanConfigBitmapPaint() {
        return (Paint) this.mCleanConfigBitmapPaint.getValue();
    }

    private final Paint getMCleanErrorPointPaint() {
        return (Paint) this.mCleanErrorPointPaint.getValue();
    }

    private final Paint getMCleanErrorTextPaint() {
        return (Paint) this.mCleanErrorTextPaint.getValue();
    }

    private final List<Bitmap> getMCleanTimeIconSelectBitmaps() {
        return (List) this.mCleanTimeIconSelectBitmaps.getValue();
    }

    private final List<Bitmap> getMCleanTimeIconUnselectBitmaps() {
        return (List) this.mCleanTimeIconUnselectBitmaps.getValue();
    }

    private final Bitmap getMDeleteBlueIconBitmap() {
        return (Bitmap) this.mDeleteBlueIconBitmap.getValue();
    }

    private final Bitmap getMDeleteRedIconBitmap() {
        return (Bitmap) this.mDeleteRedIconBitmap.getValue();
    }

    private final LinkedList<RobotMapViewItem> getMItemDrawOrder() {
        return (LinkedList) this.mItemDrawOrder.getValue();
    }

    private final List<Bitmap> getMMopLevelSelectBitmaps() {
        return (List) this.mMopLevelSelectBitmaps.getValue();
    }

    private final List<Bitmap> getMMopLevelUnselectBitmaps() {
        return (List) this.mMopLevelUnselectBitmaps.getValue();
    }

    private final Paint getMPathPaint() {
        return (Paint) this.mPathPaint.getValue();
    }

    private final Paint getMPathRegionPaint() {
        return (Paint) this.mPathRegionPaint.getValue();
    }

    private final Bitmap getMRobotChargingIconBitmap() {
        return (Bitmap) this.mRobotChargingIconBitmap.getValue();
    }

    private final Bitmap getMRobotDefaultIconBitmap() {
        return (Bitmap) this.mRobotDefaultIconBitmap.getValue();
    }

    private final Bitmap getMRobotErrorIconBitmap() {
        return (Bitmap) this.mRobotErrorIconBitmap.getValue();
    }

    private final Bitmap getMRobotWorkingIconBitmap() {
        return (Bitmap) this.mRobotWorkingIconBitmap.getValue();
    }

    private final Paint getMRoomDividerPaint() {
        return (Paint) this.mRoomDividerPaint.getValue();
    }

    private final Paint getMRoomNameBgPaint() {
        return (Paint) this.mRoomNameBgPaint.getValue();
    }

    private final Paint getMRoomNamePaint() {
        return (Paint) this.mRoomNamePaint.getValue();
    }

    private final Bitmap getMSelectedRoomIconBitmap() {
        return (Bitmap) this.mSelectedRoomIconBitmap.getValue();
    }

    private final Paint getMSpacePaint() {
        return (Paint) this.mSpacePaint.getValue();
    }

    private final List<Bitmap> getMSuctionLevelSelectBitmaps() {
        return (List) this.mSuctionLevelSelectBitmaps.getValue();
    }

    private final List<Bitmap> getMSuctionLevelUnselectBitmaps() {
        return (List) this.mSuctionLevelUnselectBitmaps.getValue();
    }

    private final Bitmap getMTouchedLocationBitmap() {
        return (Bitmap) this.mTouchedLocationBitmap.getValue();
    }

    private final Paint getMUndefinedPaint() {
        return (Paint) this.mUndefinedPaint.getValue();
    }

    private final int getMUnselectedRoomGrayColor() {
        return ((Number) this.mUnselectedRoomGrayColor.getValue()).intValue();
    }

    private final Paint getMValidRangePaint() {
        return (Paint) this.mValidRangePaint.getValue();
    }

    private final PointF getMViewMiddlePoint() {
        return (PointF) this.mViewMiddlePoint.getValue();
    }

    private final Paint getMVirtualWallPaint() {
        return (Paint) this.mVirtualWallPaint.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h0(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean r18, android.graphics.Canvas r19) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtprobotmaprender.widget.TPRobotMapView.h0(com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean, android.graphics.Canvas):void");
    }

    private final void i0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        com.tplink.libtprobotmapcommon.model.a mTouchedLocation;
        Point pointB;
        if (!j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.TOUCHED_LOCATION), Boolean.TRUE) || (mTouchedLocation = robotMapDrawableBean.getMTouchedLocation()) == null || (pointB = mTouchedLocation.b(robotMapDrawableBean.getMAngle())) == null) {
            return;
        }
        Matrix matrix = new Matrix();
        float width = getMTouchedLocationBitmap().getWidth() / 2.0f;
        float f11 = this.mTouchedLocationSize / ((2 * width) * this.mCurScaleRatio);
        matrix.postScale(f11, f11, width, width);
        int i11 = pointB.x;
        int i12 = this.mCoordinateUnitSize;
        matrix.postTranslate((i11 * i12) - width, (pointB.y * i12) - width);
        canvas.drawBitmap(getMTouchedLocationBitmap(), matrix, getMBitmapPaint());
    }

    private final void j0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        if (this.mEditItemOverRange) {
            RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
            if (robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL || robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA || robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA || robotMapEditOperation == RobotMapEditOperation.OPERATION_SPLIT_ROOM) {
                Point pointY = robotMapDrawableBean.Y();
                Point pointW = robotMapDrawableBean.W();
                float fT = 4000 / robotMapDrawableBean.T();
                int i11 = this.mCoordinateUnitSize;
                canvas.drawRect((pointY.x - fT) * i11, (pointY.y - fT) * i11, (pointW.x + fT) * i11, (pointW.y + fT) * i11, getMValidRangePaint());
            }
        }
    }

    private final void k0(RobotMapDrawableBean robotMapDrawableBean, Canvas canvas) {
        if (j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.VIRTUAL_WALL), Boolean.TRUE)) {
            boolean z11 = this.mCurEditOperation == RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL;
            Context context = getContext();
            j.g(context, "context");
            Context context2 = getContext();
            j.g(context2, "context");
            float fR = va0.a.r(2, context2);
            float f11 = this.mCurScaleRatio;
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{va0.a.r(4, context) / this.mCurScaleRatio, fR / f11}, (this.mVirtualWallEndpointOuterRadius * 2) / f11);
            Paint mAreaCornerOuterPointPaint = getMAreaCornerOuterPointPaint();
            Context context3 = getContext();
            int i11 = com.tplink.libtprobotmaprender.a.virtual_wall_color;
            mAreaCornerOuterPointPaint.setColor(ContextCompat.getColor(context3, i11));
            getMVirtualWallPaint().setColor(ContextCompat.getColor(getContext(), i11));
            int i12 = this.mVirtualWallWidth;
            float fMax = Math.max(i12, Math.min(this.mVirtualWallMaxWidth, i12 * this.mCurScaleRatio));
            ya0.a aVar = ya0.a.f93186a;
            int i13 = this.mCoordinateUnitSize;
            float f12 = 1 / this.mCurScaleRatio;
            Paint mVirtualWallPaint = getMVirtualWallPaint();
            Paint mAreaCornerOuterPointPaint2 = getMAreaCornerOuterPointPaint();
            int i14 = this.mVirtualWallEndpointOuterRadius;
            Paint mAreaCornerInnerPointPaint = getMAreaCornerInnerPointPaint();
            int i15 = this.mVirtualWallEndpointInnerRadius;
            Paint mBitmapPaint = getMBitmapPaint();
            Bitmap mDeleteRedIconBitmap = getMDeleteRedIconBitmap();
            int i16 = this.mVirtualWallDeleteIconRadius;
            float f13 = this.mVirtualWallDeleteIconMargin;
            Paint mAreaSizeInfoPaint = getMAreaSizeInfoPaint();
            int i17 = this.mRoomNameSize;
            float f14 = this.mVirtualWallTextMargin;
            Context context4 = getContext();
            j.g(context4, "context");
            ya0.a.i(aVar, robotMapDrawableBean, i13, z11, false, f12, 0, null, mVirtualWallPaint, fMax, dashPathEffect, mAreaCornerOuterPointPaint2, i14, mAreaCornerInnerPointPaint, i15, mBitmapPaint, mDeleteRedIconBitmap, i16, f13, mAreaSizeInfoPaint, i17, f14, canvas, context4, 96, null);
        }
    }

    private final void l0(float f11, float f12) {
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            ya0.b.f93187a.g(robotMapDrawableBean, this.mCurrentSelectedItem, this.mCoordinateUnitSize, this.mCurScaleRatio, this.mCurrentOperationMode, f11, f12);
            G(robotMapDrawableBean, this.mCurrentSelectedItem == RobotMapViewItem.CLEAN_AREA ? RobotMapEditOperation.OPERATION_EDIT_CLEAN_AREA : RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA);
        }
    }

    private final void m0(float f11, float f12) {
        Integer numH;
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean == null || (numH = ya0.b.f93187a.h(robotMapDrawableBean, this.mCoordinateUnitSize, this.mCurScaleRatio, this.mCurrentOperationMode, f11, f12)) == null) {
            return;
        }
        this.mCurrentOperationMode = numH.intValue();
        G(robotMapDrawableBean, RobotMapEditOperation.OPERATION_SPLIT_ROOM);
    }

    private final void n0(float f11, float f12) {
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            Integer numI = ya0.b.f93187a.i(robotMapDrawableBean, this.mCoordinateUnitSize, this.mCurScaleRatio, this.mCurrentOperationMode, f11, f12);
            if (numI != null) {
                this.mCurrentOperationMode = numI.intValue();
            }
            G(robotMapDrawableBean, RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL);
        }
    }

    private final void o0(MotionEvent motionEvent) {
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            ya0.b.f93187a.k(robotMapDrawableBean, this.mCoordinateUnitSize, this.mRobotMapMatrix, motionEvent);
            G(robotMapDrawableBean, RobotMapEditOperation.OPERATION_SELECT_POSITION);
            invalidate();
        }
    }

    private final void p0(MotionEvent motionEvent) {
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        Matrix matrix = new Matrix();
        this.mRobotMapMatrix.invert(matrix);
        float[] fArr = {x11, y11};
        matrix.mapPoints(fArr);
        float f11 = fArr[0];
        float f12 = fArr[1];
        va0.b.f91293a.c("TPRobotMapView", "onTouchEvent: \n mCurrentOperationMode = " + this.mCurrentOperationMode + " \n event.action ->  " + motionEvent.getAction() + "event.pointerCount ->  " + motionEvent.getPointerCount() + "event.x = " + x11 + "  event.y = " + y11 + " \n real.x = " + f11 + "  real.y = " + f12 + " \n ");
    }

    private final void q0(float f11) {
        if (f11 == 0.0f) {
            return;
        }
        Matrix matrix = this.mRobotMapMatrix;
        PointF pointF = this.mFingerMiddlePoint;
        matrix.postScale(f11, f11, pointF.x, pointF.y);
        this.mCurScaleRatio *= f11;
        va0.a.j(this.mRobotMapMiddlePointInView, this.mFingerMiddlePoint, f11);
        va0.b.f91293a.c("TPRobotMapView", "postMatrixScale: \n mRobotMapMiddlePointInView = " + this.mRobotMapMiddlePointInView);
        N();
    }

    private final void r0(float f11, float f12) {
        S(f11, f12);
        va0.b.f91293a.c("TPRobotMapView", "postMatrixTranslate: \n dx = " + f11 + ",  dy = " + f12 + " \n mRobotMapMiddlePointInView = " + this.mRobotMapMiddlePointInView);
        N();
    }

    private final void s0() {
        sf0.a.b(false, false, null, null, 0, new TPRobotMapView$prepareDrawRobotMap$1(this), 31, null);
    }

    private final void setViewItemSelected(RobotMapViewItem robotMapViewItem) {
        this.mCurrentSelectedItem = robotMapViewItem;
        ua0.a aVar = this.mOnRobotViewItemSelectedListener;
        if (aVar != null) {
            for (RobotMapViewItem robotMapViewItem2 : RobotMapViewItem.values()) {
                if (robotMapViewItem2 == robotMapViewItem) {
                    aVar.h4(robotMapViewItem2, true);
                } else {
                    aVar.h4(robotMapViewItem2, false);
                }
            }
        }
    }

    private final void t0(int i11) {
        boolean z11 = i11 == 5;
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            robotMapDrawableBean.G0(this.mCurEditOperation, z11);
        }
        this.mEditItemOverRange = false;
        invalidate();
    }

    private final void w0(RobotMapDrawableBean robotMapDrawableBean, RobotMapEditOperation robotMapEditOperation) {
        g gVar;
        if ((robotMapEditOperation == RobotMapEditOperation.OPERATION_MERGE_ROOM || robotMapEditOperation == RobotMapEditOperation.OPERATION_SPLIT_ROOM || robotMapEditOperation == RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER || robotMapEditOperation == RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO) && (gVar = this.mRoomSelectedListener) != null) {
            gVar.j1(robotMapDrawableBean.l0());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void x0() {
        ua0.f fVar;
        RoomDrawableBean roomDrawableBean;
        Boolean boolV0;
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            int iF = ya0.b.f93187a.f();
            List<RoomDrawableBean> listI0 = robotMapDrawableBean.i0();
            if (listI0 != null) {
                if (iF <= -1 || listI0.size() <= iF) {
                    return;
                }
                RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
                switch (robotMapEditOperation != null ? b.f71342a[robotMapEditOperation.ordinal()] : -1) {
                    case 6:
                        RoomDrawableBean roomDrawableBean2 = (RoomDrawableBean) CollectionsKt___CollectionsKt.O(listI0, iF);
                        if (roomDrawableBean2 != null) {
                            if (!j.c(robotMapDrawableBean.U0(iF), Boolean.TRUE)) {
                                roomDrawableBean2.D();
                            } else {
                                roomDrawableBean2.h();
                            }
                        }
                        break;
                    case 7:
                        g gVar = this.mRoomSelectedListener;
                        if (gVar != null) {
                            String strP0 = robotMapDrawableBean.p0(iF);
                            gVar.j1(strP0 != null ? kotlin.collections.q.d(strP0) : null);
                        }
                        break;
                    case 8:
                        RobotMapDrawableBean.r1(robotMapDrawableBean, iF, null, 2, null);
                        break;
                    case 9:
                        if (j.c(robotMapDrawableBean.q1(iF, 2), Boolean.FALSE) && (fVar = this.mEditOperationListener) != null) {
                            fVar.J7(this.mCurEditOperation, -13);
                        }
                        break;
                    case 10:
                        ua0.b bVar = this.mCustomCleanConfigListener;
                        if (bVar != null && (roomDrawableBean = (RoomDrawableBean) CollectionsKt___CollectionsKt.O(listI0, iF)) != null) {
                            if (!(roomDrawableBean.getMCleanConfig() != null && robotMapDrawableBean.z0(roomDrawableBean))) {
                                roomDrawableBean = null;
                            }
                            if (roomDrawableBean != null && (boolV0 = robotMapDrawableBean.V0(roomDrawableBean)) != null) {
                                bVar.t4(boolV0.booleanValue() ? roomDrawableBean.getMRoomId() : null, roomDrawableBean.u(getContext()), roomDrawableBean.getMCleanConfig());
                            }
                        }
                        break;
                }
                G(robotMapDrawableBean, this.mCurEditOperation);
                w0(robotMapDrawableBean, this.mCurEditOperation);
                s0();
            }
        }
    }

    public final void C(boolean z11) {
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean != null) {
            int iV0 = robotMapDrawableBean.v0() * this.mCoordinateUnitSize;
            int iJ = robotMapDrawableBean.J() * this.mCoordinateUnitSize;
            float f11 = robotMapDrawableBean.X().x * this.mCoordinateUnitSize;
            float f12 = robotMapDrawableBean.X().y * this.mCoordinateUnitSize;
            int i11 = this.mCurMapWidth;
            int i12 = this.mCurMapHeight;
            boolean z12 = false;
            boolean z13 = true;
            boolean z14 = i11 * i12 == 0;
            if (iV0 != i11) {
                this.mCurMapWidth = iV0;
                z12 = true;
            }
            if (iJ != i12) {
                this.mCurMapHeight = iJ;
            } else {
                z13 = z12;
            }
            if (this.mViewWidth == 0 || this.mViewHeight == 0 || (!z11 && (this.mTouching || ((this.mCurMapChangedScaleByUser && !z14) || !z13)))) {
                PointF pointF = this.mRecordMapMiddlePointInView;
                if (pointF != null) {
                    PointF pointF2 = this.mRobotMapMiddlePointInView;
                    float f13 = f11 - pointF.x;
                    float f14 = this.mCurScaleRatio;
                    pointF2.offset(f13 * f14, (f12 - pointF.y) * f14);
                }
            } else {
                this.mRobotMapMatrix.set(getMatrix());
                this.mFingerMiddlePoint.set(this.mViewWidth / 2.0f, this.mViewHeight / 2.0f);
                this.mCurScaleRatio = 1.0f;
                this.mRobotMapMiddlePointInView.set(f11, f12);
                float f15 = (iV0 == 0 && iJ == 0) ? 1.0f : iV0 / iJ;
                float f16 = (this.mViewWidth - this.mMapMarginLeft) - this.mMapMarginRight;
                float f17 = (this.mViewHeight - this.mMapMarginTop) - this.mMapMarginBottom;
                float f18 = f16 / f17;
                float f19 = f15 > f18 ? f16 / iV0 : f17 / iJ;
                va0.b.f91293a.c("TPRobotMapView", "adaptRobotMapSize: \n map.getWidth \t = " + robotMapDrawableBean.v0() + " \tmap.getHeight \t = " + robotMapDrawableBean.J() + " \n view.getWidth \t = " + this.mViewWidth + " \tview.getHeight \t = " + this.mViewHeight + " \n mapSizeRatio \t = " + f15 + " \n viewSizeRatio \t = " + f18);
                float f21 = f19 < 0.2f ? f19 : 0.2f;
                this.mCurMapMinScaleSatio = f21;
                q0(P(this, f19, Float.valueOf(f21), null, 4, null));
                float f22 = getMViewMiddlePoint().x + ((this.mMapMarginLeft - this.mMapMarginRight) / 2);
                float f23 = getMViewMiddlePoint().y - ((this.mMapMarginBottom - this.mMapMarginTop) / 2);
                PointF pointF3 = this.mRobotMapMiddlePointInView;
                r0(f22 - pointF3.x, f23 - pointF3.y);
            }
            this.mRecordMapMiddlePointInView = new PointF(f11, f12);
        }
    }

    public final void D(List<? extends ua0.c> list) {
        if (list != null) {
            for (ua0.c cVar : list) {
                ua0.a aVar = cVar instanceof ua0.a ? (ua0.a) cVar : null;
                if (aVar != null) {
                    this.mOnRobotViewItemSelectedListener = aVar;
                }
                g gVar = cVar instanceof g ? (g) cVar : null;
                if (gVar != null) {
                    this.mRoomSelectedListener = gVar;
                }
                ua0.f fVar = cVar instanceof ua0.f ? (ua0.f) cVar : null;
                if (fVar != null) {
                    this.mEditOperationListener = fVar;
                }
                ua0.b bVar = cVar instanceof ua0.b ? (ua0.b) cVar : null;
                if (bVar != null) {
                    this.mCustomCleanConfigListener = bVar;
                }
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (!this.mInteractive) {
            return false;
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(event);
    }

    public final ViewGroup getContainer() {
        return this.container;
    }

    /* JADX INFO: renamed from: getCurMapDrawableBean, reason: from getter */
    public final RobotMapDrawableBean getMMapDrawableBean() {
        return this.mMapDrawableBean;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        Bitmap bitmap = this.mMapBgBitmap;
        if (bitmap != null) {
            if (!(!bitmap.isRecycled())) {
                bitmap = null;
            }
            if (bitmap != null) {
                canvas.concat(this.mRobotMapMatrix);
                try {
                    va0.b bVar = va0.b.f91293a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("onDraw: \n bitmap size = ");
                    sb2.append(bitmap.getByteCount() / 1024);
                    sb2.append("KB \n mapWidth = ");
                    RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
                    sb2.append(robotMapDrawableBean != null ? Integer.valueOf(robotMapDrawableBean.v0()) : null);
                    sb2.append("   mapHeight = ");
                    RobotMapDrawableBean robotMapDrawableBean2 = this.mMapDrawableBean;
                    sb2.append(robotMapDrawableBean2 != null ? Integer.valueOf(robotMapDrawableBean2.J()) : null);
                    sb2.append(" \n mapMinPoint = ");
                    RobotMapDrawableBean robotMapDrawableBean3 = this.mMapDrawableBean;
                    sb2.append(robotMapDrawableBean3 != null ? robotMapDrawableBean3.Y() : null);
                    sb2.append("   mapMaxPoint = ");
                    RobotMapDrawableBean robotMapDrawableBean4 = this.mMapDrawableBean;
                    sb2.append(robotMapDrawableBean4 != null ? robotMapDrawableBean4.W() : null);
                    bVar.c("TPRobotMapView", sb2.toString());
                    canvas.drawBitmap(bitmap, this.mMapBgBitmapSrcRect, this.mMapBgBitmapDstRect, getMBitmapPaint());
                    RobotMapDrawableBean robotMapDrawableBean5 = this.mMapDrawableBean;
                    if (robotMapDrawableBean5 != null) {
                        j0(robotMapDrawableBean5, canvas);
                        d0(robotMapDrawableBean5, canvas);
                        W(robotMapDrawableBean5, canvas);
                        V(robotMapDrawableBean5, canvas);
                        i0(robotMapDrawableBean5, canvas);
                        X(robotMapDrawableBean5, canvas);
                        U(robotMapDrawableBean5, canvas);
                        a0(robotMapDrawableBean5, canvas);
                        e0(robotMapDrawableBean5, canvas);
                        g0(robotMapDrawableBean5, canvas);
                        b0(robotMapDrawableBean5, canvas);
                    }
                    Bitmap bitmap2 = this.mTrashMapBgBitmap;
                    if (bitmap2 != null) {
                        if (!j.c(bitmap, bitmap2) && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        pf0.j jVar = pf0.j.f86523a;
                    }
                } catch (Throwable th2) {
                    va0.b.f91293a.e("TPRobotMapView", "onDraw failed", th2);
                    pf0.j jVar2 = pf0.j.f86523a;
                }
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        va0.b.f91293a.c("TPRobotMapView", "onLayout...");
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        ViewParent parent = getParent();
        j.f(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        this.mViewWidth = viewGroup.getMeasuredWidth();
        this.mViewHeight = viewGroup.getMeasuredHeight();
        getMViewMiddlePoint().set(this.mViewWidth / 2.0f, this.mViewHeight / 2.0f);
        setMeasuredDimension(this.mViewWidth, this.mViewHeight);
        va0.b.f91293a.c("TPRobotMapView", "onMeasure... \n mViewWidth = " + this.mViewWidth + "  mViewHeight = " + this.mViewHeight);
        this.mRobotMapMatrix.set(getMatrix());
        C(true);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        com.tplink.libtprobotmapcommon.model.viewitem.a aVarJ;
        RobotMapDrawableBean robotMapDrawableBean;
        j.h(event, "event");
        if (!this.mInteractive) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            if (M(event)) {
                setViewItemSelected(RobotMapViewItem.VIRTUAL_WALL);
            } else if (L(event)) {
                setViewItemSelected(RobotMapViewItem.CLEAN_AREA);
            } else if (F(event)) {
                setViewItemSelected(RobotMapViewItem.EXCLUSION_AREA);
            } else if (!E(event)) {
                if (K(event)) {
                    setViewItemSelected(null);
                } else if (!Q(event) && !R()) {
                    this.mCurrentOperationMode = 1;
                    setViewItemSelected(null);
                }
            }
            this.mOldPoint.set(event.getX(), event.getY());
            this.mTouching = true;
            this.mMovingOverflow = false;
            invalidate();
            h hVar = this.mShowErrorPointListener;
            if (hVar != null) {
                hVar.i5();
            }
        } else if (actionMasked == 1) {
            int i11 = this.mCurrentOperationMode;
            switch (i11) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 15:
                case 16:
                case 17:
                    t0(i11);
                    break;
                case 14:
                    x0();
                    break;
                case 19:
                    RobotMapDrawableBean robotMapDrawableBean2 = this.mMapDrawableBean;
                    if (robotMapDrawableBean2 != null) {
                        RobotMapDrawableBean robotMapDrawableBean3 = j.c(this.mViewItemDrawableMap.get(RobotMapViewItem.ERROR_POINT), Boolean.TRUE) ? robotMapDrawableBean2 : null;
                        if (robotMapDrawableBean3 != null && (aVarJ = ya0.b.f93187a.j(robotMapDrawableBean3)) != null) {
                            RobotMapAngle mAngle = robotMapDrawableBean3.getMAngle();
                            float[] fArr = {aVarJ.b(mAngle).x * this.mCoordinateUnitSize, aVarJ.b(mAngle).y * this.mCoordinateUnitSize};
                            this.mRobotMapMatrix.mapPoints(fArr);
                            ArrayList arrayList = new ArrayList(fArr.length);
                            for (float f11 : fArr) {
                                arrayList.add(Integer.valueOf((int) f11));
                            }
                            h hVar2 = this.mShowErrorPointListener;
                            if (hVar2 != null) {
                                hVar2.ya(new Point(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue()), aVarJ.a());
                            }
                        }
                    }
                    break;
                case 20:
                    o0(event);
                    break;
                case 21:
                    if (this.mCurEditOperation == RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL && (robotMapDrawableBean = this.mMapDrawableBean) != null) {
                        robotMapDrawableBean.Q0();
                        G(robotMapDrawableBean, this.mCurEditOperation);
                        invalidate();
                    }
                    break;
                case 22:
                    RobotMapDrawableBean robotMapDrawableBean4 = this.mMapDrawableBean;
                    if (robotMapDrawableBean4 != null) {
                        RobotMapEditOperation robotMapEditOperation = this.mCurEditOperation;
                        int i12 = robotMapEditOperation == null ? -1 : b.f71342a[robotMapEditOperation.ordinal()];
                        if (i12 != 1) {
                            if (i12 != 2) {
                                if (i12 != 3) {
                                    if (i12 == 4 && robotMapDrawableBean4.P0(AreaDrawableBean.Companion.RobotAreaCategory.DRY_AREA) != null) {
                                        G(robotMapDrawableBean4, this.mCurEditOperation);
                                        invalidate();
                                    }
                                } else if (robotMapDrawableBean4.P0(AreaDrawableBean.Companion.RobotAreaCategory.EXCLUSION_AREA) != null) {
                                    G(robotMapDrawableBean4, this.mCurEditOperation);
                                    invalidate();
                                }
                            } else if (robotMapDrawableBean4.P0(AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA) != null) {
                                invalidate();
                            }
                        } else if (robotMapDrawableBean4.P0(AreaDrawableBean.Companion.RobotAreaCategory.CLEAN_AREA) != null) {
                            G(robotMapDrawableBean4, this.mCurEditOperation);
                            invalidate();
                        }
                    }
                    break;
            }
            this.mCurrentOperationMode = 0;
            this.mTouching = false;
            this.mMovingOverflow = false;
        } else if (actionMasked == 2) {
            int pointerCount = event.getPointerCount();
            if (pointerCount == 1) {
                PointF pointF = new PointF(event.getX(), event.getY());
                if (va0.a.i(pointF, this.mOldPoint) > this.mTouchSlop) {
                    float f12 = pointF.x;
                    PointF pointF2 = this.mOldPoint;
                    float f13 = f12 - pointF2.x;
                    float f14 = pointF.y - pointF2.y;
                    if (va0.a.e(pointF2, pointF) > this.mTouchSlop * 4) {
                        this.mMovingOverflow = true;
                        int i13 = this.mCurrentOperationMode;
                        if (i13 == 14 || i13 == 20) {
                            this.mCurrentOperationMode = 1;
                        }
                    }
                    switch (this.mCurrentOperationMode) {
                        case 1:
                            r0(f13, f14);
                            break;
                        case 2:
                        case 3:
                        case 4:
                            n0(f13, f14);
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            l0(f13, f14);
                            break;
                        case 6:
                        case 14:
                        default:
                            this.mCurrentOperationMode = 1;
                            break;
                        case 15:
                        case 16:
                        case 17:
                            m0(f13, f14);
                            break;
                    }
                    invalidate();
                    this.mOldPoint.set(pointF);
                }
            } else if (pointerCount == 2) {
                double dG = va0.a.g(event.getX(0), event.getY(0), event.getX(1), event.getY(1));
                if (Math.abs(dG - this.mOldDist) > this.mTouchSlop) {
                    double d11 = this.mOldDist;
                    if (!(d11 == 0.0d)) {
                        q0(P(this, (float) (dG / d11), Float.valueOf(this.mCurMapMinScaleSatio), null, 4, null));
                        this.mCurMapChangedScaleByUser = true;
                        this.mOldDist = dG;
                        invalidate();
                    }
                }
            }
        } else if (actionMasked == 5) {
            this.mCurrentOperationMode = 1;
            setViewItemSelected(null);
            if (event.getPointerCount() == 2) {
                this.mOldDist = va0.a.g(event.getX(0), event.getY(0), event.getX(1), event.getY(1));
                float f15 = 2;
                this.mFingerMiddlePoint.set((event.getX(0) + event.getX(1)) / f15, (event.getY(0) + event.getY(1)) / f15);
            }
        } else if (actionMasked == 6) {
            int pointerCount2 = event.getPointerCount();
            if (pointerCount2 == 2) {
                int actionIndex = (event.getActionIndex() + 1) % 2;
                this.mOldPoint.set(event.getX(actionIndex), event.getY(actionIndex));
            } else if (pointerCount2 == 3) {
                int actionIndex2 = (event.getActionIndex() + 1) % 3;
                int actionIndex3 = (event.getActionIndex() + 2) % 3;
                this.mOldDist = va0.a.g(event.getX(actionIndex2), event.getY(actionIndex2), event.getX(actionIndex3), event.getY(actionIndex3));
                float f16 = 2;
                this.mFingerMiddlePoint.set((event.getX(0) + event.getX(1)) / f16, (event.getY(0) + event.getY(1)) / f16);
            }
        }
        p0(event);
        return true;
    }

    public final void setCurRobotAtBase(boolean z11) {
        this.mCurRobotAtBase = z11;
        invalidate();
    }

    public final void setCurRobotIconState(RobotIconState robotIconState) {
        j.h(robotIconState, "robotIconState");
        this.mCurRobotIconState = robotIconState;
        invalidate();
    }

    public final void setDisplayMapViewInteractive(boolean z11) {
        this.mInteractive = z11;
    }

    public final void setDisplayRobotPath(boolean z11) {
        this.mViewItemDrawableMap.put(RobotMapViewItem.PATH, Boolean.valueOf(z11));
        s0();
    }

    public final void setMapLayoutParams(RobotMapViewLayoutParams layoutParams) {
        j.h(layoutParams, "layoutParams");
        Rect marginRect = layoutParams.getMarginRect();
        if (marginRect != null) {
            this.mMapMarginLeft = marginRect.left;
            this.mMapMarginRight = marginRect.right;
            this.mMapMarginTop = marginRect.top;
            this.mMapMarginBottom = marginRect.bottom;
        }
        Rect borderLengthRect = layoutParams.getBorderLengthRect();
        if (borderLengthRect != null) {
            this.mBorderLengthLeft = borderLengthRect.left;
            this.mBorderLengthRight = borderLengthRect.right;
            this.mBorderLengthTop = borderLengthRect.top;
            this.mBorderLengthBottom = borderLengthRect.bottom;
        }
        C(true);
    }

    public final void setRobotMap(RobotMapDrawableBean drawableBean) {
        j.h(drawableBean, "drawableBean");
        try {
            va0.b.f91293a.c("TPRobotMapView", "setRobotMap...");
            RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
            boolean z11 = false;
            if (!j.c(robotMapDrawableBean != null ? robotMapDrawableBean.getMMapId() : null, drawableBean.getMMapId())) {
                this.mCurMapChangedScaleByUser = false;
                this.mCurMapWidth = 0;
                this.mCurMapHeight = 0;
                z11 = true;
            }
            drawableBean.p1(this.mMapDrawableBean);
            this.mMapDrawableBean = drawableBean;
            if (this.mViewHeight > 0 && this.mViewWidth > 0) {
                C(z11);
            }
            G(drawableBean, this.mCurEditOperation);
            invalidate();
            s0();
        } catch (Exception e11) {
            va0.b.f91293a.c("TPRobotMapView", "setRobotMap failed: " + e11.getMessage());
        }
    }

    public final void setShowErrorPointListener(h hVar) {
        this.mShowErrorPointListener = hVar;
    }

    public final void setUnselectedRoomColorGray(boolean z11) {
        this.mUnselectedRoomColorGray = z11;
    }

    public final void setViewItemDrawable(Map<RobotMapViewItem, Boolean> drawableViewItems) {
        j.h(drawableViewItems, "drawableViewItems");
        this.mViewItemDrawableMap = i0.r(drawableViewItems);
        s0();
    }

    public final void u0(RobotMapEditOperation operation, boolean z11) {
        j.h(operation, "operation");
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (robotMapDrawableBean == null || this.mCurEditOperation == operation) {
            return;
        }
        RobotMapViewItem robotMapViewItem = null;
        if (z11) {
            robotMapDrawableBean.w0(operation);
            setViewItemSelected(null);
            this.mEditItemOverRange = false;
        }
        this.mCurEditOperation = operation;
        G(robotMapDrawableBean, operation);
        w0(robotMapDrawableBean, operation);
        int i11 = b.f71342a[operation.ordinal()];
        if (i11 == 1 || i11 == 2) {
            robotMapViewItem = RobotMapViewItem.CLEAN_AREA;
        } else if (i11 == 3) {
            robotMapViewItem = RobotMapViewItem.EXCLUSION_AREA;
        } else if (i11 == 5) {
            robotMapViewItem = RobotMapViewItem.VIRTUAL_WALL;
        }
        this.mCurrentEditableItem = robotMapViewItem;
        invalidate();
        s0();
    }

    public final void v0(RobotMapDrawableBean drawableBean) {
        j.h(drawableBean, "drawableBean");
        RobotMapDrawableBean robotMapDrawableBean = this.mMapDrawableBean;
        if (j.c(robotMapDrawableBean != null ? robotMapDrawableBean.getMMapId() : null, drawableBean.getMMapId())) {
            this.mMapDrawableBean = drawableBean;
            invalidate();
        }
    }

    public /* synthetic */ TPRobotMapView(ViewGroup viewGroup, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(viewGroup, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
