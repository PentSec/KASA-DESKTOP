package com.tplink.libtpffmpeg;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FFmpegMediaMetadataRetriever {
    public static Bitmap.Config IN_PREFERRED_CONFIG = null;
    public static final String METADATA_CHAPTER_COUNT = "chapter_count";
    public static final String METADATA_KEY_ALBUM = "album";
    public static final String METADATA_KEY_ALBUM_ARTIST = "album_artist";
    public static final String METADATA_KEY_ARTIST = "artist";
    public static final String METADATA_KEY_AUDIO_CODEC = "audio_codec";
    public static final String METADATA_KEY_CHAPTER_END_TIME = "chapter_end_time";
    public static final String METADATA_KEY_CHAPTER_START_TIME = "chapter_start_time";
    public static final String METADATA_KEY_COMMENT = "comment";
    public static final String METADATA_KEY_COMPOSER = "composer";
    public static final String METADATA_KEY_COPYRIGHT = "copyright";
    public static final String METADATA_KEY_CREATION_TIME = "creation_time";
    public static final String METADATA_KEY_DATE = "date";
    public static final String METADATA_KEY_DISC = "disc";
    public static final String METADATA_KEY_DURATION = "duration";
    public static final String METADATA_KEY_ENCODED_BY = "encoded_by";
    public static final String METADATA_KEY_ENCODER = "encoder";
    public static final String METADATA_KEY_FILENAME = "filename";
    public static final String METADATA_KEY_FILESIZE = "filesize";
    public static final String METADATA_KEY_FRAMERATE = "framerate";
    public static final String METADATA_KEY_GENRE = "genre";
    public static final String METADATA_KEY_ICY_METADATA = "icy_metadata";
    public static final String METADATA_KEY_LANGUAGE = "language";
    public static final String METADATA_KEY_PERFORMER = "performer";
    public static final String METADATA_KEY_PUBLISHER = "publisher";
    public static final String METADATA_KEY_SERVICE_NAME = "service_name";
    public static final String METADATA_KEY_SERVICE_PROVIDER = "service_provider";
    public static final String METADATA_KEY_TITLE = "title";
    public static final String METADATA_KEY_TRACK = "track";
    public static final String METADATA_KEY_VARIANT_BITRATE = "bitrate";
    public static final String METADATA_KEY_VIDEO_CODEC = "video_codec";
    public static final String METADATA_KEY_VIDEO_HEIGHT = "video_height";
    public static final String METADATA_KEY_VIDEO_ROTATION = "rotate";
    public static final String METADATA_KEY_VIDEO_WIDTH = "video_width";
    public static final int OPTION_CLOSEST = 3;
    public static final int OPTION_CLOSEST_SYNC = 2;
    public static final int OPTION_NEXT_SYNC = 1;
    public static final int OPTION_PREVIOUS_SYNC = 0;
    private static final String TAG = "FFmpegMediaMetadataRetriever";
    private long mNativeContext;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap<String, String> f69633a;

        public a() {
        }

        public boolean a(HashMap<String, String> metadata) {
            if (metadata == null) {
                return false;
            }
            this.f69633a = metadata;
            return true;
        }
    }

    static {
        System.loadLibrary("avutil");
        System.loadLibrary("swscale");
        System.loadLibrary("avcodec");
        System.loadLibrary("avformat");
        System.loadLibrary("ffmpeg-lib");
        native_init();
    }

    public FFmpegMediaMetadataRetriever() {
        native_setup();
    }

    private native byte[] _getFrameAtTime(long timeUs, int option);

    private native byte[] _getScaledFrameAtTime(long timeUs, int option, int width, int height);

    private native void _setDataSource(String uri, String[] keys, String[] values) throws IllegalArgumentException;

    private final native void native_finalize();

    private final native HashMap<String, String> native_getMetadata(boolean update_only, boolean apply_filter, HashMap<String, String> reply);

    private static native void native_init();

    private native void native_setup();

    public native String extractMetadata(String key);

    public native String extractMetadataFromChapter(String key, int chapter);

    protected void finalize() throws Throwable {
        try {
            native_finalize();
        } finally {
            super.finalize();
        }
    }

    public native byte[] getEmbeddedPicture();

    public Bitmap getFrameAtTime(long timeUs, int option) {
        if (option < 0 || option > 3) {
            throw new IllegalArgumentException("Unsupported option: " + option);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = false;
        byte[] bArr_getFrameAtTime = _getFrameAtTime(timeUs, option);
        if (bArr_getFrameAtTime != null) {
            return BitmapFactory.decodeByteArray(bArr_getFrameAtTime, 0, bArr_getFrameAtTime.length, options);
        }
        return null;
    }

    public a getMetadata() {
        a aVar = new a();
        HashMap<String, String> mapNative_getMetadata = native_getMetadata(false, false, null);
        if (mapNative_getMetadata != null && aVar.a(mapNative_getMetadata)) {
            return aVar;
        }
        return null;
    }

    public Bitmap getScaledFrameAtTime(long timeUs, int option, int width, int height) {
        if (option < 0 || option > 3) {
            throw new IllegalArgumentException("Unsupported option: " + option);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = false;
        byte[] bArr_getScaledFrameAtTime = _getScaledFrameAtTime(timeUs, option, width, height);
        if (bArr_getScaledFrameAtTime != null) {
            return BitmapFactory.decodeByteArray(bArr_getScaledFrameAtTime, 0, bArr_getScaledFrameAtTime.length, options);
        }
        return null;
    }

    public native void release();

    public native void setDataSource(FileDescriptor fd2, long offset, long length) throws IllegalArgumentException;

    public void setDataSource(String path) throws IllegalArgumentException {
        if (path == null) {
            throw new IllegalArgumentException("null path");
        }
        Uri uri = Uri.parse(path);
        String scheme = uri.getScheme();
        if ("file".equals(scheme)) {
            path = uri.getPath();
        } else if (scheme != null) {
            setDataSource(path, new HashMap());
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(path);
            try {
                setDataSource(fileInputStream.getFD(), 0L, 576460752303423487L);
                fileInputStream.close();
            } finally {
            }
        } catch (FileNotFoundException unused) {
            throw new IllegalArgumentException(path + " does not exist");
        } catch (IOException unused2) {
            throw new IllegalArgumentException("couldn't open " + path);
        }
    }

    public native void setSurface(Object surface);

    public Bitmap getFrameAtTime(long timeUs) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = false;
        byte[] bArr_getFrameAtTime = _getFrameAtTime(timeUs, 2);
        if (bArr_getFrameAtTime != null) {
            return BitmapFactory.decodeByteArray(bArr_getFrameAtTime, 0, bArr_getFrameAtTime.length, options);
        }
        return null;
    }

    public Bitmap getScaledFrameAtTime(long timeUs, int width, int height) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = false;
        byte[] bArr_getScaledFrameAtTime = _getScaledFrameAtTime(timeUs, 2, width, height);
        if (bArr_getScaledFrameAtTime != null) {
            return BitmapFactory.decodeByteArray(bArr_getScaledFrameAtTime, 0, bArr_getScaledFrameAtTime.length, options);
        }
        return null;
    }

    public Bitmap getFrameAtTime() {
        return getFrameAtTime(-1L, 2);
    }

    public void setDataSource(String uri, Map<String, String> headers) throws IllegalArgumentException {
        String[] strArr = new String[headers.size()];
        String[] strArr2 = new String[headers.size()];
        int i11 = 0;
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            strArr[i11] = entry.getKey();
            strArr2[i11] = entry.getValue();
            i11++;
        }
        _setDataSource(uri, strArr, strArr2);
    }

    public void setDataSource(FileDescriptor fd2) throws IllegalArgumentException {
        setDataSource(fd2, 0L, 576460752303423487L);
    }

    public void setDataSource(Context context, Uri uri) throws SecurityException, IllegalArgumentException {
        if (uri != null) {
            String scheme = uri.getScheme();
            if (scheme != null && !scheme.equals("file")) {
                AssetFileDescriptor assetFileDescriptor = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                            FileDescriptor fileDescriptor = assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor();
                            if (fileDescriptor.valid()) {
                                if (assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength() < 0) {
                                    setDataSource(fileDescriptor);
                                } else {
                                    setDataSource(fileDescriptor, assetFileDescriptorOpenAssetFileDescriptor.getStartOffset(), assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength());
                                }
                                try {
                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                    return;
                                } catch (IOException unused) {
                                    return;
                                }
                            }
                            throw new IllegalArgumentException();
                        }
                        throw new IllegalArgumentException();
                    } catch (FileNotFoundException unused2) {
                        throw new IllegalArgumentException();
                    }
                } catch (SecurityException unused3) {
                    if (0 != 0) {
                        try {
                            assetFileDescriptor.close();
                        } catch (IOException unused4) {
                        }
                    }
                    setDataSource(uri.toString());
                    return;
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            assetFileDescriptor.close();
                        } catch (IOException unused5) {
                        }
                    }
                    throw th2;
                }
            }
            setDataSource(uri.getPath());
            return;
        }
        throw new IllegalArgumentException();
    }
}
