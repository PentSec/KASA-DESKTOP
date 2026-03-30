package com.lzf.easyfloat.data;

import android.view.View;
import com.google.android.material.badge.BadgeDrawable;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.enums.SidePattern;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import q5.a;
import q5.b;
import q5.c;
import q5.d;
import q5.f;

/* JADX INFO: compiled from: FloatConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0003\b\u008a\u0001\b\u0086\b\u0018\u00002\u00020\u0001B×\u0002\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u00103\u001a\u00020\t\u0012\b\b\u0002\u00104\u001a\u00020\t\u0012\b\b\u0002\u00105\u001a\u00020\t\u0012\b\b\u0002\u00106\u001a\u00020\t\u0012\b\b\u0002\u00107\u001a\u00020\t\u0012\b\b\u0002\u00108\u001a\u00020\t\u0012\b\b\u0002\u00109\u001a\u00020\u0010\u0012\b\b\u0002\u0010:\u001a\u00020\u0012\u0012\b\b\u0002\u0010;\u001a\u00020\t\u0012\b\b\u0002\u0010<\u001a\u00020\t\u0012\b\b\u0002\u0010=\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0017\u0012\u0014\b\u0002\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0017\u0012\b\b\u0002\u0010@\u001a\u00020\u0002\u0012\b\b\u0002\u0010A\u001a\u00020\u0002\u0012\b\b\u0002\u0010B\u001a\u00020\u0002\u0012\b\b\u0002\u0010C\u001a\u00020\u0002\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010H\u001a\u00020&\u0012\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070(\u0012\b\b\u0002\u0010J\u001a\u00020\t\u0012\b\b\u0002\u0010K\u001a\u00020\t\u0012\b\b\u0002\u0010L\u001a\u00020\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\tHÆ\u0003J\t\u0010\f\u001a\u00020\tHÆ\u0003J\t\u0010\r\u001a\u00020\tHÆ\u0003J\t\u0010\u000e\u001a\u00020\tHÆ\u0003J\t\u0010\u000f\u001a\u00020\tHÆ\u0003J\t\u0010\u0011\u001a\u00020\u0010HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0012HÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J\t\u0010\u0016\u001a\u00020\u0002HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0017HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0017HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0002HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0002HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0002HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\"HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010$HÆ\u0003J\t\u0010'\u001a\u00020&HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070(HÆ\u0003J\u0010\u0010,\u001a\u00020\tHÀ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010.\u001a\u00020\tHÀ\u0003¢\u0006\u0004\b-\u0010+J\t\u0010/\u001a\u00020\u0002HÆ\u0003JÞ\u0002\u0010M\u001a\u00020\u00002\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u00103\u001a\u00020\t2\b\b\u0002\u00104\u001a\u00020\t2\b\b\u0002\u00105\u001a\u00020\t2\b\b\u0002\u00106\u001a\u00020\t2\b\b\u0002\u00107\u001a\u00020\t2\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\u00102\b\b\u0002\u0010:\u001a\u00020\u00122\b\b\u0002\u0010;\u001a\u00020\t2\b\b\u0002\u0010<\u001a\u00020\t2\b\b\u0002\u0010=\u001a\u00020\u00022\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00172\u0014\b\u0002\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00172\b\b\u0002\u0010@\u001a\u00020\u00022\b\b\u0002\u0010A\u001a\u00020\u00022\b\b\u0002\u0010B\u001a\u00020\u00022\b\b\u0002\u0010C\u001a\u00020\u00022\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010H\u001a\u00020&2\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070(2\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\t2\b\b\u0002\u0010L\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\bM\u0010NJ\t\u0010O\u001a\u00020\u0007HÖ\u0001J\t\u0010P\u001a\u00020\u0002HÖ\u0001J\u0013\u0010R\u001a\u00020\t2\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010S\u001a\u0004\bT\u0010\u0004\"\u0004\bU\u0010VR$\u00101\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u00102\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u00103\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010a\u001a\u0004\bb\u0010+\"\u0004\bc\u0010dR\"\u00104\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010a\u001a\u0004\b4\u0010+\"\u0004\be\u0010dR\"\u00105\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010a\u001a\u0004\b5\u0010+\"\u0004\bf\u0010dR\"\u00106\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010a\u001a\u0004\b6\u0010+\"\u0004\bg\u0010dR\"\u00107\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010a\u001a\u0004\bh\u0010+\"\u0004\bi\u0010dR\"\u00108\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010a\u001a\u0004\bj\u0010+\"\u0004\bk\u0010dR\"\u00109\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010:\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010;\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010a\u001a\u0004\bv\u0010+\"\u0004\bw\u0010dR\"\u0010<\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010a\u001a\u0004\bx\u0010+\"\u0004\by\u0010dR\"\u0010=\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R2\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b>\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R2\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b?\u0010\u007f\u001a\u0006\b\u0084\u0001\u0010\u0081\u0001\"\u0006\b\u0085\u0001\u0010\u0083\u0001R$\u0010@\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b@\u0010z\u001a\u0005\b\u0086\u0001\u0010|\"\u0005\b\u0087\u0001\u0010~R$\u0010A\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bA\u0010z\u001a\u0005\b\u0088\u0001\u0010|\"\u0005\b\u0089\u0001\u0010~R$\u0010B\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bB\u0010z\u001a\u0005\b\u008a\u0001\u0010|\"\u0005\b\u008b\u0001\u0010~R$\u0010C\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bC\u0010z\u001a\u0005\b\u008c\u0001\u0010|\"\u0005\b\u008d\u0001\u0010~R)\u0010D\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bD\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R)\u0010E\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bE\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R)\u0010F\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bF\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R)\u0010G\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bG\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R'\u0010H\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bH\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R \u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070(8\u0006¢\u0006\u000f\n\u0005\bI\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R$\u0010J\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bJ\u0010a\u001a\u0005\bª\u0001\u0010+\"\u0005\b«\u0001\u0010dR$\u0010K\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bK\u0010a\u001a\u0005\b¬\u0001\u0010+\"\u0005\b\u00ad\u0001\u0010dR$\u0010L\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bL\u0010z\u001a\u0005\b®\u0001\u0010|\"\u0005\b¯\u0001\u0010~¨\u0006²\u0001"}, d2 = {"Lcom/lzf/easyfloat/data/FloatConfig;", "", "", "component1", "()Ljava/lang/Integer;", "Landroid/view/View;", "component2", "", "component3", "", "component4", "component5", "component6", "component7", "component8", "component9", "Lcom/lzf/easyfloat/enums/SidePattern;", "component10", "Lcom/lzf/easyfloat/enums/ShowPattern;", "component11", "component12", "component13", "component14", "Lkotlin/Pair;", "component15", "component16", "component17", "component18", "component19", "component20", "Lq5/f;", "component21", "Lq5/d;", "component22", "Lq5/a;", "component23", "Lq5/c;", "component24", "Lq5/b;", "component25", "", "component26", "component27$easyfloat_release", "()Z", "component27", "component28$easyfloat_release", "component28", "component29", "layoutId", "layoutView", "floatTag", "dragEnable", "isDrag", "isAnim", "isShow", "hasEditText", "immersionStatusBar", "sidePattern", "showPattern", "widthMatch", "heightMatch", "gravity", "offsetPair", "locationPair", "leftBorder", "topBorder", "rightBorder", "bottomBorder", "invokeView", "callbacks", "floatCallbacks", "floatAnimator", "displayHeight", "filterSet", "filterSelf", "needShow", "layoutChangedGravity", "copy", "(Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;ZZZZZZLcom/lzf/easyfloat/enums/SidePattern;Lcom/lzf/easyfloat/enums/ShowPattern;ZZILkotlin/Pair;Lkotlin/Pair;IIIILq5/f;Lq5/d;Lq5/a;Lq5/c;Lq5/b;Ljava/util/Set;ZZI)Lcom/lzf/easyfloat/data/FloatConfig;", "toString", "hashCode", "other", "equals", "Ljava/lang/Integer;", "getLayoutId", "setLayoutId", "(Ljava/lang/Integer;)V", "Landroid/view/View;", "getLayoutView", "()Landroid/view/View;", "setLayoutView", "(Landroid/view/View;)V", "Ljava/lang/String;", "getFloatTag", "()Ljava/lang/String;", "setFloatTag", "(Ljava/lang/String;)V", "Z", "getDragEnable", "setDragEnable", "(Z)V", "setDrag", "setAnim", "setShow", "getHasEditText", "setHasEditText", "getImmersionStatusBar", "setImmersionStatusBar", "Lcom/lzf/easyfloat/enums/SidePattern;", "getSidePattern", "()Lcom/lzf/easyfloat/enums/SidePattern;", "setSidePattern", "(Lcom/lzf/easyfloat/enums/SidePattern;)V", "Lcom/lzf/easyfloat/enums/ShowPattern;", "getShowPattern", "()Lcom/lzf/easyfloat/enums/ShowPattern;", "setShowPattern", "(Lcom/lzf/easyfloat/enums/ShowPattern;)V", "getWidthMatch", "setWidthMatch", "getHeightMatch", "setHeightMatch", "I", "getGravity", "()I", "setGravity", "(I)V", "Lkotlin/Pair;", "getOffsetPair", "()Lkotlin/Pair;", "setOffsetPair", "(Lkotlin/Pair;)V", "getLocationPair", "setLocationPair", "getLeftBorder", "setLeftBorder", "getTopBorder", "setTopBorder", "getRightBorder", "setRightBorder", "getBottomBorder", "setBottomBorder", "Lq5/f;", "getInvokeView", "()Lq5/f;", "setInvokeView", "(Lq5/f;)V", "Lq5/d;", "getCallbacks", "()Lq5/d;", "setCallbacks", "(Lq5/d;)V", "Lq5/a;", "getFloatCallbacks", "()Lq5/a;", "setFloatCallbacks", "(Lq5/a;)V", "Lq5/c;", "getFloatAnimator", "()Lq5/c;", "setFloatAnimator", "(Lq5/c;)V", "Lq5/b;", "getDisplayHeight", "()Lq5/b;", "setDisplayHeight", "(Lq5/b;)V", "Ljava/util/Set;", "getFilterSet", "()Ljava/util/Set;", "getFilterSelf$easyfloat_release", "setFilterSelf$easyfloat_release", "getNeedShow$easyfloat_release", "setNeedShow$easyfloat_release", "getLayoutChangedGravity", "setLayoutChangedGravity", "<init>", "(Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;ZZZZZZLcom/lzf/easyfloat/enums/SidePattern;Lcom/lzf/easyfloat/enums/ShowPattern;ZZILkotlin/Pair;Lkotlin/Pair;IIIILq5/f;Lq5/d;Lq5/a;Lq5/c;Lq5/b;Ljava/util/Set;ZZI)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final /* data */ class FloatConfig {
    private int bottomBorder;
    private d callbacks;
    private b displayHeight;
    private boolean dragEnable;
    private boolean filterSelf;
    private final Set<String> filterSet;
    private c floatAnimator;
    private a floatCallbacks;
    private String floatTag;
    private int gravity;
    private boolean hasEditText;
    private boolean heightMatch;
    private boolean immersionStatusBar;
    private f invokeView;
    private boolean isAnim;
    private boolean isDrag;
    private boolean isShow;
    private int layoutChangedGravity;
    private Integer layoutId;
    private View layoutView;
    private int leftBorder;
    private Pair<Integer, Integer> locationPair;
    private boolean needShow;
    private Pair<Integer, Integer> offsetPair;
    private int rightBorder;
    private ShowPattern showPattern;
    private SidePattern sidePattern;
    private int topBorder;
    private boolean widthMatch;

    public FloatConfig() {
        this(null, null, null, false, false, false, false, false, false, null, null, false, false, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, false, 0, 536870911, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FloatConfig copy$default(FloatConfig floatConfig, Integer num, View view, String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, SidePattern sidePattern, ShowPattern showPattern, boolean z17, boolean z18, int i11, Pair pair, Pair pair2, int i12, int i13, int i14, int i15, f fVar, d dVar, a aVar, c cVar, b bVar, Set set, boolean z19, boolean z21, int i16, int i17, Object obj) {
        f fVar2;
        Integer num2 = (i17 & 1) != 0 ? floatConfig.layoutId : num;
        View view2 = (i17 & 2) != 0 ? floatConfig.layoutView : view;
        String str2 = (i17 & 4) != 0 ? floatConfig.floatTag : str;
        boolean z22 = (i17 & 8) != 0 ? floatConfig.dragEnable : z11;
        boolean z23 = (i17 & 16) != 0 ? floatConfig.isDrag : z12;
        boolean z24 = (i17 & 32) != 0 ? floatConfig.isAnim : z13;
        boolean z25 = (i17 & 64) != 0 ? floatConfig.isShow : z14;
        boolean z26 = (i17 & 128) != 0 ? floatConfig.hasEditText : z15;
        boolean z27 = (i17 & 256) != 0 ? floatConfig.immersionStatusBar : z16;
        SidePattern sidePattern2 = (i17 & 512) != 0 ? floatConfig.sidePattern : sidePattern;
        ShowPattern showPattern2 = (i17 & 1024) != 0 ? floatConfig.showPattern : showPattern;
        boolean z28 = (i17 & 2048) != 0 ? floatConfig.widthMatch : z17;
        boolean z29 = (i17 & 4096) != 0 ? floatConfig.heightMatch : z18;
        int i18 = (i17 & 8192) != 0 ? floatConfig.gravity : i11;
        Pair pair3 = (i17 & 16384) != 0 ? floatConfig.offsetPair : pair;
        Pair pair4 = (i17 & 32768) != 0 ? floatConfig.locationPair : pair2;
        int i19 = (i17 & 65536) != 0 ? floatConfig.leftBorder : i12;
        int i21 = (i17 & 131072) != 0 ? floatConfig.topBorder : i13;
        int i22 = (i17 & 262144) != 0 ? floatConfig.rightBorder : i14;
        int i23 = (i17 & 524288) != 0 ? floatConfig.bottomBorder : i15;
        a aVar2 = null;
        if ((i17 & 1048576) != 0) {
            floatConfig.getClass();
            fVar2 = null;
        } else {
            fVar2 = fVar;
        }
        int i24 = i23;
        d dVar2 = (i17 & 2097152) != 0 ? floatConfig.callbacks : dVar;
        if ((i17 & 4194304) != 0) {
            floatConfig.getClass();
        } else {
            aVar2 = aVar;
        }
        return floatConfig.copy(num2, view2, str2, z22, z23, z24, z25, z26, z27, sidePattern2, showPattern2, z28, z29, i18, pair3, pair4, i19, i21, i22, i24, fVar2, dVar2, aVar2, (i17 & 8388608) != 0 ? floatConfig.floatAnimator : cVar, (i17 & 16777216) != 0 ? floatConfig.displayHeight : bVar, (i17 & 33554432) != 0 ? floatConfig.filterSet : set, (i17 & 67108864) != 0 ? floatConfig.filterSelf : z19, (i17 & 134217728) != 0 ? floatConfig.needShow : z21, (i17 & 268435456) != 0 ? floatConfig.layoutChangedGravity : i16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getLayoutId() {
        return this.layoutId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SidePattern getSidePattern() {
        return this.sidePattern;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ShowPattern getShowPattern() {
        return this.showPattern;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getWidthMatch() {
        return this.widthMatch;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getHeightMatch() {
        return this.heightMatch;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }

    public final Pair<Integer, Integer> component15() {
        return this.offsetPair;
    }

    public final Pair<Integer, Integer> component16() {
        return this.locationPair;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getLeftBorder() {
        return this.leftBorder;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getTopBorder() {
        return this.topBorder;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getRightBorder() {
        return this.rightBorder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final View getLayoutView() {
        return this.layoutView;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getBottomBorder() {
        return this.bottomBorder;
    }

    public final f component21() {
        return null;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final d getCallbacks() {
        return this.callbacks;
    }

    public final a component23() {
        return null;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final c getFloatAnimator() {
        return this.floatAnimator;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final b getDisplayHeight() {
        return this.displayHeight;
    }

    public final Set<String> component26() {
        return this.filterSet;
    }

    /* JADX INFO: renamed from: component27$easyfloat_release, reason: from getter */
    public final boolean getFilterSelf() {
        return this.filterSelf;
    }

    /* JADX INFO: renamed from: component28$easyfloat_release, reason: from getter */
    public final boolean getNeedShow() {
        return this.needShow;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getLayoutChangedGravity() {
        return this.layoutChangedGravity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFloatTag() {
        return this.floatTag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDragEnable() {
        return this.dragEnable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDrag() {
        return this.isDrag;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAnim() {
        return this.isAnim;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsShow() {
        return this.isShow;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasEditText() {
        return this.hasEditText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getImmersionStatusBar() {
        return this.immersionStatusBar;
    }

    public final FloatConfig copy(Integer layoutId, View layoutView, String floatTag, boolean dragEnable, boolean isDrag, boolean isAnim, boolean isShow, boolean hasEditText, boolean immersionStatusBar, SidePattern sidePattern, ShowPattern showPattern, boolean widthMatch, boolean heightMatch, int gravity, Pair<Integer, Integer> offsetPair, Pair<Integer, Integer> locationPair, int leftBorder, int topBorder, int rightBorder, int bottomBorder, f invokeView, d callbacks, a floatCallbacks, c floatAnimator, b displayHeight, Set<String> filterSet, boolean filterSelf, boolean needShow, int layoutChangedGravity) {
        j.h(sidePattern, "sidePattern");
        j.h(showPattern, "showPattern");
        j.h(offsetPair, "offsetPair");
        j.h(locationPair, "locationPair");
        j.h(displayHeight, "displayHeight");
        j.h(filterSet, "filterSet");
        return new FloatConfig(layoutId, layoutView, floatTag, dragEnable, isDrag, isAnim, isShow, hasEditText, immersionStatusBar, sidePattern, showPattern, widthMatch, heightMatch, gravity, offsetPair, locationPair, leftBorder, topBorder, rightBorder, bottomBorder, invokeView, callbacks, floatCallbacks, floatAnimator, displayHeight, filterSet, filterSelf, needShow, layoutChangedGravity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatConfig)) {
            return false;
        }
        FloatConfig floatConfig = (FloatConfig) other;
        return j.c(this.layoutId, floatConfig.layoutId) && j.c(this.layoutView, floatConfig.layoutView) && j.c(this.floatTag, floatConfig.floatTag) && this.dragEnable == floatConfig.dragEnable && this.isDrag == floatConfig.isDrag && this.isAnim == floatConfig.isAnim && this.isShow == floatConfig.isShow && this.hasEditText == floatConfig.hasEditText && this.immersionStatusBar == floatConfig.immersionStatusBar && this.sidePattern == floatConfig.sidePattern && this.showPattern == floatConfig.showPattern && this.widthMatch == floatConfig.widthMatch && this.heightMatch == floatConfig.heightMatch && this.gravity == floatConfig.gravity && j.c(this.offsetPair, floatConfig.offsetPair) && j.c(this.locationPair, floatConfig.locationPair) && this.leftBorder == floatConfig.leftBorder && this.topBorder == floatConfig.topBorder && this.rightBorder == floatConfig.rightBorder && this.bottomBorder == floatConfig.bottomBorder && j.c(null, null) && j.c(this.callbacks, floatConfig.callbacks) && j.c(null, null) && j.c(this.floatAnimator, floatConfig.floatAnimator) && j.c(this.displayHeight, floatConfig.displayHeight) && j.c(this.filterSet, floatConfig.filterSet) && this.filterSelf == floatConfig.filterSelf && this.needShow == floatConfig.needShow && this.layoutChangedGravity == floatConfig.layoutChangedGravity;
    }

    public final int getBottomBorder() {
        return this.bottomBorder;
    }

    public final d getCallbacks() {
        return this.callbacks;
    }

    public final b getDisplayHeight() {
        return this.displayHeight;
    }

    public final boolean getDragEnable() {
        return this.dragEnable;
    }

    public final boolean getFilterSelf$easyfloat_release() {
        return this.filterSelf;
    }

    public final Set<String> getFilterSet() {
        return this.filterSet;
    }

    public final c getFloatAnimator() {
        return this.floatAnimator;
    }

    public final a getFloatCallbacks() {
        return null;
    }

    public final String getFloatTag() {
        return this.floatTag;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final boolean getHasEditText() {
        return this.hasEditText;
    }

    public final boolean getHeightMatch() {
        return this.heightMatch;
    }

    public final boolean getImmersionStatusBar() {
        return this.immersionStatusBar;
    }

    public final f getInvokeView() {
        return null;
    }

    public final int getLayoutChangedGravity() {
        return this.layoutChangedGravity;
    }

    public final Integer getLayoutId() {
        return this.layoutId;
    }

    public final View getLayoutView() {
        return this.layoutView;
    }

    public final int getLeftBorder() {
        return this.leftBorder;
    }

    public final Pair<Integer, Integer> getLocationPair() {
        return this.locationPair;
    }

    public final boolean getNeedShow$easyfloat_release() {
        return this.needShow;
    }

    public final Pair<Integer, Integer> getOffsetPair() {
        return this.offsetPair;
    }

    public final int getRightBorder() {
        return this.rightBorder;
    }

    public final ShowPattern getShowPattern() {
        return this.showPattern;
    }

    public final SidePattern getSidePattern() {
        return this.sidePattern;
    }

    public final int getTopBorder() {
        return this.topBorder;
    }

    public final boolean getWidthMatch() {
        return this.widthMatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        Integer num = this.layoutId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        View view = this.layoutView;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        String str = this.floatTag;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z11 = this.dragEnable;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (iHashCode3 + r22) * 31;
        boolean z12 = this.isDrag;
        ?? r23 = z12;
        if (z12) {
            r23 = 1;
        }
        int i12 = (i11 + r23) * 31;
        boolean z13 = this.isAnim;
        ?? r24 = z13;
        if (z13) {
            r24 = 1;
        }
        int i13 = (i12 + r24) * 31;
        boolean z14 = this.isShow;
        ?? r25 = z14;
        if (z14) {
            r25 = 1;
        }
        int i14 = (i13 + r25) * 31;
        boolean z15 = this.hasEditText;
        ?? r26 = z15;
        if (z15) {
            r26 = 1;
        }
        int i15 = (i14 + r26) * 31;
        boolean z16 = this.immersionStatusBar;
        ?? r27 = z16;
        if (z16) {
            r27 = 1;
        }
        int iHashCode4 = (((((i15 + r27) * 31) + this.sidePattern.hashCode()) * 31) + this.showPattern.hashCode()) * 31;
        boolean z17 = this.widthMatch;
        ?? r28 = z17;
        if (z17) {
            r28 = 1;
        }
        int i16 = (iHashCode4 + r28) * 31;
        boolean z18 = this.heightMatch;
        ?? r29 = z18;
        if (z18) {
            r29 = 1;
        }
        int iHashCode5 = (((((((((((((((((i16 + r29) * 31) + Integer.hashCode(this.gravity)) * 31) + this.offsetPair.hashCode()) * 31) + this.locationPair.hashCode()) * 31) + Integer.hashCode(this.leftBorder)) * 31) + Integer.hashCode(this.topBorder)) * 31) + Integer.hashCode(this.rightBorder)) * 31) + Integer.hashCode(this.bottomBorder)) * 31) + 0) * 31;
        d dVar = this.callbacks;
        int iHashCode6 = (((iHashCode5 + (dVar == null ? 0 : dVar.hashCode())) * 31) + 0) * 31;
        c cVar = this.floatAnimator;
        int iHashCode7 = (((((iHashCode6 + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.displayHeight.hashCode()) * 31) + this.filterSet.hashCode()) * 31;
        boolean z19 = this.filterSelf;
        ?? r12 = z19;
        if (z19) {
            r12 = 1;
        }
        int i17 = (iHashCode7 + r12) * 31;
        boolean z21 = this.needShow;
        return ((i17 + (z21 ? 1 : z21)) * 31) + Integer.hashCode(this.layoutChangedGravity);
    }

    public final boolean isAnim() {
        return this.isAnim;
    }

    public final boolean isDrag() {
        return this.isDrag;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public final void setAnim(boolean z11) {
        this.isAnim = z11;
    }

    public final void setBottomBorder(int i11) {
        this.bottomBorder = i11;
    }

    public final void setCallbacks(d dVar) {
        this.callbacks = dVar;
    }

    public final void setDisplayHeight(b bVar) {
        j.h(bVar, "<set-?>");
        this.displayHeight = bVar;
    }

    public final void setDrag(boolean z11) {
        this.isDrag = z11;
    }

    public final void setDragEnable(boolean z11) {
        this.dragEnable = z11;
    }

    public final void setFilterSelf$easyfloat_release(boolean z11) {
        this.filterSelf = z11;
    }

    public final void setFloatAnimator(c cVar) {
        this.floatAnimator = cVar;
    }

    public final void setFloatTag(String str) {
        this.floatTag = str;
    }

    public final void setGravity(int i11) {
        this.gravity = i11;
    }

    public final void setHasEditText(boolean z11) {
        this.hasEditText = z11;
    }

    public final void setHeightMatch(boolean z11) {
        this.heightMatch = z11;
    }

    public final void setImmersionStatusBar(boolean z11) {
        this.immersionStatusBar = z11;
    }

    public final void setLayoutChangedGravity(int i11) {
        this.layoutChangedGravity = i11;
    }

    public final void setLayoutId(Integer num) {
        this.layoutId = num;
    }

    public final void setLayoutView(View view) {
        this.layoutView = view;
    }

    public final void setLeftBorder(int i11) {
        this.leftBorder = i11;
    }

    public final void setLocationPair(Pair<Integer, Integer> pair) {
        j.h(pair, "<set-?>");
        this.locationPair = pair;
    }

    public final void setNeedShow$easyfloat_release(boolean z11) {
        this.needShow = z11;
    }

    public final void setOffsetPair(Pair<Integer, Integer> pair) {
        j.h(pair, "<set-?>");
        this.offsetPair = pair;
    }

    public final void setRightBorder(int i11) {
        this.rightBorder = i11;
    }

    public final void setShow(boolean z11) {
        this.isShow = z11;
    }

    public final void setShowPattern(ShowPattern showPattern) {
        j.h(showPattern, "<set-?>");
        this.showPattern = showPattern;
    }

    public final void setSidePattern(SidePattern sidePattern) {
        j.h(sidePattern, "<set-?>");
        this.sidePattern = sidePattern;
    }

    public final void setTopBorder(int i11) {
        this.topBorder = i11;
    }

    public final void setWidthMatch(boolean z11) {
        this.widthMatch = z11;
    }

    public String toString() {
        return "FloatConfig(layoutId=" + this.layoutId + ", layoutView=" + this.layoutView + ", floatTag=" + ((Object) this.floatTag) + ", dragEnable=" + this.dragEnable + ", isDrag=" + this.isDrag + ", isAnim=" + this.isAnim + ", isShow=" + this.isShow + ", hasEditText=" + this.hasEditText + ", immersionStatusBar=" + this.immersionStatusBar + ", sidePattern=" + this.sidePattern + ", showPattern=" + this.showPattern + ", widthMatch=" + this.widthMatch + ", heightMatch=" + this.heightMatch + ", gravity=" + this.gravity + ", offsetPair=" + this.offsetPair + ", locationPair=" + this.locationPair + ", leftBorder=" + this.leftBorder + ", topBorder=" + this.topBorder + ", rightBorder=" + this.rightBorder + ", bottomBorder=" + this.bottomBorder + ", invokeView=" + ((Object) null) + ", callbacks=" + this.callbacks + ", floatCallbacks=" + ((Object) null) + ", floatAnimator=" + this.floatAnimator + ", displayHeight=" + this.displayHeight + ", filterSet=" + this.filterSet + ", filterSelf=" + this.filterSelf + ", needShow=" + this.needShow + ", layoutChangedGravity=" + this.layoutChangedGravity + ')';
    }

    public FloatConfig(Integer num, View view, String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, SidePattern sidePattern, ShowPattern showPattern, boolean z17, boolean z18, int i11, Pair<Integer, Integer> offsetPair, Pair<Integer, Integer> locationPair, int i12, int i13, int i14, int i15, f fVar, d dVar, a aVar, c cVar, b displayHeight, Set<String> filterSet, boolean z19, boolean z21, int i16) {
        j.h(sidePattern, "sidePattern");
        j.h(showPattern, "showPattern");
        j.h(offsetPair, "offsetPair");
        j.h(locationPair, "locationPair");
        j.h(displayHeight, "displayHeight");
        j.h(filterSet, "filterSet");
        this.layoutId = num;
        this.layoutView = view;
        this.floatTag = str;
        this.dragEnable = z11;
        this.isDrag = z12;
        this.isAnim = z13;
        this.isShow = z14;
        this.hasEditText = z15;
        this.immersionStatusBar = z16;
        this.sidePattern = sidePattern;
        this.showPattern = showPattern;
        this.widthMatch = z17;
        this.heightMatch = z18;
        this.gravity = i11;
        this.offsetPair = offsetPair;
        this.locationPair = locationPair;
        this.leftBorder = i12;
        this.topBorder = i13;
        this.rightBorder = i14;
        this.bottomBorder = i15;
        this.callbacks = dVar;
        this.floatAnimator = cVar;
        this.displayHeight = displayHeight;
        this.filterSet = filterSet;
        this.filterSelf = z19;
        this.needShow = z21;
        this.layoutChangedGravity = i16;
    }

    public final void setFloatCallbacks(a aVar) {
    }

    public final void setInvokeView(f fVar) {
    }

    public /* synthetic */ FloatConfig(Integer num, View view, String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, SidePattern sidePattern, ShowPattern showPattern, boolean z17, boolean z18, int i11, Pair pair, Pair pair2, int i12, int i13, int i14, int i15, f fVar, d dVar, a aVar, c cVar, b bVar, Set set, boolean z19, boolean z21, int i16, int i17, kotlin.jvm.internal.f fVar2) {
        boolean z22;
        int i18;
        boolean z23;
        Pair pair3;
        Pair pair4;
        Pair pair5;
        Integer num2 = (i17 & 1) != 0 ? null : num;
        View view2 = (i17 & 2) != 0 ? null : view;
        String str2 = (i17 & 4) != 0 ? null : str;
        boolean z24 = (i17 & 8) != 0 ? true : z11;
        boolean z25 = (i17 & 16) != 0 ? false : z12;
        boolean z26 = (i17 & 32) != 0 ? false : z13;
        boolean z27 = (i17 & 64) != 0 ? false : z14;
        boolean z28 = (i17 & 128) != 0 ? false : z15;
        boolean z29 = (i17 & 256) != 0 ? false : z16;
        SidePattern sidePattern2 = (i17 & 512) != 0 ? SidePattern.DEFAULT : sidePattern;
        ShowPattern showPattern2 = (i17 & 1024) != 0 ? ShowPattern.CURRENT_ACTIVITY : showPattern;
        boolean z31 = (i17 & 2048) != 0 ? false : z17;
        boolean z32 = (i17 & 4096) != 0 ? false : z18;
        int i19 = (i17 & 8192) != 0 ? 0 : i11;
        if ((i17 & 16384) != 0) {
            i18 = i19;
            z23 = false;
            z22 = z32;
            pair3 = new Pair(0, 0);
        } else {
            z22 = z32;
            i18 = i19;
            z23 = false;
            pair3 = pair;
        }
        if ((32768 & i17) != 0) {
            pair4 = pair3;
            pair5 = new Pair(Integer.valueOf(z23 ? 1 : 0), Integer.valueOf(z23 ? 1 : 0));
        } else {
            pair4 = pair3;
            pair5 = pair2;
        }
        this(num2, view2, str2, z24, z25, z26, z27, z28, z29, sidePattern2, showPattern2, z31, z22, i18, pair4, pair5, ((65536 & i17) != 0 ? z23 ? 1 : 0 : i12) == true ? 1 : 0, (131072 & i17) != 0 ? -999 : i13, (i17 & 262144) != 0 ? 9999 : i14, (i17 & 524288) == 0 ? i15 : 9999, (i17 & 1048576) != 0 ? null : fVar, (i17 & 2097152) != 0 ? null : dVar, (i17 & 4194304) != 0 ? null : aVar, (i17 & 8388608) != 0 ? new o5.c() : cVar, (i17 & 16777216) != 0 ? new t5.a() : bVar, (i17 & 33554432) != 0 ? new LinkedHashSet() : set, (i17 & 67108864) == 0 ? z19 : z23, (i17 & 134217728) != 0 ? true : z21, (i17 & 268435456) != 0 ? BadgeDrawable.TOP_START : i16);
    }
}
