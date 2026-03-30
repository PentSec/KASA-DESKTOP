package com.google.android.exoplayer2.util;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FileTypes.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int a(@Nullable String mimeType) {
        byte b11;
        if (mimeType == null) {
            return -1;
        }
        String strR = w.r(mimeType);
        strR.hashCode();
        switch (strR.hashCode()) {
            case -2123537834:
                b11 = !strR.equals("audio/eac3-joc") ? (byte) -1 : (byte) 0;
                break;
            case -1662384011:
                b11 = !strR.equals("video/mp2p") ? (byte) -1 : (byte) 1;
                break;
            case -1662384007:
                b11 = !strR.equals("video/mp2t") ? (byte) -1 : (byte) 2;
                break;
            case -1662095187:
                b11 = !strR.equals("video/webm") ? (byte) -1 : (byte) 3;
                break;
            case -1606874997:
                b11 = !strR.equals("audio/amr-wb") ? (byte) -1 : (byte) 4;
                break;
            case -1487394660:
                b11 = !strR.equals("image/jpeg") ? (byte) -1 : (byte) 5;
                break;
            case -1248337486:
                b11 = !strR.equals("application/mp4") ? (byte) -1 : (byte) 6;
                break;
            case -1004728940:
                b11 = !strR.equals("text/vtt") ? (byte) -1 : (byte) 7;
                break;
            case -387023398:
                b11 = !strR.equals("audio/x-matroska") ? (byte) -1 : (byte) 8;
                break;
            case -43467528:
                b11 = !strR.equals("application/webm") ? (byte) -1 : (byte) 9;
                break;
            case 13915911:
                b11 = !strR.equals("video/x-flv") ? (byte) -1 : (byte) 10;
                break;
            case 187078296:
                b11 = !strR.equals("audio/ac3") ? (byte) -1 : (byte) 11;
                break;
            case 187078297:
                b11 = !strR.equals("audio/ac4") ? (byte) -1 : (byte) 12;
                break;
            case 187078669:
                b11 = !strR.equals("audio/amr") ? (byte) -1 : (byte) 13;
                break;
            case 187090232:
                b11 = !strR.equals("audio/mp4") ? (byte) -1 : (byte) 14;
                break;
            case 187091926:
                b11 = !strR.equals("audio/ogg") ? (byte) -1 : BinaryMemcacheOpcodes.PREPEND;
                break;
            case 187099443:
                b11 = !strR.equals("audio/wav") ? (byte) -1 : (byte) 16;
                break;
            case 1331848029:
                b11 = !strR.equals("video/mp4") ? (byte) -1 : (byte) 17;
                break;
            case 1503095341:
                b11 = !strR.equals("audio/3gpp") ? (byte) -1 : BinaryMemcacheOpcodes.ADDQ;
                break;
            case 1504578661:
                b11 = !strR.equals("audio/eac3") ? (byte) -1 : BinaryMemcacheOpcodes.REPLACEQ;
                break;
            case 1504619009:
                b11 = !strR.equals("audio/flac") ? (byte) -1 : BinaryMemcacheOpcodes.DELETEQ;
                break;
            case 1504831518:
                b11 = !strR.equals(MediaMimeType.AUDIO_MPEG) ? (byte) -1 : BinaryMemcacheOpcodes.INCREMENTQ;
                break;
            case 1505118770:
                b11 = !strR.equals("audio/webm") ? (byte) -1 : BinaryMemcacheOpcodes.DECREMENTQ;
                break;
            case 2039520277:
                b11 = !strR.equals("video/x-matroska") ? (byte) -1 : BinaryMemcacheOpcodes.QUITQ;
                break;
            default:
                b11 = -1;
                break;
        }
        switch (b11) {
        }
        return -1;
    }

    public static int b(Map<String, List<String>> responseHeaders) {
        List<String> list = responseHeaders.get("Content-Type");
        return a((list == null || list.isEmpty()) ? null : list.get(0));
    }

    public static int c(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }
}
