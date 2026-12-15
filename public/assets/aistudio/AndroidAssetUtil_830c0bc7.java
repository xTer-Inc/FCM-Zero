package com.google.android.libraries.vision.visionkit.pipeline;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidAssetUtil {
    public static synchronized void a(Context context) {
        nativeInitializeAssetManager(context, context.getCacheDir().getAbsolutePath());
    }

    private static native boolean nativeInitializeAssetManager(Context context, String str);
}
