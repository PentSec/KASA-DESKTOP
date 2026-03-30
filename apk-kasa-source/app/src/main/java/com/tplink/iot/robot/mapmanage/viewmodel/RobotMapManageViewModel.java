package com.tplink.iot.robot.mapmanage.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotAreaData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RoomIdParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapManageRepository;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor;
import com.tplink.libtprobotmapcommon.model.RobotMapThumbnail;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import com.tplinkra.smartactions.AbstractSmartActions;
import cu.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import sa0.SplitRoomOperationInfo;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ã\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0003\b\u0096\u0001\u0018\u0000 \u0097\u00022\u00020\u0001:\u0001BB\u0019\u0012\u0006\u0010D\u001a\u00020A\u0012\u0006\u0010J\u001a\u00020E¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J1\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0006\u0010\u001b\u001a\u00020\u0002J\b\u0010\u001c\u001a\u00020\u0002H\u0014J\u000e\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0015J\u0006\u0010\u001f\u001a\u00020\u0015J\u0006\u0010 \u001a\u00020\u0015J\u0010\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0015J\u0012\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0007J\u000e\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0004J\u0018\u0010(\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010'\u001a\u00020\u0015J\u0018\u0010*\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020)J\u0010\u0010+\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010,\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0015J\u000e\u00100\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0013J\u001c\u00105\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020302J\u000e\u00107\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0015J\u000e\u00108\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010:\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010)2\u0006\u00109\u001a\u00020\tJ\u0010\u0010<\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u000103J\u0016\u0010?\u001a\u00020\u00022\u0006\u0010>\u001a\u00020=2\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010@\u001a\u00020\u0002R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0017\u0010J\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR#\u0010Q\u001a\n L*\u0004\u0018\u00010K0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR#\u0010V\u001a\n L*\u0004\u0018\u00010R0R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010UR#\u0010[\u001a\n L*\u0004\u0018\u00010W0W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010N\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010N\u001a\u0004\b^\u0010_R\u001e\u0010d\u001a\n\u0012\u0004\u0012\u00020a\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR#\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR!\u0010r\u001a\b\u0012\u0004\u0012\u00020o0h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010N\u001a\u0004\bq\u0010mR)\u0010u\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u00150\u00150h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bs\u0010N\u001a\u0004\bt\u0010mR#\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010v0h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bw\u0010N\u001a\u0004\bx\u0010mR'\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010N\u001a\u0004\b|\u0010}R)\u0010\u0081\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a020h8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b\u007f\u0010N\u001a\u0005\b\u0080\u0001\u0010mR.\u0010\u0086\u0001\u001a\u0011\u0012\f\u0012\n L*\u0004\u0018\u00010\u00150\u00150\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010N\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R$\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010N\u001a\u0005\b\u0088\u0001\u0010mR&\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020a0\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010N\u001a\u0006\b\u008b\u0001\u0010\u0085\u0001R$\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020a0h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010N\u001a\u0005\b\u008e\u0001\u0010mR$\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130z8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010N\u001a\u0005\b\u0091\u0001\u0010}R$\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010N\u001a\u0005\b\u0094\u0001\u0010mR.\u0010\u0098\u0001\u001a\u0011\u0012\f\u0012\n L*\u0004\u0018\u00010\u00150\u00150\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0096\u0001\u0010N\u001a\u0006\b\u0097\u0001\u0010\u0085\u0001R$\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010N\u001a\u0005\b\u009a\u0001\u0010mR$\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130z8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010N\u001a\u0005\b\u009d\u0001\u0010}R$\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010N\u001a\u0005\b \u0001\u0010mR,\u0010¤\u0001\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u00150\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0001\u0010N\u001a\u0005\b£\u0001\u0010mR,\u0010§\u0001\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u00130\u00130h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¥\u0001\u0010N\u001a\u0005\b¦\u0001\u0010mR,\u0010ª\u0001\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u00150\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¨\u0001\u0010N\u001a\u0005\b©\u0001\u0010mR$\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b«\u0001\u0010N\u001a\u0005\b¬\u0001\u0010}R$\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b®\u0001\u0010N\u001a\u0005\b¯\u0001\u0010mR$\u0010³\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b±\u0001\u0010N\u001a\u0005\b²\u0001\u0010}R#\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\bf\u0010N\u001a\u0005\b´\u0001\u0010mR&\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¶\u0001\u0010N\u001a\u0006\b·\u0001\u0010\u0085\u0001R$\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¹\u0001\u0010N\u001a\u0005\bº\u0001\u0010mR&\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¼\u0001\u0010N\u001a\u0006\b½\u0001\u0010\u0085\u0001R#\u0010À\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130h8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b|\u0010N\u001a\u0005\b¿\u0001\u0010mR&\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0097\u0001\u0010N\u001a\u0006\bÁ\u0001\u0010\u0085\u0001R$\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¬\u0001\u0010N\u001a\u0005\bÃ\u0001\u0010mR,\u0010Æ\u0001\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u00150\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b²\u0001\u0010N\u001a\u0005\bÅ\u0001\u0010mR$\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020v0z8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\bÇ\u0001\u0010N\u001a\u0005\bÈ\u0001\u0010}R$\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020v0h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÊ\u0001\u0010N\u001a\u0005\bË\u0001\u0010mR+\u0010Î\u0001\u001a\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\u00130\u00130h8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\bx\u0010N\u001a\u0005\bÍ\u0001\u0010mR&\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÏ\u0001\u0010N\u001a\u0006\bÐ\u0001\u0010\u0085\u0001R$\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÒ\u0001\u0010N\u001a\u0005\b¹\u0001\u0010mR.\u0010Ö\u0001\u001a\u0011\u0012\f\u0012\n L*\u0004\u0018\u00010\u00040\u00040\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÔ\u0001\u0010N\u001a\u0006\bÕ\u0001\u0010\u0085\u0001R$\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b×\u0001\u0010N\u001a\u0005\bØ\u0001\u0010mR&\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÚ\u0001\u0010N\u001a\u0006\bÛ\u0001\u0010\u0085\u0001R$\u0010ß\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÝ\u0001\u0010N\u001a\u0005\bÞ\u0001\u0010mR&\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bà\u0001\u0010N\u001a\u0006\bá\u0001\u0010\u0085\u0001R$\u0010å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bã\u0001\u0010N\u001a\u0005\bä\u0001\u0010mR&\u0010è\u0001\u001a\u0011\u0012\f\u0012\n L*\u0004\u0018\u00010)0)0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R!\u0010ì\u0001\u001a\b\u0012\u0004\u0012\u00020)0h8\u0006¢\u0006\u000f\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0005\bë\u0001\u0010mR(\u0010ï\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bí\u0001\u0010N\u001a\u0006\bî\u0001\u0010\u0085\u0001R&\u0010ò\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bð\u0001\u0010N\u001a\u0005\bñ\u0001\u0010mR!\u0010õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8\u0006¢\u0006\u000f\n\u0006\bó\u0001\u0010ê\u0001\u001a\u0005\bô\u0001\u0010mR&\u0010ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bö\u0001\u0010N\u001a\u0006\b÷\u0001\u0010\u0085\u0001R$\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bù\u0001\u0010N\u001a\u0005\bú\u0001\u0010mR&\u0010þ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bü\u0001\u0010N\u001a\u0006\bý\u0001\u0010\u0085\u0001R$\u0010\u0080\u0002\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\bÿ\u0001\u0010N\u001a\u0005\bÊ\u0001\u0010mR$\u0010\u0082\u0002\u001a\b\u0012\u0004\u0012\u00020\u00150z8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0002\u0010N\u001a\u0005\b¼\u0001\u0010}R!\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020\u00150h8\u0006¢\u0006\u000f\n\u0006\b\u0083\u0002\u0010ê\u0001\u001a\u0005\b\u0084\u0002\u0010mR&\u0010\u0088\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010v0h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0086\u0002\u0010N\u001a\u0005\b\u0087\u0002\u0010mR&\u0010\u008b\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0089\u0002\u0010N\u001a\u0006\b\u008a\u0002\u0010\u0085\u0001R$\u0010\u008e\u0002\u001a\b\u0012\u0004\u0012\u00020\u00130h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008c\u0002\u0010N\u001a\u0005\b\u008d\u0002\u0010mR&\u0010\u0091\u0002\u001a\t\u0012\u0004\u0012\u00020\u00150\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0002\u0010N\u001a\u0006\b\u0090\u0002\u0010\u0085\u0001R$\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00150h8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0092\u0002\u0010N\u001a\u0005\b\u0093\u0002\u0010m¨\u0006\u0098\u0002"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/viewmodel/RobotMapManageViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "r2", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapViewItem;", "viewItem", "Landroid/view/ViewGroup;", "mapViewContainer", "D0", "", "mapId", "Q2", "f2", "K2", "", AbstractSmartActions.delay, "m2", "(Ljava/lang/Integer;Landroid/view/ViewGroup;J)V", "G2", "", "tips", "", "showWarning", "O2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState$RobotOperation;", "operation", "l2", "b3", "onCleared", "roomFlag", "F2", "e2", "d2", "useCache", "I1", "selectedMapId", "P2", "item", "E0", "save", "O0", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapEditOperation;", "E2", "j2", "K0", "show", "J0", AppMeasurementSdk.ConditionalUserProperty.NAME, "w2", "container", "", "Lcom/tplink/libtprobotmapcommon/model/e;", "roomInfoList", "z2", CurrentSmartMode.AUTO_MODE, "Y2", "F0", "status", "k2", "selectedRoom", "D2", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotMapAngle;", "rotateAngle", "s2", "U2", "Landroid/app/Application;", "a", "Landroid/app/Application;", "mApplication", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "b", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "T0", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotDetailRepository;", "kotlin.jvm.PlatformType", "c", "Lpf0/f;", "u1", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotDetailRepository;", "mRobotDetailRepository", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapManageRepository;", "d", "q1", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapManageRepository;", "mMapManageRepository", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository;", "e", "r1", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository;", "mMapRepository", "Lio/reactivex/disposables/a;", "f", "f1", "()Lio/reactivex/disposables/a;", "mCompositeDisposable", "Lcu/e;", "g", "Ljava/util/List;", "mMapShortcutList", "i", "Z", "mLastDisplayPath", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "k", "Lbg0/d;", "Q0", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "o", "O1", "robotStateLiveData", "p", "a2", "supportAutoSwitchMapLiveData", "Landroid/graphics/drawable/Drawable;", "q", "b2", "toolbarMoreBtnIconLiveData", "Landroidx/lifecycle/MediatorLiveData;", "r", "p1", "()Landroidx/lifecycle/MediatorLiveData;", "mMapListLiveData", "s", "F1", "mapListLiveData", "Landroidx/lifecycle/MutableLiveData;", "v", "B1", "()Landroidx/lifecycle/MutableLiveData;", "mShowMapDetailLiveData", "w", "Y1", "showMapDetailLiveData", "x", "j1", "mEditMapInfoLiveData", "y", "W0", "editMapInfoLiveData", "z", "k1", "mEditMapNameLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "X0", "editMapNameLiveData", "B", "v1", "mShowEditMapNameLiveData", "H", "P1", "showEditMapNameLiveData", "I", "D1", "mToolbarTitleLiveData", "L", "c2", "toolbarTitleLiveData", "M", "S1", "showEditToolbarLiveData", "P", "a1", "editToolbarTitleLiveData", "Q", "T1", "showEditToolbarSaveLiveData", ExifInterface.LONGITUDE_WEST, "x1", "mShowEditTipsLiveData", "X", "R1", "showEditTipsLiveData", "Y", "y1", "mShowEditWarningLiveData", "U1", "showEditWarningLiveData", "p0", "l1", "mEditTipsLiveData", "b1", "Y0", "editTipsLiveData", "i1", "m1", "mEditTmpTipsLiveData", "Z0", "editTmpTipsLiveData", "C1", "mSnackTextLiveData", "Z1", "snackTextLiveData", "W1", "showFloatEditBtnLiveData", "M1", "o1", "mFloatEditBtnImgLiveData", "V1", "c1", "floatEditBtnImgLiveData", "d1", "floatEditBtnTextLiveData", "i2", "n1", "mFloatEditBtnEnableLiveData", "p2", "floatEditBtnEnableLiveData", "v2", "h1", "mCurEditViewItemLiveData", "x2", "S0", "curEditViewItemLiveData", "y2", "A1", "mShowLoadingLiveData", "V2", "X1", "showLoadingLiveData", "p3", "g1", "mCurEditMapIdLiveData", "v3", "R0", "curEditMapIdLiveData", "m4", "Landroidx/lifecycle/MutableLiveData;", "mMapEditOperationLiveData", "n4", "Landroidx/lifecycle/LiveData;", "E1", "mapEditOperationLiveData", "o4", "w1", "mShowEditRoomInfoFragmentLiveData", "p4", "Q1", "showEditRoomInfoFragmentLiveData", "q4", "H1", "robotAutoChangeMapLiveData", "r4", "s1", "mMapRoomFlagLiveData", "s4", "G1", "mapRoomFlagLiveData", "t4", "z1", "mShowErrorLiveData", "u4", "showErrorLiveData", "v4", "mDisplayPathLiveData", "w4", "U0", "displayPathLiveData", "x4", "V0", "displayPathSwitchImgLiveData", "y4", "t1", "mOperationFailedDialogInfoLiveData", "z4", "getOperationFailedDialogInfoLiveData", "operationFailedDialogInfoLiveData", "A4", "e1", "mAddMapDoneLiveData", "B4", "P0", "addMapDoneLiveData", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "C4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapManageViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f editMapNameLiveData;

    /* JADX INFO: renamed from: A4, reason: from kotlin metadata */
    private final pf0.f mAddMapDoneLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f mShowEditMapNameLiveData;

    /* JADX INFO: renamed from: B4, reason: from kotlin metadata */
    private final pf0.f addMapDoneLiveData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f showEditMapNameLiveData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final pf0.f mToolbarTitleLiveData;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final pf0.f toolbarTitleLiveData;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final pf0.f showEditToolbarLiveData;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final pf0.f mFloatEditBtnImgLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final pf0.f editToolbarTitleLiveData;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final pf0.f showEditToolbarSaveLiveData;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final pf0.f floatEditBtnImgLiveData;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final pf0.f showLoadingLiveData;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final pf0.f mShowEditTipsLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final pf0.f showEditTipsLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final pf0.f mShowEditWarningLiveData;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final pf0.f showEditWarningLiveData;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application mApplication;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext deviceContext;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f editTipsLiveData;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f floatEditBtnTextLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotDetailRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapManageRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCompositeDisposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<cu.e> mMapShortcutList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mLastDisplayPath;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mEditTmpTipsLiveData;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mFloatEditBtnEnableLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<RobotMapEditOperation> mMapEditOperationLiveData;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RobotMapEditOperation> mapEditOperationLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotStateLiveData;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowEditRoomInfoFragmentLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f supportAutoSwitchMapLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mEditTipsLiveData;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f editTmpTipsLiveData;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f floatEditBtnEnableLiveData;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCurEditMapIdLiveData;

    /* JADX INFO: renamed from: p4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showEditRoomInfoFragmentLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f toolbarMoreBtnIconLiveData;

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> robotAutoChangeMapLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapListLiveData;

    /* JADX INFO: renamed from: r4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapRoomFlagLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mapListLiveData;

    /* JADX INFO: renamed from: s4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mapRoomFlagLiveData;

    /* JADX INFO: renamed from: t4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowErrorLiveData;

    /* JADX INFO: renamed from: u4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showErrorLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowMapDetailLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSnackTextLiveData;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCurEditViewItemLiveData;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final pf0.f curEditMapIdLiveData;

    /* JADX INFO: renamed from: v4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDisplayPathLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showMapDetailLiveData;

    /* JADX INFO: renamed from: w4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> displayPathLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mEditMapInfoLiveData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f snackTextLiveData;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f curEditViewItemLiveData;

    /* JADX INFO: renamed from: x4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f displayPathSwitchImgLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f editMapInfoLiveData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showFloatEditBtnLiveData;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowLoadingLiveData;

    /* JADX INFO: renamed from: y4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mOperationFailedDialogInfoLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mEditMapNameLiveData;

    /* JADX INFO: renamed from: z4, reason: collision with root package name and from kotlin metadata */
    private final pf0.f operationFailedDialogInfoLiveData;
    static final /* synthetic */ fg0.j<Object>[] D4 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(RobotMapManageViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: compiled from: RobotMapManageViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f47537b;

        static {
            int[] iArr = new int[RobotMapEditOperation.values().length];
            try {
                iArr[RobotMapEditOperation.OPERATION_SPLIT_ROOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_MERGE_ROOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_VIRTUAL_WALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_EXCLUSION_AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_ROTATE_MAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RobotMapEditOperation.OPERATION_EDIT_CARPET_AREA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f47536a = iArr;
            int[] iArr2 = new int[RobotMapViewItem.values().length];
            try {
                iArr2[RobotMapViewItem.ROOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RobotMapViewItem.VIRTUAL_WALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RobotMapViewItem.EXCLUSION_AREA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[RobotMapViewItem.DRY_AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f47537b = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotMapManageViewModel(Application mApplication, TPRobotDeviceContext deviceContext) {
        super(mApplication);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mApplication = mApplication;
        this.deviceContext = deviceContext;
        this.mRobotDetailRepository = kotlin.b.b(new yf0.a<RobotDetailRepository>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mRobotDetailRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotDetailRepository invoke() {
                return (RobotDetailRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getDeviceContext(), RobotDetailRepository.class);
            }
        });
        this.mMapManageRepository = kotlin.b.b(new yf0.a<RobotMapManageRepository>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mMapManageRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotMapManageRepository invoke() {
                return (RobotMapManageRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getDeviceContext(), RobotMapManageRepository.class);
            }
        });
        this.mMapRepository = kotlin.b.b(new yf0.a<RobotMapRepository>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mMapRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotMapRepository invoke() {
                return (RobotMapRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getDeviceContext(), RobotMapRepository.class);
            }
        });
        this.mCompositeDisposable = kotlin.b.b(new yf0.a<io.reactivex.disposables.a>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mCompositeDisposable$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final io.reactivex.disposables.a invoke() {
                return new io.reactivex.disposables.a();
            }
        });
        this.mLastDisplayPath = true;
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(deviceContext);
        this.robotStateLiveData = kotlin.b.b(new RobotMapManageViewModel$robotStateLiveData$2(this));
        this.supportAutoSwitchMapLiveData = kotlin.b.b(new RobotMapManageViewModel$supportAutoSwitchMapLiveData$2(this));
        this.toolbarMoreBtnIconLiveData = kotlin.b.b(new RobotMapManageViewModel$toolbarMoreBtnIconLiveData$2(this));
        this.mMapListLiveData = kotlin.b.b(new RobotMapManageViewModel$mMapListLiveData$2(this));
        this.mapListLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<List<? extends cu.e>>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mapListLiveData$2
            {
                super(0);
            }

            @Override // yf0.a
            public final MediatorLiveData<List<? extends cu.e>> invoke() {
                return this.this$0.p1();
            }
        });
        this.mShowMapDetailLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mShowMapDetailLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>(Boolean.FALSE);
            }
        });
        this.showMapDetailLiveData = kotlin.b.b(new RobotMapManageViewModel$showMapDetailLiveData$2(this));
        this.mEditMapInfoLiveData = kotlin.b.b(new yf0.a<MutableLiveData<cu.e>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mEditMapInfoLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<cu.e> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.editMapInfoLiveData = kotlin.b.b(new yf0.a<MutableLiveData<cu.e>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$editMapInfoLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<cu.e> invoke() {
                return this.this$0.j1();
            }
        });
        this.mEditMapNameLiveData = kotlin.b.b(new RobotMapManageViewModel$mEditMapNameLiveData$2(this));
        this.editMapNameLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$editMapNameLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<String> invoke() {
                return this.this$0.k1();
            }
        });
        this.mShowEditMapNameLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mShowEditMapNameLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>(Boolean.FALSE);
            }
        });
        this.showEditMapNameLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$showEditMapNameLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.v1();
            }
        });
        this.mToolbarTitleLiveData = kotlin.b.b(new RobotMapManageViewModel$mToolbarTitleLiveData$2(this));
        this.toolbarTitleLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$toolbarTitleLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<String> invoke() {
                return this.this$0.D1();
            }
        });
        this.showEditToolbarLiveData = kotlin.b.b(new RobotMapManageViewModel$showEditToolbarLiveData$2(this));
        this.editToolbarTitleLiveData = kotlin.b.b(new RobotMapManageViewModel$editToolbarTitleLiveData$2(this));
        this.showEditToolbarSaveLiveData = kotlin.b.b(new RobotMapManageViewModel$showEditToolbarSaveLiveData$2(this));
        this.mShowEditTipsLiveData = kotlin.b.b(new RobotMapManageViewModel$mShowEditTipsLiveData$2(this));
        this.showEditTipsLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$showEditTipsLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<Boolean> invoke() {
                return this.this$0.x1();
            }
        });
        this.mShowEditWarningLiveData = kotlin.b.b(new RobotMapManageViewModel$mShowEditWarningLiveData$2(this));
        this.showEditWarningLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$showEditWarningLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<Boolean> invoke() {
                return this.this$0.y1();
            }
        });
        this.mEditTipsLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mEditTipsLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.editTipsLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$editTipsLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.l1();
            }
        });
        this.mEditTmpTipsLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mEditTmpTipsLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.editTmpTipsLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$editTmpTipsLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.m1();
            }
        });
        this.mSnackTextLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mSnackTextLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.snackTextLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$snackTextLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.C1();
            }
        });
        this.showFloatEditBtnLiveData = kotlin.b.b(new RobotMapManageViewModel$showFloatEditBtnLiveData$2(this));
        this.mFloatEditBtnImgLiveData = kotlin.b.b(new RobotMapManageViewModel$mFloatEditBtnImgLiveData$2(this));
        this.floatEditBtnImgLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<Drawable>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$floatEditBtnImgLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<Drawable> invoke() {
                return this.this$0.o1();
            }
        });
        this.floatEditBtnTextLiveData = kotlin.b.b(new RobotMapManageViewModel$floatEditBtnTextLiveData$2(this));
        this.mFloatEditBtnEnableLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mFloatEditBtnEnableLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.floatEditBtnEnableLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$floatEditBtnEnableLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.n1();
            }
        });
        this.mCurEditViewItemLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotMapViewItem>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mCurEditViewItemLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotMapViewItem> invoke() {
                return new MutableLiveData<>(RobotMapViewItem.ROOM);
            }
        });
        this.curEditViewItemLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotMapViewItem>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$curEditViewItemLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotMapViewItem> invoke() {
                return this.this$0.h1();
            }
        });
        this.mShowLoadingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mShowLoadingLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.showLoadingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$showLoadingLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.A1();
            }
        });
        this.mCurEditMapIdLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mCurEditMapIdLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.curEditMapIdLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$curEditMapIdLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.g1();
            }
        });
        MutableLiveData<RobotMapEditOperation> mutableLiveData = new MutableLiveData<>(RobotMapEditOperation.OPERATION_NONE);
        this.mMapEditOperationLiveData = mutableLiveData;
        this.mapEditOperationLiveData = mutableLiveData;
        this.mShowEditRoomInfoFragmentLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotRoomInfo>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mShowEditRoomInfoFragmentLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotRoomInfo> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.showEditRoomInfoFragmentLiveData = kotlin.b.b(new yf0.a<MutableLiveData<RobotRoomInfo>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$showEditRoomInfoFragmentLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<RobotRoomInfo> invoke() {
                return this.this$0.w1();
            }
        });
        this.robotAutoChangeMapLiveData = r1().t3();
        this.mMapRoomFlagLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mMapRoomFlagLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mapRoomFlagLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mapRoomFlagLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.s1();
            }
        });
        this.mShowErrorLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mShowErrorLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.showErrorLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$showErrorLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.z1();
            }
        });
        this.mDisplayPathLiveData = kotlin.b.b(new RobotMapManageViewModel$mDisplayPathLiveData$2(this));
        this.displayPathLiveData = i1();
        this.displayPathSwitchImgLiveData = kotlin.b.b(new RobotMapManageViewModel$displayPathSwitchImgLiveData$2(this));
        this.mOperationFailedDialogInfoLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mOperationFailedDialogInfoLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.operationFailedDialogInfoLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$operationFailedDialogInfoLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.t1();
            }
        });
        this.mAddMapDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mAddMapDoneLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.addMapDoneLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$addMapDoneLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.e1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> A1() {
        return (MutableLiveData) this.mShowLoadingLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> B1() {
        return (MutableLiveData) this.mShowMapDetailLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(RobotMapManageViewModel this$0, int i11, ViewGroup container) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(container, "$container");
        n2(this$0, Integer.valueOf(i11), container, 0L, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> C1() {
        return (MutableLiveData) this.mSnackTextLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void D0(RobotMapViewItem robotMapViewItem, ViewGroup viewGroup) {
        int iN = ra0.b.n(this.deviceContext.getDeviceIdMD5(), viewGroup, robotMapViewItem);
        int i11 = b.f47537b[robotMapViewItem.ordinal()];
        int i12 = 10;
        if (i11 != 2 && i11 != 3) {
            i12 = 0;
        }
        if (iN >= i12) {
            m1().postValue(this.mApplication.getString(R.string.robot_view_item_limit_reached_tips));
        } else {
            ra0.b.c(this.deviceContext.getDeviceIdMD5(), viewGroup, robotMapViewItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<String> D1() {
        return (MediatorLiveData) this.mToolbarTitleLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void G2(final int i11, final ViewGroup viewGroup) {
        List<List<Point>> listP = ra0.b.p(this.deviceContext.getDeviceIdMD5(), viewGroup);
        if (listP != null) {
            ze0.a aVarT2 = q1().t2(i11, listP);
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$setRobotMapForbidArea$1$1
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
                    this.this$0.A1().postValue(Boolean.TRUE);
                }
            };
            ze0.a aVarL = aVarT2.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.h0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotMapManageViewModel.H2(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.i0
                @Override // df0.a
                public final void run() {
                    RobotMapManageViewModel.I2(this.f47565a, viewGroup, i11);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$setRobotMapForbidArea$1$3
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
                    this.this$0.z1().postValue(Boolean.TRUE);
                }
            };
            io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.j0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotMapManageViewModel.J2(lVar2, obj);
                }
            }).C();
            kotlin.jvm.internal.j.g(bVarC, "private fun setRobotMapF…sposable)\n        }\n    }");
            ku.a.a(bVarC, f1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(RobotMapManageViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.I1(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(RobotMapManageViewModel this$0, ViewGroup mapViewContainer, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(mapViewContainer, "$mapViewContainer");
        ra0.b.G(this$0.deviceContext.getDeviceIdMD5(), mapViewContainer, RobotMapViewItem.EXCLUSION_AREA);
        n2(this$0, Integer.valueOf(i11), mapViewContainer, 0L, 4, null);
    }

    public static /* synthetic */ void J1(RobotMapManageViewModel robotMapManageViewModel, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        robotMapManageViewModel.I1(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void K2(final int i11, final ViewGroup viewGroup) {
        List<List<Point>> listQ = ra0.b.q(this.deviceContext.getDeviceIdMD5(), viewGroup);
        if (listQ != null) {
            ze0.a aVarX2 = q1().x2(i11, listQ);
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$setRobotMapVirtualWall$1$1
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
                    this.this$0.A1().postValue(Boolean.TRUE);
                }
            };
            ze0.a aVarL = aVarX2.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.i
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotMapManageViewModel.L2(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.j
                @Override // df0.a
                public final void run() {
                    RobotMapManageViewModel.M2(this.f47568a, viewGroup, i11);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$setRobotMapVirtualWall$1$3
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
                    this.this$0.z1().postValue(Boolean.TRUE);
                }
            };
            io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.k
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotMapManageViewModel.N2(lVar2, obj);
                }
            }).C();
            kotlin.jvm.internal.j.g(bVarC, "private fun setRobotMapV…sposable)\n        }\n    }");
            ku.a.a(bVarC, f1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t L1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(RobotMapManageViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        n2(this$0, null, null, 0L, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(RobotMapManageViewModel this$0, ViewGroup mapViewContainer, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(mapViewContainer, "$mapViewContainer");
        ra0.b.G(this$0.deviceContext.getDeviceIdMD5(), mapViewContainer, RobotMapViewItem.VIRTUAL_WALL);
        n2(this$0, Integer.valueOf(i11), mapViewContainer, 0L, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void O2(String str, boolean z11) {
        boolean z12 = false;
        if (z11 && kotlin.jvm.internal.j.c(R1().getValue(), Boolean.TRUE)) {
            if (str.length() > 0) {
                z12 = true;
            }
        }
        y1().postValue(Boolean.valueOf(z12));
        l1().postValue(str);
    }

    private final void Q2(final int i11, final ViewGroup viewGroup) {
        SplitRoomOperationInfo splitRoomOperationInfoZ = ra0.b.z(this.deviceContext.getDeviceIdMD5(), viewGroup);
        if (splitRoomOperationInfoZ != null) {
            ze0.a aVarZ2 = q1().z2(i11, splitRoomOperationInfoZ.getRoomId(), splitRoomOperationInfoZ.getSplitPoint1(), splitRoomOperationInfoZ.getSplitPoint2());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$splitRobotMapRoom$1$1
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
                    this.this$0.A1().postValue(Boolean.TRUE);
                }
            };
            ze0.a aVarL = aVarZ2.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.q
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotMapManageViewModel.R2(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.r
                @Override // df0.a
                public final void run() {
                    RobotMapManageViewModel.S2(this.f47588a, viewGroup, i11);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$splitRobotMapRoom$1$3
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
                    if (g80.u.a(th2) != -3017) {
                        this.this$0.z1().postValue(Boolean.TRUE);
                    } else {
                        this.this$0.m1().postValue(this.this$0.mApplication.getString(R.string.robot_split_room_failed_tips));
                        this.this$0.A1().postValue(Boolean.FALSE);
                    }
                }
            };
            io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.s
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotMapManageViewModel.T2(lVar2, obj);
                }
            }).C();
            kotlin.jvm.internal.j.g(bVarC, "private fun splitRobotMa…sposable)\n        }\n    }");
            ku.a.a(bVarC, f1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(RobotMapManageViewModel this$0, ViewGroup mapViewContainer, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(mapViewContainer, "$mapViewContainer");
        ra0.b.U(this$0.deviceContext.getDeviceIdMD5(), mapViewContainer);
        n2(this$0, Integer.valueOf(i11), mapViewContainer, 0L, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W2(RobotMapManageViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.A1().postValue(Boolean.FALSE);
        this$0.u1().T3(false);
        this$0.e1().postValue(Boolean.TRUE);
        this$0.l2(RobotState.RobotOperation.BUILD_MAP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(RobotMapManageViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.A1().postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> e1() {
        return (MutableLiveData) this.mAddMapDoneLiveData.getValue();
    }

    private final io.reactivex.disposables.a f1() {
        return (io.reactivex.disposables.a) this.mCompositeDisposable.getValue();
    }

    private final void f2(final int i11, final ViewGroup viewGroup) {
        List<String> listL = ra0.b.l(this.deviceContext.getDeviceIdMD5(), viewGroup);
        if (listL != null) {
            ArrayList arrayList = new ArrayList();
            for (String it : listL) {
                kotlin.jvm.internal.j.g(it, "it");
                Integer numK = kotlin.text.s.k(it);
                if (numK != null) {
                    arrayList.add(numK);
                }
            }
            if (!(arrayList.size() > 1)) {
                arrayList = null;
            }
            if (arrayList != null) {
                ze0.q<RoomIdParams> qVarL2 = q1().l2(i11, ((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue());
                final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mergeRobotMapRoom$3$1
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
                        this.this$0.A1().postValue(Boolean.TRUE);
                    }
                };
                ze0.q<RoomIdParams> qVarB = qVarL2.H(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.f
                    @Override // df0.g
                    public final void accept(Object obj) {
                        RobotMapManageViewModel.g2(lVar, obj);
                    }
                }).B(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.g
                    @Override // df0.a
                    public final void run() {
                        RobotMapManageViewModel.h2(this.f47558a, viewGroup, i11);
                    }
                });
                final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mergeRobotMapRoom$3$3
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
                        this.this$0.z1().postValue(Boolean.TRUE);
                    }
                };
                io.reactivex.disposables.b bVarL0 = qVarB.E(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.h
                    @Override // df0.g
                    public final void accept(Object obj) {
                        RobotMapManageViewModel.i2(lVar2, obj);
                    }
                }).L0();
                kotlin.jvm.internal.j.g(bVarL0, "private fun mergeRobotMa…able)\n            }\n    }");
                ku.a.a(bVarL0, f1());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> g1() {
        return (MutableLiveData) this.mCurEditMapIdLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<RobotMapViewItem> h1() {
        return (MutableLiveData) this.mCurEditViewItemLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(RobotMapManageViewModel this$0, ViewGroup mapViewContainer, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(mapViewContainer, "$mapViewContainer");
        ra0.b.D(this$0.deviceContext.getDeviceIdMD5(), mapViewContainer);
        n2(this$0, Integer.valueOf(i11), mapViewContainer, 0L, 4, null);
    }

    private final MediatorLiveData<Boolean> i1() {
        return (MediatorLiveData) this.mDisplayPathLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<cu.e> j1() {
        return (MutableLiveData) this.mEditMapInfoLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<String> k1() {
        return (MediatorLiveData) this.mEditMapNameLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> l1() {
        return (MutableLiveData) this.mEditTipsLiveData.getValue();
    }

    private final void l2(RobotState.RobotOperation robotOperation) {
        RobotState curRobotState = this.deviceContext.getCurRobotState();
        if (curRobotState != null) {
            curRobotState.operate(robotOperation);
        }
        u1().T1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> m1() {
        return (MutableLiveData) this.mEditTmpTipsLiveData.getValue();
    }

    private final void m2(final Integer mapId, final ViewGroup mapViewContainer, long delay) {
        ze0.q qVarQ = ze0.q.h0(Boolean.TRUE).q(delay, TimeUnit.MILLISECONDS);
        final yf0.l<Boolean, ze0.e> lVar = new yf0.l<Boolean, ze0.e>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$refreshDisplayMapViewAfterEdit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                ViewGroup viewGroup = mapViewContainer;
                if (viewGroup != null) {
                    RobotMapManageViewModel robotMapManageViewModel = this;
                    Integer num = mapId;
                    ze0.a aVarE = ra0.b.E(robotMapManageViewModel.getDeviceContext().getDeviceIdMD5(), viewGroup, num != null ? num.toString() : null);
                    if (aVarE != null) {
                        return aVarE;
                    }
                }
                return ze0.a.e();
            }
        };
        ze0.a aVarL = qVarQ.T(new df0.l() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapManageViewModel.o2(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.x
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.p2(this.f47602a, mapViewContainer);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$refreshDisplayMapViewAfterEdit$3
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
                qb0.a.g("RobotMapManageViewModel", th2, "refreshDisplayMapViewAfterEdit failed", new Object[0]);
                this.this$0.z1().postValue(Boolean.TRUE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.y
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.q2(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> n1() {
        return (MutableLiveData) this.mFloatEditBtnEnableLiveData.getValue();
    }

    static /* synthetic */ void n2(RobotMapManageViewModel robotMapManageViewModel, Integer num, ViewGroup viewGroup, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        if ((i11 & 2) != 0) {
            viewGroup = null;
        }
        if ((i11 & 4) != 0) {
            j11 = 2000;
        }
        robotMapManageViewModel.m2(num, viewGroup, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<Drawable> o1() {
        return (MediatorLiveData) this.mFloatEditBtnImgLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e o2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<List<cu.e>> p1() {
        return (MediatorLiveData) this.mMapListLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p2(RobotMapManageViewModel this$0, ViewGroup viewGroup) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.I1(false);
        this$0.E2(viewGroup, RobotMapEditOperation.OPERATION_NONE);
    }

    private final RobotMapManageRepository q1() {
        return (RobotMapManageRepository) this.mMapManageRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotMapRepository r1() {
        return (RobotMapRepository) this.mMapRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r2() {
        Integer numValueOf;
        RobotMapEditOperation value = this.mapEditOperationLiveData.getValue();
        int i11 = value == null ? -1 : b.f47536a[value.ordinal()];
        int i12 = R.mipmap.robot_edit_map_success_dis;
        if (i11 == 1) {
            if (!kotlin.jvm.internal.j.c(b1().getValue(), Boolean.FALSE)) {
                i12 = R.mipmap.robot_edit_map_success;
            }
            numValueOf = Integer.valueOf(i12);
        } else if (i11 != 2) {
            numValueOf = (i11 == 3 || i11 == 4) ? Integer.valueOf(R.mipmap.robot_edit_map_add) : null;
        } else {
            if (!kotlin.jvm.internal.j.c(b1().getValue(), Boolean.FALSE)) {
                i12 = R.mipmap.robot_edit_map_success;
            }
            numValueOf = Integer.valueOf(i12);
        }
        if (numValueOf != null) {
            Drawable drawable = ContextCompat.getDrawable(this.mApplication, numValueOf.intValue());
            if (drawable != null) {
                o1().postValue(drawable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> s1() {
        return (MutableLiveData) this.mMapRoomFlagLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> t1() {
        return (MutableLiveData) this.mOperationFailedDialogInfoLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotDetailRepository u1() {
        return (RobotDetailRepository) this.mRobotDetailRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u2(RobotMapManageViewModel this$0, int i11, ViewGroup mapViewContainer) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(mapViewContainer, "$mapViewContainer");
        n2(this$0, Integer.valueOf(i11), mapViewContainer, 0L, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> v1() {
        return (MutableLiveData) this.mShowEditMapNameLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<RobotRoomInfo> w1() {
        return (MutableLiveData) this.mShowEditRoomInfoFragmentLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<Boolean> x1() {
        return (MediatorLiveData) this.mShowEditTipsLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x2(RobotMapManageViewModel this$0, String name, int i11) {
        Object next;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(name, "$name");
        this$0.k1().postValue(name);
        List<cu.e> list = this$0.mMapShortcutList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.j.c(((cu.e) next).getMapId(), String.valueOf(i11))) {
                        break;
                    }
                }
            }
            cu.e eVar = (cu.e) next;
            if (eVar != null) {
                eVar.g(name);
            }
        }
        this$0.p1().postValue(this$0.mMapShortcutList);
        this$0.J0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<Boolean> y1() {
        return (MediatorLiveData) this.mShowEditWarningLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> z1() {
        return (MutableLiveData) this.mShowErrorLiveData.getValue();
    }

    public final void D2(RobotRoomInfo robotRoomInfo) {
        if (this.mMapEditOperationLiveData.getValue() == RobotMapEditOperation.OPERATION_EDIT_ROOM_INFO) {
            w1().postValue(robotRoomInfo);
        }
    }

    public final void E0(RobotMapViewItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        int i11 = b.f47537b[item.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            h1().postValue(item);
        } else {
            h1().postValue(RobotMapViewItem.ROOM);
        }
    }

    public final LiveData<RobotMapEditOperation> E1() {
        return this.mapEditOperationLiveData;
    }

    public final void E2(ViewGroup viewGroup, RobotMapEditOperation operation) {
        kotlin.jvm.internal.j.h(operation, "operation");
        this.mMapEditOperationLiveData.postValue(operation);
        int i11 = b.f47536a[operation.ordinal()];
        String editTips = i11 != 1 ? i11 != 2 ? i11 != 6 ? "" : this.mApplication.getString(R.string.robot_select_room_to_edit_tips) : this.mApplication.getString(R.string.robot_select_room_to_merge_tips) : this.mApplication.getString(R.string.robot_select_room_to_split_tips);
        kotlin.jvm.internal.j.g(editTips, "editTips");
        O2(editTips, false);
        if (viewGroup != null) {
            ra0.b.O(this.deviceContext.getDeviceIdMD5(), viewGroup, operation, true);
        }
    }

    public final void F0(int i11) {
        ze0.a aVarD = ra0.b.d(this.deviceContext.getDeviceIdMD5(), String.valueOf(i11));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$changeRobotMap$1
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
                this.this$0.A1().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarD.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.z
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.G0(lVar, obj);
            }
        }).h(2500L, TimeUnit.MILLISECONDS).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.a0
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.H0(this.f47543a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$changeRobotMap$3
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
                this.this$0.z1().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.b0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.I0(lVar2, obj);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "fun changeRobotMap(mapId…ompositeDisposable)\n    }");
        ku.a.a(bVarC, f1());
    }

    public final LiveData<List<cu.e>> F1() {
        return (LiveData) this.mapListLiveData.getValue();
    }

    public final void F2(boolean z11) {
        s1().postValue(Boolean.valueOf(z11));
    }

    public final LiveData<Boolean> G1() {
        return (LiveData) this.mapRoomFlagLiveData.getValue();
    }

    public final LiveData<Boolean> H1() {
        return this.robotAutoChangeMapLiveData;
    }

    public final void I1(boolean z11) {
        final String deviceIdMD5 = this.deviceContext.getDeviceIdMD5();
        ze0.q<List<RobotMapInfo>> qVarT = ra0.b.t(deviceIdMD5, z11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$getRobotMapList$1$1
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
                this.this$0.A1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<List<RobotMapInfo>> qVarH = qVarT.H(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.m
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.K1(lVar, obj);
            }
        });
        final yf0.l<List<RobotMapInfo>, ze0.t<? extends RobotMapThumbnail>> lVar2 = new yf0.l<List<RobotMapInfo>, ze0.t<? extends RobotMapThumbnail>>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$getRobotMapList$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends RobotMapThumbnail> invoke(List<RobotMapInfo> mapInfoList) {
                Object next;
                Object next2;
                kotlin.jvm.internal.j.h(mapInfoList, "mapInfoList");
                String strA = ra0.b.A(deviceIdMD5);
                List<RobotMapInfo> list = mapInfoList;
                RobotMapManageViewModel robotMapManageViewModel = this;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
                for (RobotMapInfo it : list) {
                    boolean zC = kotlin.jvm.internal.j.c(String.valueOf(it.getMapId()), strA);
                    e.Companion companion = cu.e.INSTANCE;
                    Application application = robotMapManageViewModel.mApplication;
                    kotlin.jvm.internal.j.g(it, "it");
                    arrayList.add(companion.a(application, it, zC));
                }
                List listQ0 = CollectionsKt___CollectionsKt.q0(arrayList);
                List<cu.e> list2 = listQ0;
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (((cu.e) next).getMapSelected()) {
                        break;
                    }
                }
                cu.e eVar = (cu.e) next;
                if (eVar != null) {
                    listQ0.remove(eVar);
                    listQ0.add(0, eVar);
                }
                RobotMapManageViewModel robotMapManageViewModel2 = this;
                for (cu.e eVar2 : list2) {
                    List list3 = robotMapManageViewModel2.mMapShortcutList;
                    if (list3 != null) {
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                            if (kotlin.jvm.internal.j.c(((cu.e) next2).getMapId(), eVar2.getMapId())) {
                                break;
                            }
                        }
                        cu.e eVar3 = (cu.e) next2;
                        if (eVar3 != null) {
                            eVar2.i(eVar3.getMapThumbnail());
                        }
                    }
                }
                robotMapManageViewModel2.mMapShortcutList = listQ0;
                robotMapManageViewModel2.p1().postValue(listQ0);
                this.A1().postValue(Boolean.FALSE);
                return ra0.b.x(deviceIdMD5, this.mApplication, com.tplink.iot.robot.utils.b.f48895a.e());
            }
        };
        ze0.q<R> qVarP = qVarH.P(new df0.l() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapManageViewModel.L1(lVar2, obj);
            }
        });
        final yf0.l<RobotMapThumbnail, pf0.j> lVar3 = new yf0.l<RobotMapThumbnail, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$getRobotMapList$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapThumbnail robotMapThumbnail) {
                invoke2(robotMapThumbnail);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotMapThumbnail robotMapThumbnail) {
                Bitmap mapBitmap = robotMapThumbnail.getMapBitmap();
                Object obj = null;
                BitmapDrawable bitmapDrawable = mapBitmap != null ? new BitmapDrawable(this.this$0.mApplication.getResources(), mapBitmap) : null;
                List list = this.this$0.mMapShortcutList;
                if (list != null) {
                    RobotMapManageViewModel robotMapManageViewModel = this.this$0;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (kotlin.jvm.internal.j.c(((cu.e) next).getMapId(), robotMapThumbnail.getMapId())) {
                            obj = next;
                            break;
                        }
                    }
                    cu.e eVar = (cu.e) obj;
                    if (eVar != null) {
                        eVar.i(bitmapDrawable);
                        robotMapManageViewModel.p1().postValue(list);
                    }
                }
            }
        };
        ze0.q qVarG = qVarP.G(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.o
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.M1(lVar3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$getRobotMapList$1$4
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
                this.this$0.A1().postValue(Boolean.FALSE);
                this.this$0.z1().postValue(Boolean.TRUE);
                qb0.a.g("RobotMapManageViewModel", th2, "getRobotMapList() failed", new Object[0]);
            }
        };
        f1().c(qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.p
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.N1(lVar4, obj);
            }
        }).L0());
    }

    public final void J0(boolean z11) {
        v1().postValue(Boolean.valueOf(z11));
    }

    public final void K0(int i11) {
        ze0.a aVarI2 = q1().i2(i11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$deleteRobotMap$1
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
                this.this$0.A1().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarI2.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.c0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.L0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.d0
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.M0(this.f47552a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$deleteRobotMap$3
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
                this.this$0.z1().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.e0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.N0(lVar2, obj);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "fun deleteRobotMap(mapId…ompositeDisposable)\n    }");
        ku.a.a(bVarC, f1());
    }

    public final void O0(ViewGroup viewGroup, boolean z11) {
        Integer numK;
        List<RobotRoomInfo> listW;
        if (!z11) {
            E2(viewGroup, RobotMapEditOperation.OPERATION_NONE);
            return;
        }
        String value = R0().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return;
        }
        int iIntValue = numK.intValue();
        if (viewGroup != null) {
            RobotMapEditOperation value2 = this.mapEditOperationLiveData.getValue();
            int i11 = value2 == null ? -1 : b.f47536a[value2.ordinal()];
            if (i11 == 3) {
                K2(iIntValue, viewGroup);
                return;
            }
            if (i11 == 4) {
                G2(iIntValue, viewGroup);
                return;
            }
            if (i11 != 5) {
                if (i11 == 6 && (listW = ra0.b.w(this.deviceContext.getDeviceIdMD5(), viewGroup, true)) != null) {
                    z2(viewGroup, listW);
                    return;
                }
                return;
            }
            RobotMapAngle robotMapAngleJ = ra0.b.j(this.deviceContext.getDeviceIdMD5(), viewGroup);
            if (robotMapAngleJ != null) {
                s2(robotMapAngleJ, viewGroup);
            }
        }
    }

    public final LiveData<RobotState> O1() {
        return (LiveData) this.robotStateLiveData.getValue();
    }

    public final LiveData<Boolean> P0() {
        return (LiveData) this.addMapDoneLiveData.getValue();
    }

    public final LiveData<Boolean> P1() {
        return (LiveData) this.showEditMapNameLiveData.getValue();
    }

    @MainThread
    public final void P2(String str) {
        Object obj = null;
        if (str != null) {
            List<cu.e> list = this.mMapShortcutList;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.j.c(((cu.e) next).getMapId(), str)) {
                        obj = next;
                        break;
                    }
                }
                cu.e eVar = (cu.e) obj;
                if (eVar != null) {
                    j1().setValue(eVar);
                }
            }
            B1().setValue(Boolean.TRUE);
            g1().setValue(str);
            obj = pf0.j.f86523a;
        }
        if (obj == null) {
            B1().setValue(Boolean.FALSE);
        }
    }

    public final LiveData<BaseALIoTDevice> Q0() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, D4[0]);
    }

    public final LiveData<RobotRoomInfo> Q1() {
        return (LiveData) this.showEditRoomInfoFragmentLiveData.getValue();
    }

    public final LiveData<String> R0() {
        return (LiveData) this.curEditMapIdLiveData.getValue();
    }

    public final LiveData<Boolean> R1() {
        return (LiveData) this.showEditTipsLiveData.getValue();
    }

    public final LiveData<RobotMapViewItem> S0() {
        return (LiveData) this.curEditViewItemLiveData.getValue();
    }

    public final LiveData<Boolean> S1() {
        return (LiveData) this.showEditToolbarLiveData.getValue();
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final TPRobotDeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public final LiveData<Boolean> T1() {
        return (LiveData) this.showEditToolbarSaveLiveData.getValue();
    }

    public final LiveData<Boolean> U0() {
        return this.displayPathLiveData;
    }

    public final LiveData<Boolean> U1() {
        return (LiveData) this.showEditWarningLiveData.getValue();
    }

    public final void U2() {
        ze0.q<Boolean> qVarF4 = u1().f4(true);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$startBuildMap$1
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
                this.this$0.u1().T3(true);
                this.this$0.A1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarB = qVarF4.H(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.w
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.V2(lVar, obj);
            }
        }).q(1500L, TimeUnit.MILLISECONDS).B(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.f0
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.W2(this.f47557a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$startBuildMap$3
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
                this.this$0.u1().T3(false);
                qb0.a.g("RobotMapManageViewModel", th2, "buildMap() failed", new Object[0]);
                int iA = g80.u.a(th2);
                if (iA == -3008) {
                    this.this$0.t1().postValue(this.this$0.mApplication.getString(R.string.robot_power_switch_turn_off));
                    return;
                }
                if (iA == -3005) {
                    this.this$0.t1().postValue(this.this$0.mApplication.getString(R.string.robot_operation_start_clean_failed_upgrading));
                    return;
                }
                if (iA == -3003) {
                    this.this$0.t1().postValue(this.this$0.mApplication.getString(R.string.robot_operation_start_clean_failed_emptying));
                } else if (iA != -3001) {
                    this.this$0.z1().postValue(Boolean.TRUE);
                } else {
                    this.this$0.t1().postValue(this.this$0.mApplication.getString(R.string.robot_operation_start_clean_failed_low_battery));
                }
            }
        };
        f1().c(qVarB.E(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.g0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.X2(lVar2, obj);
            }
        }).L0());
    }

    public final LiveData<Drawable> V0() {
        return (LiveData) this.displayPathSwitchImgLiveData.getValue();
    }

    public final LiveData<Boolean> V1() {
        return (LiveData) this.showErrorLiveData.getValue();
    }

    public final LiveData<cu.e> W0() {
        return (LiveData) this.editMapInfoLiveData.getValue();
    }

    public final LiveData<Boolean> W1() {
        return (LiveData) this.showFloatEditBtnLiveData.getValue();
    }

    public final LiveData<String> X0() {
        return (LiveData) this.editMapNameLiveData.getValue();
    }

    public final LiveData<Boolean> X1() {
        return (LiveData) this.showLoadingLiveData.getValue();
    }

    public final LiveData<String> Y0() {
        return (LiveData) this.editTipsLiveData.getValue();
    }

    public final LiveData<Boolean> Y1() {
        Object value = this.showMapDetailLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-showMapDetailLiveData>(...)");
        return (LiveData) value;
    }

    public final void Y2(boolean z11) {
        ze0.a aVarE3 = r1().E3(z11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$switchAutoChangeRobotMap$1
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
                this.this$0.A1().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarC = aVarE3.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.t
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.Z2(lVar, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.u
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.a3(this.f47596a);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "fun switchAutoChangeRobo…ompositeDisposable)\n    }");
        ku.a.a(bVarC, f1());
    }

    public final LiveData<String> Z0() {
        return (LiveData) this.editTmpTipsLiveData.getValue();
    }

    public final LiveData<String> Z1() {
        return (LiveData) this.snackTextLiveData.getValue();
    }

    public final LiveData<String> a1() {
        return (LiveData) this.editToolbarTitleLiveData.getValue();
    }

    public final LiveData<Boolean> a2() {
        return (LiveData) this.supportAutoSwitchMapLiveData.getValue();
    }

    public final LiveData<Boolean> b1() {
        return (LiveData) this.floatEditBtnEnableLiveData.getValue();
    }

    public final LiveData<Drawable> b2() {
        return (LiveData) this.toolbarMoreBtnIconLiveData.getValue();
    }

    public final void b3() {
        Boolean value = this.displayPathLiveData.getValue();
        if (value != null) {
            boolean z11 = !value.booleanValue();
            this.mLastDisplayPath = z11;
            i1().postValue(Boolean.valueOf(z11));
        }
    }

    public final LiveData<Drawable> c1() {
        return (LiveData) this.floatEditBtnImgLiveData.getValue();
    }

    public final LiveData<String> c2() {
        return (LiveData) this.toolbarTitleLiveData.getValue();
    }

    public final LiveData<String> d1() {
        return (LiveData) this.floatEditBtnTextLiveData.getValue();
    }

    public final boolean d2() {
        cu.e eVar;
        List<cu.e> value = F1().getValue();
        if (value == null || (eVar = (cu.e) CollectionsKt___CollectionsKt.N(value)) == null) {
            return false;
        }
        return eVar.getMapSaved();
    }

    public final boolean e2() {
        RobotState value = O1().getValue();
        if (value != null) {
            return (value instanceof CleanState) || (value instanceof PauseState);
        }
        return false;
    }

    public final void j2(ViewGroup viewGroup) {
        Integer numK;
        String value = R0().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return;
        }
        int iIntValue = numK.intValue();
        if (viewGroup != null) {
            RobotMapEditOperation value2 = this.mMapEditOperationLiveData.getValue();
            int i11 = value2 == null ? -1 : b.f47536a[value2.ordinal()];
            if (i11 == 1) {
                Q2(iIntValue, viewGroup);
                return;
            }
            if (i11 == 2) {
                f2(iIntValue, viewGroup);
                return;
            }
            if (i11 == 3) {
                D0(RobotMapViewItem.VIRTUAL_WALL, viewGroup);
            } else if (i11 == 4) {
                D0(RobotMapViewItem.EXCLUSION_AREA, viewGroup);
            } else {
                if (i11 != 7) {
                    return;
                }
                D0(RobotMapViewItem.DRY_AREA, viewGroup);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k2(com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation r8, int r9) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel.k2(com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation, int):void");
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        f1().dispose();
    }

    public final void s2(RobotMapAngle rotateAngle, final ViewGroup mapViewContainer) {
        Integer numK;
        kotlin.jvm.internal.j.h(rotateAngle, "rotateAngle");
        kotlin.jvm.internal.j.h(mapViewContainer, "mapViewContainer");
        String value = R0().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return;
        }
        final int iIntValue = numK.intValue();
        ze0.a aVarN2 = q1().n2(iIntValue, rotateAngle.getMAngle());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$rotateRobotMap$1$1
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
                this.this$0.A1().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarN2.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.c
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.t2(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.d
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.u2(this.f47549a, iIntValue, mapViewContainer);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$rotateRobotMap$1$3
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
                this.this$0.z1().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.e
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.v2(lVar2, obj);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "fun rotateRobotMap(rotat…sposable)\n        }\n    }");
        ku.a.a(bVarC, f1());
    }

    public final void w2(final String name) {
        Integer numK;
        kotlin.jvm.internal.j.h(name, "name");
        String value = R0().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return;
        }
        final int iIntValue = numK.intValue();
        ze0.a aVarL = q1().u2(iIntValue, name).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.a
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.x2(this.f47540a, name, iIntValue);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$saveRobotMapName$1$2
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
                this.this$0.z1().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.l
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.y2(lVar, obj);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "fun saveRobotMapName(nam…sposable)\n        }\n    }");
        ku.a.a(bVarC, f1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z2(final ViewGroup container, List<RobotRoomInfo> roomInfoList) {
        Integer numK;
        Integer numK2;
        kotlin.jvm.internal.j.h(container, "container");
        kotlin.jvm.internal.j.h(roomInfoList, "roomInfoList");
        String value = R0().getValue();
        if (value == null || (numK = kotlin.text.s.k(value)) == null) {
            return;
        }
        final int iIntValue = numK.intValue();
        ArrayList arrayList = new ArrayList();
        for (RobotRoomInfo robotRoomInfo : roomInfoList) {
            String roomId = robotRoomInfo.getRoomId();
            if (roomId != null && (numK2 = kotlin.text.s.k(roomId)) != null) {
                int iIntValue2 = numK2.intValue();
                String strC = robotRoomInfo.getRoomName() != null ? ac0.a.c(robotRoomInfo.getRoomName()) : null;
                Integer numValueOf = Integer.valueOf(iIntValue2);
                RobotRoomColor roomColor = robotRoomInfo.getRoomColor();
                robotAreaData = new RobotAreaData(strC, numValueOf, null, "room", roomColor != null ? Integer.valueOf(roomColor.getValue()) : null);
            }
            if (robotAreaData != null) {
                arrayList.add(robotAreaData);
            }
        }
        ze0.a aVarY2 = q1().y2(iIntValue, arrayList);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$saveRobotRoomInfo$2$1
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
                this.this$0.A1().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarY2.o(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.k0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.A2(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.l0
            @Override // df0.a
            public final void run() {
                RobotMapManageViewModel.B2(this.f47575a, iIntValue, container);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$saveRobotRoomInfo$2$3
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
                this.this$0.A1().postValue(Boolean.FALSE);
                this.this$0.z1().postValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarC = aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.b
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapManageViewModel.C2(lVar2, obj);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "fun saveRobotRoomInfo(co…sposable)\n        }\n    }");
        ku.a.a(bVarC, f1());
    }
}
