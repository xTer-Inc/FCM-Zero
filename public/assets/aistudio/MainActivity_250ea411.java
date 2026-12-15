package com.hh1059.hhtool;

import android.R;
import android.accounts.Account;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.media.projection.MediaProjectionConfig;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.net.nsd.NsdManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Base64;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.hh1059.hhtool.MainActivity;
import defpackage.AA;
import defpackage.AbstractC0008Ai;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0061Gh;
import defpackage.AbstractC0068Hf;
import defpackage.AbstractC0087Jg;
import defpackage.AbstractC0105Lg;
import defpackage.AbstractC0122Nf;
import defpackage.AbstractC0131Of;
import defpackage.AbstractC0236a7;
import defpackage.AbstractC0239aA;
import defpackage.AbstractC0268au;
import defpackage.AbstractC0294ba;
import defpackage.AbstractC0314bu;
import defpackage.AbstractC0422eB;
import defpackage.AbstractC0604i9;
import defpackage.AbstractC0755lf;
import defpackage.AbstractC0771lv;
import defpackage.AbstractC0870o1;
import defpackage.AbstractC0895oh;
import defpackage.AbstractC1005qz;
import defpackage.AbstractC1104t6;
import defpackage.AbstractC1192v2;
import defpackage.AbstractC1210vb;
import defpackage.AbstractC1246wA;
import defpackage.AbstractC1285x3;
import defpackage.C0003Ad;
import defpackage.C0005Af;
import defpackage.C0006Ag;
import defpackage.C0009Ba;
import defpackage.C0018Ca;
import defpackage.C0025Ch;
import defpackage.C0026Ci;
import defpackage.C0027Da;
import defpackage.C0036Ea;
import defpackage.C0045Fa;
import defpackage.C0072Ia;
import defpackage.C0075Id;
import defpackage.C0081Ja;
import defpackage.C0090Ka;
import defpackage.C0093Kd;
import defpackage.C0102Ld;
import defpackage.C0114Mg;
import defpackage.C0141Pg;
import defpackage.C0150Qg;
import defpackage.C0162Sa;
import defpackage.C0180Ua;
import defpackage.C0188Va;
import defpackage.C0190Vc;
import defpackage.C0196Wa;
import defpackage.C0204Xa;
import defpackage.C0212Ya;
import defpackage.C0213Yb;
import defpackage.C0220Za;
import defpackage.C0237a8;
import defpackage.C0248aa;
import defpackage.C0249ab;
import defpackage.C0282b7;
import defpackage.C0300bg;
import defpackage.C0386db;
import defpackage.C0387dc;
import defpackage.C0432ec;
import defpackage.C0477fb;
import defpackage.C0523gb;
import defpackage.C0524gc;
import defpackage.C0549h0;
import defpackage.C0569hb;
import defpackage.C0620ih;
import defpackage.C0690k5;
import defpackage.C0705kb;
import defpackage.C0738l7;
import defpackage.C0784m7;
import defpackage.C0785m8;
import defpackage.C0828n5;
import defpackage.C0832n9;
import defpackage.C0843nb;
import defpackage.C0889ob;
import defpackage.C0916p1;
import defpackage.C0923p8;
import defpackage.C0935pb;
import defpackage.C0969q8;
import defpackage.C1014r8;
import defpackage.C1026rb;
import defpackage.C1059s7;
import defpackage.C1106t8;
import defpackage.C1256wb;
import defpackage.C1302xb;
import defpackage.C1399zg;
import defpackage.C7;
import defpackage.Cz;
import defpackage.DI;
import defpackage.DialogInterfaceOnClickListenerC0796ma;
import defpackage.DialogInterfaceOnClickListenerC1163ua;
import defpackage.DialogInterfaceOnClickListenerC1286x4;
import defpackage.E3;
import defpackage.EnumC0597i2;
import defpackage.EnumC0878o9;
import defpackage.Ez;
import defpackage.F2;
import defpackage.F6;
import defpackage.G4;
import defpackage.H2;
import defpackage.I2;
import defpackage.InterfaceC0527gf;
import defpackage.InterfaceC1150u6;
import defpackage.J2;
import defpackage.J6;
import defpackage.J7;
import defpackage.L7;
import defpackage.MA;
import defpackage.N7;
import defpackage.Ot;
import defpackage.P7;
import defpackage.Q7;
import defpackage.Qt;
import defpackage.Qv;
import defpackage.R1;
import defpackage.R5;
import defpackage.RunnableC0503g0;
import defpackage.RunnableC0614ia;
import defpackage.RunnableC0647j8;
import defpackage.RunnableC1006r0;
import defpackage.RunnableC1028rd;
import defpackage.Sv;
import defpackage.T4;
import defpackage.T5;
import defpackage.T6;
import defpackage.U1;
import defpackage.U7;
import defpackage.U9;
import defpackage.V6;
import defpackage.V8;
import defpackage.ViewOnClickListenerC0658ja;
import defpackage.ViewOnClickListenerC0842na;
import defpackage.ViewOnClickListenerC1025ra;
import defpackage.ViewOnClickListenerC1117ta;
import defpackage.ViewOnClickListenerC1240w4;
import defpackage.ViewOnClickListenerC1332y4;
import defpackage.ViewOnTouchListenerC0934pa;
import defpackage.W8;
import defpackage.Wt;
import defpackage.X1;
import defpackage.X5;
import defpackage.X6;
import defpackage.X7;
import defpackage.X8;
import defpackage.YA;
import defpackage.Z1;
import io.github.muntashirakon.adb.PairingConnectionCtx;
import io.github.muntashirakon.adb.android.AdbMdns;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.conscrypt.BuildConfig;
import rikka.shizuku.Shizuku;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends Activity {
    public static volatile MainActivity K0 = null;
    public static volatile String L0 = "";
    public static volatile boolean M0;
    public static volatile boolean N0;
    public static volatile boolean O0;
    public static volatile boolean P0;
    public static volatile boolean Q0;
    public EditText A;
    public View A0;
    public volatile String B;
    public View B0;
    public long C;
    public View C0;
    public String D;
    public final HashMap D0;
    public String E;
    public LinearLayout E0;
    public List F;
    public TextView F0;
    public final int G;
    public TextView G0;
    public final int H;
    public TextView H0;
    public final int I;
    public int I0;
    public X5 J;
    public long J0;
    public final LinkedHashMap K;
    public final HashMap L;
    public final List M;
    public final ArrayList N;
    public volatile InterfaceC1150u6 O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final HashMap V;
    public final Handler W;
    public boolean X;
    public final RunnableC1006r0 Y;
    public boolean Z;
    public int a0;
    public AlertDialog b0;
    public boolean c0;
    public volatile boolean d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final String l0;
    public TextView m;
    public boolean m0;
    public TextView n;
    public volatile boolean n0;
    public TextView o;
    public volatile boolean o0;
    public Button p;
    public int p0;
    public Button q;
    public volatile C0150Qg q0;
    public volatile boolean r;
    public volatile String r0;
    public TextView s;
    public final HashMap s0;
    public LinearLayout t;
    public LinearLayout t0;
    public volatile List u;
    public LinearLayout u0;
    public final C0300bg v;
    public LinearLayout v0;
    public C1026rb w;
    public final ArrayList w0;
    public LinearLayout x;
    public int x0;
    public AbstractC0604i9 y;
    public long y0;
    public EditText z;
    public View z0;
    public String a = "user";
    public final Set b = AbstractC0755lf.e("com.zing.zalo", "com.facebook.katana", "com.facebook.orca", "com.facebook.lite", "com.facebook.mlite", "com.instagram.android", "org.telegram.messenger", "com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.twitter.android", "com.whatsapp", "com.viber.voip", "com.discord", "com.snapchat.android", "com.pinterest", "com.linkedin.android", "com.reddit.frontpage", "org.thoughtcrime.securesms", "com.threads.android", "com.instagram.barcelona", "com.google.android.youtube", "com.line.android", "jp.naver.line.android");
    public final List c = I2.c("bank", "ngân hàng", "momo", "zalopay", "vnpay", "viettelpay", "mbmobile", "vcb", "vietcom", "vietin", "bidv", "techcom", "agri", "tpb", "sacom", "vpbank", "hdbank", "msb", "shb", "ocb", "acb", "napas", "vnid");
    public final Set d = AbstractC0755lf.e("com.miui.wmsvc", "com.unionpay.tsmservice.mi");
    public final Set e = AbstractC0755lf.e("android.permission.MANAGE_EXTERNAL_STORAGE", "android.permission.SYSTEM_ALERT_WINDOW", "android.permission.WRITE_SETTINGS", "android.permission.PACKAGE_USAGE_STATS", "android.permission.REQUEST_INSTALL_PACKAGES", "android.permission.QUERY_ALL_PACKAGES");
    public final int f = Color.parseColor("#FFF4F8");
    public final int g = Color.parseColor("#FFD9E8");
    public final int h = Color.parseColor("#D6457F");
    public final int i = Color.parseColor("#FFF1F6");
    public final int j = Color.parseColor("#3B2A35");
    public final int k = 60;
    public final LinkedHashSet l = new LinkedHashSet();

    public MainActivity() {
        C0690k5 c0690k5 = C0690k5.a;
        this.u = c0690k5;
        this.v = new C0300bg(new C0212Ya(this, 24));
        this.y = C0386db.j;
        this.B = BuildConfig.FLAVOR;
        this.D = BuildConfig.FLAVOR;
        this.E = BuildConfig.FLAVOR;
        this.F = c0690k5;
        this.G = 1;
        this.H = 2;
        this.I = 3;
        this.K = new LinkedHashMap();
        this.L = new HashMap();
        this.M = I2.c("MANAGE_EXTERNAL_STORAGE", "SYSTEM_ALERT_WINDOW", "WRITE_SETTINGS", "ACCESS_RESTRICTED_SETTINGS", "RUN_IN_BACKGROUND", "RUN_ANY_IN_BACKGROUND", "USE_FULL_SCREEN_INTENT", "SCHEDULE_EXACT_ALARM", "POST_NOTIFICATION", "REQUEST_INSTALL_PACKAGES", "GET_USAGE_STATS", "TURN_SCREEN_ON");
        W8 w8 = new W8(10000, 10100, 1);
        ArrayList arrayList = new ArrayList(J2.h(w8, 10));
        Iterator it = w8.iterator();
        while (((V8) it).c) {
            arrayList.add(String.valueOf(((V8) it).a()));
        }
        this.N = arrayList;
        this.P = Color.parseColor("#FF6B9D");
        this.Q = Color.parseColor("#E0457F");
        this.R = Color.parseColor("#8A6F7C");
        this.S = Color.parseColor("#FF9DBB");
        this.T = Color.parseColor("#FF9DBB");
        this.U = Color.parseColor("#FF6B9D");
        this.V = new HashMap();
        this.W = new Handler(Looper.getMainLooper());
        this.Y = new RunnableC1006r0(9, this);
        this.e0 = 4101;
        this.f0 = 4102;
        this.g0 = 4103;
        this.h0 = 4104;
        this.i0 = 4105;
        this.j0 = 4106;
        this.k0 = 4107;
        this.l0 = "com.google.android.gms";
        this.r0 = BuildConfig.FLAVOR;
        this.s0 = new HashMap();
        this.w0 = new ArrayList();
        this.D0 = new HashMap();
    }

    public static final void A(MainActivity mainActivity, F6 f6, String str, InterfaceC1150u6 interfaceC1150u6) {
        TextView textView = mainActivity.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Đang xử lý...\n");
        AbstractC1246wA.a(false, null, new G4(mainActivity, f6, str, interfaceC1150u6), 31);
    }

    public static final void A0(ArrayList arrayList, MainActivity mainActivity) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0190Vc c0190Vc = (C0190Vc) it.next();
            String str = (String) c0190Vc.a;
            Button button = (Button) c0190Vc.b;
            boolean zA = X8.a(str, mainActivity.a);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(mainActivity.U(18));
            gradientDrawable.setColor(zA ? Color.argb(30, 255, 107, 157) : Color.argb(170, 255, 255, 255));
            gradientDrawable.setStroke(mainActivity.U(1), zA ? Color.argb(90, 255, 107, 157) : Color.argb(90, 200, 120, 160));
            button.setBackground(gradientDrawable);
            button.setTextColor(zA ? mainActivity.Q : mainActivity.j);
            button.setTypeface(null, zA ? 1 : 0);
        }
    }

    public static AlertDialog.Builder A1(AlertDialog.Builder builder, InterfaceC1150u6 interfaceC1150u6) {
        AlertDialog.Builder onCancelListener = builder.setNegativeButton(interfaceC1150u6 != null ? "Quay lại" : "Đóng", new N7(interfaceC1150u6, 6)).setOnCancelListener(new U7(2, interfaceC1150u6));
        X8.d(onCancelListener, "setOnCancelListener(...)");
        return onCancelListener;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0231  */
    /* JADX WARN: Code duplicated, block: B:153:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0112  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0159 A[PHI: r5
      0x0159: PHI (r5v12 boolean) = (r5v4 boolean), (r5v13 boolean) binds: [B:43:0x011d, B:128:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x015c A[Catch: all -> 0x0195, TRY_ENTER, TryCatch #8 {all -> 0x0195, blocks: (B:33:0x0108, B:50:0x015c, B:59:0x016b, B:64:0x0178, B:67:0x0180, B:71:0x019a, B:73:0x01a2, B:76:0x01aa, B:54:0x0163, B:38:0x0114), top: B:147:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0161 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x016b A[Catch: all -> 0x0195, TryCatch #8 {all -> 0x0195, blocks: (B:33:0x0108, B:50:0x015c, B:59:0x016b, B:64:0x0178, B:67:0x0180, B:71:0x019a, B:73:0x01a2, B:76:0x01aa, B:54:0x0163, B:38:0x0114), top: B:147:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0172  */
    /* JADX WARN: Code duplicated, block: B:63:0x0176  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178 A[Catch: all -> 0x0195, TryCatch #8 {all -> 0x0195, blocks: (B:33:0x0108, B:50:0x015c, B:59:0x016b, B:64:0x0178, B:67:0x0180, B:71:0x019a, B:73:0x01a2, B:76:0x01aa, B:54:0x0163, B:38:0x0114), top: B:147:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:71:0x019a A[Catch: all -> 0x0195, TryCatch #8 {all -> 0x0195, blocks: (B:33:0x0108, B:50:0x015c, B:59:0x016b, B:64:0x0178, B:67:0x0180, B:71:0x019a, B:73:0x01a2, B:76:0x01aa, B:54:0x0163, B:38:0x0114), top: B:147:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2 A[Catch: all -> 0x0195, TryCatch #8 {all -> 0x0195, blocks: (B:33:0x0108, B:50:0x015c, B:59:0x016b, B:64:0x0178, B:67:0x0180, B:71:0x019a, B:73:0x01a2, B:76:0x01aa, B:54:0x0163, B:38:0x0114), top: B:147:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:76:0x01aa A[Catch: all -> 0x0195, TRY_LEAVE, TryCatch #8 {all -> 0x0195, blocks: (B:33:0x0108, B:50:0x015c, B:59:0x016b, B:64:0x0178, B:67:0x0180, B:71:0x019a, B:73:0x01a2, B:76:0x01aa, B:54:0x0163, B:38:0x0114), top: B:147:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b6 A[Catch: all -> 0x01de, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x01de, blocks: (B:78:0x01b6, B:41:0x0119), top: B:161:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ee  */
    public static final String B(F6 f6, MainActivity mainActivity) throws Throwable {
        File file;
        String strG;
        String str;
        String str2;
        C1399zg c1399zgA;
        String str3;
        String strM;
        String str4;
        String strC;
        String strA;
        String str5;
        mainActivity.getClass();
        if (P0) {
            throw new IllegalStateException("Đang nhập MTZ khác");
        }
        boolean z = true;
        P0 = true;
        PowerManager.WakeLock wakeLockI0 = mainActivity.i0("hh:vihoa");
        File file2 = new File(mainActivity.getCacheDir(), "vh.mtz");
        File file3 = null;
        mainActivity.q0 = null;
        mainActivity.r0 = BuildConfig.FLAVOR;
        boolean zH = false;
        try {
            InputStream inputStreamOpen = mainActivity.getAssets().open("HH.mtz");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    X8.b(inputStreamOpen);
                    AbstractC0314bu.a(inputStreamOpen, fileOutputStream, PairingConnectionCtx.PeerInfo.MAX_PEER_INFO_SIZE);
                    AbstractC0771lv.a(fileOutputStream, null);
                    AbstractC0771lv.a(inputStreamOpen, null);
                    String str6 = C0432ec.a;
                    Uri uriFromFile = Uri.fromFile(file2);
                    X8.d(uriFromFile, "fromFile(...)");
                    try {
                        C0190Vc c0190VcO = C0432ec.o(mainActivity, uriFromFile);
                        File file4 = (File) c0190VcO.a;
                        C0387dc c0387dc = (C0387dc) c0190VcO.b;
                        try {
                            String str7 = AbstractC0105Lg.a;
                            Context applicationContext = mainActivity.getApplicationContext();
                            X8.d(applicationContext, "getApplicationContext(...)");
                            AbstractC0105Lg.e(applicationContext, c0387dc.a);
                            C0432ec.l(file4, "HH", f6, mainActivity.getApplicationContext(), C0386db.o);
                            try {
                                C0141Pg c0141Pg = C0141Pg.a;
                                Context applicationContext2 = mainActivity.getApplicationContext();
                                X8.d(applicationContext2, "getApplicationContext(...)");
                                strG = C0141Pg.g(applicationContext2, (String) C0141Pg.c.get(0));
                            } catch (Throwable unused) {
                                strG = null;
                            }
                            mainActivity.X().edit().putBoolean("vh_lock", true).apply();
                            List list = BlockService.b;
                            DI.p(mainActivity, true);
                            DI.r(mainActivity);
                            int i = WatchdogJob.a;
                            YA.b(mainActivity);
                            mainActivity.s0("✅ Đã ghi theme (kèm .mra tool tự tính từ MTZ), đang áp ngầm trên màn hình ảo...");
                            String str8 = C0432ec.a;
                            String str9 = C0432ec.e;
                            String str10 = AbstractC0131Of.h(str9) ? null : str9;
                            if (Build.VERSION.SDK_INT >= 34) {
                                try {
                                    int i2 = C0006Ag.a;
                                    boolean zH2 = AbstractC0105Lg.h(mainActivity);
                                    C0889ob c0889ob = new C0889ob(mainActivity, 10);
                                    String str11 = str10;
                                    file = file4;
                                    zH = zH2;
                                    str = BuildConfig.FLAVOR;
                                    str2 = strG;
                                    try {
                                        c1399zgA = C0006Ag.a(mainActivity, str11, true, (24 & 8) != 0, false, (24 & 32) != 0 ? false : true, (24 & 64) != 0 ? true : zH, c0889ob);
                                    } catch (Throwable unused2) {
                                        c1399zgA = null;
                                    }
                                } catch (Throwable unused3) {
                                    file = file4;
                                    str = BuildConfig.FLAVOR;
                                    str2 = strG;
                                }
                            } else {
                                file = file4;
                                str = BuildConfig.FLAVOR;
                                str2 = strG;
                                c1399zgA = null;
                            }
                            if (c1399zgA == null) {
                                if (c1399zgA != null) {
                                    if (Build.VERSION.SDK_INT >= 34) {
                                        if (c1399zgA != null) {
                                            mainActivity.s0("⚠ Áp ngầm chưa được (" + AbstractC0059Gf.M(60, (String) c1399zgA.d) + "), áp ở màn hình thật...");
                                        }
                                        int i3 = C0006Ag.a;
                                        zH = AbstractC0105Lg.h(mainActivity);
                                        c1399zgA = C0006Ag.a(mainActivity, str10, false, (24 & 8) != 0, false, (24 & 32) != 0 ? false : true, (24 & 64) != 0 ? true : zH, new C0889ob(mainActivity, 11));
                                    } else {
                                        c1399zgA = null;
                                    }
                                    z = c1399zgA != null ? false : false;
                                    if (c1399zgA != null) {
                                        str3 = str;
                                    } else {
                                        str3 = str;
                                    }
                                    if (!z) {
                                        if (c1399zgA != null) {
                                            str5 = "UiAutomation không dùng được";
                                        } else {
                                            str5 = "UiAutomation không dùng được";
                                        }
                                        mainActivity.s0("⚠ " + str5 + " (nhánh này đã bỏ đường trợ năng)");
                                    }
                                    if (!z) {
                                        String str12 = AbstractC0087Jg.a;
                                        strC = AbstractC0087Jg.c(mainActivity);
                                        if (strC != null) {
                                            strA = AbstractC0087Jg.a(strC);
                                        } else {
                                            strA = null;
                                        }
                                        if (strA != null) {
                                        }
                                    }
                                    if (z) {
                                        zH = false;
                                        mainActivity.q0 = AbstractC1246wA.a(false, null, new C0916p1((Object) mainActivity, mainActivity.getApplicationContext(), (Object) str2, 6), 31);
                                        str4 = "✅ Đã tự áp các mục đã chọn (không kiểm DRM)";
                                        file2.delete();
                                    } else {
                                        zH = false;
                                        strM = AbstractC0059Gf.M(60, str3);
                                        if (AbstractC0131Of.h(strM)) {
                                            strM = "không có kết quả";
                                        }
                                        str4 = "✅ Đã ghi theme. Chưa tự bấm được áp dụng (" + ((Object) strM) + "), bạn bấm tay giúp mình";
                                        file2.delete();
                                    }
                                    T5.b(file);
                                    X0(wakeLockI0);
                                    P0 = zH;
                                    return str4;
                                }
                                if (Build.VERSION.SDK_INT >= 34) {
                                    if (c1399zgA != null) {
                                        mainActivity.s0("⚠ Áp ngầm chưa được (" + AbstractC0059Gf.M(60, (String) c1399zgA.d) + "), áp ở màn hình thật...");
                                    }
                                    int i4 = C0006Ag.a;
                                    zH = AbstractC0105Lg.h(mainActivity);
                                    c1399zgA = C0006Ag.a(mainActivity, str10, false, (24 & 8) != 0, false, (24 & 32) != 0 ? false : true, (24 & 64) != 0 ? true : zH, new C0889ob(mainActivity, 11));
                                } else {
                                    c1399zgA = null;
                                }
                                if (c1399zgA != null) {
                                }
                                if (c1399zgA != null) {
                                    str3 = str;
                                } else {
                                    str3 = str;
                                }
                                if (!z) {
                                    if (c1399zgA != null) {
                                        str5 = "UiAutomation không dùng được";
                                    } else {
                                        str5 = "UiAutomation không dùng được";
                                    }
                                    mainActivity.s0("⚠ " + str5 + " (nhánh này đã bỏ đường trợ năng)");
                                }
                                if (!z) {
                                    String str13 = AbstractC0087Jg.a;
                                    strC = AbstractC0087Jg.c(mainActivity);
                                    if (strC != null) {
                                        strA = AbstractC0087Jg.a(strC);
                                    } else {
                                        strA = null;
                                    }
                                    if (strA != null) {
                                    }
                                }
                                if (z) {
                                    zH = false;
                                    mainActivity.q0 = AbstractC1246wA.a(false, null, new C0916p1((Object) mainActivity, mainActivity.getApplicationContext(), (Object) str2, 6), 31);
                                    str4 = "✅ Đã tự áp các mục đã chọn (không kiểm DRM)";
                                    file2.delete();
                                } else {
                                    zH = false;
                                    strM = AbstractC0059Gf.M(60, str3);
                                    if (AbstractC0131Of.h(strM)) {
                                        strM = "không có kết quả";
                                    }
                                    str4 = "✅ Đã ghi theme. Chưa tự bấm được áp dụng (" + ((Object) strM) + "), bạn bấm tay giúp mình";
                                    file2.delete();
                                }
                                T5.b(file);
                                X0(wakeLockI0);
                                P0 = zH;
                                return str4;
                            }
                            try {
                                if (!c1399zgA.a) {
                                    if (c1399zgA != null || !c1399zgA.b) {
                                        try {
                                            if (Build.VERSION.SDK_INT >= 34) {
                                                if (c1399zgA != null) {
                                                    try {
                                                        mainActivity.s0("⚠ Áp ngầm chưa được (" + AbstractC0059Gf.M(60, (String) c1399zgA.d) + "), áp ở màn hình thật...");
                                                    } catch (Throwable unused4) {
                                                        c1399zgA = null;
                                                    }
                                                }
                                                int i5 = C0006Ag.a;
                                                zH = AbstractC0105Lg.h(mainActivity);
                                                c1399zgA = C0006Ag.a(mainActivity, str10, false, (24 & 8) != 0, false, (24 & 32) != 0 ? false : true, (24 & 64) != 0 ? true : zH, new C0889ob(mainActivity, 11));
                                            } else {
                                                c1399zgA = null;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            zH = false;
                                            file3 = file;
                                            file2.delete();
                                            if (file3 != null) {
                                                T5.b(file3);
                                            }
                                            X0(wakeLockI0);
                                            P0 = zH;
                                            throw th;
                                        }
                                    }
                                }
                                if ((c1399zgA != null || !c1399zgA.a) && (c1399zgA == null || !c1399zgA.b)) {
                                }
                                if (c1399zgA != null || (str3 = (String) c1399zgA.d) == null) {
                                    str3 = str;
                                }
                                if (!z) {
                                    if (c1399zgA != null || (str5 = (String) c1399zgA.d) == null) {
                                        str5 = "UiAutomation không dùng được";
                                    }
                                    mainActivity.s0("⚠ " + str5 + " (nhánh này đã bỏ đường trợ năng)");
                                }
                                if (!z) {
                                    String str14 = AbstractC0087Jg.a;
                                    strC = AbstractC0087Jg.c(mainActivity);
                                    if (strC != null) {
                                        strA = AbstractC0087Jg.a(strC);
                                    } else {
                                        strA = null;
                                    }
                                    if (strA != null) {
                                    }
                                }
                                try {
                                    if (z) {
                                        zH = false;
                                        mainActivity.q0 = AbstractC1246wA.a(false, null, new C0916p1((Object) mainActivity, mainActivity.getApplicationContext(), (Object) str2, 6), 31);
                                        str4 = "✅ Đã tự áp các mục đã chọn (không kiểm DRM)";
                                        file2.delete();
                                    } else {
                                        zH = false;
                                        strM = AbstractC0059Gf.M(60, str3);
                                        if (AbstractC0131Of.h(strM)) {
                                            strM = "không có kết quả";
                                        }
                                        str4 = "✅ Đã ghi theme. Chưa tự bấm được áp dụng (" + ((Object) strM) + "), bạn bấm tay giúp mình";
                                        file2.delete();
                                    }
                                    T5.b(file);
                                    X0(wakeLockI0);
                                    P0 = zH;
                                    return str4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    file3 = file;
                                    file2.delete();
                                    if (file3 != null) {
                                        T5.b(file3);
                                    }
                                    X0(wakeLockI0);
                                    P0 = zH;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                file3 = file;
                                zH = false;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            file = file4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        file3 = null;
                        file3 = file3;
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        try {
                            AbstractC0771lv.a(fileOutputStream, th6);
                            throw th7;
                        } catch (Throwable th8) {
                            th = th8;
                            Throwable th9 = th;
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                try {
                                    AbstractC0771lv.a(inputStreamOpen, th9);
                                    throw th10;
                                } catch (Throwable th11) {
                                    th = th11;
                                    file3 = file3;
                                    file2.delete();
                                    if (file3 != null) {
                                        T5.b(file3);
                                    }
                                    X0(wakeLockI0);
                                    P0 = zH;
                                    throw th;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th12) {
                th = th12;
            }
        } catch (Throwable th13) {
            th = th13;
        }
        file2.delete();
        if (file3 != null) {
            T5.b(file3);
        }
        X0(wakeLockI0);
        P0 = zH;
        throw th;
    }

    public static final void B0(ArrayList arrayList, C0093Kd c0093Kd, MainActivity mainActivity, View view, boolean z) {
        View view2 = (View) H2.n(c0093Kd.a, arrayList);
        if (view2 != null && view2.getWidth() > 0) {
            float width = ((view2.getWidth() - mainActivity.U(52)) / 2) + view2.getLeft();
            view.animate().cancel();
            if (z) {
                view.animate().translationX(width).setDuration(380L).setInterpolator(new OvershootInterpolator(1.4f)).start();
            } else {
                view.setTranslationX(width);
            }
        }
    }

    public static final String C(MainActivity mainActivity, String str, int i) {
        mainActivity.getClass();
        byte[] bytes = str.getBytes(AbstractC1192v2.a);
        X8.d(bytes, "getBytes(...)");
        return "timeout -k 1 " + i + " sh -c \"$(echo " + Base64.encodeToString(bytes, 2) + " | base64 -d)\"";
    }

    public static final ScrollView C0(MainActivity mainActivity, View... viewArr) {
        ScrollView scrollView = new ScrollView(mainActivity);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(scrollView.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(mainActivity.U(16), mainActivity.U(2), mainActivity.U(16), mainActivity.U(16));
        for (View view : viewArr) {
            linearLayout.addView(view);
        }
        scrollView.addView(linearLayout);
        return scrollView;
    }

    public static final LinearLayout D0(MainActivity mainActivity, String str, String str2) {
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(mainActivity.U(4), mainActivity.U(6), mainActivity.U(4), mainActivity.U(8));
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(str);
        textView.setTextSize(24.0f);
        textView.setTextColor(mainActivity.j);
        textView.setTypeface(null, 1);
        MA.e(textView, -2079361, -37987, -4883457);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setText(str2);
        textView2.setTextSize(13.0f);
        textView2.setTextColor(mainActivity.R);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    public static final void E(MainActivity mainActivity, C0009Ba c0009Ba, TextView textView) {
        boolean zContains = mainActivity.l.contains(c0009Ba.b);
        textView.setText(zContains ? "✓" : BuildConfig.FLAVOR);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (zContains) {
            gradientDrawable.setColor(mainActivity.P);
        } else {
            gradientDrawable.setColor(0);
            gradientDrawable.setStroke(mainActivity.U(2), Color.parseColor("#9A6A82"));
        }
        textView.setBackground(gradientDrawable);
    }

    public static String E0(Boolean bool) {
        if (X8.a(bool, Boolean.TRUE)) {
            return "BẬT";
        }
        if (X8.a(bool, Boolean.FALSE)) {
            return "tắt";
        }
        if (bool == null) {
            return "không hỗ trợ";
        }
        throw new E3();
    }

    public static final GradientDrawable J0(MainActivity mainActivity, float f, float f2, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setGradientCenter(f, f2);
        gradientDrawable.setGradientRadius(mainActivity.U(i));
        gradientDrawable.setColors(new int[]{i2, 16777215 & i2});
        return gradientDrawable;
    }

    public static final String N(String str) {
        return AbstractC0023Cf.x("'", AbstractC0131Of.k(str, "'", "'\\''"), "'");
    }

    public static final String O(MainActivity mainActivity, int i, int i2, String str) {
        String packageCodePath = mainActivity.getPackageCodePath();
        String packageName = mainActivity.getPackageName();
        StringBuilder sb = new StringBuilder("CLASSPATH='");
        sb.append(packageCodePath);
        sb.append("' timeout -k 1 ");
        sb.append(i2);
        sb.append(" app_process /system/bin --nice-name=hhtool_ui com.hh1059.hhtool.UiRunner --timeout ");
        sb.append(i);
        sb.append(" --settle 1200 --exclude-pkg ");
        sb.append(packageName);
        sb.append(" ");
        return AbstractC0023Cf.k(sb, str, " \"TAPPED::done,radio,find::§NR\" \"TAPPED::done::§NR\" \"TAPPED::done,find::§NR\" \"TAPPED::done::§AL\" 2>&1");
    }

    public static /* synthetic */ void O0(MainActivity mainActivity, View view, String str, String str2, String str3, int i) {
        mainActivity.N0(view, str, str2, str3, (i & 16) != 0, false);
    }

    public static /* synthetic */ Button R0(MainActivity mainActivity, String str, boolean z, InterfaceC1150u6 interfaceC1150u6) {
        return mainActivity.Q0(str, z, false, interfaceC1150u6);
    }

    public static final TextView S0(View view) {
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return null;
        }
        View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
        TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
        if (textView == null || !X8.a(textView.getText().toString(), "›")) {
            return null;
        }
        return textView;
    }

    public static void T0(MainActivity mainActivity, View view, float f, int i) {
        if ((i & 1) != 0) {
            f = 0.95f;
        }
        mainActivity.getClass();
        view.setOnTouchListener(new ViewOnTouchListenerC0934pa(f, 1.0f, mainActivity));
    }

    public static void X0(PowerManager.WakeLock wakeLock) {
        if (wakeLock != null) {
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static /* synthetic */ LinearLayout Z(MainActivity mainActivity) {
        return mainActivity.Y(28, -1, 190, 140);
    }

    public static final void a(MainActivity mainActivity, boolean z) {
        mainActivity.getClass();
        try {
            Object systemService = mainActivity.getSystemService("notification");
            X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            notificationManager.createNotificationChannel(new NotificationChannel("ot_done", "Tối ưu xong", 4));
            Intent launchIntentForPackage = mainActivity.getPackageManager().getLaunchIntentForPackage(mainActivity.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent(mainActivity, (Class<?>) MainActivity.class);
            }
            notificationManager.notify(9402, new Notification.Builder(mainActivity, "ot_done").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("Tối ưu xong").setContentText(z ? "Hãy khởi động lại máy để áp dụng ngôn ngữ vi-VN và các thay đổi." : "Máy đã ở vi-VN, không cần khởi động lại.").setContentIntent(PendingIntent.getActivity(mainActivity, 9402, launchIntentForPackage, 201326592)).setAutoCancel(true).build());
        } catch (Throwable unused) {
        }
        if (z) {
            MainActivity mainActivity2 = K0;
            if (mainActivity2 == null) {
                mainActivity2 = mainActivity;
            }
            mainActivity2.runOnUiThread(new RunnableC0503g0(11, mainActivity2, mainActivity));
        }
    }

    public static LinearLayout a0(MainActivity mainActivity, String str, String str2, String str3, boolean z, InterfaceC1150u6 interfaceC1150u6, int i) {
        int i2 = mainActivity.j;
        String str4 = (i & 16) != 0 ? BuildConfig.FLAVOR : str3;
        boolean z2 = (i & 32) != 0 ? false : z;
        mainActivity.getClass();
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight(mainActivity.U(62));
        linearLayout.setPadding(mainActivity.U(14), mainActivity.U(10), mainActivity.U(14), mainActivity.U(10));
        c0(mainActivity, linearLayout, -1, 12);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, mainActivity.U(5), 0, mainActivity.U(5));
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(str);
        textView.setTextSize(20.0f);
        textView.setGravity(17);
        mainActivity.b0(textView, 14, -1, 240, 200);
        textView.setLayoutParams(new LinearLayout.LayoutParams(mainActivity.U(42), mainActivity.U(42)));
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMargins(mainActivity.U(12), 0, mainActivity.U(8), 0);
        linearLayout2.setLayoutParams(layoutParams2);
        TextView textView2 = new TextView(linearLayout2.getContext());
        textView2.setText(str2);
        textView2.setTextSize(15.0f);
        textView2.setTextColor(i2);
        textView2.setTypeface(null, 1);
        linearLayout2.addView(textView2);
        int length = str4.length();
        int i3 = mainActivity.R;
        if (length > 0) {
            TextView textView3 = new TextView(linearLayout2.getContext());
            textView3.setText(str4);
            textView3.setTextSize(12.0f);
            textView3.setTextColor(i3);
            textView3.setPadding(0, mainActivity.U(2), 0, 0);
            linearLayout2.addView(textView3);
        }
        linearLayout.addView(linearLayout2);
        TextView textView4 = new TextView(linearLayout.getContext());
        textView4.setText("›");
        textView4.setTextSize(22.0f);
        textView4.setTextColor(i3);
        linearLayout.addView(textView4);
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new ViewOnClickListenerC1240w4(interfaceC1150u6, 4));
        if (z2) {
            AbstractC0239aA.a(linearLayout, 22, mainActivity.U, true);
        }
        linearLayout.setOnTouchListener(new ViewOnTouchListenerC0934pa(0.96f, 0.85f, mainActivity));
        return linearLayout;
    }

    public static final void b(MainActivity mainActivity, InterfaceC1150u6 interfaceC1150u6) {
        mainActivity.getClass();
        C0075Id c0075Id = new C0075Id();
        AlertDialog alertDialogShow = new AlertDialog.Builder(mainActivity).setTitle("Giữ cài đặt này?").setMessage("Tự hoàn tác sau 15 giây.").setPositiveButton("Giữ", new U9(1, c0075Id)).setNegativeButton("Hoàn tác", new DialogInterfaceOnClickListenerC1286x4(8, c0075Id, interfaceC1150u6)).setCancelable(false).show();
        X8.b(alertDialogShow);
        mainActivity.u1(alertDialogShow);
        new Handler(Looper.getMainLooper()).postDelayed(new T4(c0075Id, alertDialogShow, interfaceC1150u6, 5), 15000L);
    }

    public static final void c(MainActivity mainActivity) {
        TextView textView = mainActivity.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Đang kết nối ADB...\n");
        AbstractC1246wA.a(false, null, new X7(mainActivity, 12), 31);
    }

    public static /* synthetic */ void c0(MainActivity mainActivity, LinearLayout linearLayout, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        mainActivity.b0(linearLayout, 22, i, 190, 140);
    }

    public static final String d(F6 f6, MainActivity mainActivity) {
        if (mainActivity.X().getBoolean("cts_on", false)) {
            BarService barService = BarService.o;
            if (Wt.a(mainActivity)) {
                return "✅ (đã bật sẵn)";
            }
        }
        if (!Settings.canDrawOverlays(mainActivity)) {
            f6.c("appops set " + mainActivity.getPackageName() + " SYSTEM_ALERT_WINDOW allow >/dev/null 2>&1");
            if (!Settings.canDrawOverlays(mainActivity)) {
                return "❌ Thiếu quyền hiển thị trên ứng dụng khác";
            }
        }
        if (!T6.e(mainActivity)) {
            return "⚠ Chưa đủ điều kiện chạy (pin / tự khởi động / xung đột)";
        }
        mainActivity.X().edit().putBoolean("cts_on", true).apply();
        mainActivity.v1();
        mainActivity.runOnUiThread(new P7(mainActivity, 7));
        return "✅";
    }

    public static boolean d1() {
        try {
            return Shizuku.pingBinder();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final String e(MainActivity mainActivity, ArrayList arrayList, F6 f6, List list) throws InterruptedException {
        int i = 1;
        mainActivity.getClass();
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                I2.g();
                throw null;
            }
            mainActivity.s0("Đang sửa " + i3 + "/" + arrayList.size() + "...");
            String str = ((C0009Ba) obj).b;
            ArrayList arrayList2 = new ArrayList();
            try {
                String[] strArr = mainActivity.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if (!mainActivity.e.contains(str2)) {
                            arrayList2.add("pm grant " + str + " " + str2);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            boolean zC = AbstractC0268au.c(mainActivity);
            Collection collectionV = mainActivity.M;
            if (zC) {
                collectionV = H2.v(collectionV, mainActivity.N);
            }
            Iterator it = collectionV.iterator();
            while (it.hasNext()) {
                arrayList2.add(AbstractC0023Cf.j("appops set ", str, " ", (String) it.next(), " allow"));
            }
            arrayList2.add("dumpsys deviceidle whitelist +" + str);
            arrayList2.add("cmd deviceidle whitelist +" + str);
            arrayList2.add("am set-standby-bucket " + str + " active");
            arrayList2.add("cmd package set-stopped-state --user 0 " + str + " false");
            try {
                arrayList2.add("CLASSPATH=" + mainActivity.getPackageCodePath() + " app_process /system/bin com.hh1059.hhtool.ChannelFixer " + str + " " + mainActivity.getPackageManager().getApplicationInfo(str, 0).uid);
            } catch (Throwable unused2) {
            }
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            for (Object obj2 : arrayList2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    I2.g();
                    throw null;
                }
                sb.append("( ");
                sb.append((String) obj2);
                sb.append(" >/dev/null 2>&1 ) & ");
                if (i5 % 6 == 0) {
                    sb.append("wait; ");
                }
                i4 = i5;
            }
            sb.append("wait");
            String string = sb.toString();
            X8.d(string, "toString(...)");
            f6.c(string);
            i2 = i3;
        }
        ArrayList arrayList3 = new ArrayList(J2.h(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((C0009Ba) it2.next()).b);
        }
        ArrayList arrayListV = H2.v(arrayList3, list);
        String str3 = C0784m7.a;
        String string2 = AbstractC0059Gf.N((String) f6.c(mainActivity.u0(H2.u(H2.v(arrayListV, C0784m7.d), mainActivity.getPackageName())))).toString();
        String strL = mainActivity.L(H2.v(arrayList3, list), f6, new C0072Ia(mainActivity, i));
        Set<String> stringSet = mainActivity.X().getStringSet("fixed", C0828n5.a);
        X8.b(stringSet);
        Set<String> setE = H2.E(stringSet);
        setE.addAll(arrayList3);
        mainActivity.X().edit().putStringSet("fixed", setE).apply();
        if (!C0784m7.d(mainActivity)) {
            f6.c("pm grant " + mainActivity.getPackageName() + " android.permission.WRITE_SECURE_SETTINGS");
        }
        boolean zD = C0784m7.d(mainActivity);
        if (zD) {
            mainActivity.X().edit().putBoolean("guard_on", true).apply();
            C0784m7.f(mainActivity, false);
            mainActivity.runOnUiThread(new P7(mainActivity, 8));
        }
        int size = arrayList.size();
        String strY0 = y0(string2);
        String str4 = zD ? "🔒 Đã bật tự động fix\n\n" : "⚠ Chưa bật được tự động fix (thiếu quyền ghi cài đặt hệ thống). Bật Máy chủ shell hoặc Kết nối ADB rồi mở lại app.\n";
        StringBuilder sb2 = new StringBuilder("✅ Đã sửa ");
        sb2.append(size);
        sb2.append(" ứng dụng\n🛡 Bảo vệ: ");
        sb2.append(strY0);
        sb2.append("\n");
        return AbstractC0023Cf.k(sb2, str4, strL);
    }

    public static final C0190Vc f(MainActivity mainActivity, boolean z) {
        String string;
        int i;
        mainActivity.getClass();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        try {
            string = Settings.System.getString(mainActivity.getContentResolver(), C0784m7.a);
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null) {
            string = BuildConfig.FLAVOR;
        }
        List listF = AbstractC0059Gf.F(new String[]{","}, string);
        ArrayList arrayList2 = new ArrayList(J2.h(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            arrayList2.add(AbstractC0059Gf.N((String) it.next()).toString());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        String str = C0784m7.a;
        List listM = C0784m7.m(mainActivity);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listM) {
            if (!arrayList3.contains((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        int i2 = 0;
        arrayList.add(arrayList4.isEmpty() ? new C0027Da("millet", 0, AbstractC0023Cf.e("Millet ", arrayList3.size(), " gói")) : new C0027Da("millet", mainActivity.G, AbstractC0023Cf.d(arrayList4.size(), "Millet thiếu ")));
        ArrayList arrayList5 = new ArrayList();
        boolean z2 = false;
        for (String str2 : AbstractC1104t6.c) {
            ArrayList arrayListE = AbstractC1104t6.e(AbstractC1104t6.f(mainActivity, str2));
            if (!arrayListE.isEmpty()) {
                Set setA = AbstractC1104t6.a(mainActivity);
                List list = AbstractC1104t6.b;
                String str3 = C0784m7.a;
                List listK = H2.k(H2.v(list, H2.v(I2.c("com.google.android.gms", "com.zing.zalo", "com.miui.voiceassist", "com.google.android.projection.gearhead", mainActivity.getPackageName()), C0784m7.c)));
                ArrayList arrayList6 = new ArrayList();
                for (Object obj3 : listK) {
                    String str4 = (String) obj3;
                    if (!arrayListE.contains(str4) && !setA.contains(str4)) {
                        arrayList6.add(obj3);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(str2 + " thiếu " + H2.q(arrayList6, "/", null, null, R1.B, 30));
                }
                z2 = true;
            }
        }
        arrayList.add(z2 ? arrayList5.isEmpty() ? new C0027Da("freeze", 0, "Freeze") : new C0027Da("freeze", mainActivity.G, "Freeze") : new C0027Da("freeze", mainActivity.I, "Freeze"));
        if (z2 && (!arrayList5.isEmpty())) {
            sb.append("Freeze: ⚠ ");
            sb.append(H2.q(arrayList5, "; ", null, null, null, 62));
            sb.append('\n');
        }
        arrayList.add(new C0027Da("shell", z ? 0 : mainActivity.H, "Shell"));
        int i3 = GuardJob.a;
        try {
            Object systemService = mainActivity.getSystemService("jobscheduler");
            X8.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            i = ((JobScheduler) systemService).getPendingJob(7101) != null ? 0 : mainActivity.H;
        } catch (Throwable unused2) {
        }
        arrayList.add(new C0027Da("autofix", i, "Tự động fix"));
        String str5 = C0784m7.a;
        if (!C0784m7.i(mainActivity)) {
            sb.append("⚠ Chưa cấp full quyền cho HH Tool Pro: bấm \"Tối ưu 1 nhấn\" (Shizuku/ADB phải đang chạy)\n");
        }
        C0026Ci c0026Ci = C0026Ci.a;
        if (!C0026Ci.g(mainActivity)) {
            arrayList.add(new C0027Da("xa", mainActivity.I, "Tiểu Ái→Gemini"));
        } else if (C0026Ci.f(mainActivity)) {
            boolean z3 = XaLogService.a;
            if (XaLogService.a) {
                arrayList.add(new C0027Da("xa", 0, "Tiểu Ái→Gemini"));
            } else {
                arrayList.add(new C0027Da("xa", mainActivity.G, "Tiểu Ái→Gemini"));
                sb.append("Tiểu Ái → Gemini: ⚠ chưa chạy (mở lại app hoặc bấm \"Tối ưu 1 nhấn\")\n");
            }
        } else {
            arrayList.add(new C0027Da("xa", mainActivity.G, "Tiểu Ái→Gemini"));
            sb.append("Tiểu Ái → Gemini: ⚠ chưa cấp quyền đọc log, bấm \"Tối ưu 1 nhấn\"\n");
        }
        if (mainActivity.G0()) {
            ArrayList arrayListL = C0784m7.l(mainActivity);
            if (arrayListL.isEmpty()) {
                sb.append("Ghi đè: chưa có lần nào");
            } else {
                if (!arrayListL.isEmpty()) {
                    Iterator it2 = arrayListL.iterator();
                    while (it2.hasNext()) {
                        if (((Number) ((C0190Vc) it2.next()).a).longValue() > System.currentTimeMillis() - 86400000 && (i2 = i2 + 1) < 0) {
                            I2.f();
                            throw null;
                        }
                    }
                }
                sb.append("Ghi đè gần nhất: " + new SimpleDateFormat("HH:mm dd/MM", Locale.US).format(new Date(((Number) ((C0190Vc) H2.r(arrayListL)).a).longValue())) + " (" + i2 + " lần/24h)");
            }
        }
        String string2 = sb.toString();
        X8.d(string2, "toString(...)");
        return new C0190Vc(arrayList, string2);
    }

    public static String f1(String str) {
        Object next;
        String str2;
        List listX = AbstractC0059Gf.x(str);
        ArrayList arrayList = new ArrayList(J2.h(listX, 10));
        Iterator it = listX.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC0059Gf.N((String) it.next()).toString());
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            str2 = (String) next;
            if (AbstractC0059Gf.m(str2, "Exception", true) || AbstractC0059Gf.m(str2, "lỗi", true)) {
                break;
            }
        } while (!AbstractC0059Gf.m(str2, "error", true));
        String str3 = (String) next;
        if (str3 == null) {
            return BuildConfig.FLAVOR;
        }
        Pattern patternCompile = Pattern.compile("Exception occurred while executing '[^']*':\\s*");
        X8.d(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str3).replaceAll(BuildConfig.FLAVOR);
        X8.d(strReplaceAll, "replaceAll(...)");
        return AbstractC0059Gf.M(80, AbstractC0131Of.k(strReplaceAll, "java.lang.", BuildConfig.FLAVOR));
    }

    public static final C0190Vc g(F6 f6, MainActivity mainActivity) {
        mainActivity.getClass();
        if (!Ot.b(mainActivity)) {
            try {
                C7 c7 = C7.a;
                C7.c(mainActivity, f6);
            } catch (Throwable unused) {
            }
        }
        boolean zB = Ot.b(mainActivity);
        C0828n5 c0828n5 = C0828n5.a;
        if (!zB) {
            return new C0190Vc("❌ Chưa cấp được ".concat(!Ot.c(mainActivity) ? "quyền xem app đang mở" : "quyền ghi Settings"), c0828n5);
        }
        LinkedHashSet linkedHashSetC = AbstractC0755lf.c(Ot.a(mainActivity), mainActivity.K());
        mainActivity.getSharedPreferences("granter", 0).edit().putStringSet("apphide_apps", linkedHashSetC).apply();
        if (linkedHashSetC.isEmpty()) {
            return new C0190Vc("⚠ Không thấy app ngân hàng / VNeID nào; chọn tay ở Tối ưu hệ thống > Ẩn theo app", c0828n5);
        }
        Ot.k(mainActivity);
        int i = AppHideWatchService.j;
        Qt.a(mainActivity);
        return new C0190Vc(AbstractC0023Cf.e("✅ BẬT (", linkedHashSetC.size(), " app)"), linkedHashSetC);
    }

    public static final void g0(C0102Ld c0102Ld, StringBuilder sb, C0093Kd c0093Kd, StringBuilder sb2, MainActivity mainActivity) {
        String str = (String) c0102Ld.b;
        if (str == null) {
            return;
        }
        String string = sb.toString();
        X8.d(string, "toString(...)");
        String string2 = AbstractC0059Gf.N(string).toString();
        if (string2.length() == 0 || AbstractC0131Of.l(string2, "Added")) {
            c0093Kd.a++;
        } else if (!AbstractC0131Of.l(str, "appops set")) {
            String strJ = AbstractC0059Gf.J(str, ' ');
            mainActivity.getClass();
            String strF1 = f1(string2);
            if (strF1.length() == 0) {
                List listX = AbstractC0059Gf.x(string2);
                if (listX.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                strF1 = AbstractC0059Gf.M(60, (String) listX.get(0));
            }
            sb2.append("• " + strJ + ": " + ((Object) strF1) + "\n");
        }
        sb.setLength(0);
    }

    public static final void h(MainActivity mainActivity, String str, String str2, boolean z, F6 f6) {
        mainActivity.getClass();
        EditText editText = new EditText(mainActivity);
        editText.setText(str2);
        editText.setSingleLine();
        editText.setTextColor(mainActivity.j);
        if (z) {
            editText.setInputType(2);
        }
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setPadding(mainActivity.U(20), mainActivity.U(8), mainActivity.U(20), mainActivity.U(8));
        linearLayout.addView(editText);
        AlertDialog alertDialogShow = new AlertDialog.Builder(mainActivity).setTitle(str).setView(linearLayout).setPositiveButton("Áp dụng", new DialogInterfaceOnClickListenerC1286x4(7, f6, editText)).setNegativeButton("Hủy", (DialogInterface.OnClickListener) null).show();
        X8.b(alertDialogShow);
        mainActivity.u1(alertDialogShow);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00b8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static final void i(LinearLayout linearLayout, MainActivity mainActivity, String str) {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        linearLayout.removeAllViews();
        List list = mainActivity.u;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C0009Ba c0009Ba = (C0009Ba) obj;
            String str2 = mainActivity.a;
            int iHashCode = str2.hashCode();
            if (iHashCode != -897050771) {
                if (iHashCode == 3016252) {
                    if (str2.equals("bank")) {
                        if (!mainActivity.d.contains(c0009Ba.b)) {
                            List list2 = mainActivity.c;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        if (AbstractC0059Gf.m(x0(c0009Ba.b), str3, false) || AbstractC0059Gf.m(x0(c0009Ba.a), str3, false)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!AbstractC0059Gf.m(c0009Ba.a, str, true)) {
                    }
                    arrayList.add(obj);
                } else if (iHashCode != 3599307 || !str2.equals("user") || !c0009Ba.c) {
                    if (!AbstractC0059Gf.m(c0009Ba.a, str, true) || AbstractC0059Gf.m(c0009Ba.b, str, true)) {
                        arrayList.add(obj);
                    }
                }
            } else if (!str2.equals("social") || c0009Ba.d == 4 || mainActivity.b.contains(c0009Ba.b)) {
                if (!AbstractC0059Gf.m(c0009Ba.a, str, true)) {
                }
                arrayList.add(obj);
            }
        }
        for (C0009Ba c0009Ba2 : H2.z(arrayList, mainActivity.k)) {
            TextView textView = new TextView(mainActivity);
            textView.setTextSize(13.0f);
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setTypeface(null, 1);
            textView.setLayoutParams(new LinearLayout.LayoutParams(mainActivity.U(24), mainActivity.U(24)));
            E(mainActivity, c0009Ba2, textView);
            LinearLayout linearLayout2 = new LinearLayout(mainActivity);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setMinimumHeight(mainActivity.U(60));
            linearLayout2.setPadding(mainActivity.U(12), mainActivity.U(8), mainActivity.U(14), mainActivity.U(8));
            Drawable drawable = null;
            mainActivity.b0(linearLayout2, 20, -1, 230, 175);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, mainActivity.U(4), 0, mainActivity.U(4));
            linearLayout2.setLayoutParams(layoutParams);
            ImageView imageView = new ImageView(linearLayout2.getContext());
            imageView.setLayoutParams(new LinearLayout.LayoutParams(mainActivity.U(42), mainActivity.U(42)));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            HashMap map = mainActivity.V;
            String str4 = c0009Ba2.b;
            Drawable drawable2 = (Drawable) map.get(str4);
            if (drawable2 == null) {
                try {
                    Drawable applicationIcon = mainActivity.getPackageManager().getApplicationIcon(str4);
                    X8.b(applicationIcon);
                    map.put(str4, applicationIcon);
                    drawable = applicationIcon;
                } catch (Throwable unused) {
                }
                drawable2 = drawable;
            }
            if (drawable2 != null && (constantState = drawable2.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable(mainActivity.getResources())) != null) {
                drawable2 = drawableNewDrawable;
            }
            if (drawable2 != null) {
                imageView.setImageDrawable(drawable2);
            }
            linearLayout2.addView(imageView);
            LinearLayout linearLayout3 = new LinearLayout(linearLayout2.getContext());
            linearLayout3.setOrientation(1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams2.setMargins(mainActivity.U(12), 0, mainActivity.U(8), 0);
            linearLayout3.setLayoutParams(layoutParams2);
            TextView textView2 = new TextView(linearLayout3.getContext());
            textView2.setText(c0009Ba2.a);
            textView2.setTextSize(15.0f);
            textView2.setTextColor(mainActivity.j);
            textView2.setMaxLines(1);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            linearLayout3.addView(textView2);
            TextView textView3 = new TextView(linearLayout3.getContext());
            textView3.setText(str4);
            textView3.setTextSize(12.0f);
            textView3.setTextColor(mainActivity.R);
            textView3.setMaxLines(1);
            textView3.setEllipsize(truncateAt);
            linearLayout3.addView(textView3);
            linearLayout2.addView(linearLayout3);
            linearLayout2.addView(textView);
            linearLayout2.setClickable(true);
            T0(mainActivity, linearLayout2, 0.97f, 2);
            linearLayout2.setOnClickListener(new ViewOnClickListenerC1117ta(mainActivity, c0009Ba2, textView));
            linearLayout.addView(linearLayout2);
        }
        String strE = arrayList.isEmpty() ? "Không có ứng dụng phù hợp" : arrayList.size() > mainActivity.k ? AbstractC0023Cf.e("Còn ", arrayList.size() - mainActivity.k, " ứng dụng khác, gõ tên ở ô tìm để lọc") : BuildConfig.FLAVOR;
        if (strE.length() > 0) {
            TextView textView4 = new TextView(mainActivity);
            textView4.setText(strE);
            textView4.setTextSize(12.0f);
            textView4.setTextColor(mainActivity.R);
            textView4.setPadding(mainActivity.U(6), mainActivity.U(8), mainActivity.U(6), mainActivity.U(4));
            linearLayout.addView(textView4);
        }
    }

    public static final void j(MainActivity mainActivity, boolean z) {
        TextView textView = mainActivity.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Đang xử lý...\n");
        AbstractC1246wA.a(false, null, new C1106t8(mainActivity, z, 5), 31);
    }

    public static final void k(F6 f6, MainActivity mainActivity) {
        TextView textView = mainActivity.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Đang xử lý...\n");
        AbstractC1246wA.a(false, null, new Q7(mainActivity, f6, 2), 31);
    }

    public static final void k1(EditText editText, LinearLayout linearLayout, MainActivity mainActivity) {
        linearLayout.removeAllViews();
        Set setB = AbstractC1104t6.b(mainActivity);
        Set setA = AbstractC1104t6.a(mainActivity);
        TextView textView = new TextView(mainActivity);
        textView.setText("Luôn có: " + H2.q(AbstractC1104t6.b, ", ", null, null, null, 62) + " (không loại trừ được)");
        textView.setTextSize(13.0f);
        textView.setTextColor(mainActivity.j);
        linearLayout.addView(textView);
        l1(linearLayout, mainActivity, "Gói thêm tay (luôn nối vào), chạm để bỏ", setB, new C0705kb(mainActivity, setB, setA, linearLayout, editText, 0));
        l1(linearLayout, mainActivity, "Loại trừ (luôn gỡ, không nối lại), chạm để bỏ", setA, new C0705kb(mainActivity, setB, setA, linearLayout, editText, 1));
        linearLayout.addView(m1(mainActivity, "Thêm gói"));
        ViewParent parent = editText.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(editText);
        }
        linearLayout.addView(editText);
    }

    public static final boolean l(F6 f6, MainActivity mainActivity) {
        EnumC0597i2 enumC0597i2;
        mainActivity.getClass();
        EnumC0597i2 enumC0597i2A = AbstractC0268au.a(mainActivity);
        List listC = I2.c("com.google.android.googlequicksearchbox", "com.google.android.apps.bard", "com.google.android.gms", mainActivity.getPackageName());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            try {
                mainActivity.getPackageManager().getPackageInfo((String) obj, 0);
                arrayList.add(obj);
            } catch (Exception unused) {
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            enumC0597i2 = EnumC0597i2.XIAOMI;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            if (enumC0597i2A == enumC0597i2) {
                for (String str2 : I2.c("10021", "10008")) {
                    String string = AbstractC0059Gf.N((String) f6.c(AbstractC0023Cf.j("appops set ", str, " ", str2, " allow"))).toString();
                    if (string.length() == 0) {
                        string = "ok";
                    }
                    sb.append(str + "  op " + str2 + " → " + ((Object) string) + "\n");
                }
            }
            Iterator it2 = I2.c("RUN_IN_BACKGROUND", "RUN_ANY_IN_BACKGROUND").iterator();
            while (it2.hasNext()) {
                f6.c(AbstractC0023Cf.j("appops set ", str, " ", (String) it2.next(), " allow"));
            }
            f6.c("dumpsys deviceidle whitelist +" + str);
            f6.c("am set-standby-bucket " + str + " active");
            sb.append(str + "  pin: không hạn chế\n");
        }
        f6.c("appops set " + mainActivity.getPackageName() + " SYSTEM_ALERT_WINDOW allow");
        if (enumC0597i2A != enumC0597i2) {
            sb.append("\n" + enumC0597i2A.a + ": lệnh shell chỉ chỉnh được phần Android chuẩn. Trình quản lý nền riêng của hãng cần bật tay:\n" + enumC0597i2A.b + "\n");
        }
        X8.d(sb.toString(), "toString(...)");
        AbstractC0059Gf.N((String) f6.c("settings get secure assistant")).toString();
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0059Gf.N((String) f6.c("cmd role add-role-holder --user 0 android.app.role.ASSISTANT com.google.android.googlequicksearchbox 0")).toString().getClass();
        }
        String string2 = AbstractC0059Gf.N((String) f6.c("settings put secure assistant com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService")).toString();
        String string3 = AbstractC0059Gf.N((String) f6.c("settings put secure voice_interaction_service com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService")).toString();
        string2.getClass();
        string3.getClass();
        boolean z = AbstractC0131Of.l(AbstractC0059Gf.N((String) f6.c("settings get secure assistant")).toString(), "com.google.android.googlequicksearchbox") && AbstractC0131Of.l(AbstractC0059Gf.N((String) f6.c("settings get secure voice_interaction_service")).toString(), "com.google.android.googlequicksearchbox");
        if (z) {
            Context applicationContext = mainActivity.getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            applicationContext.getSharedPreferences("granter", 0).edit().putBoolean("ast_on", true).apply();
            int i = WatchdogJob.a;
            Context applicationContext2 = mainActivity.getApplicationContext();
            X8.d(applicationContext2, "getApplicationContext(...)");
            YA.b(applicationContext2);
        }
        return z;
    }

    public static final void l1(LinearLayout linearLayout, MainActivity mainActivity, String str, Set set, F6 f6) {
        linearLayout.addView(m1(mainActivity, str));
        boolean zIsEmpty = set.isEmpty();
        int i = mainActivity.j;
        if (zIsEmpty) {
            TextView textView = new TextView(mainActivity);
            textView.setText("(trống)");
            textView.setTextColor(i);
            linearLayout.addView(textView);
        }
        for (String str2 : H2.x(set)) {
            TextView textView2 = new TextView(mainActivity);
            textView2.setText("✕  " + str2);
            textView2.setTextSize(14.0f);
            textView2.setTextColor(i);
            textView2.setPadding(0, mainActivity.U(8), 0, mainActivity.U(8));
            textView2.setOnClickListener(new ViewOnClickListenerC1025ra(1, f6, str2));
            linearLayout.addView(textView2);
        }
    }

    public static final String m(F6 f6, MainActivity mainActivity) {
        mainActivity.getClass();
        f6.c("settings put system system_locales vi-VN");
        String string = AbstractC0059Gf.N((String) f6.c("settings get system system_locales")).toString();
        return AbstractC0131Of.l(string, "vi-VN") ? "✅ ".concat(string) : AbstractC0023Cf.x("❌ Không đặt được (đang là: ", string, ")");
    }

    public static final TextView m1(MainActivity mainActivity, String str) {
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setTextColor(mainActivity.h);
        textView.setTypeface(null, 1);
        textView.setPadding(0, mainActivity.U(14), 0, mainActivity.U(4));
        return textView;
    }

    public static final void n(MainActivity mainActivity) {
        mainActivity.getClass();
        List listC = I2.c(new C0190Vc("android.app.role.BROWSER", "Trình duyệt"), new C0190Vc("android.app.role.DIALER", "Điện thoại (gọi)"), new C0190Vc("android.app.role.SMS", "Tin nhắn"), new C0190Vc("android.app.role.HOME", "Màn hình chính"));
        ArrayList arrayList = new ArrayList(J2.h(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((C0190Vc) it.next()).b);
        }
        mainActivity.t0("App mặc định", BuildConfig.FLAVOR, arrayList, new C0249ab(mainActivity, 10), new C0923p8(listC, mainActivity, 2));
    }

    public static final void o(EditText editText, MainActivity mainActivity, LinearLayout linearLayout, boolean z) {
        String string = AbstractC0059Gf.N(editText.getText().toString()).toString();
        String str = AbstractC1104t6.a;
        X8.e(string, "pkg");
        if (!AbstractC1104t6.d.d(string)) {
            mainActivity.w1("Tên gói không hợp lệ");
            return;
        }
        Set setB = AbstractC1104t6.b(mainActivity);
        Set setA = AbstractC1104t6.a(mainActivity);
        if (!z) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1210vb.a(setB.size() + 1));
            linkedHashSet.addAll(setB);
            linkedHashSet.add(string);
            AbstractC1104t6.g(mainActivity, linkedHashSet, AbstractC0755lf.a(setA, string));
        } else {
            if (AbstractC1104t6.b.contains(string)) {
                mainActivity.w1("GMS và Zalo bắt buộc giữ");
                return;
            }
            LinkedHashSet linkedHashSetA = AbstractC0755lf.a(setB, string);
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(AbstractC1210vb.a(setA.size() + 1));
            linkedHashSet2.addAll(setA);
            linkedHashSet2.add(string);
            AbstractC1104t6.g(mainActivity, linkedHashSetA, linkedHashSet2);
        }
        editText.setText(BuildConfig.FLAVOR);
        k1(editText, linearLayout, mainActivity);
    }

    public static final void p(MainActivity mainActivity) {
        mainActivity.t0("Giữ kết nối & chế độ", BuildConfig.FLAVOR, I2.c("Giữ kết nối (tự bật máy chủ, tắt bộ diệt tiến trình phụ)", "Chế độ kết nối: ".concat(v0(mainActivity.J()))), null, new C0969q8(mainActivity, 26));
    }

    public static String p0(long j, InterfaceC1150u6 interfaceC1150u6) throws InterruptedException {
        C0102Ld c0102Ld = new C0102Ld(false);
        c0102Ld.b = BuildConfig.FLAVOR;
        C0150Qg c0150QgA = AbstractC1246wA.a(false, null, new Z1(8, c0102Ld, interfaceC1150u6), 31);
        c0150QgA.join(j);
        return c0150QgA.isAlive() ? BuildConfig.FLAVOR : (String) c0102Ld.b;
    }

    public static final void q(MainActivity mainActivity) {
        mainActivity.getClass();
        Boolean boolValueOf = null;
        String strE0 = Ez.f(mainActivity) ? E0(Boolean.valueOf(Ez.b(mainActivity))) : E0(null);
        try {
            if (Settings.Secure.getInt(mainActivity.getContentResolver(), "navigation_mode", 0) == 2) {
                boolValueOf = Boolean.valueOf(mainActivity.getSharedPreferences("granter", 0).getBoolean("nb_on", false));
            }
        } catch (Throwable unused) {
        }
        String strE1 = E0(boolValueOf);
        int iD = ChannelHider.d(mainActivity);
        List list = ChannelHider.a;
        mainActivity.t0("Tuỳ chỉnh nhanh", "Trạng thái hiện ngay cuối mỗi mục.", I2.c("Khoá FPS cao nhất: ".concat(strE0), "Ẩn thanh điều hướng: ".concat(strE1), AbstractC0023Cf.x("Ẩn thông báo dịch vụ nền: đang ẩn ", iD + "/" + list.size(), ChannelHider.d(mainActivity) < list.size() ? " (bấm để ẩn nốt)" : BuildConfig.FLAVOR)), null, new C0969q8(mainActivity, 28));
    }

    public static final void r(MainActivity mainActivity) {
        mainActivity.getClass();
        List list = BlockService.b;
        String strConcat = "Chống reset theme: ".concat(E0(Boolean.valueOf(DI.h(mainActivity))));
        C0141Pg c0141Pg = C0141Pg.a;
        mainActivity.t0("Chống reset & theo dõi theme", BuildConfig.FLAVOR, I2.c(strConcat, "Theo dõi theme tiếng Việt: ".concat(E0(Boolean.valueOf(C0141Pg.i(mainActivity))))), null, new C0969q8(mainActivity, 29));
    }

    public static final void s(MainActivity mainActivity, C0843nb c0843nb) {
        mainActivity.getClass();
        C0141Pg c0141Pg = C0141Pg.a;
        boolean zI = C0141Pg.i(mainActivity);
        boolean zB = AbstractC0105Lg.b(mainActivity);
        String str = zI ? "Tắt theo dõi" : "Bật theo dõi";
        String strConcat = "Tự áp lại theme khi bị reset: ".concat(zB ? "BẬT" : "tắt");
        C0114Mg c0114Mg = C0114Mg.a;
        mainActivity.t0("Theo dõi theme: ".concat(zI ? "đang bật" : "đang tắt"), BuildConfig.FLAVOR, I2.c("Kiểm tra ngay", str, strConcat, "Mở HH.mtz bằng app Chủ đề (thử)", "Tình trạng tự áp lại", "Lịch sử áp lại", C0114Mg.l(mainActivity) > 0 ? "Bỏ tạm dừng tự áp lại" : "Tạm dừng tự áp lại...", "Xoá chặn và áp ngay", AbstractC0023Cf.w("Tên theme cần áp lại: ", AbstractC0105Lg.g(mainActivity)), "Thử áp ngầm trên màn hình ảo (chẩn đoán)"), c0843nb, new C0935pb(mainActivity, zI, zB, c0843nb));
    }

    public static final void t(MainActivity mainActivity) {
        mainActivity.getClass();
        mainActivity.t0("Tối ưu hệ thống", BuildConfig.FLAVOR, I2.c("Gỡ hẳn app rác", "Khôi phục app đã gỡ", "App mặc định", "DPI / độ phân giải", "Tốc độ hoạt ảnh", "Xác minh cài app qua ADB", "Tự thu hồi quyền khi lâu không dùng", "Mạng (DNS, kiểm tra mạng, giờ)", "Cửa sổ nổi / đa cửa sổ tự do", "Âm lượng tuyệt đối Bluetooth"), null, new C0889ob(mainActivity, 5));
    }

    public static final void u(MainActivity mainActivity) {
        String str;
        mainActivity.getClass();
        C0026Ci c0026Ci = C0026Ci.a;
        boolean zG = C0026Ci.g(mainActivity);
        boolean zF = C0026Ci.f(mainActivity);
        if (!zG) {
            str = "Đang tắt.";
        } else if (zF) {
            boolean z = XaLogService.a;
            str = XaLogService.a ? "Đang hoạt động." : "Đã bật, đang khởi động…";
        } else {
            str = "Cần cấp quyền một lần để hoạt động.";
        }
        mainActivity.t0("Tiểu Ái → Gemini", "Khi gọi Tiểu Ái, Gemini giọng nói sẽ mở thay thế.\n".concat(str), H2.v(I2.c(zG ? "Tắt chuyển hướng" : "Bật chuyển hướng", zF ? "Quyền: đã cấp" : "Cấp quyền (một lần)", "Đóng Tiểu Ái bằng phím Back qua shell (không cần trợ năng): ".concat(mainActivity.getSharedPreferences("granter", 0).getBoolean("xa_a11y", false) ? "BẬT" : "tắt"), "Tự bấm nút Live khi mở Gemini bằng UiAutomation (tìm giọng nói / thanh Gemini): ".concat(mainActivity.getSharedPreferences("granter", 0).getBoolean("xa_auto_live", true) ? "BẬT" : "tắt"), "Mở Gemini trước, rồi mới đóng Tiểu Ái bằng Back (nhanh hơn; cần bật phím Back ở trên): ".concat(C0026Ci.i(mainActivity) ? "BẬT" : "tắt")), mainActivity.G0() ? I2.b("Nâng cao") : C0690k5.a), null, new C1014r8(zG, mainActivity, 5));
    }

    public static final void v(MainActivity mainActivity) {
        mainActivity.getClass();
        boolean z = PairScreenService.j;
        if (PairScreenService.j) {
            mainActivity.w1("Đang đọc mã rồi. Mở hộp thoại ghép nối trong Cài đặt.");
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && mainActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            mainActivity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 2);
            mainActivity.w1("Hãy cho phép thông báo rồi bấm lại");
            return;
        }
        try {
            Object systemService = mainActivity.getSystemService("media_projection");
            X8.c(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) systemService;
            Intent intentCreateScreenCaptureIntent = i >= 34 ? mediaProjectionManager.createScreenCaptureIntent(MediaProjectionConfig.createConfigForDefaultDisplay()) : mediaProjectionManager.createScreenCaptureIntent();
            X8.b(intentCreateScreenCaptureIntent);
            mainActivity.startActivityForResult(intentCreateScreenCaptureIntent, mainActivity.k0);
        } catch (Throwable th) {
            mainActivity.w1("Không mở được hộp thoại ghi màn hình: " + th.getMessage());
        }
    }

    public static String v0(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -905826493) {
            if (iHashCode != 96415) {
                if (iHashCode == 2061859993 && str.equals("shizuku")) {
                    return "Shizuku";
                }
            } else if (str.equals(AdbMdns.SERVICE_TYPE_ADB)) {
                return "ADB tích hợp";
            }
        } else if (str.equals("server")) {
            return "Máy chủ shell";
        }
        return "Tự động";
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [F6, i9] */
    public static final void w(MainActivity mainActivity, boolean z) {
        if (mainActivity.getSharedPreferences("granter", 0).getBoolean("devopts_hide", false)) {
            mainActivity.w1("Đang ẩn Tuỳ chọn nhà phát triển: vào Tối ưu hệ thống > Ẩn Tuỳ chọn nhà phát triển để tắt rồi ghép nối");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && mainActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            mainActivity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 2);
            mainActivity.w1("Hãy cho phép thông báo rồi bấm lại");
            return;
        }
        boolean z2 = AdbPairingService.l;
        Context applicationContext = mainActivity.getApplicationContext();
        X8.d(applicationContext, "getApplicationContext(...)");
        try {
            applicationContext.startForegroundService(new Intent(applicationContext, (Class<?>) AdbPairingService.class));
        } catch (Throwable unused) {
        }
        boolean zCanDrawOverlays = Settings.canDrawOverlays(mainActivity);
        mainActivity.B = BuildConfig.FLAVOR;
        EditText editText = mainActivity.z;
        if (editText == null) {
            X8.g("etCode");
            throw null;
        }
        editText.setText(BuildConfig.FLAVOR);
        EditText editText2 = mainActivity.A;
        if (editText2 == null) {
            X8.g("etPort");
            throw null;
        }
        editText2.setText(BuildConfig.FLAVOR);
        mainActivity.y.c(1);
        LinearLayout linearLayout = mainActivity.x;
        if (linearLayout == null) {
            X8.g("pairBox");
            throw null;
        }
        linearLayout.setVisibility(0);
        TextView textView = mainActivity.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Các bước:\n1. Trong Tùy chọn nhà phát triển, bật Gỡ lỗi không dây.\n2. Bấm \"Ghép nối thiết bị bằng mã ghép nối\".\n" + (z ? "3. Gõ mã 6 số vào ô \"Mã ghép nối\" ở đầu màn hình HH Tool Pro rồi bấm Ghép nối.\n" : "3. Kéo thông báo xuống, trả lời mã 6 số vào ô \"Mã ghép nối\" của HH Tool Pro.\n") + "Đang chờ cổng ghép nối...\n");
        mainActivity.t1();
        Object systemService = mainActivity.getSystemService("servicediscovery");
        X8.c(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
        NsdManager nsdManager = (NsdManager) systemService;
        C1026rb c1026rb = new C1026rb(mainActivity, nsdManager, zCanDrawOverlays);
        mainActivity.w = c1026rb;
        try {
            nsdManager.discoverServices("_adb-tls-pairing._tcp", 1, c1026rb);
        } catch (Exception e) {
            mainActivity.s0("Chưa tìm được cổng ghép nối, thử lại sau vài giây." + mainActivity.T(e.getMessage()));
        }
        if (z) {
            AbstractC1005qz.a(mainActivity, 4096);
        } else {
            AbstractC1005qz.a(mainActivity, 0);
        }
    }

    public static final String x(F6 f6, MainActivity mainActivity) {
        String str;
        int isSyncable;
        String str2;
        String simpleName;
        boolean syncAutomatically;
        mainActivity.getClass();
        String str3 = (String) f6.c("dumpsys content");
        C0102Ld c0102Ld = new C0102Ld("JobId=(\\d+)\\s+(\\S+)/(\\S+)\\s+u(\\d+)\\s+\\[([^\\]]*)\\]");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        X6 x6 = new X6(C0102Ld.c(c0102Ld, str3));
        while (x6.hasNext()) {
            C1302xb c1302xb = (C1302xb) x6.next();
            Integer numE = AbstractC0122Nf.e((String) ((C1256wb) c1302xb.a()).get(1));
            if (numE != null) {
                Object obj = ((C1256wb) c1302xb.a()).get(2);
                Integer numE2 = AbstractC0122Nf.e((String) ((C1256wb) c1302xb.a()).get(4));
                linkedHashMap.putIfAbsent(numE, new C0620ih(obj, Integer.valueOf(numE2 != null ? numE2.intValue() : 0), ((C1256wb) c1302xb.a()).get(5)));
            }
        }
        boolean zIsEmpty = linkedHashMap.isEmpty();
        String str4 = BuildConfig.FLAVOR;
        if (!zIsEmpty) {
            String strK = AbstractC0131Of.k(AbstractC0059Gf.N((String) f6.c("dumpsys content | grep -E 'Active Syncs|Pending Syncs'")).toString(), "\n", " | ");
            Set setEntrySet = linkedHashMap.entrySet();
            X8.d(setEntrySet, "<get-entries>(...)");
            String str5 = (String) f6.c(H2.q(setEntrySet, "; ", null, null, C0386db.n, 30));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            R5 r5W = AbstractC0059Gf.w(str5);
            Iterator it = ((InterfaceC0527gf) r5W.b).iterator();
            int i = 0;
            int i2 = 0;
            loop5: while (true) {
                int iIntValue = -1;
                while (true) {
                    if (!it.hasNext()) {
                        break loop5;
                    }
                    String string = AbstractC0059Gf.N((String) ((F6) r5W.c).c(it.next())).toString();
                    if (AbstractC0131Of.l(string, "#")) {
                        Integer numE3 = AbstractC0122Nf.e(AbstractC0059Gf.p(1, string));
                        if (numE3 != null) {
                            iIntValue = numE3.intValue();
                        }
                    } else if (AbstractC0131Of.l(string, "Running job")) {
                        i++;
                        C0620ih c0620ih = (C0620ih) linkedHashMap.get(Integer.valueOf(iIntValue));
                        if (c0620ih != null) {
                            Object obj2 = c0620ih.a;
                            Integer num = (Integer) linkedHashMap2.get(obj2);
                            if (num == null) {
                                num = 0;
                            }
                            linkedHashMap2.put(obj2, Integer.valueOf(num.intValue() + 1));
                        }
                    } else {
                        R5 r5 = r5W;
                        if (AbstractC0059Gf.m(string, "Could not find job", false)) {
                            i2++;
                        }
                        r5W = r5;
                    }
                }
            }
            try {
                Thread.sleep(4000L);
            } catch (InterruptedException unused) {
            }
            String strK2 = AbstractC0131Of.k(AbstractC0059Gf.N((String) f6.c("dumpsys content | grep -E 'Active Syncs|Pending Syncs'")).toString(), "\n", " | ");
            int size = linkedHashMap.size();
            String strE = i2 > 0 ? AbstractC0023Cf.e(" (không tìm thấy ", i2, ")") : BuildConfig.FLAVOR;
            Set setEntrySet2 = linkedHashMap2.entrySet();
            X8.d(setEntrySet2, "<get-entries>(...)");
            String strQ = H2.q(setEntrySet2, "\n", null, null, C0386db.m, 30);
            StringBuilder sb = new StringBuilder("✅ Đã ép chạy ");
            sb.append(i);
            sb.append("/");
            sb.append(size);
            sb.append(" job đồng bộ");
            AbstractC0023Cf.s(sb, strE, "\n", strQ, "\nTrước: ");
            sb.append(strK);
            sb.append("\nSau: ");
            sb.append(strK2);
            return sb.toString();
        }
        String str6 = (String) f6.c("dumpsys account");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        X6 x7 = new X6(C0102Ld.c(new C0102Ld("Account \\{name=([^,}]+), type=([^}\\s]+)\\}"), str6));
        while (x7.hasNext()) {
            C1302xb c1302xb2 = (C1302xb) x7.next();
            linkedHashSet.add(new Account(AbstractC0059Gf.N((String) ((C1256wb) c1302xb2.a()).get(1)).toString(), AbstractC0059Gf.N((String) ((C1256wb) c1302xb2.a()).get(2)).toString()));
        }
        if (linkedHashSet.isEmpty()) {
            str = "❌ Không đọc được danh sách tài khoản (dumpsys account)";
        } else {
            LinkedHashSet<C0190Vc> linkedHashSet2 = new LinkedHashSet();
            X6 x8 = new X6(C0102Ld.c(new C0102Ld("SyncAdapterType \\{name=([^,]+), type=([^,]+), userVisible=(true|false)"), (CharSequence) f6.c("dumpsys content")));
            while (x8.hasNext()) {
                C1302xb c1302xb3 = (C1302xb) x8.next();
                if (X8.a(((C1256wb) c1302xb3.a()).get(3), "true")) {
                    linkedHashSet2.add(new C0190Vc(AbstractC0059Gf.N((String) ((C1256wb) c1302xb3.a()).get(2)).toString(), AbstractC0059Gf.N((String) ((C1256wb) c1302xb3.a()).get(1)).toString()));
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = linkedHashSet.iterator();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (it2.hasNext()) {
                Account account = (Account) it2.next();
                int i6 = i4;
                int i7 = i3;
                int i8 = i5;
                int i9 = i6;
                for (C0190Vc c0190Vc : linkedHashSet2) {
                    String str7 = (String) c0190Vc.a;
                    String str8 = (String) c0190Vc.b;
                    if (X8.a(str7, account.type)) {
                        int i10 = i8 + 1;
                        try {
                            isSyncable = ContentResolver.getIsSyncable(account, str8);
                            try {
                                syncAutomatically = ContentResolver.getSyncAutomatically(account, str8);
                                simpleName = str4;
                                str2 = simpleName;
                            } catch (Throwable th) {
                                th = th;
                                str2 = str4;
                                simpleName = th.getClass().getSimpleName();
                                syncAutomatically = true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            isSyncable = -9;
                        }
                        int i11 = isSyncable;
                        if (arrayList.size() < 4) {
                            arrayList.add(AbstractC0059Gf.N(str7 + "/" + str8 + ": syncable=" + i11 + " auto=" + syncAutomatically + " " + simpleName).toString());
                        }
                        if (simpleName.length() != 0 || (i11 != 0 && syncAutomatically)) {
                            i7++;
                            try {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("force", true);
                                bundle.putBoolean("expedited", true);
                                ContentResolver.requestSync(account, str8, bundle);
                                i9++;
                            } catch (Throwable th3) {
                                if (arrayList.size() < 6) {
                                    arrayList.add("requestSync: ".concat(th3.getClass().getSimpleName()));
                                }
                            }
                        }
                        it2 = it2;
                        i8 = i10;
                        str4 = str2;
                    }
                }
                int i12 = i9;
                i5 = i8;
                i3 = i7;
                i4 = i12;
            }
            str = "✅ Đã yêu cầu đồng bộ " + i4 + "/" + i3 + " nguồn\ntài khoản " + linkedHashSet.size() + " | nguồn hiển thị " + linkedHashSet2.size() + " | khớp " + i5 + "\n" + H2.q(arrayList, "\n", null, null, null, 62);
        }
        return AbstractC0023Cf.w("⚠ Không thấy job đồng bộ nào, thử cách yêu cầu thường\n", str);
    }

    public static String x0(String str) {
        X8.e(str, "s");
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        X8.d(strNormalize, "normalize(...)");
        Pattern patternCompile = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        X8.d(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strNormalize).replaceAll(BuildConfig.FLAVOR);
        X8.d(strReplaceAll, "replaceAll(...)");
        String lowerCase = strReplaceAll.toLowerCase(Locale.ROOT);
        X8.d(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static final void y(MainActivity mainActivity, String str) {
        TextView textView = mainActivity.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Đang thử thao tác...\n");
        AbstractC1246wA.a(false, null, new C0237a8(mainActivity, str, 10), 31);
    }

    public static String y0(String str) {
        String strF1 = f1(str);
        return strF1.length() == 0 ? "✅ OK" : AbstractC0023Cf.x("⚠ Một phần chưa áp dụng được (", strF1, ")");
    }

    public static final String z(MainActivity mainActivity) throws InterruptedException {
        C0150Qg c0150Qg = mainActivity.q0;
        if (c0150Qg == null) {
            return "⚠ Bỏ qua (chưa áp được theme nên chưa lưu mốc)";
        }
        c0150Qg.join(35000L);
        if (c0150Qg.isAlive()) {
            return "⚠ Lưu mốc quá lâu, bỏ qua";
        }
        if (AbstractC0131Of.l(mainActivity.r0, "✅")) {
            C0141Pg c0141Pg = C0141Pg.a;
            if (C0141Pg.e(mainActivity)) {
                C0141Pg.q(mainActivity, true);
                int i = WatchdogJob.a;
                YA.b(mainActivity);
                StringBuilder sb = new StringBuilder(mainActivity.r0);
                sb.append(" · theo dõi ✅");
                String str = C0784m7.a;
                if (C0784m7.i(mainActivity)) {
                    String str2 = AbstractC0105Lg.a;
                    mainActivity.getSharedPreferences("granter", 0).edit().putBoolean("tw_auto_reapply", true).apply();
                    C0141Pg.t(mainActivity);
                    sb.append(" · tự áp lại ✅");
                } else {
                    sb.append(" · tự áp lại ⚠ (thiếu quyền WRITE_SECURE_SETTINGS)");
                }
                String string = sb.toString();
                X8.d(string, "toString(...)");
                return string;
            }
        }
        String str3 = mainActivity.r0;
        if (AbstractC0131Of.h(str3)) {
            str3 = "Chưa lưu được mốc";
        }
        return "❌ " + ((Object) str3);
    }

    public static final TextView z0(MainActivity mainActivity, String str, InterfaceC1150u6 interfaceC1150u6) {
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setTypeface(null, 1);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(mainActivity.U(12), mainActivity.U(6), mainActivity.U(12), mainActivity.U(6));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{mainActivity.T, mainActivity.U});
        gradientDrawable.setCornerRadius(mainActivity.U(18));
        textView.setBackground(gradientDrawable);
        textView.setElevation(mainActivity.U(3));
        textView.setOnTouchListener(new ViewOnTouchListenerC0934pa(0.94f, 0.92f, mainActivity));
        textView.setOnClickListener(new ViewOnClickListenerC1240w4(interfaceC1150u6, 5));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(mainActivity.U(2), mainActivity.U(4), mainActivity.U(6), mainActivity.U(4));
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public final void B1(InterfaceC1150u6 interfaceC1150u6) {
        if (Settings.canDrawOverlays(this)) {
            interfaceC1150u6.a();
            return;
        }
        TextView textView = this.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Đang cấp quyền hiển thị trên ứng dụng khác...\n");
        AbstractC1246wA.a(false, null, new C0090Ka(this, interfaceC1150u6, 4), 31);
    }

    public final C0969q8 D() {
        if (C0549h0.a.c(this)) {
            return new C0969q8(this, 3);
        }
        s0("Chưa kết nối ADB.\nBấm GHÉP NỐI ADB (lần đầu) rồi KẾT NỐI ADB." + T(C0549h0.c));
        return null;
    }

    public final void F(List list) {
        int color;
        ArrayList arrayList = new ArrayList(J2.h(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0027Da) it.next()).a);
        }
        LinkedHashMap linkedHashMap = this.K;
        Set setKeySet = linkedHashMap.keySet();
        X8.d(setKeySet, "<get-keys>(...)");
        boolean zEquals = arrayList.equals(H2.C(setKeySet));
        int i = 1;
        if (!zEquals) {
            X5 x5 = this.J;
            if (x5 == null) {
                X8.g("chipFlow");
                throw null;
            }
            x5.removeAllViews();
            linkedHashMap.clear();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = ((C0027Da) it2.next()).a;
                View view = new View(this);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(U(7), U(7));
                layoutParams.setMargins(0, 0, U(6), 0);
                view.setLayoutParams(layoutParams);
                TextView textView = new TextView(this);
                textView.setTextSize(12.5f);
                textView.setTextColor(this.j);
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.setPadding(U(11), U(6), U(12), U(6));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(U(16));
                gradientDrawable.setColor(Color.argb(210, 255, 255, 255));
                gradientDrawable.setStroke(U(i), Color.argb(70, 200, 120, 160));
                linearLayout.setBackground(gradientDrawable);
                linearLayout.addView(view);
                linearLayout.addView(textView);
                C0620ih c0620ih = new C0620ih(linearLayout, view, textView);
                X5 x6 = this.J;
                if (x6 == null) {
                    X8.g("chipFlow");
                    throw null;
                }
                x6.addView(linearLayout);
                linkedHashMap.put(str, c0620ih);
                i = 1;
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C0027Da c0027Da = (C0027Da) it3.next();
            C0620ih c0620ih2 = (C0620ih) linkedHashMap.get(c0027Da.a);
            if (c0620ih2 != null) {
                final View view2 = (View) c0620ih2.a;
                final View view3 = (View) c0620ih2.b;
                ((TextView) c0620ih2.c).setText(c0027Da.b);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(1);
                int i2 = c0027Da.c;
                if (i2 == 0) {
                    color = Color.parseColor("#2FBF71");
                } else if (i2 == this.G) {
                    color = Color.parseColor("#F5A524");
                } else {
                    color = i2 == this.H ? Color.parseColor("#E5484D") : Color.parseColor("#B7A5AE");
                }
                gradientDrawable2.setColor(color);
                view3.setBackground(gradientDrawable2);
                HashMap map = this.L;
                String str2 = c0027Da.a;
                Integer num = (Integer) map.get(str2);
                if (num != null && num.intValue() != 0 && i2 == 0) {
                    view3.animate().cancel();
                    view2.animate().cancel();
                    final int i3 = 0;
                    view3.animate().alpha(0.1f).setDuration(170L).withEndAction(new Runnable() { // from class: la
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i3) {
                                case 0:
                                    MainActivity mainActivity = MainActivity.K0;
                                    View view4 = view3;
                                    X8.e(view4, "$dot");
                                    view4.animate().alpha(1.0f).setDuration(260L).start();
                                    break;
                                default:
                                    MainActivity mainActivity2 = MainActivity.K0;
                                    View view5 = view3;
                                    X8.e(view5, "$chip");
                                    view5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(new OvershootInterpolator(3.0f)).start();
                                    break;
                            }
                        }
                    }).start();
                    final int i4 = 1;
                    view2.animate().scaleX(1.1f).scaleY(1.1f).setDuration(170L).withEndAction(new Runnable() { // from class: la
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i4) {
                                case 0:
                                    MainActivity mainActivity = MainActivity.K0;
                                    View view4 = view2;
                                    X8.e(view4, "$dot");
                                    view4.animate().alpha(1.0f).setDuration(260L).start();
                                    break;
                                default:
                                    MainActivity mainActivity2 = MainActivity.K0;
                                    View view5 = view2;
                                    X8.e(view5, "$chip");
                                    view5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(new OvershootInterpolator(3.0f)).start();
                                    break;
                            }
                        }
                    }).start();
                }
                map.put(str2, Integer.valueOf(i2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01f3  */
    public final void F0(boolean z) {
        ArrayList arrayList;
        C0009Ba c0009Ba;
        if (O0) {
            if (z) {
                return;
            }
            w1("Đang xử lý");
            return;
        }
        O0 = true;
        M0 = true;
        SharedPreferences.Editor editorPutBoolean = X().edit().putBoolean("ot_run", true);
        String str = BuildConfig.FLAVOR;
        editorPutBoolean.putString("ot_last", BuildConfig.FLAVOR).apply();
        Handler handler = AbstractC0061Gh.a;
        Context applicationContext = getApplicationContext();
        X8.d(applicationContext, "getApplicationContext(...)");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("usage_watch", 0);
            String string = sharedPreferences.getString("starts", BuildConfig.FLAVOR);
            if (string != null) {
                str = string;
            }
            List listF = AbstractC0059Gf.F(new String[]{","}, str);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                Long lF = AbstractC0122Nf.f((String) it.next());
                if (lF != null) {
                    arrayList2.add(lF);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (jCurrentTimeMillis - ((Number) obj).longValue() <= 7200000) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayListU = H2.u(arrayList3, Long.valueOf(jCurrentTimeMillis));
            sharedPreferences.edit().putString("starts", H2.q(H2.A(30, arrayListU), ",", null, null, null, 62)).putLong("cur_start", jCurrentTimeMillis).putBoolean("cur_auto", z).apply();
            if (arrayListU.size() >= 4) {
                AbstractC0061Gh.c(applicationContext, "lap_lai", AbstractC1210vb.c(new C0190Vc("runs", String.valueOf(arrayListU.size())), new C0190Vc("auto", z ? "1" : "0")));
            }
            RunnableC1028rd runnableC1028rd = AbstractC0061Gh.b;
            if (runnableC1028rd != null) {
                AbstractC0061Gh.a.removeCallbacks(runnableC1028rd);
            }
            AbstractC0061Gh.b = null;
            RunnableC1028rd runnableC1028rd2 = new RunnableC1028rd(applicationContext, 6);
            AbstractC0061Gh.b = runnableC1028rd2;
            AbstractC0061Gh.a.postDelayed(runnableC1028rd2, 600000L);
        } catch (Throwable unused) {
        }
        LinkedHashSet linkedHashSet = this.l;
        if ((linkedHashSet instanceof Collection) && linkedHashSet.isEmpty()) {
            List list = this.u;
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                c0009Ba = (C0009Ba) obj;
                if (X8.a(c0009Ba.b, getPackageName())) {
                }
            }
        } else {
            Iterator it2 = linkedHashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    List list2 = this.u;
                    arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        c0009Ba = (C0009Ba) obj2;
                        if (X8.a(c0009Ba.b, getPackageName()) && (((!c0009Ba.c || this.b.contains(c0009Ba.b)) && (o0(c0009Ba) || m0(c0009Ba))) || n0(c0009Ba))) {
                            arrayList.add(obj2);
                        }
                    }
                } else if (!X8.a((String) it2.next(), getPackageName())) {
                    List list3 = this.u;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : list3) {
                        C0009Ba c0009Ba2 = (C0009Ba) obj3;
                        if (!n0(c0009Ba2)) {
                            String str2 = c0009Ba2.b;
                            if (X8.a(str2, "com.google.android.googlequicksearchbox") || X8.a(str2, "com.google.android.apps.bard")) {
                            }
                        }
                        if (!X8.a(c0009Ba2.b, getPackageName())) {
                            arrayList4.add(obj3);
                        }
                    }
                    List list4 = this.u;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : list4) {
                        C0009Ba c0009Ba3 = (C0009Ba) obj4;
                        if (this.l.contains(c0009Ba3.b) && !X8.a(c0009Ba3.b, getPackageName())) {
                            arrayList5.add(obj4);
                        }
                    }
                    ArrayList arrayListV = H2.v(arrayList4, arrayList5);
                    HashSet hashSet = new HashSet();
                    arrayList = new ArrayList();
                    for (Object obj5 : arrayListV) {
                        if (hashSet.add(((C0009Ba) obj5).b)) {
                            arrayList.add(obj5);
                        }
                    }
                }
            }
        }
        s0(z ? "⚡ Tối ưu 1 nhấn (tự chạy vì vừa cấp đủ quyền)...\nMàn hình sẽ tự chuyển qua lại, đừng chạm vào máy cho tới khi xong.\n" : "⚡ Tối ưu 1 nhấn...\n");
        AbstractC1246wA.a(false, null, new C0785m8(this, arrayList, 3), 31);
    }

    public final void G() {
        Object next;
        try {
            Object systemService = getSystemService("activity");
            X8.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
            X8.d(appTasks, "getAppTasks(...)");
            Iterator<T> it = appTasks.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.AppTask) next).getTaskInfo().persistentId != getTaskId());
            ActivityManager.AppTask appTask = (ActivityManager.AppTask) next;
            if (appTask != null) {
                String str = C0784m7.a;
                appTask.setExcludeFromRecents(C0784m7.i(this));
            }
        } catch (Throwable unused) {
            F2.a.g("hideRecents", "không đặt được");
        }
    }

    public final boolean G0() {
        return X().getBoolean("owner_log", false);
    }

    public final void H() {
        if (X().getBoolean("ot_auto_done", false) || !X().getBoolean("ot_auto_arm", false) || N0 || M0 || O0) {
            return;
        }
        N0 = true;
        AbstractC1246wA.a(false, null, new Z1(5, this, this), 31);
    }

    public final void H0(View view) {
        this.w0.add(view);
        view.setVisibility(G0() ? 0 : 8);
    }

    public final F6 I() {
        EnumC0878o9 enumC0878o9J;
        License license = License.a;
        EnumC0878o9 enumC0878o9J2 = license.j(this);
        EnumC0878o9 enumC0878o9 = EnumC0878o9.a;
        C0969q8 c0969q8 = null;
        if (enumC0878o9J2 != enumC0878o9) {
            if (X8.a(Looper.myLooper(), Looper.getMainLooper())) {
                enumC0878o9J = license.j(this);
            } else {
                Context applicationContext = getApplicationContext();
                X8.d(applicationContext, "getApplicationContext(...)");
                enumC0878o9J = license.n(applicationContext);
            }
            if (enumC0878o9J != enumC0878o9) {
                runOnUiThread(new P7(this, 4));
                return null;
            }
        }
        String strJ = J();
        int iHashCode = strJ.hashCode();
        if (iHashCode != -905826493) {
            if (iHashCode != 96415) {
                if (iHashCode == 2061859993 && strJ.equals("shizuku")) {
                    return e1();
                }
            } else if (strJ.equals(AdbMdns.SERVICE_TYPE_ADB)) {
                return D();
            }
        } else if (strJ.equals("server")) {
            if (C0524gc.j(this)) {
                c0969q8 = new C0969q8(this, 10);
            } else {
                s0("Máy chủ shell chưa chạy.\nBấm nút Máy chủ shell (bật/tắt) để bật, hoặc đổi chế độ ở nút Chế độ kết nối.");
            }
            return c0969q8;
        }
        if (d1()) {
            return e1();
        }
        if (!C0524gc.j(this)) {
            return D();
        }
        if (C0524gc.j(this)) {
            return new C0969q8(this, 10);
        }
        s0("Máy chủ shell chưa chạy.\nBấm nút Máy chủ shell (bật/tắt) để bật, hoặc đổi chế độ ở nút Chế độ kết nối.");
        return null;
    }

    public final LayerDrawable I0() {
        return new LayerDrawable(new Drawable[]{new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1, -5390, -2824}), J0(this, 0.95f, 0.02f, 300, -1426082865), J0(this, 0.02f, 0.45f, 280, -1713780737), J0(this, 0.95f, 0.92f, 260, -1711285817)});
    }

    public final String J() {
        String string = X().getString("backend_mode", "auto");
        return string == null ? "auto" : string;
    }

    public final Set K() {
        List listD = Sv.d(this, true);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (!X8.a(((C1059s7) obj).a, getPackageName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            C1059s7 c1059s7 = (C1059s7) obj2;
            List<String> list = this.c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str : list) {
                    if (AbstractC0059Gf.m(x0(c1059s7.a), str, false) || AbstractC0059Gf.m(x0(c1059s7.b), str, false)) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(J2.h(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C1059s7) it.next()).a);
        }
        return H2.F(arrayList3);
    }

    public final void K0() {
        String strE;
        boolean z = getSharedPreferences("granter", 0).getBoolean("apphide_on", false);
        Button button = this.p;
        if (button == null) {
            return;
        }
        if (z) {
            SharedPreferences sharedPreferences = getSharedPreferences("granter", 0);
            Set<String> set = C0828n5.a;
            Set<String> stringSet = sharedPreferences.getStringSet("apphide_apps", set);
            if (stringSet != null) {
                set = stringSet;
            }
            strE = AbstractC0023Cf.e("App khó tánh: BẬT (", set.size(), " app)");
        } else {
            strE = "App khó tánh: tắt";
        }
        button.setText(strE);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0253  */
    /* JADX WARN: Code duplicated, block: B:106:0x0260  */
    /* JADX WARN: Code duplicated, block: B:109:0x0269  */
    /* JADX WARN: Code duplicated, block: B:111:0x026f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0273  */
    /* JADX WARN: Code duplicated, block: B:117:0x028f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00de  */
    /* JADX WARN: Code duplicated, block: B:43:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x017f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0185  */
    /* JADX WARN: Code duplicated, block: B:63:0x0190  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0215  */
    /* JADX WARN: Code duplicated, block: B:92:0x0218  */
    /* JADX WARN: Code duplicated, block: B:94:0x021c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0232  */
    /* JADX WARN: Code duplicated, block: B:98:0x024e  */
    public final String L(ArrayList arrayList, F6 f6, J6 j6) throws InterruptedException {
        Set linkedHashSet;
        long j;
        String strP0;
        boolean z;
        ListIterator listIterator;
        Object objPrevious;
        String str;
        List listB;
        String str2;
        String str3;
        String str4;
        Iterator it;
        Object next;
        String strM;
        String str5;
        boolean zFind;
        int iHashCode;
        String string;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str6 = (String) obj;
            if (!AbstractC0268au.c(this) || (!X8.a(str6, this.l0) && !X8.a(str6, "com.google.android.gsf"))) {
                arrayList2.add(obj);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str7 = "batt_pend_ts";
        if (jCurrentTimeMillis - X().getLong("batt_pend_ts", 0L) < 3600000) {
            SharedPreferences sharedPreferencesX = X();
            Set<String> set = C0828n5.a;
            Set<String> stringSet = sharedPreferencesX.getStringSet("batt_pend", set);
            if (stringSet != null) {
                set = stringSet;
            }
            linkedHashSet = H2.E(set);
        } else {
            linkedHashSet = new LinkedHashSet();
        }
        Iterator it2 = arrayList2.iterator();
        int i = 0;
        int i2 = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i3 = i + 1;
            if (i < 0) {
                I2.g();
                throw null;
            }
            String str8 = (String) next2;
            Iterator it3 = it2;
            j6.b(Integer.valueOf(i3), Integer.valueOf(arrayList2.size()));
            if (linkedHashSet.contains(str8)) {
                try {
                    getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(str8, 0)).toString();
                } catch (Throwable unused) {
                }
                i2++;
            } else {
                try {
                    try {
                        if (F2.o(this, BuildConfig.FLAVOR)) {
                            j = jCurrentTimeMillis;
                        } else {
                            j = jCurrentTimeMillis;
                            String strP1 = p0(45000L, new C0045Fa(f6, this, str8, 0));
                            if (F2.j(strP1)) {
                                F2.n(this, BuildConfig.FLAVOR);
                            } else {
                                strP0 = strP1;
                                z = true;
                            }
                            if (!z) {
                                strP0 = p0(11000L, new C0045Fa(f6, this, str8, 1));
                            }
                            List listX = AbstractC0059Gf.x(AbstractC0059Gf.N(strP0).toString());
                            listIterator = listX.listIterator(listX.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                            } while (!(!AbstractC0131Of.h((String) objPrevious)));
                            str = (String) objPrevious;
                            if (str != null || (string = AbstractC0059Gf.N(str).toString()) == null) {
                                listB = null;
                            } else {
                                Pattern patternCompile = Pattern.compile("\\s+");
                                X8.d(patternCompile, "compile(...)");
                                AbstractC0059Gf.C(0);
                                Matcher matcher = patternCompile.matcher(string);
                                if (matcher.find()) {
                                    ArrayList arrayList3 = new ArrayList(10);
                                    int iEnd = 0;
                                    do {
                                        arrayList3.add(string.subSequence(iEnd, matcher.start()).toString());
                                        iEnd = matcher.end();
                                    } while (matcher.find());
                                    arrayList3.add(string.subSequence(iEnd, string.length()).toString());
                                    listB = arrayList3;
                                } else {
                                    listB = I2.b(string.toString());
                                }
                            }
                            if (listB == null) {
                                listB = C0690k5.a;
                            }
                            str2 = (String) H2.n(0, listB);
                            if (str2 == null) {
                                str2 = BuildConfig.FLAVOR;
                            }
                            str3 = (String) H2.n(2, listB);
                            if (str3 != null) {
                                AbstractC0122Nf.e(str3);
                            }
                            str4 = (String) H2.n(3, listB);
                            if (str4 != null) {
                                AbstractC0122Nf.e(str4);
                            }
                            getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(str8, 0)).toString();
                            it = AbstractC0059Gf.x(strP0).iterator();
                            do {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!AbstractC0131Of.l((String) next, "DIAGH "));
                            String str9 = (String) next;
                            strM = str9 != null ? AbstractC0059Gf.M(160, AbstractC0059Gf.A(str9, "DIAGH ")) : null;
                            if (strM == null) {
                                str5 = BuildConfig.FLAVOR;
                            } else {
                                str5 = strM;
                            }
                            Pattern patternCompile2 = Pattern.compile("HIDDEN (none|fallback)");
                            X8.d(patternCompile2, "compile(...)");
                            zFind = patternCompile2.matcher(str5).find();
                            if (!AbstractC0131Of.h(str5)) {
                                if (zFind) {
                                    String strA = AbstractC0059Gf.A(str5, "HIDDEN ");
                                    StringBuilder sb = new StringBuilder(" [Màn hình ẩn không được: ");
                                    sb.append(strA);
                                    sb.append("]");
                                } else {
                                    StringBuilder sb2 = new StringBuilder(" [");
                                    sb2.append(str5);
                                    sb2.append("]");
                                }
                            }
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1827627380) {
                                if (iHashCode != -1463241657) {
                                    AbstractC0131Of.h(strP0);
                                } else {
                                    AbstractC0131Of.h(strP0);
                                }
                            } else if (str2.equals("TAPPED")) {
                                Pattern patternCompile3 = Pattern.compile("HIDDEN \\d+");
                                X8.d(patternCompile3, "compile(...)");
                                patternCompile3.matcher(str5).find();
                            } else {
                                AbstractC0131Of.h(strP0);
                            }
                            if (str2.equals("TAPPED") || str2.equals("TAPPEDXY")) {
                                i2++;
                            }
                            s0("🔋 Đang cho phép pin... " + i3 + "/" + arrayList2.size());
                            linkedHashSet.add(str8);
                            str7 = str7;
                            jCurrentTimeMillis = j;
                            X().edit().putStringSet("batt_pend", new HashSet(linkedHashSet)).putLong(str7, jCurrentTimeMillis).apply();
                        }
                        getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(str8, 0)).toString();
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                }
                strP0 = BuildConfig.FLAVOR;
                z = false;
                if (!z) {
                    strP0 = p0(11000L, new C0045Fa(f6, this, str8, 1));
                }
                List listX2 = AbstractC0059Gf.x(AbstractC0059Gf.N(strP0).toString());
                listIterator = listX2.listIterator(listX2.size());
                do {
                    if (listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!(!AbstractC0131Of.h((String) objPrevious)));
                str = (String) objPrevious;
                if (str != null) {
                    listB = null;
                } else {
                    listB = null;
                }
                if (listB == null) {
                    listB = C0690k5.a;
                }
                str2 = (String) H2.n(0, listB);
                if (str2 == null) {
                    str2 = BuildConfig.FLAVOR;
                }
                str3 = (String) H2.n(2, listB);
                if (str3 != null) {
                    AbstractC0122Nf.e(str3);
                }
                str4 = (String) H2.n(3, listB);
                if (str4 != null) {
                    AbstractC0122Nf.e(str4);
                }
                it = AbstractC0059Gf.x(strP0).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC0131Of.l((String) next, "DIAGH "));
                String str10 = (String) next;
                if (str10 != null) {
                }
                if (strM == null) {
                    str5 = BuildConfig.FLAVOR;
                } else {
                    str5 = strM;
                }
                Pattern patternCompile4 = Pattern.compile("HIDDEN (none|fallback)");
                X8.d(patternCompile4, "compile(...)");
                zFind = patternCompile4.matcher(str5).find();
                if (!AbstractC0131Of.h(str5)) {
                    if (zFind) {
                        String strA2 = AbstractC0059Gf.A(str5, "HIDDEN ");
                        StringBuilder sb3 = new StringBuilder(" [Màn hình ẩn không được: ");
                        sb3.append(strA2);
                        sb3.append("]");
                    } else {
                        StringBuilder sb4 = new StringBuilder(" [");
                        sb4.append(str5);
                        sb4.append("]");
                    }
                }
                iHashCode = str2.hashCode();
                if (iHashCode != -1827627380) {
                    if (iHashCode != -1463241657) {
                        AbstractC0131Of.h(strP0);
                    } else {
                        AbstractC0131Of.h(strP0);
                    }
                } else if (str2.equals("TAPPED")) {
                    AbstractC0131Of.h(strP0);
                } else {
                    Pattern patternCompile5 = Pattern.compile("HIDDEN \\d+");
                    X8.d(patternCompile5, "compile(...)");
                    patternCompile5.matcher(str5).find();
                }
                if (str2.equals("TAPPED")) {
                    i2++;
                } else {
                    i2++;
                }
                s0("🔋 Đang cho phép pin... " + i3 + "/" + arrayList2.size());
                linkedHashSet.add(str8);
                str7 = str7;
                jCurrentTimeMillis = j;
                X().edit().putStringSet("batt_pend", new HashSet(linkedHashSet)).putLong(str7, jCurrentTimeMillis).apply();
            }
            i = i3;
            it2 = it3;
        }
        X().edit().remove("batt_pend").remove(str7).apply();
        f6.c("am start -n " + getPackageName() + "/com.hh1059.hhtool.LockActivity >/dev/null 2>&1");
        if (arrayList2.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        if (i2 >= arrayList2.size()) {
            return "🔋 Pin: đã cho phép\n";
        }
        return "🔋 Pin: " + i2 + "/" + arrayList2.size() + " app (số còn lại đã được phép sẵn hoặc không nhận bấm)\n";
    }

    public final void L0() {
        TextView textView;
        TextView textView2 = this.F0;
        if (textView2 == null || (textView = this.G0) == null) {
            return;
        }
        boolean zA = X8.a(X().getString("gl_done", BuildConfig.FLAVOR), "assets-v1");
        boolean z = AbstractC0236a7.p(this) > 0;
        textView.setVisibility(z ? 0 : 8);
        P(textView2, !zA);
        P(textView, z);
    }

    public final String M(String str, C0190Vc c0190Vc, boolean z, boolean z2) {
        String string;
        String string2;
        String string3;
        String str2 = BuildConfig.FLAVOR;
        if (c0190Vc == null || (string = Integer.valueOf(((Number) c0190Vc.a).intValue()).toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        if (c0190Vc == null || (string2 = Integer.valueOf(((Number) c0190Vc.b).intValue()).toString()) == null) {
            string2 = BuildConfig.FLAVOR;
        }
        String packageName = getPackageName();
        String packageName2 = getPackageName();
        String packageName3 = getPackageName();
        String packageName4 = getPackageName();
        StringBuilder sbL = AbstractC0023Cf.l("\n        i=0; while [ §i -lt 4 ]; do\n        f=§(dumpsys window 2>/dev/null | grep mCurrentFocus);\n        case \"§f\" in *", packageName, "*) break;; *=null*|'') sleep 0.2;; *) input keyevent 4; sleep 0.3;; esac;\n        i=§((i+1)); done;\n        f=§(dumpsys window 2>/dev/null | grep mCurrentFocus); case \"§f\" in *", packageName2, "*) ;; *) am start -n ");
        sbL.append(packageName3);
        sbL.append("/com.hh1059.hhtool.LockActivity >/dev/null 2>&1;; esac;\n        i=0; while [ §i -lt 10 ]; do\n        f=§(dumpsys window 2>/dev/null | grep mCurrentFocus);\n        case \"§f\" in *");
        sbL.append(packageName4);
        sbL.append("*) break;; esac;\n        i=§((i+1)); sleep 0.15; done;\n        ");
        String strB = AbstractC0068Hf.b(sbL.toString());
        String strX = AbstractC0023Cf.x("am start -f 0x50808000 -a android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS -d package:", str, " >/dev/null 2>&1;");
        boolean z3 = z && z2;
        String packageName5 = getPackageName();
        StringBuilder sbL2 = AbstractC0023Cf.l("\n        X=/data/local/tmp/hhpro_ui; NR='[Kk]h.{1,3}ng h.{1,3}n ch.{1,3}|No restrictions'; AL='Cho ph.{1,3}p|Allow'; CX=", string, "; CY=", string2, "; TX=; TY=;\n        dumpui() { rm -f §X.xml §X.l; timeout 8 uiautomator dump §X.xml >/dev/null 2>&1 && tr '>' '\\n' < §X.xml > §X.l; };\n        tapnode() { l=§(grep -iE \"(text|content-desc)=\\\"(§1)\\\"\" §X.l 2>/dev/null | grep -v \"package=\\\"");
        sbL2.append(packageName5);
        sbL2.append("\\\"\" | head -n1); [ -z \"§l\" ] && return 1; b=§(echo \"§l\" | grep -o 'bounds=\"\\[[0-9]*,[0-9]*\\]\\[[0-9]*,[0-9]*\\]\"' | head -n1 | tr -c '0-9' ' '); set -- §b; [ -z \"§4\" ] && return 1; TX=§((($1+§3)/2)); TY=§((($2+§4)/2)); input tap §TX §TY; return 0; };\n        r=NODIALOG; d=none; rl=0;\n        while [ §rl -lt 2 ] && [ §r = NODIALOG ]; do\n        [ §rl -gt 0 ] && am start -f 0x50808000 -a android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS -d package:");
        sbL2.append(str);
        sbL2.append(" >/dev/null 2>&1;\n        sleep 1.2;\n        n=0; while [ §n -lt 8 ]; do\n        dumpui;\n        if [ -s §X.l ]; then d=nomatch; if tapnode \"§NR\" || tapnode \"[^\\\"]*(§NR)[^\\\"]*\" || tapnode \"§AL\"; then r=TAPPED; break; fi; else d=empty; fi;\n        n=§((n+1)); sleep 0.5; done;\n        rl=§((rl+1)); done;\n        sleep 0.7;\n        echo §r §d §TX §TY\n        ");
        String strB2 = AbstractC0068Hf.b(sbL2.toString());
        try {
            string3 = getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(str, 0)).toString();
        } catch (Throwable unused) {
            string3 = str;
        }
        String strJ = AbstractC0023Cf.j("NR='[Kk]h.{1,3}ng h.{1,3}n ch.{1,3}|No restrictions'; AL='Cho ph.{1,3}p|Allow'; rl=0; res=; hid=; o=;\nwhile [ §rl -lt 2 ]; do\n[ §rl -gt 0 ] && am start -f 0x50808000 -a android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS -d package:", str, " >/dev/null 2>&1;\n", z3 ? AbstractC0023Cf.j("o=§(if [ §rl -eq 0 ]; then ", O(this, 8, 20, AbstractC0023Cf.i("--hidden-am ", N(AbstractC0023Cf.i("--user 0 --activity-multiple-task --activity-no-history --activity-exclude-from-recents -n com.miui.securitycenter/com.miui.powercenter.legacypowerrank.PowerDetailActivity --es package_name ", N(str), " --es package_label ", N(string3))), " --hidden-am2 ", N(AbstractC0023Cf.w("--user 0 --activity-multiple-task --activity-no-history --activity-exclude-from-recents -a android.settings.APPLICATION_DETAILS_SETTINGS -d package:", N(str))))), "; else ", O(this, 5, 8, BuildConfig.FLAVOR), "; fi);") : AbstractC0023Cf.x("o=§(", O(this, 5, 8, BuildConfig.FLAVOR), ");"), "\nres=§(echo \"§o\" | grep -v '^HIDDEN' | tail -n 1); h=§(echo \"§o\" | grep '^HIDDEN' | tr '\\n' ';'); [ -n \"§h\" ] && hid=\"§h\";\n[ -z \"§res\" ] && case \"§o\" in *'dbg connected'*) res='NOMATCH timeout';; *) res='ERR noconnect';; esac;\ncase \"§res\" in TAPPED*|ERR*|NOUI*) break;; esac;\nrl=§((rl+1)); done;\nsleep 0.7;\n[ -z \"§res\" ] && res='NOMATCH timeout';\n[ -n \"§hid\" ] && echo \"DIAGH §hid\";\necho §res");
        if (!z3) {
            str2 = strX;
        }
        if (z) {
            strB2 = strJ;
        }
        return AbstractC0131Of.j(H2.q(AbstractC0059Gf.x(strB + "\n" + str2 + "\n" + strB2), " ", null, null, null, 62), (char) 167, '$');
    }

    public final void M0(int i) {
        this.I0 = i;
        TextView textView = this.H0;
        if (textView == null) {
            return;
        }
        HashMap map = this.D0;
        ObjectAnimator objectAnimator = (ObjectAnimator) map.remove(textView);
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        textView.setAlpha(1.0f);
        if (i <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setText("💊 Gỡ app rác · " + i);
        textView.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.45f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(900L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.start();
        map.put(textView, objectAnimatorOfFloat);
    }

    public final void N0(View view, String str, String str2, String str3, boolean z, boolean z2) {
        LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
        if (linearLayout == null) {
            return;
        }
        View childAt = linearLayout.getChildAt(1);
        LinearLayout linearLayout2 = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
        View childAt2 = linearLayout2 != null ? linearLayout2.getChildAt(1) : null;
        TextView textView = childAt2 instanceof TextView ? (TextView) childAt2 : null;
        if (textView == null) {
            return;
        }
        boolean z3 = X().getBoolean(str, z2);
        if ((linearLayout.getTag() instanceof Boolean) && !X8.a(linearLayout.getTag(), Boolean.valueOf(z3))) {
            linearLayout.animate().scaleX(1.04f).scaleY(1.04f).setDuration(110L).withEndAction(new RunnableC0614ia(linearLayout, 1)).start();
        }
        linearLayout.setTag(Boolean.valueOf(z3));
        textView.setText(z3 ? "● ĐANG BẬT · ".concat(str2) : "○ Đang tắt · ".concat(str3));
        textView.setTextColor(z3 ? this.U : this.R);
        HashMap map = this.D0;
        ObjectAnimator objectAnimator = (ObjectAnimator) map.remove(linearLayout);
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        linearLayout.setAlpha(1.0f);
        if (z3 && z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 1.0f, 0.78f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(1500L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.start();
            map.put(linearLayout, objectAnimatorOfFloat);
        }
    }

    public final void P(View view, boolean z) {
        HashMap map = this.D0;
        ObjectAnimator objectAnimator = (ObjectAnimator) map.remove(view);
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        view.setAlpha(1.0f);
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.45f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(900L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.start();
            map.put(view, objectAnimatorOfFloat);
        }
    }

    public final void P0() {
        String str;
        O0(this, this.z0, "bar_on", "vuốt lên ở mép dưới", "bật thanh cử chỉ Gemini", 48);
        O0(this, this.A0, "cts_on", "chạm đúp, giữ hoặc vuốt lên ở góc dưới trái / phải", "vùng tàng hình hai góc dưới", 32);
        N0(this.B0, "bar_smart_hide", "ẩn thanh khi game / video toàn màn hình", "thanh luôn hiện", false, true);
        View view = this.C0;
        try {
            str = Settings.Secure.getInt(getContentResolver(), "navigation_mode", 0) == 2 ? "vạch cử chỉ đang hiện" : "cần điều hướng cử chỉ";
        } catch (Throwable unused) {
        }
        O0(this, view, "nb_on", "vạch cử chỉ đang ẩn", str, 32);
    }

    public final Button Q(String str, InterfaceC1150u6 interfaceC1150u6) {
        X8.e(str, "text");
        Button button = new Button(this);
        button.setText(str);
        button.setAllCaps(false);
        button.setStateListAnimator(null);
        button.setTextColor(this.j);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.argb(217, 255, 255, 255));
        gradientDrawable.setCornerRadius(U(22));
        gradientDrawable.setStroke(U(1), Color.argb(204, 255, 255, 255));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(U(22));
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(872377245), gradientDrawable, gradientDrawable2));
        button.setElevation(U(2));
        T0(this, button, 0.0f, 3);
        button.setOnClickListener(new ViewOnClickListenerC1240w4(interfaceC1150u6, 7));
        return button;
    }

    public final Button Q0(String str, boolean z, boolean z2, InterfaceC1150u6 interfaceC1150u6) {
        Button button = new Button(this);
        button.setText(str);
        button.setAllCaps(false);
        button.setStateListAnimator(null);
        button.setTextSize(14.0f);
        button.setTypeface(null, 1);
        button.setTextColor(z ? -1 : this.j);
        button.setMinHeight(U(46));
        button.setMinimumHeight(U(46));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        int i = this.U;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, z ? new int[]{this.T, i} : new int[]{Color.argb(217, 255, 255, 255), Color.argb(128, 255, 255, 255)});
        gradientDrawable.setCornerRadius(U(24));
        if (!z) {
            gradientDrawable.setStroke(U(1), Color.argb(170, 255, 107, 157));
        }
        int i2 = z ? 1442840575 : 872377245;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(U(24));
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(i2), gradientDrawable, gradientDrawable2));
        button.setElevation(U(z ? 5 : 2));
        AbstractC0239aA.a(button, 24, z ? -1 : i, z2);
        button.setOnTouchListener(new ViewOnTouchListenerC0934pa(0.94f, 0.92f, this));
        button.setOnClickListener(new ViewOnClickListenerC1240w4(interfaceC1150u6, 6));
        return button;
    }

    public final void R() {
        final int i = this.p0;
        String str = i == 3 ? "1. Sao lưu phần theme\n2. Cài app Chủ đề 2.7.6.8\n3. Tìm và tải theme Dtinh (bạn thao tác)\n4. Sao lưu lần 2\n5. Gỡ bản cập nhật app Chủ đề\n6. Khôi phục lần 1 rồi lần 2\n7. Áp dụng (bạn thao tác)" : "1. Cài app Chủ đề 2.7.6.8\n2. Tìm và tải theme Dtinh (bạn thao tác)\n3. Áp dụng (bạn thao tác)";
        final int i2 = 0;
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(this).setTitle("Việt hoá HyperOS " + i).setMessage(str.concat("\n\nCần Shizuku / máy chủ shell / ADB đang kết nối. Giữ Wi-Fi và mở màn hình trong lúc chạy.\n\nTheme Việt hoá do tác giả Dtinh làm. Nếu thấy hữu ích, hãy ủng hộ tác giả: liên hệ TikTok dtinh, hoặc xem trong phần Thông tin thiết bị.")).setPositiveButton("Bắt đầu", new DialogInterface.OnClickListener(this) { // from class: va
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                int i4 = 0;
                switch (i2) {
                    case 0:
                        MainActivity mainActivity = this.b;
                        int i5 = i;
                        MainActivity mainActivity2 = MainActivity.K0;
                        X8.e(mainActivity, "this$0");
                        MainActivity.Q0 = true;
                        TextView textView = mainActivity.n;
                        if (textView == null) {
                            X8.g("tvLog");
                            throw null;
                        }
                        textView.setText("Đang chuẩn bị...\n");
                        AbstractC1246wA.a(false, null, new C0340cb(mainActivity, i5, i4), 31);
                        return;
                    default:
                        MainActivity mainActivity3 = this.b;
                        int i6 = i;
                        MainActivity mainActivity4 = MainActivity.K0;
                        X8.e(mainActivity3, "this$0");
                        AbstractC0169Sh.a(mainActivity3).delete();
                        if (MainActivity.Q0) {
                            mainActivity3.w1("Đang chạy một quy trình Việt hoá");
                            return;
                        }
                        mainActivity3.p0 = i6;
                        File fileA = AbstractC0169Sh.a(mainActivity3);
                        if (fileA.isFile() && fileA.length() > 1000000) {
                            mainActivity3.R();
                            return;
                        }
                        AlertDialog alertDialogShow = new AlertDialog.Builder(mainActivity3).setTitle("Chọn file APK app Chủ đề").setMessage("Chọn file APK " + AbstractC0169Sh.a + " bản 2.7.6.8 (chỉ chọn một lần, app sẽ nhớ file này).").setPositiveButton("Chọn file", new DialogInterfaceOnClickListenerC0796ma(mainActivity3, 12)).setNegativeButton("Hủy", (DialogInterface.OnClickListener) null).show();
                        X8.b(alertDialogShow);
                        mainActivity3.u1(alertDialogShow);
                        return;
                }
            }
        }).setNegativeButton("Hủy", (DialogInterface.OnClickListener) null);
        final int i3 = 1;
        AlertDialog alertDialogShow = negativeButton.setNeutralButton("Chọn lại APK", new DialogInterface.OnClickListener(this) { // from class: va
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                int i5 = 0;
                switch (i3) {
                    case 0:
                        MainActivity mainActivity = this.b;
                        int i6 = i;
                        MainActivity mainActivity2 = MainActivity.K0;
                        X8.e(mainActivity, "this$0");
                        MainActivity.Q0 = true;
                        TextView textView = mainActivity.n;
                        if (textView == null) {
                            X8.g("tvLog");
                            throw null;
                        }
                        textView.setText("Đang chuẩn bị...\n");
                        AbstractC1246wA.a(false, null, new C0340cb(mainActivity, i6, i5), 31);
                        return;
                    default:
                        MainActivity mainActivity3 = this.b;
                        int i7 = i;
                        MainActivity mainActivity4 = MainActivity.K0;
                        X8.e(mainActivity3, "this$0");
                        AbstractC0169Sh.a(mainActivity3).delete();
                        if (MainActivity.Q0) {
                            mainActivity3.w1("Đang chạy một quy trình Việt hoá");
                            return;
                        }
                        mainActivity3.p0 = i7;
                        File fileA = AbstractC0169Sh.a(mainActivity3);
                        if (fileA.isFile() && fileA.length() > 1000000) {
                            mainActivity3.R();
                            return;
                        }
                        AlertDialog alertDialogShow2 = new AlertDialog.Builder(mainActivity3).setTitle("Chọn file APK app Chủ đề").setMessage("Chọn file APK " + AbstractC0169Sh.a + " bản 2.7.6.8 (chỉ chọn một lần, app sẽ nhớ file này).").setPositiveButton("Chọn file", new DialogInterfaceOnClickListenerC0796ma(mainActivity3, 12)).setNegativeButton("Hủy", (DialogInterface.OnClickListener) null).show();
                        X8.b(alertDialogShow2);
                        mainActivity3.u1(alertDialogShow2);
                        return;
                }
            }
        }).show();
        X8.b(alertDialogShow);
        u1(alertDialogShow);
    }

    public final void S() {
        if (X().getBoolean("cts_on", false)) {
            BarService barService = BarService.o;
            Wt.b();
            BarService barService2 = BarService.o;
            if (barService2 == null) {
                return;
            }
            barService2.a.post(new U1(barService2, 4));
        }
    }

    public final String T(Object obj) {
        String string;
        String string2 = (obj == null || (string = obj.toString()) == null) ? null : AbstractC0059Gf.N(string).toString();
        if (string2 == null) {
            string2 = BuildConfig.FLAVOR;
        }
        return (string2.length() != 0 && G0()) ? "\n⚙ ".concat(string2) : BuildConfig.FLAVOR;
    }

    public final int U(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final void U0() {
        LinearLayout linearLayout = this.t;
        if (linearLayout == null) {
            X8.g("pinnedBox");
            throw null;
        }
        linearLayout.removeAllViews();
        Set<String> stringSet = X().getStringSet("pinned", C0828n5.a);
        X8.b(stringSet);
        List list = this.u;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (stringSet.contains(((C0009Ba) obj).b)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                LinearLayout linearLayout2 = this.t;
                if (linearLayout2 == null) {
                    X8.g("pinnedBox");
                    throw null;
                }
                Object parent = linearLayout2.getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null) {
                    return;
                }
                LinearLayout linearLayout3 = this.t;
                if (linearLayout3 != null) {
                    view.setVisibility(linearLayout3.getChildCount() <= 0 ? 8 : 0);
                    return;
                } else {
                    X8.g("pinnedBox");
                    throw null;
                }
            }
            final C0009Ba c0009Ba = (C0009Ba) it.next();
            LinearLayout linearLayout4 = this.t;
            if (linearLayout4 == null) {
                X8.g("pinnedBox");
                throw null;
            }
            View viewQ = Q(AbstractC0023Cf.w("⚡ ", c0009Ba.a), new Z1(10, this, c0009Ba));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, U(3), 0, U(3));
            viewQ.setLayoutParams(layoutParams);
            viewQ.setOnLongClickListener(new View.OnLongClickListener() { // from class: sa
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    MainActivity mainActivity = MainActivity.K0;
                    MainActivity mainActivity2 = this.a;
                    X8.e(mainActivity2, "this$0");
                    C0009Ba c0009Ba2 = c0009Ba;
                    X8.e(c0009Ba2, "$app");
                    Set<String> stringSet2 = mainActivity2.X().getStringSet("pinned", C0828n5.a);
                    X8.b(stringSet2);
                    Set<String> setE = H2.E(stringSet2);
                    setE.remove(c0009Ba2.b);
                    mainActivity2.X().edit().putStringSet("pinned", setE).apply();
                    mainActivity2.U0();
                    mainActivity2.w1("Đã bỏ " + c0009Ba2.a + " khỏi danh sách");
                    return true;
                }
            });
            linearLayout4.addView(viewQ);
        }
    }

    public final LinearLayout V(String str, String str2, String str3, View... viewArr) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setPadding(U(10), 0, 0, 0);
        for (View view : viewArr) {
            linearLayout.addView(view);
        }
        LinearLayout linearLayoutA0 = a0(this, str, str2, str3, false, C0832n9.d, 44);
        linearLayoutA0.setOnClickListener(new ViewOnClickListenerC1117ta(linearLayout, this, linearLayoutA0.getChildAt(linearLayoutA0.getChildCount() - 1)));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(linearLayoutA0);
        linearLayout2.addView(linearLayout);
        return linearLayout2;
    }

    public final void V0() {
        boolean zH = AbstractC0105Lg.h(this);
        for (Map.Entry entry : this.s0.entrySet()) {
            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
            C0018Ca c0018Ca = (C0018Ca) entry.getValue();
            boolean z = zBooleanValue == zH;
            View view = c0018Ca.a;
            X8.c(view, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) view;
            View childAt = linearLayout.getChildAt(0);
            X8.c(childAt, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) childAt;
            View childAt2 = linearLayout.getChildAt(1);
            X8.c(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout2 = (LinearLayout) childAt2;
            View childAt3 = linearLayout2.getChildAt(0);
            X8.c(childAt3, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView2 = (TextView) childAt3;
            View childAt4 = linearLayout2.getChildAt(1);
            X8.c(childAt4, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView3 = (TextView) childAt4;
            View childAt5 = linearLayout.getChildAt(2);
            X8.c(childAt5, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView4 = (TextView) childAt5;
            Object tag = linearLayout.getTag();
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            linearLayout.setTag(Boolean.valueOf(z));
            textView.setText(z ? "✅" : "⚪");
            textView2.setTextColor(z ? -1 : this.j);
            textView3.setText((z ? "● ĐANG DÙNG · " : "○ Bấm để chọn · ") + c0018Ca.b);
            int i = this.R;
            textView3.setTextColor(z ? Color.argb(235, 255, 255, 255) : i);
            if (z) {
                i = -1;
            }
            textView4.setTextColor(i);
            HashMap map = this.D0;
            ObjectAnimator objectAnimator = (ObjectAnimator) map.remove(linearLayout);
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            linearLayout.setAlpha(1.0f);
            Drawable drawable = c0018Ca.c;
            if (z) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{this.T, this.U});
                gradientDrawable.setCornerRadius(U(22));
                gradientDrawable.setStroke(U(1), Color.argb(204, 255, 255, 255));
                linearLayout.setBackground(gradientDrawable);
                linearLayout.setElevation(U(5));
                linearLayout.setForeground(drawable);
                C0005Af c0005Af = drawable instanceof C0005Af ? (C0005Af) drawable : null;
                if (c0005Af != null) {
                    ValueAnimator valueAnimator = c0005Af.r;
                    if (!valueAnimator.isStarted()) {
                        valueAnimator.start();
                    }
                }
            } else {
                C0005Af c0005Af2 = drawable instanceof C0005Af ? (C0005Af) drawable : null;
                if (c0005Af2 != null) {
                    c0005Af2.r.cancel();
                }
                linearLayout.setForeground(null);
                c0(this, linearLayout, 0, 14);
            }
            if (bool != null && !bool.equals(Boolean.valueOf(z))) {
                linearLayout.animate().scaleX(1.04f).scaleY(1.04f).setDuration(110L).withEndAction(new RunnableC0614ia(linearLayout, 2)).start();
            }
            if (z) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 1.0f, 0.82f);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat.setDuration(1500L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat.start();
                map.put(linearLayout, objectAnimatorOfFloat);
            }
        }
    }

    public final String W() {
        String str;
        if (!G0()) {
            return BuildConfig.FLAVOR;
        }
        String str2 = AbstractC0008Ai.b;
        StringBuilder sb = new StringBuilder(AbstractC0023Cf.x("\n❄ ", str2, ":\n"));
        for (C0190Vc c0190Vc : I2.c(new C0190Vc("system", new C0237a8(this, str2, 7)), new C0190Vc("global", new C0237a8(this, str2, 8)), new C0190Vc("secure", new C0237a8(this, str2, 9)))) {
            String str3 = (String) c0190Vc.a;
            try {
                str = (String) ((InterfaceC1150u6) c0190Vc.b).a();
            } catch (Throwable unused) {
                str = null;
            }
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            List listF = AbstractC0059Gf.F(new String[]{","}, str);
            ArrayList arrayList = new ArrayList(J2.h(listF, 10));
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC0059Gf.N((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            int size = arrayList2.size();
            sb.append("• " + str3 + ": ");
            sb.append(size == 0 ? "(không có)" : size + " gói (đã ẩn tên)");
            sb.append("\n");
        }
        int size2 = AbstractC1104t6.b(this).size();
        int size3 = AbstractC1104t6.a(this).size();
        if (size2 > 0) {
            sb.append("➕ thêm tay: " + size2 + " gói (đã ẩn tên)\n");
        }
        if (size3 > 0) {
            sb.append("🚫 loại trừ: " + size3 + " gói (đã ẩn tên)\n");
        }
        String string = sb.toString();
        X8.d(string, "toString(...)");
        return string;
    }

    public final void W0() {
        String str;
        LinearLayout linearLayout = this.E0;
        if (!(linearLayout instanceof LinearLayout)) {
            linearLayout = null;
        }
        View childAt = linearLayout != null ? linearLayout.getChildAt(1) : null;
        TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
        if (textView == null) {
            return;
        }
        C0026Ci c0026Ci = C0026Ci.a;
        if (!C0026Ci.g(this)) {
            str = "tắt";
        } else if (C0026Ci.f(this)) {
            boolean z = XaLogService.a;
            str = XaLogService.a ? "BẬT ✅" : "BẬT, đang khởi động…";
        } else {
            str = "⚠ cần cấp quyền";
        }
        textView.setText("Chuyển Tiểu Ái → Gemini: ".concat(str));
    }

    public final SharedPreferences X() {
        return (SharedPreferences) this.v.a();
    }

    public final LinearLayout Y(int i, int i2, int i3, int i4) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(U(18), U(18), U(18), U(18));
        b0(linearLayout, i, i2, i3, i4);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, U(7), 0, U(7));
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    public final void Y0() {
        try {
            Object systemService = getSystemService("power");
            X8.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            if (((PowerManager) systemService).isIgnoringBatteryOptimizations(getPackageName())) {
                return;
            }
            startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + getPackageName())));
        } catch (Throwable unused) {
        }
    }

    public final void Z0() {
        int i = 1;
        M0(this.I0);
        L0();
        a1(false);
        P0();
        V0();
        this.a0 = 0;
        AbstractC1246wA.a(false, null, new C0212Ya(this, 27), 31);
        List list = BlockService.b;
        if (DI.h(this)) {
            AbstractC1246wA.a(false, null, new X1(getApplicationContext(), 7), 31);
        }
        X().edit().putBoolean("cleaned", false).apply();
        try {
            AtomicBoolean atomicBoolean = AbstractC0294ba.a;
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            AbstractC0294ba.b(applicationContext, "mở app");
        } catch (Throwable unused) {
        }
        this.X = true;
        Handler handler = this.W;
        RunnableC1006r0 runnableC1006r0 = this.Y;
        handler.removeCallbacks(runnableC1006r0);
        handler.post(runnableC1006r0);
        AlertDialog alertDialog = this.b0;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
            } catch (Throwable unused2) {
            }
        }
        this.b0 = null;
        ArrayList arrayListC = T6.c(this);
        boolean z = !T6.b(this);
        boolean z2 = T6.a(this) == 0;
        if (!arrayListC.isEmpty() || z || z2) {
            int i2 = GuardJob.a;
            Qv.a(this);
            try {
                stopService(new Intent(this, (Class<?>) GuardService.class));
            } catch (Throwable unused3) {
            }
            if (!arrayListC.isEmpty()) {
                n1("Cần gỡ ứng dụng xung đột", "Các ứng dụng sau đang cài trên máy. Hãy gỡ chúng rồi mở lại HH Tool Pro:\n\n".concat(H2.q(arrayListC, "\n", null, null, new C0969q8(this, 4), 30)), new C0190Vc("Gỡ cài đặt", new C0785m8(this, arrayListC, 2)), null);
                return;
            }
            StringBuilder sb = new StringBuilder("HH Tool Pro chỉ chạy khi:\n");
            if (z) {
                sb.append("• Tiết kiệm pin: đặt \"Không hạn chế\"\n");
            }
            if (z2) {
                sb.append("• Tự khởi động: bật\n");
            }
            sb.append("\nBật xong quay lại app, hộp thoại này sẽ tự biến mất.");
            ArrayList arrayList = new ArrayList();
            if (z) {
                arrayList.add(new C0190Vc("Cài đặt pin", new X7(this, 10)));
            }
            if (z2) {
                arrayList.add(new C0190Vc("Tự khởi động", new X7(this, 11)));
            }
            String string = sb.toString();
            X8.d(string, "toString(...)");
            n1("Cần bật quyền để dùng HH Tool Pro", string, (C0190Vc) arrayList.get(0), (C0190Vc) H2.n(1, arrayList));
            return;
        }
        Context applicationContext2 = getApplicationContext();
        L7 l7 = L7.a;
        X8.b(applicationContext2);
        if (L7.i(applicationContext2)) {
            L7.e(applicationContext2);
            L7.s(applicationContext2, "mở app", true);
        } else {
            L7.w(applicationContext2, true);
        }
        z1(false);
        AbstractC1246wA.a(false, null, new X7(this, i), 31);
        K0();
        AbstractC1246wA.a(false, null, new X1(getApplicationContext(), 8), 31);
        if (X().getBoolean("vh_lock", false)) {
            List list2 = BlockService.b;
            if (!DI.h(this)) {
                DI.p(this, true);
                DI.r(this);
            }
        }
        if (X().getBoolean("guard_on", false)) {
            String str = C0784m7.a;
            if (C0784m7.d(this)) {
                s1();
            }
        }
        AbstractC1246wA.a(false, null, new C0212Ya(this, 28), 31);
        BarService barService = BarService.o;
        SharedPreferences sharedPreferencesX = X();
        X8.d(sharedPreferencesX, "<get-prefs>(...)");
        if (Wt.e(sharedPreferencesX)) {
            Wt.c(this);
        }
        C0026Ci c0026Ci = C0026Ci.a;
        if (C0026Ci.g(this) && C0026Ci.f(this)) {
            boolean z3 = XaLogService.a;
            AbstractC0422eB.a(this);
        }
        if (X().getBoolean("native_live", false)) {
            X().edit().putBoolean("native_live", false).apply();
            AbstractC1246wA.a(false, null, new C0212Ya(this, 29), 31);
        }
        if (!this.c0) {
            this.c0 = true;
            AbstractC1246wA.a(false, null, new C1106t8(this), 31);
        }
        H();
    }

    public final void a1(boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z) {
            long j = this.J0;
            if (j != 0 && jElapsedRealtime - j < 1800000) {
                return;
            }
        }
        if (!this.r) {
            runOnUiThread(new P7(this, 3));
        } else {
            this.J0 = jElapsedRealtime;
            AbstractC1246wA.a(false, null, new C0249ab(this, 2), 31);
        }
    }

    public final void b0(View view, int i, int i2, int i3, int i4) {
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.argb(i3, iRed, iGreen, iBlue), Color.argb(i4, iRed, iGreen, iBlue)});
        gradientDrawable.setCornerRadius(U(i));
        gradientDrawable.setStroke(U(1), Color.argb(204, 255, 255, 255));
        view.setBackground(gradientDrawable);
        view.setElevation(U(3));
        if (Build.VERSION.SDK_INT >= 28) {
            int i5 = this.S;
            view.setOutlineAmbientShadowColor(i5);
            view.setOutlineSpotShadowColor(i5);
        }
    }

    public final TextView b1(String str) {
        TextView textView = new TextView(this);
        SpannableString spannableString = new SpannableString("✦  ".concat(str));
        spannableString.setSpan(new ForegroundColorSpan(this.U), 0, 1, 33);
        textView.setText(spannableString);
        textView.setTextSize(11.0f);
        textView.setLetterSpacing(0.08f);
        textView.setTextColor(this.R);
        textView.setTypeface(null, 1);
        textView.setPadding(U(6), U(14), U(6), U(2));
        return textView;
    }

    public final void c1(String str) {
        TextView textView = this.s;
        if (textView == null) {
            X8.g("tvHealth");
            throw null;
        }
        textView.setText(str);
        TextView textView2 = this.s;
        if (textView2 != null) {
            textView2.setVisibility(AbstractC0131Of.h(str) ? 8 : 0);
        } else {
            X8.g("tvHealth");
            throw null;
        }
    }

    public final void d0(F6 f6) {
        Handler handler = C0025Ch.a;
        C0025Ch.c = new WeakReference(this);
        C0025Ch.j(f6);
    }

    public final void e0() {
        this.X = false;
        this.W.removeCallbacks(this.Y);
        AlertDialog alertDialog = this.b0;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
            } catch (Throwable unused) {
            }
        }
        this.b0 = null;
        try {
            t1();
        } catch (Throwable unused2) {
        }
        try {
            int i = GuardJob.a;
            Qv.a(this);
        } catch (Throwable unused3) {
        }
        try {
            stopService(new Intent(this, (Class<?>) GuardService.class));
        } catch (Throwable unused4) {
        }
        Context applicationContext = getApplicationContext();
        License license = License.a;
        X8.b(applicationContext);
        EnumC0878o9 enumC0878o9J = license.j(applicationContext);
        if (enumC0878o9J == EnumC0878o9.d || enumC0878o9J == EnumC0878o9.c) {
            AbstractC1246wA.a(false, null, new X1(applicationContext, 6), 31);
        }
        startActivity(new Intent(this, (Class<?>) LockActivity.class).addFlags(268468224));
        finish();
    }

    public final C0969q8 e1() {
        if (!d1()) {
            s0("Shizuku không chạy.\nMở app Shizuku để bật, hoặc đổi chế độ ở nút Chế độ kết nối.");
            return null;
        }
        if (Shizuku.checkSelfPermission() == 0) {
            return new C0969q8(this, 11);
        }
        runOnUiThread(new P7(this, 5));
        return null;
    }

    public final void f0(List list, boolean z) {
        TextView textView = this.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("⏳ Đang cấp quyền... 0/" + list.size() + "\n");
        AbstractC1246wA.a(false, null, new C0248aa(this, z, list), 31);
    }

    public final void g1() {
        boolean zE = Ot.e(this);
        boolean zC = Ot.c(this);
        int size = Ot.a(this).size();
        StringBuilder sb = new StringBuilder();
        sb.append(zE ? "ĐANG BẬT" : "Đang tắt");
        sb.append(" · Quyền xem app đang mở: ");
        sb.append(zC ? "đã cấp" : "CHƯA cấp");
        sb.append(" · Số app đã chọn: ");
        sb.append(size);
        String string = sb.toString();
        X8.d(string, "toString(...)");
        t0("App khó tánh", string.concat("\n\nKhi bật, HH Tool Pro theo dõi app nào đang ở trước mặt. App trong danh sách vừa mở lên thì Tuỳ chọn nhà phát triển + Gỡ lỗi USB + Gỡ lỗi không dây sẽ bị ẩn (ghi cờ sạch), thoát app đó ra 20 giây là trả lại. Khác với mục ẩn cố định ở trên: cái này tự làm theo từng lần mở app, không cần nhớ bật/tắt tay. Cần cấp quyền \"Usage access\" (xem app đang mở) một lần."), I2.c(zC ? "✅ Quyền xem app đang mở (đã cấp)" : "Cấp quyền xem app đang mở", AbstractC0023Cf.e("Chọn app cần ẩn (", size, ")"), "🏦 Tự động thêm app ngân hàng + VNeID", zE ? "✅ Luôn bật (không tắt được)" : "Bật", "🏠 Ghim lối tắt an toàn…", "↩ Trả cờ gỡ lỗi ngay"), new C0249ab(this, 7), new C0477fb(zC, this, zE));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    public final void h0(Intent intent) {
        Uri data;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            data = null;
        } else {
            int iHashCode = action.hashCode();
            if (iHashCode != -1173264947) {
                if (iHashCode == -1173171990 && action.equals("android.intent.action.VIEW")) {
                    data = intent.getData();
                } else {
                    data = null;
                }
            } else if (action.equals("android.intent.action.SEND")) {
                data = Build.VERSION.SDK_INT >= 33 ? (Uri) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class) : (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
            } else {
                data = null;
            }
        }
        if (data == null) {
            return;
        }
        intent.setAction(null);
        j0(data);
    }

    public final void h1() {
        AlertDialog alertDialogShow = new AlertDialog.Builder(this).setTitle("Thanh Gemini").setItems(new String[]{"Cử chỉ (vuốt / giữ / chạm đúp)", "Cách gọi Gemini", "Tuỳ chỉnh thanh (rộng, cao, dày, độ trong)"}, new DialogInterfaceOnClickListenerC0796ma(this, 10)).setNegativeButton("Đóng", (DialogInterface.OnClickListener) null).show();
        X8.b(alertDialogShow);
        u1(alertDialogShow);
    }

    public final PowerManager.WakeLock i0(String str) {
        try {
            Object systemService = getSystemService("power");
            X8.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, str);
            wakeLockNewWakeLock.acquire(1200000L);
            return wakeLockNewWakeLock;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void i1() {
        int i;
        int i2;
        List listC = I2.c(new C0569hb("bar_w", "Độ rộng", 40, 320, 50, "dp"), new C0569hb("bar_y", "Độ cao so với mép dưới", -40, 300, -2, "dp"), new C0569hb("bar_h", "Độ dày", 2, 24, 5, "dp"), new C0569hb("bar_alpha", "Độ trong (thấp = mờ hơn)", 0, 100, 20, "%"));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(U(24), U(8), U(24), U(0));
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i = this.h;
            i2 = this.j;
            if (!zHasNext) {
                break;
            }
            C0569hb c0569hb = (C0569hb) it.next();
            int i3 = X().getInt(c0569hb.a, c0569hb.e);
            int i4 = c0569hb.c;
            int i5 = c0569hb.d;
            int iB = Cz.b(i3, i4, i5);
            TextView textView = new TextView(this);
            textView.setTextColor(i2);
            textView.setTextSize(14.0f);
            textView.setText(c0569hb.b + ": " + iB + c0569hb.f);
            textView.setPadding(0, U(12), 0, 0);
            SeekBar seekBar = new SeekBar(this);
            seekBar.setMax(i5 - i4);
            seekBar.setProgress(iB - i4);
            seekBar.setProgressTintList(ColorStateList.valueOf(this.g));
            seekBar.setThumbTintList(ColorStateList.valueOf(i));
            seekBar.setOnSeekBarChangeListener(new C0523gb(c0569hb, textView, this, 0));
            linearLayout.addView(textView);
            linearLayout.addView(seekBar);
            arrayList.add(new C0190Vc(c0569hb, seekBar));
        }
        if (!X().getBoolean("bar_on", false)) {
            TextView textView2 = new TextView(this);
            textView2.setText("Bật thanh Gemini để xem thay đổi trực tiếp.");
            textView2.setTextColor(i2);
            textView2.setTextSize(12.0f);
            textView2.setPadding(0, U(12), 0, 0);
            linearLayout.addView(textView2);
        }
        AlertDialog alertDialogShow = new AlertDialog.Builder(this).setTitle("Tuỳ chỉnh thanh").setView(linearLayout).setNeutralButton("Mặc định", (DialogInterface.OnClickListener) null).setNegativeButton("Quay lại", new DialogInterfaceOnClickListenerC0796ma(this, 1)).show();
        X8.b(alertDialogShow);
        u1(alertDialogShow);
        Button button = alertDialogShow.getButton(-3);
        if (button != null) {
            button.setTextColor(i);
            button.setOnClickListener(new ViewOnClickListenerC0842na(0, this, arrayList));
        }
    }

    public final void j0(Uri uri) {
        String lastPathSegment;
        try {
            Cursor cursorQuery = getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    lastPathSegment = (columnIndex < 0 || !cursorQuery.moveToFirst()) ? null : cursorQuery.getString(columnIndex);
                    AbstractC0771lv.a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0771lv.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                lastPathSegment = null;
            }
        } catch (Throwable unused) {
        }
        if (lastPathSegment == null && (lastPathSegment = uri.getLastPathSegment()) == null) {
            lastPathSegment = "file";
        }
        if (AbstractC0131Of.g(lastPathSegment, true, ".ttf") || AbstractC0131Of.g(lastPathSegment, true, ".otf")) {
            k0(uri, lastPathSegment, false);
        } else {
            AbstractC1246wA.a(false, null, new C0036Ea(this, uri, lastPathSegment, 1), 31);
        }
    }

    public final void j1(final int i, final List list) {
        if (i >= list.size()) {
            w1("Đã dẫn xong " + list.size() + " ứng dụng");
            return;
        }
        C0009Ba c0009Ba = (C0009Ba) list.get(i);
        String str = (o0(c0009Ba) || m0(c0009Ba)) ? " ⭐" : BuildConfig.FLAVOR;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        int size = list.size();
        StringBuilder sb = new StringBuilder("(");
        sb.append(i + 1);
        sb.append("/");
        sb.append(size);
        sb.append(") ");
        String str2 = c0009Ba.a;
        sb.append(str2);
        sb.append(str);
        AlertDialog alertDialogCreate = builder.setTitle(sb.toString()).setMessage("Bấm \"Mở cài đặt pin\" rồi vào mục \"Tiết kiệm pin\" > chọn \"Không hạn chế\" cho " + str2 + ".\nXong thì quay lại đây, bấm \"Tiếp theo\".").setCancelable(false).setPositiveButton("Mở cài đặt pin", (DialogInterface.OnClickListener) null).setNeutralButton("Tiếp theo", new DialogInterface.OnClickListener() { // from class: qa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MainActivity mainActivity = MainActivity.K0;
                MainActivity mainActivity2 = this.a;
                X8.e(mainActivity2, "this$0");
                List list2 = list;
                X8.e(list2, "$apps");
                mainActivity2.j1(i + 1, list2);
            }
        }).setNegativeButton("Dừng lại", (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.show();
        alertDialogCreate.getButton(-1).setOnClickListener(new ViewOnClickListenerC1025ra(0, this, c0009Ba));
        u1(alertDialogCreate);
        Button button = alertDialogCreate.getButton(-3);
        if (button != null) {
            button.setTextColor(this.h);
        }
    }

    public final void k0(Uri uri, String str, boolean z) {
        if (this.n0 || P0) {
            w1("Đang xử lý một file khác, chờ xong rồi thử lại");
            return;
        }
        this.n0 = true;
        TextView textView = this.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText("Đang đọc font...\n");
        AbstractC1246wA.a(false, null, new C0162Sa(this, z, uri, str), 31);
    }

    public final void l0(Uri uri) {
        if (this.d0) {
            w1("Đang chạy, vui lòng đợi");
            return;
        }
        this.d0 = true;
        TextView textView = this.n;
        if (textView == null) {
            X8.g("tvLog");
            throw null;
        }
        textView.setText((uri != null || AbstractC0236a7.f(this)) ? "Đang đọc file (có thể mất vài chục giây)...\n" : "Đang tải Global.zip...\n");
        AbstractC1246wA.a(false, null, new C0081Ja(this, uri, 3), 31);
    }

    public final boolean m0(C0009Ba c0009Ba) {
        if (this.d.contains(c0009Ba.b)) {
            return false;
        }
        List<String> list = this.c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (String str : list) {
            if (AbstractC0059Gf.m(x0(c0009Ba.b), str, false) || AbstractC0059Gf.m(x0(c0009Ba.a), str, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean n0(C0009Ba c0009Ba) {
        if (!X8.a(c0009Ba.b, this.l0)) {
            String str = c0009Ba.b;
            if (!X8.a(str, "app.revanced.android.gms") && !X8.a(str, "com.google.android.gsf")) {
                return false;
            }
        }
        return true;
    }

    public final void n1(String str, String str2, final C0190Vc c0190Vc, final C0190Vc c0190Vc2) {
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(this).setTitle(str).setMessage(str2).setCancelable(false).setPositiveButton((CharSequence) c0190Vc.a, (DialogInterface.OnClickListener) null).setNegativeButton("Thoát", new DialogInterfaceOnClickListenerC0796ma(this, 2));
        if (c0190Vc2 != null) {
            negativeButton.setNeutralButton((CharSequence) c0190Vc2.a, (DialogInterface.OnClickListener) null);
        }
        AlertDialog alertDialogCreate = negativeButton.create();
        alertDialogCreate.show();
        final int i = 0;
        alertDialogCreate.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: oa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        C0190Vc c0190Vc3 = c0190Vc;
                        X8.e(c0190Vc3, "$a1");
                        ((InterfaceC1150u6) c0190Vc3.b).a();
                        break;
                    default:
                        MainActivity mainActivity2 = MainActivity.K0;
                        ((InterfaceC1150u6) c0190Vc.b).a();
                        break;
                }
            }
        });
        if (c0190Vc2 != null) {
            final int i2 = 1;
            alertDialogCreate.getButton(-3).setOnClickListener(new View.OnClickListener() { // from class: oa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i2) {
                        case 0:
                            MainActivity mainActivity = MainActivity.K0;
                            C0190Vc c0190Vc3 = c0190Vc2;
                            X8.e(c0190Vc3, "$a1");
                            ((InterfaceC1150u6) c0190Vc3.b).a();
                            break;
                        default:
                            MainActivity mainActivity2 = MainActivity.K0;
                            ((InterfaceC1150u6) c0190Vc2.b).a();
                            break;
                    }
                }
            });
        }
        u1(alertDialogCreate);
        Button button = alertDialogCreate.getButton(-3);
        if (button != null) {
            button.setTextColor(this.h);
        }
        this.b0 = alertDialogCreate;
    }

    public final boolean o0(C0009Ba c0009Ba) {
        return c0009Ba.d == 4 || this.b.contains(c0009Ba.b);
    }

    public final void o1() {
        String[] strArr = {"up", "hold", "double", "left", "right"};
        String[] strArr2 = {"Vuốt lên", "Giữ", "Chạm đúp", "Vuốt trái", "Vuốt phải"};
        String[] strArr3 = new String[5];
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            SharedPreferences sharedPreferencesX = X();
            String strW = AbstractC0023Cf.w("g_", strArr[i2]);
            V6 v6 = V6.a;
            String string = sharedPreferencesX.getString(strW, V6.e(strArr[i2]));
            if (string == null) {
                string = "none";
            }
            String[] strArr4 = V6.c;
            int iE = AbstractC0870o1.e(V6.b, string);
            if (iE < 0) {
                iE = 0;
            }
            strArr3[i2] = AbstractC0023Cf.h(strArr2[i2], "  →  ", strArr4[iE]);
        }
        AlertDialog alertDialogShow = new AlertDialog.Builder(this).setTitle("Cử chỉ trên thanh").setItems(strArr3, new DialogInterfaceOnClickListenerC1163ua(this, strArr2, strArr, i)).setNegativeButton("Quay lại", new DialogInterfaceOnClickListenerC0796ma(this, 9)).show();
        X8.b(alertDialogShow);
        u1(alertDialogShow);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        int i3 = 1;
        super.onActivityResult(i, i2, intent);
        int i4 = 0;
        if (i == this.k0) {
            if (i2 != -1 || intent == null) {
                w1("Bạn đã từ chối ghi màn hình");
                return;
            }
            boolean z = PairScreenService.j;
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            Intent intentPutExtra = new Intent(applicationContext, (Class<?>) PairScreenService.class).putExtra("rc", i2).putExtra("data", intent);
            X8.d(intentPutExtra, "putExtra(...)");
            applicationContext.startForegroundService(intentPutExtra);
            s0("Đang đọc mã tự động. Mở Gỡ lỗi không dây > Ghép nối thiết bị bằng mã ghép nối, app tự đọc mã và ghép nối.");
            AbstractC1005qz.a(this, 0);
            return;
        }
        if (i2 != -1 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        if (i == this.e0) {
            AbstractC1246wA.a(false, null, new C0081Ja(this, data, i4), 31);
            return;
        }
        if (i == this.f0) {
            AbstractC1246wA.a(false, null, new C0081Ja(this, data, 2), 31);
            return;
        }
        if (i == this.g0) {
            j0(data);
            return;
        }
        if (i == this.h0) {
            TextView textView = this.n;
            if (textView == null) {
                X8.g("tvLog");
                throw null;
            }
            textView.setText("Đang chép APK (khoảng 75 MB)...\n");
            AbstractC1246wA.a(false, null, new C0081Ja(this, data, 5), 31);
            return;
        }
        if (i == this.i0) {
            l0(data);
            return;
        }
        if (i == this.j0) {
            if (this.o0) {
                w1("Đang xử lý backup");
                return;
            }
            this.o0 = true;
            TextView textView2 = this.n;
            if (textView2 == null) {
                X8.g("tvLog");
                throw null;
            }
            textView2.setText("Đang đọc backup Themes (có thể mất vài chục giây)...\n");
            AbstractC1246wA.a(false, null, new C0081Ja(this, data, i3), 31);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x10ff  */
    /* JADX WARN: Code duplicated, block: B:102:0x1106  */
    /* JADX WARN: Code duplicated, block: B:104:0x110d  */
    /* JADX WARN: Code duplicated, block: B:106:0x1114  */
    /* JADX WARN: Code duplicated, block: B:108:0x111b  */
    /* JADX WARN: Code duplicated, block: B:110:0x1122  */
    /* JADX WARN: Code duplicated, block: B:112:0x1129  */
    /* JADX WARN: Code duplicated, block: B:114:0x1130  */
    /* JADX WARN: Code duplicated, block: B:124:0x1072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x038f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0396  */
    /* JADX WARN: Code duplicated, block: B:45:0x0403 A[LOOP:0: B:43:0x03fd->B:45:0x0403, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:58:0x0796  */
    /* JADX WARN: Code duplicated, block: B:60:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0974  */
    /* JADX WARN: Code duplicated, block: B:64:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:69:0x0c7b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0ca2  */
    /* JADX WARN: Code duplicated, block: B:73:0x0ca4  */
    /* JADX WARN: Code duplicated, block: B:77:0x0d7e A[LOOP:1: B:75:0x0d78->B:77:0x0d7e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0e7c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0e86  */
    /* JADX WARN: Code duplicated, block: B:85:0x0fbf  */
    /* JADX WARN: Code duplicated, block: B:87:0x0fc8 A[LOOP:2: B:83:0x0fb9->B:87:0x0fc8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x10d5  */
    /* JADX WARN: Code duplicated, block: B:94:0x10ef  */
    /* JADX WARN: Code duplicated, block: B:96:0x10f5  */
    /* JADX WARN: Code duplicated, block: B:98:0x10fa  */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        EditText editText;
        long j;
        LinearLayout linearLayout;
        EditText editText2;
        EditText editText3;
        ArrayList arrayList;
        C0102Ld c0102Ld;
        LinearLayout linearLayout2;
        String str;
        LinearLayout linearLayoutZ;
        View view;
        View view2;
        View view3;
        int i;
        TextView textView;
        LinearLayout linearLayout3;
        LinearLayout linearLayoutY;
        LinearLayout linearLayoutZ2;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        LinearLayout linearLayoutZ3;
        View view4;
        EditText editText4;
        final int i2;
        final int i3;
        ScrollView scrollViewC0;
        LinearLayout linearLayoutZ4;
        View view5;
        int i4;
        int i5;
        int i6;
        List listC;
        FrameLayout frameLayout;
        int i7;
        Iterator it;
        final LinearLayout linearLayout6;
        final RunnableC0614ia runnableC0614ia;
        ScrollView scrollView;
        TextView textView2;
        TextView textView3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        LinearLayout linearLayout7;
        final ArrayList arrayList4;
        FrameLayout frameLayout2;
        Iterator it2;
        final int i8;
        TextView textView4;
        Object next;
        int i9;
        int i10 = 6;
        final int i11 = 2;
        final int i12 = 0;
        super.onCreate(bundle);
        C0025Ch.b(this, false);
        if (bundle == null) {
            getWindow().getDecorView().post(new P7(this, i10));
        }
        getWindow().setStatusBarColor(this.i);
        getWindow().setNavigationBarColor(this.f);
        getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 8208);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(1);
        linearLayout8.setBackground(I0());
        LinearLayout linearLayout9 = new LinearLayout(this);
        linearLayout9.setOrientation(0);
        linearLayout9.setGravity(16);
        linearLayout9.setPadding(U(20), U(10), U(20), U(8));
        ImageView imageView = new ImageView(linearLayout9.getContext());
        imageView.setImageResource(com.hh1059.hhtoolpro.R.drawable.ic_hh_logo);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(U(48), U(48));
        layoutParams.setMargins(0, 0, U(12), 0);
        imageView.setLayoutParams(layoutParams);
        T0(this, imageView, 0.9f, 2);
        MA.d(imageView);
        linearLayout9.addView(imageView);
        TextView textView5 = new TextView(linearLayout9.getContext());
        textView5.setText("HH Tool Pro");
        textView5.setTextSize(22.0f);
        textView5.setTextColor(this.j);
        textView5.setTypeface(null, 1);
        MA.e(textView5, -2079361, -37987, -4883457);
        textView5.setGravity(17);
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: ga
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference failed for: r10v4, types: [F6, i9] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                switch (i11) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.b;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.y.c(1);
                        break;
                    case 1:
                        MainActivity mainActivity3 = MainActivity.K0;
                        MainActivity mainActivity4 = this.b;
                        X8.e(mainActivity4, "this$0");
                        AbstractC1246wA.a(false, null, new C0212Ya(mainActivity4, 26), 31);
                        break;
                    default:
                        MainActivity mainActivity5 = MainActivity.K0;
                        MainActivity mainActivity6 = this.b;
                        X8.e(mainActivity6, "this$0");
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        int i13 = jUptimeMillis - mainActivity6.y0 < 1200 ? mainActivity6.x0 + 1 : 1;
                        mainActivity6.x0 = i13;
                        mainActivity6.y0 = jUptimeMillis;
                        if (i13 >= 7) {
                            mainActivity6.x0 = 0;
                            boolean zG0 = true ^ mainActivity6.G0();
                            mainActivity6.X().edit().putBoolean("owner_log", zG0).apply();
                            LinearLayout linearLayout10 = mainActivity6.t0;
                            if (linearLayout10 != null) {
                                linearLayout10.setVisibility(zG0 ? 0 : 8);
                            }
                            LinearLayout linearLayout11 = mainActivity6.u0;
                            if (linearLayout11 != null) {
                                linearLayout11.setVisibility(zG0 ? 0 : 8);
                            }
                            LinearLayout linearLayout12 = mainActivity6.v0;
                            if (linearLayout12 != null) {
                                linearLayout12.setVisibility(zG0 ? 0 : 8);
                            }
                            Iterator it3 = mainActivity6.w0.iterator();
                            while (it3.hasNext()) {
                                ((View) it3.next()).setVisibility(zG0 ? 0 : 8);
                            }
                            mainActivity6.w1(zG0 ? "Chế độ chủ app: BẬT (hiện mọi log và mục ẩn)" : "Chế độ chủ app: TẮT (ẩn log và mục ẩn)");
                            break;
                        }
                        break;
                }
            }
        });
        textView5.setPadding(U(20), U(8), U(20), U(8));
        q0(textView5, 30);
        AbstractC0239aA.a(textView5, 30, this.U, true);
        textView5.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout9.addView(textView5);
        View view6 = new View(linearLayout9.getContext());
        view6.setLayoutParams(new LinearLayout.LayoutParams(0, 1, 1.0f));
        linearLayout9.addView(view6);
        TextView textView6 = new TextView(linearLayout9.getContext());
        textView6.setText("✓ Bản quyền");
        textView6.setTextSize(12.0f);
        textView6.setTextColor(this.Q);
        textView6.setPadding(U(12), U(6), U(12), U(6));
        q0(textView6, 18);
        linearLayout9.addView(textView6);
        TextView textView7 = new TextView(this);
        textView7.setTextSize(15.0f);
        textView7.setTextColor(this.j);
        textView7.setTypeface(null, 1);
        this.o = textView7;
        TextView textView8 = new TextView(this);
        textView8.setTextSize(12.0f);
        textView8.setTextColor(this.R);
        textView8.setPadding(0, U(6), 0, U(4));
        textView8.setVisibility(8);
        this.s = textView8;
        X8.e(this, "ctx");
        X5 x5 = new X5(this);
        x5.setHGap(U(6));
        x5.setVGap(U(6));
        x5.setPadding(0, U(8), 0, U(2));
        this.J = x5;
        LinearLayout linearLayout10 = new LinearLayout(this);
        linearLayout10.setOrientation(1);
        this.t = linearLayout10;
        EditText editText5 = new EditText(this);
        editText5.setHint("Tìm ứng dụng...");
        editText5.setSingleLine();
        editText5.setTextSize(15.0f);
        editText5.setTextColor(this.j);
        editText5.setHintTextColor(this.R);
        editText5.setPadding(U(18), U(12), U(18), U(12));
        StateListAnimator stateListAnimator = null;
        b0(editText5, 26, -1, 230, 175);
        TextView textView9 = new TextView(this);
        textView9.setText("Chưa chọn ứng dụng");
        textView9.setTextSize(13.0f);
        textView9.setTextColor(this.R);
        textView9.setPadding(0, U(2), 0, U(10));
        this.m = textView9;
        TextView textView10 = new TextView(this);
        textView10.setTextColor(this.j);
        textView10.setTextSize(12.0f);
        textView10.setPadding(0, U(4), 0, U(4));
        this.n = textView10;
        K0 = this;
        boolean z = M0;
        String str2 = BuildConfig.FLAVOR;
        if (!z || L0.length() <= 0) {
            if (X().getBoolean("ot_run", false)) {
                TextView textView11 = this.n;
                if (textView11 == null) {
                    X8.g("tvLog");
                    throw null;
                }
                String string = X().getString("ot_last", BuildConfig.FLAVOR);
                if (string == null) {
                    string = BuildConfig.FLAVOR;
                }
                textView11.setText("⚠ Tối ưu 1 nhấn lần trước bị ngắt vì app bị đóng. Dừng ở:\n".concat(string));
                Handler handler = AbstractC0061Gh.a;
                String string2 = X().getString("ot_last", BuildConfig.FLAVOR);
                if (string2 == null) {
                    string2 = BuildConfig.FLAVOR;
                }
                X8.e(this, "c");
                try {
                    SharedPreferences sharedPreferences = getSharedPreferences("usage_watch", 0);
                    long j2 = sharedPreferences.getLong("cur_start", 0L);
                    if (j2 > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                        editText = editText5;
                        try {
                            j = jCurrentTimeMillis / ((long) 1000);
                        } catch (Throwable unused) {
                        }
                    } else {
                        editText = editText5;
                        j = -1;
                    }
                    AbstractC0061Gh.c(this, "bi_ngat", AbstractC1210vb.c(new C0190Vc("dur", String.valueOf(j)), new C0190Vc("step", AbstractC0061Gh.b(string2))));
                    sharedPreferences.edit().putLong("cur_start", 0L).apply();
                } catch (Throwable unused2) {
                    editText = editText5;
                }
                X().edit().putBoolean("ot_run", false).apply();
            }
            EditText editText6 = new EditText(this);
            editText6.setHint("Mã ghép nối 6 số");
            editText6.setTextSize(22.0f);
            editText6.setTextColor(this.j);
            editText6.setInputType(2);
            editText6.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
            this.z = editText6;
            EditText editText7 = new EditText(this);
            editText7.setHint("Cổng (tự điền, khớp dòng IP & Port trong Cài đặt)");
            editText7.setTextSize(16.0f);
            editText7.setTextColor(this.j);
            editText7.setInputType(2);
            editText7.setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
            this.A = editText7;
            linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setVisibility(8);
            linearLayout.setPadding(0, U(10), 0, 0);
            TextView textView12 = new TextView(this);
            textView12.setText("Ghép nối ADB: gõ mã 6 số trong hộp Cài đặt vào đây");
            textView12.setTextSize(14.0f);
            textView12.setTextColor(this.j);
            linearLayout.addView(textView12);
            editText2 = this.z;
            if (editText2 != null) {
                X8.g("etCode");
                throw null;
            }
            linearLayout.addView(editText2);
            editText3 = this.A;
            if (editText3 != null) {
                X8.g("etPort");
                throw null;
            }
            linearLayout.addView(editText3);
            linearLayout.addView(Q("Ghép nối", new X7(this, 13)));
            linearLayout.addView(Q("Đọc mã tự động (ghi màn hình)", new X7(this, 14)));
            this.x = linearLayout;
            arrayList = new ArrayList();
            c0102Ld = new C0102Ld();
            c0102Ld.b = C0832n9.e;
            linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            for (C0190Vc c0190Vc : I2.c(AA.a("user", "Của tôi"), AA.a("social", "Mạng xã hội"), AA.a("bank", "Ngân hàng"), AA.a("all", "Tất cả"))) {
                String str3 = (String) c0190Vc.a;
                String str4 = (String) c0190Vc.b;
                Button button = new Button(this);
                button.setText(str4);
                button.setAllCaps(false);
                button.setTextColor(this.j);
                button.setStateListAnimator(stateListAnimator);
                button.setTextSize(13.0f);
                T0(this, button, 0.0f, 3);
                button.setPadding(U(16), 0, U(16), 0);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, U(38));
                layoutParams2.setMargins(0, 0, U(8), 0);
                button.setLayoutParams(layoutParams2);
                button.setOnClickListener(new ViewOnClickListenerC1332y4(this, str3, c0102Ld, arrayList, 1));
                arrayList.add(AA.a(str3, button));
                linearLayout2.addView(button);
                str2 = str2;
                stateListAnimator = null;
            }
            str = str2;
            A0(arrayList, this);
            linearLayoutZ = Z(this);
            TextView textView13 = new TextView(linearLayoutZ.getContext());
            textView13.setText("Trạng thái kết nối");
            textView13.setTextSize(12.0f);
            textView13.setTextColor(this.R);
            linearLayoutZ.addView(textView13);
            view = this.o;
            if (view != null) {
                X8.g("tvStatus");
                throw null;
            }
            linearLayoutZ.addView(view);
            view2 = this.J;
            if (view2 != null) {
                X8.g("chipFlow");
                throw null;
            }
            linearLayoutZ.addView(view2);
            view3 = this.s;
            if (view3 != null) {
                X8.g("tvHealth");
                throw null;
            }
            linearLayoutZ.addView(view3);
            Button buttonQ0 = Q0("Kết nối ADB", true, true, new C0212Ya(this, 21));
            this.q = buttonQ0;
            if (this.r) {
                i = 8;
            } else {
                i = 0;
            }
            buttonQ0.setVisibility(i);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, U(46));
            layoutParams3.setMargins(0, U(10), 0, 0);
            buttonQ0.setLayoutParams(layoutParams3);
            linearLayoutZ.addView(buttonQ0);
            TextView textView14 = new TextView(linearLayoutZ.getContext());
            textView14.setText("Ghép nối, không cần wifi, App khó tánh  ›");
            textView14.setTextSize(13.0f);
            textView14.setTextColor(this.h);
            textView14.setPadding(0, U(12), 0, U(2));
            textView14.setOnClickListener(new View.OnClickListener(this) { // from class: ga
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                /* JADX WARN: Type inference failed for: r10v4, types: [F6, i9] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    switch (i12) {
                        case 0:
                            MainActivity mainActivity = MainActivity.K0;
                            MainActivity mainActivity2 = this.b;
                            X8.e(mainActivity2, "this$0");
                            mainActivity2.y.c(1);
                            break;
                        case 1:
                            MainActivity mainActivity3 = MainActivity.K0;
                            MainActivity mainActivity4 = this.b;
                            X8.e(mainActivity4, "this$0");
                            AbstractC1246wA.a(false, null, new C0212Ya(mainActivity4, 26), 31);
                            break;
                        default:
                            MainActivity mainActivity5 = MainActivity.K0;
                            MainActivity mainActivity6 = this.b;
                            X8.e(mainActivity6, "this$0");
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            int i13 = jUptimeMillis - mainActivity6.y0 < 1200 ? mainActivity6.x0 + 1 : 1;
                            mainActivity6.x0 = i13;
                            mainActivity6.y0 = jUptimeMillis;
                            if (i13 >= 7) {
                                mainActivity6.x0 = 0;
                                boolean zG0 = true ^ mainActivity6.G0();
                                mainActivity6.X().edit().putBoolean("owner_log", zG0).apply();
                                LinearLayout linearLayout11 = mainActivity6.t0;
                                if (linearLayout11 != null) {
                                    linearLayout11.setVisibility(zG0 ? 0 : 8);
                                }
                                LinearLayout linearLayout12 = mainActivity6.u0;
                                if (linearLayout12 != null) {
                                    linearLayout12.setVisibility(zG0 ? 0 : 8);
                                }
                                LinearLayout linearLayout13 = mainActivity6.v0;
                                if (linearLayout13 != null) {
                                    linearLayout13.setVisibility(zG0 ? 0 : 8);
                                }
                                Iterator it3 = mainActivity6.w0.iterator();
                                while (it3.hasNext()) {
                                    ((View) it3.next()).setVisibility(zG0 ? 0 : 8);
                                }
                                mainActivity6.w1(zG0 ? "Chế độ chủ app: BẬT (hiện mọi log và mục ẩn)" : "Chế độ chủ app: TẮT (ẩn log và mục ẩn)");
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayoutZ.addView(textView14);
            textView = new TextView(this);
            textView.setText("💊 Gỡ app rác");
            textView.setTextSize(13.0f);
            textView.setTypeface(null, 1);
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setPadding(U(16), U(8), U(16), U(8));
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{this.T, this.U});
            gradientDrawable.setCornerRadius(U(20));
            textView.setBackground(gradientDrawable);
            textView.setElevation(U(3));
            textView.setVisibility(8);
            textView.setOnTouchListener(new ViewOnTouchListenerC0934pa(0.94f, 0.92f, this));
            final int i13 = 1;
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: ga
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                /* JADX WARN: Type inference failed for: r10v4, types: [F6, i9] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    switch (i13) {
                        case 0:
                            MainActivity mainActivity = MainActivity.K0;
                            MainActivity mainActivity2 = this.b;
                            X8.e(mainActivity2, "this$0");
                            mainActivity2.y.c(1);
                            break;
                        case 1:
                            MainActivity mainActivity3 = MainActivity.K0;
                            MainActivity mainActivity4 = this.b;
                            X8.e(mainActivity4, "this$0");
                            AbstractC1246wA.a(false, null, new C0212Ya(mainActivity4, 26), 31);
                            break;
                        default:
                            MainActivity mainActivity5 = MainActivity.K0;
                            MainActivity mainActivity6 = this.b;
                            X8.e(mainActivity6, "this$0");
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            int i14 = jUptimeMillis - mainActivity6.y0 < 1200 ? mainActivity6.x0 + 1 : 1;
                            mainActivity6.x0 = i14;
                            mainActivity6.y0 = jUptimeMillis;
                            if (i14 >= 7) {
                                mainActivity6.x0 = 0;
                                boolean zG0 = true ^ mainActivity6.G0();
                                mainActivity6.X().edit().putBoolean("owner_log", zG0).apply();
                                LinearLayout linearLayout11 = mainActivity6.t0;
                                if (linearLayout11 != null) {
                                    linearLayout11.setVisibility(zG0 ? 0 : 8);
                                }
                                LinearLayout linearLayout12 = mainActivity6.u0;
                                if (linearLayout12 != null) {
                                    linearLayout12.setVisibility(zG0 ? 0 : 8);
                                }
                                LinearLayout linearLayout13 = mainActivity6.v0;
                                if (linearLayout13 != null) {
                                    linearLayout13.setVisibility(zG0 ? 0 : 8);
                                }
                                Iterator it3 = mainActivity6.w0.iterator();
                                while (it3.hasNext()) {
                                    ((View) it3.next()).setVisibility(zG0 ? 0 : 8);
                                }
                                mainActivity6.w1(zG0 ? "Chế độ chủ app: BẬT (hiện mọi log và mục ẩn)" : "Chế độ chủ app: TẮT (ẩn log và mục ẩn)");
                                break;
                            }
                            break;
                    }
                }
            });
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.setMargins(U(2), U(4), 0, U(4));
            textView.setLayoutParams(layoutParams4);
            this.H0 = textView;
            TextView textViewZ0 = z0(this, "🖼 Gallery & Thời tiết global", new X7(this, 21));
            TextView textViewZ1 = z0(this, "🗑 Xoá file Global", new X7(this, 20));
            this.F0 = textViewZ0;
            this.G0 = textViewZ1;
            linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(0);
            linearLayout3.setClipChildren(false);
            linearLayout3.setClipToPadding(false);
            linearLayout3.addView(textViewZ0);
            linearLayout3.addView(textViewZ1);
            L0();
            linearLayoutY = Y(28, Color.parseColor("#FF96C3"), 45, 30);
            linearLayoutY.setClipChildren(false);
            linearLayoutY.setClipToPadding(false);
            linearLayoutY.setForeground(new C0738l7(U(28), U(1) * 1.5f, new int[]{-37987, -3561217, -18801, -37987}));
            LinearLayout linearLayout11 = new LinearLayout(linearLayoutY.getContext());
            linearLayout11.setOrientation(0);
            linearLayout11.setGravity(16);
            TextView textView15 = new TextView(linearLayout11.getContext());
            textView15.setText("⚡");
            textView15.setTextSize(24.0f);
            textView15.setGravity(17);
            b0(textView15, 18, -1, 240, 200);
            textView15.setLayoutParams(new LinearLayout.LayoutParams(U(52), U(52)));
            linearLayout11.addView(textView15);
            LinearLayout linearLayout12 = new LinearLayout(linearLayout11.getContext());
            linearLayout12.setOrientation(1);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams5.setMargins(U(14), 0, 0, 0);
            linearLayout12.setLayoutParams(layoutParams5);
            TextView textView16 = new TextView(linearLayout12.getContext());
            textView16.setText("Tối ưu 1 nhấn");
            textView16.setTextSize(18.0f);
            textView16.setTextColor(this.j);
            textView16.setTypeface(null, 1);
            linearLayout12.addView(textView16);
            TextView textView17 = new TextView(linearLayout12.getContext());
            textView17.setText("Quyền + pin + Google + Việt hoá");
            textView17.setTextSize(13.0f);
            textView17.setTextColor(this.R);
            linearLayout12.addView(textView17);
            linearLayout11.addView(linearLayout12);
            linearLayoutY.addView(linearLayout11);
            FrameLayout frameLayout3 = new FrameLayout(linearLayoutY.getContext());
            frameLayout3.setClipChildren(false);
            frameLayout3.setClipToPadding(false);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, U(76));
            layoutParams6.setMargins(-U(12), U(8), -U(12), -U(10));
            frameLayout3.setLayoutParams(layoutParams6);
            frameLayout3.setBackground(new C0282b7(Color.parseColor("#FF6B9D"), U(26), U(12), U(5), 9, 13));
            Button buttonQ1 = Q0("Chạy ngay", true, true, new X7(this, 22));
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, U(52));
            layoutParams7.setMargins(U(12), U(12), U(12), 0);
            buttonQ1.setLayoutParams(layoutParams7);
            frameLayout3.addView(buttonQ1);
            linearLayoutY.addView(frameLayout3);
            linearLayoutZ2 = Z(this);
            linearLayoutZ2.setVisibility(8);
            TextView textView18 = new TextView(linearLayoutZ2.getContext());
            textView18.setText("Đã cấp (chạm để cấp lại, nhấn giữ để bỏ)");
            textView18.setTextSize(13.0f);
            textView18.setTextColor(this.R);
            textView18.setPadding(0, 0, 0, U(8));
            linearLayoutZ2.addView(textView18);
            linearLayout4 = this.t;
            if (linearLayout4 != null) {
                X8.g("pinnedBox");
                throw null;
            }
            linearLayoutZ2.addView(linearLayout4);
            linearLayout5 = new LinearLayout(this);
            linearLayout5.setOrientation(1);
            linearLayoutZ3 = Z(this);
            TextView textView19 = new TextView(linearLayoutZ3.getContext());
            textView19.setText("Cấp quyền cho ứng dụng");
            textView19.setTextSize(16.0f);
            textView19.setTextColor(this.j);
            textView19.setTypeface(null, 1);
            linearLayoutZ3.addView(textView19);
            view4 = this.m;
            if (view4 != null) {
                X8.g("tvSelected");
                throw null;
            }
            linearLayoutZ3.addView(view4);
            editText4 = editText;
            linearLayoutZ3.addView(editText4);
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(linearLayoutZ3.getContext());
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            horizontalScrollView.setPadding(0, U(10), 0, U(6));
            horizontalScrollView.addView(linearLayout2);
            linearLayoutZ3.addView(horizontalScrollView);
            linearLayoutZ3.addView(linearLayout5);
            View viewR0 = R0(this, "Cấp full quyền cho app đã chọn", true, new C0212Ya(this, 19));
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, U(50));
            layoutParams8.setMargins(0, U(10), 0, 0);
            viewR0.setLayoutParams(layoutParams8);
            linearLayoutZ3.addView(viewR0);
            View viewR1 = R0(this, "Mở cài đặt pin (ưu tiên MXH & ngân hàng)", false, new C0212Ya(this, 20));
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, U(50));
            layoutParams9.setMargins(0, U(8), 0, 0);
            viewR1.setLayoutParams(layoutParams9);
            linearLayoutZ3.addView(viewR1);
            i2 = 2;
            LinearLayout linearLayoutA0 = a0(this, "🔁", "Chuyển Tiểu Ái → Gemini", null, false, new C0212Ya(this, 22), 60);
            this.E0 = linearLayoutA0;
            W0();
            i3 = 3;
            View[] viewArr = (View[]) AbstractC0870o1.c(new View[]{linearLayoutZ, textView, linearLayout3, linearLayoutY, linearLayoutA0, a0(this, "📞", "Calls Zalo", "Giữ Thông báo nổi và Rung của Zalo Calls", false, new X7(this, 15), 44), linearLayoutZ2, linearLayoutZ3}).toArray(new View[0]);
            scrollViewC0 = C0(this, (View[]) Arrays.copyOf(viewArr, viewArr.length));
            linearLayoutZ4 = Z(this);
            View viewQ0 = Q0("Kết nối ADB", true, true, new X7(this, 16));
            viewQ0.setLayoutParams(new LinearLayout.LayoutParams(-1, U(50)));
            linearLayoutZ4.addView(viewQ0);
            LinearLayout linearLayout13 = new LinearLayout(linearLayoutZ4.getContext());
            final int i14 = 0;
            linearLayout13.setOrientation(0);
            linearLayout13.setPadding(0, U(8), 0, 0);
            View viewR2 = R0(this, "Ghép nối ADB", false, new X7(this, 17));
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, U(46), 1.0f);
            layoutParams10.setMargins(0, 0, U(4), 0);
            viewR2.setLayoutParams(layoutParams10);
            linearLayout13.addView(viewR2);
            View viewR3 = R0(this, "Không cần wifi", false, new X7(this, 18));
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, U(46), 1.0f);
            layoutParams11.setMargins(U(4), 0, 0, 0);
            viewR3.setLayoutParams(layoutParams11);
            linearLayout13.addView(viewR3);
            linearLayoutZ4.addView(linearLayout13);
            Button buttonR0 = R0(this, str, false, new X7(this, 19));
            this.p = buttonR0;
            buttonR0.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view7) {
                    switch (i14) {
                        case 0:
                            MainActivity mainActivity = MainActivity.K0;
                            MainActivity mainActivity2 = this.b;
                            X8.e(mainActivity2, "this$0");
                            mainActivity2.g1();
                            break;
                        case 1:
                            MainActivity mainActivity3 = MainActivity.K0;
                            MainActivity mainActivity4 = this.b;
                            X8.e(mainActivity4, "this$0");
                            F2 f2 = F2.a;
                            try {
                                Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                                X8.d(intentAddFlags, "addFlags(...)");
                                mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                            } catch (Throwable unused3) {
                                f2.g("shareLog", "không gửi được");
                            }
                            break;
                        case 2:
                            MainActivity mainActivity5 = this.b;
                            X8.e(mainActivity5, "this$0");
                            MainActivity mainActivity6 = MainActivity.K0;
                            boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                            mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                            mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                            break;
                        default:
                            MainActivity mainActivity7 = this.b;
                            X8.e(mainActivity7, "this$0");
                            MainActivity mainActivity8 = MainActivity.K0;
                            mainActivity7.r1(null);
                            break;
                    }
                    return true;
                    return true;
                }
            });
            LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, U(46));
            layoutParams12.setMargins(0, U(8), 0, 0);
            buttonR0.setLayoutParams(layoutParams12);
            linearLayoutZ4.addView(buttonR0);
            K0();
            view5 = this.x;
            if (view5 != null) {
                X8.g("pairBox");
                throw null;
            }
            linearLayoutZ4.addView(view5);
            View viewD0 = D0(this, "Kết nối", "ADB, máy chủ shell, chế độ kết nối");
            View viewB1 = b1("KẾT NỐI NHANH");
            View viewB2 = b1("MÁY CHỦ & CHẾ ĐỘ");
            View viewA0 = a0(this, "🖥", "Máy chủ shell", "Bật / tắt máy chủ shell của HH Tool Pro", false, new X7(this, 23), 44);
            H0(viewA0);
            View viewA1 = a0(this, "🛡", "Giữ kết nối & chế độ", "Tự bật máy chủ, chọn Shizuku / ADB / máy chủ", false, new X7(this, 24), 44);
            H0(viewA1);
            ScrollView scrollViewC1 = C0(this, viewD0, viewB1, linearLayoutZ4, viewB2, viewA0, viewA1, a0(this, "🩺", "Chẩn đoán & đồng bộ", "FCM, đồng bộ tài khoản, hãng máy", false, new X7(this, 25), 44));
            LinearLayout linearLayoutD0 = D0(this, "Gemini", "Thanh cử chỉ, Circle to Search");
            LinearLayout linearLayoutA1 = a0(this, "🤖", "Thanh Gemini", "…", false, new X7(this, 27), 44);
            this.z0 = linearLayoutA1;
            LinearLayout linearLayoutA2 = a0(this, "🔍", "Thanh Circle to Search", "…", false, new X7(this, 28), 44);
            this.A0 = linearLayoutA2;
            LinearLayout linearLayoutA3 = a0(this, "🎮", "Tự ẩn khi xem YouTube / chơi game", "…", false, new X7(this, 29), 44);
            this.B0 = linearLayoutA3;
            linearLayoutA3.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view7) {
                    switch (i2) {
                        case 0:
                            MainActivity mainActivity = MainActivity.K0;
                            MainActivity mainActivity2 = this.b;
                            X8.e(mainActivity2, "this$0");
                            mainActivity2.g1();
                            break;
                        case 1:
                            MainActivity mainActivity3 = MainActivity.K0;
                            MainActivity mainActivity4 = this.b;
                            X8.e(mainActivity4, "this$0");
                            F2 f2 = F2.a;
                            try {
                                Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                                X8.d(intentAddFlags, "addFlags(...)");
                                mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                            } catch (Throwable unused3) {
                                f2.g("shareLog", "không gửi được");
                            }
                            break;
                        case 2:
                            MainActivity mainActivity5 = this.b;
                            X8.e(mainActivity5, "this$0");
                            MainActivity mainActivity6 = MainActivity.K0;
                            boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                            mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                            mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                            break;
                        default:
                            MainActivity mainActivity7 = this.b;
                            X8.e(mainActivity7, "this$0");
                            MainActivity mainActivity8 = MainActivity.K0;
                            mainActivity7.r1(null);
                            break;
                    }
                    return true;
                    return true;
                }
            });
            LinearLayout linearLayoutA4 = a0(this, "🧭", "Ẩn thanh điều hướng", "…", false, new C0212Ya(this, 0), 44);
            this.C0 = linearLayoutA4;
            linearLayoutA4.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view7) {
                    switch (i3) {
                        case 0:
                            MainActivity mainActivity = MainActivity.K0;
                            MainActivity mainActivity2 = this.b;
                            X8.e(mainActivity2, "this$0");
                            mainActivity2.g1();
                            break;
                        case 1:
                            MainActivity mainActivity3 = MainActivity.K0;
                            MainActivity mainActivity4 = this.b;
                            X8.e(mainActivity4, "this$0");
                            F2 f2 = F2.a;
                            try {
                                Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                                X8.d(intentAddFlags, "addFlags(...)");
                                mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                            } catch (Throwable unused3) {
                                f2.g("shareLog", "không gửi được");
                            }
                            break;
                        case 2:
                            MainActivity mainActivity5 = this.b;
                            X8.e(mainActivity5, "this$0");
                            MainActivity mainActivity6 = MainActivity.K0;
                            boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                            mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                            mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                            break;
                        default:
                            MainActivity mainActivity7 = this.b;
                            X8.e(mainActivity7, "this$0");
                            MainActivity mainActivity8 = MainActivity.K0;
                            mainActivity7.r1(null);
                            break;
                    }
                    return true;
                    return true;
                }
            });
            ScrollView scrollViewC2 = C0(this, linearLayoutD0, linearLayoutA1, linearLayoutA2, linearLayoutA3, linearLayoutA4, a0(this, "🎛", "Tuỳ chỉnh thanh", "Cử chỉ, kích thước, độ trong", false, new C0212Ya(this, 1), 44), a0(this, "⚙", "Cài đặt & thử Gemini", "Thử gọi, Circle to Search, trợ lý", false, new X7(this, 26), 44));
            LinearLayout linearLayoutD1 = D0(this, "Theme & Việt hoá", "Việt hoá, nhập MTZ / font, chống reset");
            LinearLayout linearLayoutA5 = a0(this, "🇻🇳", "Việt hoá ngay", "Áp giao diện tiếng Việt", true, new C0212Ya(this, 12), 12);
            LinearLayout linearLayoutA6 = a0(this, "🎨", "Chỉnh theme sáng / tối", "Sửa màu, bo, kính; xuất file ra Download", false, new C0212Ya(this, 13), 44);
            this.v0 = linearLayoutA6;
            if (G0()) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            linearLayoutA6.setVisibility(i4);
            TextView textViewB1 = b1("Mục tiêu việt hoá");
            LinearLayout linearLayoutW0 = w0("✅", "Hệ thống + Biểu tượng", "Thành phần hệ thống và icon app, không kéo hình nền", true);
            LinearLayout linearLayoutW1 = w0("⚪", "Chỉ hệ thống", "Chỉ thành phần hệ thống, không đổi icon, không kéo hình nền", false);
            LinearLayout linearLayoutA7 = a0(this, "📥", "Nhập theme / font / backup", "MTZ, font .ttf, backup Themes", false, new C0212Ya(this, 14), 44);
            View viewA2 = a0(this, "🌐", "Đặt ngôn ngữ vi-VN", "Đổi ngôn ngữ hệ thống", false, new C0212Ya(this, 15), 44);
            View viewA3 = a0(this, "📌", "Lưu mốc", "Bấm khi chữ đang đúng tiếng Việt", false, new C0212Ya(this, 16), 44);
            View viewA4 = a0(this, "🎨", "Thử áp lại theme ngay", "Mở app Chủ đề và tự bấm áp dụng", false, new C0212Ya(this, 17), 44);
            View viewA5 = a0(this, "🛡", "Chống reset & theo dõi theme", "Giữ theme không bị hệ thống xoá", false, new C0212Ya(this, 18), 44);
            H0(viewA5);
            ScrollView scrollViewC3 = C0(this, linearLayoutD1, linearLayoutA5, linearLayoutA6, textViewB1, linearLayoutW0, linearLayoutW1, linearLayoutA7, V("🧩", "Nâng cao", "Ngôn ngữ, lưu mốc, thử áp lại, chống reset", viewA2, viewA3, viewA4, viewA5));
            V0();
            LinearLayout linearLayoutD2 = D0(this, "Hệ thống", "Giữ app, tuỳ chỉnh, sao lưu, tối ưu");
            TextView textViewB2 = b1("NỀN & PIN");
            LinearLayout linearLayoutA8 = a0(this, "🔋", "App ngốn pin", "Xem app tốn pin nhất, đưa về Tối ưu", false, new C0212Ya(this, 4), 44);
            View viewA6 = a0(this, "📋", "Giữ app chạy nền", "Millet và Freezer", false, new C0212Ya(this, 5), 44);
            H0(viewA6);
            View viewA7 = a0(this, "🙈", "Ẩn HH Tool khỏi đa nhiệm", "Luôn bật để không bị vuốt tắt. Mở lại app bằng icon", false, new C0212Ya(this, 6), 44);
            H0(viewA7);
            LinearLayout linearLayoutA9 = a0(this, "🎛", "Tuỳ chỉnh nhanh", "FPS, thanh điều hướng, thông báo nền", false, new C0212Ya(this, 7), 44);
            LinearLayout linearLayoutA10 = a0(this, "🧹", "Tối ưu hệ thống", "Gỡ app rác, DPI, mạng, app mặc định…", false, new C0212Ya(this, 8), 44);
            TextView textViewB3 = b1("DỮ LIỆU");
            LinearLayout linearLayoutA11 = a0(this, "💾", "Sao lưu / khôi phục", null, false, new C0212Ya(this, 9), 60);
            LinearLayout linearLayoutA12 = a0(this, "📜", "Nhật ký", "Lịch sử bị hệ thống ghi đè", false, new C0212Ya(this, 10), 44);
            this.t0 = linearLayoutA12;
            if (G0()) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            linearLayoutA12.setVisibility(i5);
            LinearLayout linearLayoutA13 = a0(this, "🩺", "Tình trạng dịch vụ", "Máy chủ shell, thanh, quyền, bản quyền", false, new C0212Ya(this, 11), 44);
            this.u0 = linearLayoutA13;
            if (G0()) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            linearLayoutA13.setVisibility(i6);
            TextView textViewB4 = b1("PHIÊN BẢN");
            LinearLayout linearLayoutA14 = a0(this, "🔄", "Kiểm tra cập nhật", "Đang dùng ".concat(AbstractC0059Gf.B()), false, new C0212Ya(this, i2), 44);
            final int i15 = 1;
            linearLayoutA14.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view7) {
                    switch (i15) {
                        case 0:
                            MainActivity mainActivity = MainActivity.K0;
                            MainActivity mainActivity2 = this.b;
                            X8.e(mainActivity2, "this$0");
                            mainActivity2.g1();
                            break;
                        case 1:
                            MainActivity mainActivity3 = MainActivity.K0;
                            MainActivity mainActivity4 = this.b;
                            X8.e(mainActivity4, "this$0");
                            F2 f2 = F2.a;
                            try {
                                Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                                X8.d(intentAddFlags, "addFlags(...)");
                                mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                            } catch (Throwable unused3) {
                                f2.g("shareLog", "không gửi được");
                            }
                            break;
                        case 2:
                            MainActivity mainActivity5 = this.b;
                            X8.e(mainActivity5, "this$0");
                            MainActivity mainActivity6 = MainActivity.K0;
                            boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                            mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                            mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                            break;
                        default:
                            MainActivity mainActivity7 = this.b;
                            X8.e(mainActivity7, "this$0");
                            MainActivity mainActivity8 = MainActivity.K0;
                            mainActivity7.r1(null);
                            break;
                    }
                    return true;
                    return true;
                }
            });
            TextView textViewB5 = b1("CÔNG CỤ");
            H0(textViewB5);
            LinearLayout linearLayoutV = V("🧰", "Công cụ khác", "Thử nghiệm", a0(this, "🧰", "Thử Nghiệm", "Quản lý app, tường lửa, ép tối", false, new C0212Ya(this, i3), 44));
            H0(linearLayoutV);
            ScrollView scrollViewC4 = C0(this, linearLayoutD2, textViewB2, linearLayoutA8, viewA6, viewA7, linearLayoutA9, linearLayoutA10, textViewB3, linearLayoutA11, linearLayoutA12, linearLayoutA13, textViewB4, linearLayoutA14, textViewB5, linearLayoutV);
            P0();
            listC = I2.c(scrollViewC0, scrollViewC1, scrollViewC2, scrollViewC3, scrollViewC4);
            frameLayout = new FrameLayout(this);
            i7 = -1;
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            it = listC.iterator();
            while (it.hasNext()) {
                frameLayout.addView((View) it.next(), new FrameLayout.LayoutParams(i7, i7));
                i7 = -1;
            }
            linearLayout6 = new LinearLayout(this);
            runnableC0614ia = new RunnableC0614ia(linearLayout6, 0);
            linearLayout6.setOrientation(1);
            linearLayout6.setVisibility(8);
            linearLayout6.setPadding(U(14), U(10), U(14), U(10));
            b0(linearLayout6, 24, -1, 245, 225);
            LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams13.setMargins(U(14), U(4), U(14), U(2));
            linearLayout6.setLayoutParams(layoutParams13);
            LinearLayout linearLayout14 = new LinearLayout(linearLayout6.getContext());
            linearLayout14.setOrientation(0);
            TextView textView20 = new TextView(linearLayout14.getContext());
            textView20.setText("Nhật ký");
            textView20.setTextSize(12.0f);
            textView20.setTextColor(this.R);
            textView20.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout14.addView(textView20);
            TextView textView21 = new TextView(linearLayout14.getContext());
            textView21.setText("Đóng");
            textView21.setTextSize(13.0f);
            textView21.setTextColor(this.P);
            textView21.setPadding(U(8), U(2), U(8), U(2));
            textView21.setOnClickListener(new ViewOnClickListenerC0658ja(0, linearLayout6));
            linearLayout14.addView(textView21);
            linearLayout6.addView(linearLayout14);
            scrollView = new ScrollView(linearLayout6.getContext());
            scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, U(150)));
            scrollView.setOnTouchListener(new View.OnTouchListener() { // from class: ka
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view7, MotionEvent motionEvent) {
                    MainActivity mainActivity = MainActivity.K0;
                    LinearLayout linearLayout15 = linearLayout6;
                    X8.e(linearLayout15, "$logSheet");
                    Runnable runnable = runnableC0614ia;
                    X8.e(runnable, "$hideLog");
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    return false;
                                }
                            }
                        }
                        linearLayout15.removeCallbacks(runnable);
                        linearLayout15.postDelayed(runnable, 5000L);
                        return false;
                    }
                    linearLayout15.removeCallbacks(runnable);
                    return false;
                }
            });
            textView2 = this.n;
            if (textView2 != null) {
                X8.g("tvLog");
                throw null;
            }
            scrollView.addView(textView2);
            linearLayout6.addView(scrollView);
            textView3 = this.n;
            if (textView3 != null) {
                X8.g("tvLog");
                throw null;
            }
            textView3.addTextChangedListener(new C0188Va(linearLayout6, runnableC0614ia, 0));
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            linearLayout7 = new LinearLayout(this);
            linearLayout7.setOrientation(0);
            linearLayout7.setPadding(U(6), U(8), U(6), U(8));
            arrayList4 = new ArrayList();
            final View view7 = new View(this);
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.argb(46, 255, 143, 184), Color.argb(70, 255, 107, 157)});
            gradientDrawable2.setCornerRadius(U(15));
            view7.setBackground(gradientDrawable2);
            frameLayout2 = new FrameLayout(this);
            b0(frameLayout2, 34, -1, 225, 185);
            LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams14.setMargins(U(14), U(6), U(14), U(12));
            frameLayout2.setLayoutParams(layoutParams14);
            FrameLayout.LayoutParams layoutParams15 = new FrameLayout.LayoutParams(U(52), U(30));
            layoutParams15.topMargin = U(8);
            frameLayout2.addView(view7, layoutParams15);
            frameLayout2.addView(linearLayout7, new FrameLayout.LayoutParams(-1, -2));
            final C0093Kd c0093Kd = new C0093Kd();
            frameLayout2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: xa
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view8, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
                    MainActivity mainActivity = MainActivity.K0;
                    List list = arrayList4;
                    X8.e(list, "$navItems");
                    C0093Kd c0093Kd2 = c0093Kd;
                    X8.e(c0093Kd2, "$navIndex");
                    MainActivity mainActivity2 = this;
                    X8.e(mainActivity2, "this$0");
                    View view9 = view7;
                    X8.e(view9, "$navPill");
                    MainActivity.B0((ArrayList) list, c0093Kd2, mainActivity2, view9, false);
                }
            });
            it2 = I2.c(AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_home), "Trang chủ"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_chart), "Kết nối"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_spark), "Gemini"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_palette), "Theme"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_gear), "Hệ thống")).iterator();
            i8 = 0;
            while (it2.hasNext()) {
                next = it2.next();
                i9 = i8 + 1;
                if (i8 >= 0) {
                    I2.g();
                    throw null;
                }
                C0190Vc c0190Vc2 = (C0190Vc) next;
                int iIntValue = ((Number) c0190Vc2.a).intValue();
                String str5 = (String) c0190Vc2.b;
                ImageView imageView2 = new ImageView(this);
                imageView2.setImageResource(iIntValue);
                imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                Iterator it3 = it2;
                FrameLayout frameLayout4 = frameLayout;
                imageView2.setPadding(U(14), U(4), U(14), U(4));
                imageView2.setLayoutParams(new LinearLayout.LayoutParams(U(52), U(30)));
                TextView textView22 = new TextView(this);
                textView22.setText(str5);
                textView22.setTextSize(11.0f);
                textView22.setGravity(17);
                textView22.setPadding(0, U(2), 0, 0);
                arrayList2.add(imageView2);
                arrayList3.add(textView22);
                LinearLayout linearLayout15 = new LinearLayout(this);
                linearLayout15.setOrientation(1);
                linearLayout15.setGravity(1);
                linearLayout15.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout15.addView(imageView2);
                linearLayout15.addView(textView22);
                T0(this, linearLayout15, 0.9f, 2);
                linearLayout15.setOnClickListener(new View.OnClickListener() { // from class: za
                    /* JADX WARN: Type inference failed for: r2v3, types: [F6, i9] */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view8) {
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.a;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.y.c(Integer.valueOf(i8));
                    }
                });
                arrayList4.add(linearLayout15);
                linearLayout7.addView(linearLayout15);
                it2 = it3;
                i8 = i9;
                frameLayout2 = frameLayout2;
                frameLayout = frameLayout4;
            }
            View view8 = frameLayout;
            C0093Kd c0093Kd2 = new C0093Kd();
            c0093Kd2.a = -1;
            C0196Wa c0196Wa = new C0196Wa(c0093Kd2, this, listC, arrayList2, c0093Kd, view7, arrayList3, arrayList4);
            this.y = c0196Wa;
            c0196Wa.c(0);
            linearLayout8.addView(linearLayout9);
            linearLayout8.addView(view8);
            linearLayout8.addView(linearLayout6);
            linearLayout8.addView(frameLayout2);
            setContentView(linearLayout8);
            MA.b(linearLayout8);
            C0204Xa c0204Xa = new C0204Xa(editText4, linearLayout5, this);
            c0102Ld.b = c0204Xa;
            c0204Xa.a();
            editText4.addTextChangedListener(new C0188Va(linearLayout5, this, 1));
            textView4 = this.m;
            if (textView4 != null) {
                X8.g("tvSelected");
                throw null;
            }
            textView4.setOnClickListener(new ViewOnClickListenerC1025ra(2, this, c0102Ld));
            y1();
            U0();
            r0(new Z1(9, c0102Ld, this));
        }
        TextView textView23 = this.n;
        if (textView23 == null) {
            X8.g("tvLog");
            throw null;
        }
        textView23.setText(L0);
        editText = editText5;
        EditText editText8 = new EditText(this);
        editText8.setHint("Mã ghép nối 6 số");
        editText8.setTextSize(22.0f);
        editText8.setTextColor(this.j);
        editText8.setInputType(2);
        editText8.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        this.z = editText8;
        EditText editText9 = new EditText(this);
        editText9.setHint("Cổng (tự điền, khớp dòng IP & Port trong Cài đặt)");
        editText9.setTextSize(16.0f);
        editText9.setTextColor(this.j);
        editText9.setInputType(2);
        editText9.setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
        this.A = editText9;
        linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setPadding(0, U(10), 0, 0);
        TextView textView110 = new TextView(this);
        textView110.setText("Ghép nối ADB: gõ mã 6 số trong hộp Cài đặt vào đây");
        textView110.setTextSize(14.0f);
        textView110.setTextColor(this.j);
        linearLayout.addView(textView110);
        editText2 = this.z;
        if (editText2 != null) {
            X8.g("etCode");
            throw null;
        }
        linearLayout.addView(editText2);
        editText3 = this.A;
        if (editText3 != null) {
            X8.g("etPort");
            throw null;
        }
        linearLayout.addView(editText3);
        linearLayout.addView(Q("Ghép nối", new X7(this, 13)));
        linearLayout.addView(Q("Đọc mã tự động (ghi màn hình)", new X7(this, 14)));
        this.x = linearLayout;
        arrayList = new ArrayList();
        c0102Ld = new C0102Ld();
        c0102Ld.b = C0832n9.e;
        linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        while (r15.hasNext()) {
            String str6 = (String) c0190Vc.a;
            String str7 = (String) c0190Vc.b;
            Button button2 = new Button(this);
            button2.setText(str7);
            button2.setAllCaps(false);
            button2.setTextColor(this.j);
            button2.setStateListAnimator(stateListAnimator);
            button2.setTextSize(13.0f);
            T0(this, button2, 0.0f, 3);
            button2.setPadding(U(16), 0, U(16), 0);
            LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(-2, U(38));
            layoutParams16.setMargins(0, 0, U(8), 0);
            button2.setLayoutParams(layoutParams16);
            button2.setOnClickListener(new ViewOnClickListenerC1332y4(this, str6, c0102Ld, arrayList, 1));
            arrayList.add(AA.a(str6, button2));
            linearLayout2.addView(button2);
            str2 = str2;
            stateListAnimator = null;
        }
        str = str2;
        A0(arrayList, this);
        linearLayoutZ = Z(this);
        TextView textView111 = new TextView(linearLayoutZ.getContext());
        textView111.setText("Trạng thái kết nối");
        textView111.setTextSize(12.0f);
        textView111.setTextColor(this.R);
        linearLayoutZ.addView(textView111);
        view = this.o;
        if (view != null) {
            X8.g("tvStatus");
            throw null;
        }
        linearLayoutZ.addView(view);
        view2 = this.J;
        if (view2 != null) {
            X8.g("chipFlow");
            throw null;
        }
        linearLayoutZ.addView(view2);
        view3 = this.s;
        if (view3 != null) {
            X8.g("tvHealth");
            throw null;
        }
        linearLayoutZ.addView(view3);
        Button buttonQ2 = Q0("Kết nối ADB", true, true, new C0212Ya(this, 21));
        this.q = buttonQ2;
        if (this.r) {
            i = 8;
        } else {
            i = 0;
        }
        buttonQ2.setVisibility(i);
        LinearLayout.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(-1, U(46));
        layoutParams17.setMargins(0, U(10), 0, 0);
        buttonQ2.setLayoutParams(layoutParams17);
        linearLayoutZ.addView(buttonQ2);
        TextView textView112 = new TextView(linearLayoutZ.getContext());
        textView112.setText("Ghép nối, không cần wifi, App khó tánh  ›");
        textView112.setTextSize(13.0f);
        textView112.setTextColor(this.h);
        textView112.setPadding(0, U(12), 0, U(2));
        textView112.setOnClickListener(new View.OnClickListener(this) { // from class: ga
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference failed for: r10v4, types: [F6, i9] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                switch (i12) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.b;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.y.c(1);
                        break;
                    case 1:
                        MainActivity mainActivity3 = MainActivity.K0;
                        MainActivity mainActivity4 = this.b;
                        X8.e(mainActivity4, "this$0");
                        AbstractC1246wA.a(false, null, new C0212Ya(mainActivity4, 26), 31);
                        break;
                    default:
                        MainActivity mainActivity5 = MainActivity.K0;
                        MainActivity mainActivity6 = this.b;
                        X8.e(mainActivity6, "this$0");
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        int i16 = jUptimeMillis - mainActivity6.y0 < 1200 ? mainActivity6.x0 + 1 : 1;
                        mainActivity6.x0 = i16;
                        mainActivity6.y0 = jUptimeMillis;
                        if (i16 >= 7) {
                            mainActivity6.x0 = 0;
                            boolean zG0 = true ^ mainActivity6.G0();
                            mainActivity6.X().edit().putBoolean("owner_log", zG0).apply();
                            LinearLayout linearLayout16 = mainActivity6.t0;
                            if (linearLayout16 != null) {
                                linearLayout16.setVisibility(zG0 ? 0 : 8);
                            }
                            LinearLayout linearLayout17 = mainActivity6.u0;
                            if (linearLayout17 != null) {
                                linearLayout17.setVisibility(zG0 ? 0 : 8);
                            }
                            LinearLayout linearLayout18 = mainActivity6.v0;
                            if (linearLayout18 != null) {
                                linearLayout18.setVisibility(zG0 ? 0 : 8);
                            }
                            Iterator it4 = mainActivity6.w0.iterator();
                            while (it4.hasNext()) {
                                ((View) it4.next()).setVisibility(zG0 ? 0 : 8);
                            }
                            mainActivity6.w1(zG0 ? "Chế độ chủ app: BẬT (hiện mọi log và mục ẩn)" : "Chế độ chủ app: TẮT (ẩn log và mục ẩn)");
                            break;
                        }
                        break;
                }
            }
        });
        linearLayoutZ.addView(textView112);
        textView = new TextView(this);
        textView.setText("💊 Gỡ app rác");
        textView.setTextSize(13.0f);
        textView.setTypeface(null, 1);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(U(16), U(8), U(16), U(8));
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{this.T, this.U});
        gradientDrawable3.setCornerRadius(U(20));
        textView.setBackground(gradientDrawable3);
        textView.setElevation(U(3));
        textView.setVisibility(8);
        textView.setOnTouchListener(new ViewOnTouchListenerC0934pa(0.94f, 0.92f, this));
        final int i16 = 1;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ga
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference failed for: r10v4, types: [F6, i9] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                switch (i16) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.b;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.y.c(1);
                        break;
                    case 1:
                        MainActivity mainActivity3 = MainActivity.K0;
                        MainActivity mainActivity4 = this.b;
                        X8.e(mainActivity4, "this$0");
                        AbstractC1246wA.a(false, null, new C0212Ya(mainActivity4, 26), 31);
                        break;
                    default:
                        MainActivity mainActivity5 = MainActivity.K0;
                        MainActivity mainActivity6 = this.b;
                        X8.e(mainActivity6, "this$0");
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        int i17 = jUptimeMillis - mainActivity6.y0 < 1200 ? mainActivity6.x0 + 1 : 1;
                        mainActivity6.x0 = i17;
                        mainActivity6.y0 = jUptimeMillis;
                        if (i17 >= 7) {
                            mainActivity6.x0 = 0;
                            boolean zG0 = true ^ mainActivity6.G0();
                            mainActivity6.X().edit().putBoolean("owner_log", zG0).apply();
                            LinearLayout linearLayout16 = mainActivity6.t0;
                            if (linearLayout16 != null) {
                                linearLayout16.setVisibility(zG0 ? 0 : 8);
                            }
                            LinearLayout linearLayout17 = mainActivity6.u0;
                            if (linearLayout17 != null) {
                                linearLayout17.setVisibility(zG0 ? 0 : 8);
                            }
                            LinearLayout linearLayout18 = mainActivity6.v0;
                            if (linearLayout18 != null) {
                                linearLayout18.setVisibility(zG0 ? 0 : 8);
                            }
                            Iterator it4 = mainActivity6.w0.iterator();
                            while (it4.hasNext()) {
                                ((View) it4.next()).setVisibility(zG0 ? 0 : 8);
                            }
                            mainActivity6.w1(zG0 ? "Chế độ chủ app: BẬT (hiện mọi log và mục ẩn)" : "Chế độ chủ app: TẮT (ẩn log và mục ẩn)");
                            break;
                        }
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams18 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams18.setMargins(U(2), U(4), 0, U(4));
        textView.setLayoutParams(layoutParams18);
        this.H0 = textView;
        TextView textViewZ2 = z0(this, "🖼 Gallery & Thời tiết global", new X7(this, 21));
        TextView textViewZ3 = z0(this, "🗑 Xoá file Global", new X7(this, 20));
        this.F0 = textViewZ2;
        this.G0 = textViewZ3;
        linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setClipChildren(false);
        linearLayout3.setClipToPadding(false);
        linearLayout3.addView(textViewZ2);
        linearLayout3.addView(textViewZ3);
        L0();
        linearLayoutY = Y(28, Color.parseColor("#FF96C3"), 45, 30);
        linearLayoutY.setClipChildren(false);
        linearLayoutY.setClipToPadding(false);
        linearLayoutY.setForeground(new C0738l7(U(28), U(1) * 1.5f, new int[]{-37987, -3561217, -18801, -37987}));
        LinearLayout linearLayout16 = new LinearLayout(linearLayoutY.getContext());
        linearLayout16.setOrientation(0);
        linearLayout16.setGravity(16);
        TextView textView113 = new TextView(linearLayout16.getContext());
        textView113.setText("⚡");
        textView113.setTextSize(24.0f);
        textView113.setGravity(17);
        b0(textView113, 18, -1, 240, 200);
        textView113.setLayoutParams(new LinearLayout.LayoutParams(U(52), U(52)));
        linearLayout16.addView(textView113);
        LinearLayout linearLayout17 = new LinearLayout(linearLayout16.getContext());
        linearLayout17.setOrientation(1);
        LinearLayout.LayoutParams layoutParams19 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams19.setMargins(U(14), 0, 0, 0);
        linearLayout17.setLayoutParams(layoutParams19);
        TextView textView114 = new TextView(linearLayout17.getContext());
        textView114.setText("Tối ưu 1 nhấn");
        textView114.setTextSize(18.0f);
        textView114.setTextColor(this.j);
        textView114.setTypeface(null, 1);
        linearLayout17.addView(textView114);
        TextView textView115 = new TextView(linearLayout17.getContext());
        textView115.setText("Quyền + pin + Google + Việt hoá");
        textView115.setTextSize(13.0f);
        textView115.setTextColor(this.R);
        linearLayout17.addView(textView115);
        linearLayout16.addView(linearLayout17);
        linearLayoutY.addView(linearLayout16);
        FrameLayout frameLayout5 = new FrameLayout(linearLayoutY.getContext());
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        LinearLayout.LayoutParams layoutParams20 = new LinearLayout.LayoutParams(-1, U(76));
        layoutParams20.setMargins(-U(12), U(8), -U(12), -U(10));
        frameLayout5.setLayoutParams(layoutParams20);
        frameLayout5.setBackground(new C0282b7(Color.parseColor("#FF6B9D"), U(26), U(12), U(5), 9, 13));
        Button buttonQ3 = Q0("Chạy ngay", true, true, new X7(this, 22));
        FrameLayout.LayoutParams layoutParams21 = new FrameLayout.LayoutParams(-1, U(52));
        layoutParams21.setMargins(U(12), U(12), U(12), 0);
        buttonQ3.setLayoutParams(layoutParams21);
        frameLayout5.addView(buttonQ3);
        linearLayoutY.addView(frameLayout5);
        linearLayoutZ2 = Z(this);
        linearLayoutZ2.setVisibility(8);
        TextView textView116 = new TextView(linearLayoutZ2.getContext());
        textView116.setText("Đã cấp (chạm để cấp lại, nhấn giữ để bỏ)");
        textView116.setTextSize(13.0f);
        textView116.setTextColor(this.R);
        textView116.setPadding(0, 0, 0, U(8));
        linearLayoutZ2.addView(textView116);
        linearLayout4 = this.t;
        if (linearLayout4 != null) {
            X8.g("pinnedBox");
            throw null;
        }
        linearLayoutZ2.addView(linearLayout4);
        linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayoutZ3 = Z(this);
        TextView textView117 = new TextView(linearLayoutZ3.getContext());
        textView117.setText("Cấp quyền cho ứng dụng");
        textView117.setTextSize(16.0f);
        textView117.setTextColor(this.j);
        textView117.setTypeface(null, 1);
        linearLayoutZ3.addView(textView117);
        view4 = this.m;
        if (view4 != null) {
            X8.g("tvSelected");
            throw null;
        }
        linearLayoutZ3.addView(view4);
        editText4 = editText;
        linearLayoutZ3.addView(editText4);
        HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(linearLayoutZ3.getContext());
        horizontalScrollView2.setHorizontalScrollBarEnabled(false);
        horizontalScrollView2.setPadding(0, U(10), 0, U(6));
        horizontalScrollView2.addView(linearLayout2);
        linearLayoutZ3.addView(horizontalScrollView2);
        linearLayoutZ3.addView(linearLayout5);
        View viewR4 = R0(this, "Cấp full quyền cho app đã chọn", true, new C0212Ya(this, 19));
        LinearLayout.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(-1, U(50));
        layoutParams22.setMargins(0, U(10), 0, 0);
        viewR4.setLayoutParams(layoutParams22);
        linearLayoutZ3.addView(viewR4);
        View viewR5 = R0(this, "Mở cài đặt pin (ưu tiên MXH & ngân hàng)", false, new C0212Ya(this, 20));
        LinearLayout.LayoutParams layoutParams23 = new LinearLayout.LayoutParams(-1, U(50));
        layoutParams23.setMargins(0, U(8), 0, 0);
        viewR5.setLayoutParams(layoutParams23);
        linearLayoutZ3.addView(viewR5);
        i2 = 2;
        LinearLayout linearLayoutA15 = a0(this, "🔁", "Chuyển Tiểu Ái → Gemini", null, false, new C0212Ya(this, 22), 60);
        this.E0 = linearLayoutA15;
        W0();
        i3 = 3;
        View[] viewArr2 = (View[]) AbstractC0870o1.c(new View[]{linearLayoutZ, textView, linearLayout3, linearLayoutY, linearLayoutA15, a0(this, "📞", "Calls Zalo", "Giữ Thông báo nổi và Rung của Zalo Calls", false, new X7(this, 15), 44), linearLayoutZ2, linearLayoutZ3}).toArray(new View[0]);
        scrollViewC0 = C0(this, (View[]) Arrays.copyOf(viewArr2, viewArr2.length));
        linearLayoutZ4 = Z(this);
        View viewQ1 = Q0("Kết nối ADB", true, true, new X7(this, 16));
        viewQ1.setLayoutParams(new LinearLayout.LayoutParams(-1, U(50)));
        linearLayoutZ4.addView(viewQ1);
        LinearLayout linearLayout18 = new LinearLayout(linearLayoutZ4.getContext());
        final int i17 = 0;
        linearLayout18.setOrientation(0);
        linearLayout18.setPadding(0, U(8), 0, 0);
        View viewR6 = R0(this, "Ghép nối ADB", false, new X7(this, 17));
        LinearLayout.LayoutParams layoutParams110 = new LinearLayout.LayoutParams(0, U(46), 1.0f);
        layoutParams110.setMargins(0, 0, U(4), 0);
        viewR6.setLayoutParams(layoutParams110);
        linearLayout18.addView(viewR6);
        View viewR7 = R0(this, "Không cần wifi", false, new X7(this, 18));
        LinearLayout.LayoutParams layoutParams111 = new LinearLayout.LayoutParams(0, U(46), 1.0f);
        layoutParams111.setMargins(U(4), 0, 0, 0);
        viewR7.setLayoutParams(layoutParams111);
        linearLayout18.addView(viewR7);
        linearLayoutZ4.addView(linearLayout18);
        Button buttonR1 = R0(this, str, false, new X7(this, 19));
        this.p = buttonR1;
        buttonR1.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view9) {
                switch (i17) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.b;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.g1();
                        break;
                    case 1:
                        MainActivity mainActivity3 = MainActivity.K0;
                        MainActivity mainActivity4 = this.b;
                        X8.e(mainActivity4, "this$0");
                        F2 f2 = F2.a;
                        try {
                            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                            X8.d(intentAddFlags, "addFlags(...)");
                            mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                        } catch (Throwable unused3) {
                            f2.g("shareLog", "không gửi được");
                        }
                        break;
                    case 2:
                        MainActivity mainActivity5 = this.b;
                        X8.e(mainActivity5, "this$0");
                        MainActivity mainActivity6 = MainActivity.K0;
                        boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                        mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                        mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                        break;
                    default:
                        MainActivity mainActivity7 = this.b;
                        X8.e(mainActivity7, "this$0");
                        MainActivity mainActivity8 = MainActivity.K0;
                        mainActivity7.r1(null);
                        break;
                }
                return true;
                return true;
            }
        });
        LinearLayout.LayoutParams layoutParams112 = new LinearLayout.LayoutParams(-1, U(46));
        layoutParams112.setMargins(0, U(8), 0, 0);
        buttonR1.setLayoutParams(layoutParams112);
        linearLayoutZ4.addView(buttonR1);
        K0();
        view5 = this.x;
        if (view5 != null) {
            X8.g("pairBox");
            throw null;
        }
        linearLayoutZ4.addView(view5);
        View viewD1 = D0(this, "Kết nối", "ADB, máy chủ shell, chế độ kết nối");
        View viewB3 = b1("KẾT NỐI NHANH");
        View viewB4 = b1("MÁY CHỦ & CHẾ ĐỘ");
        View viewA8 = a0(this, "🖥", "Máy chủ shell", "Bật / tắt máy chủ shell của HH Tool Pro", false, new X7(this, 23), 44);
        H0(viewA8);
        View viewA9 = a0(this, "🛡", "Giữ kết nối & chế độ", "Tự bật máy chủ, chọn Shizuku / ADB / máy chủ", false, new X7(this, 24), 44);
        H0(viewA9);
        ScrollView scrollViewC5 = C0(this, viewD1, viewB3, linearLayoutZ4, viewB4, viewA8, viewA9, a0(this, "🩺", "Chẩn đoán & đồng bộ", "FCM, đồng bộ tài khoản, hãng máy", false, new X7(this, 25), 44));
        LinearLayout linearLayoutD3 = D0(this, "Gemini", "Thanh cử chỉ, Circle to Search");
        LinearLayout linearLayoutA16 = a0(this, "🤖", "Thanh Gemini", "…", false, new X7(this, 27), 44);
        this.z0 = linearLayoutA16;
        LinearLayout linearLayoutA17 = a0(this, "🔍", "Thanh Circle to Search", "…", false, new X7(this, 28), 44);
        this.A0 = linearLayoutA17;
        LinearLayout linearLayoutA18 = a0(this, "🎮", "Tự ẩn khi xem YouTube / chơi game", "…", false, new X7(this, 29), 44);
        this.B0 = linearLayoutA18;
        linearLayoutA18.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view9) {
                switch (i2) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.b;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.g1();
                        break;
                    case 1:
                        MainActivity mainActivity3 = MainActivity.K0;
                        MainActivity mainActivity4 = this.b;
                        X8.e(mainActivity4, "this$0");
                        F2 f2 = F2.a;
                        try {
                            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                            X8.d(intentAddFlags, "addFlags(...)");
                            mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                        } catch (Throwable unused3) {
                            f2.g("shareLog", "không gửi được");
                        }
                        break;
                    case 2:
                        MainActivity mainActivity5 = this.b;
                        X8.e(mainActivity5, "this$0");
                        MainActivity mainActivity6 = MainActivity.K0;
                        boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                        mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                        mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                        break;
                    default:
                        MainActivity mainActivity7 = this.b;
                        X8.e(mainActivity7, "this$0");
                        MainActivity mainActivity8 = MainActivity.K0;
                        mainActivity7.r1(null);
                        break;
                }
                return true;
                return true;
            }
        });
        LinearLayout linearLayoutA19 = a0(this, "🧭", "Ẩn thanh điều hướng", "…", false, new C0212Ya(this, 0), 44);
        this.C0 = linearLayoutA19;
        linearLayoutA19.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view9) {
                switch (i3) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.b;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.g1();
                        break;
                    case 1:
                        MainActivity mainActivity3 = MainActivity.K0;
                        MainActivity mainActivity4 = this.b;
                        X8.e(mainActivity4, "this$0");
                        F2 f2 = F2.a;
                        try {
                            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                            X8.d(intentAddFlags, "addFlags(...)");
                            mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                        } catch (Throwable unused3) {
                            f2.g("shareLog", "không gửi được");
                        }
                        break;
                    case 2:
                        MainActivity mainActivity5 = this.b;
                        X8.e(mainActivity5, "this$0");
                        MainActivity mainActivity6 = MainActivity.K0;
                        boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                        mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                        mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                        break;
                    default:
                        MainActivity mainActivity7 = this.b;
                        X8.e(mainActivity7, "this$0");
                        MainActivity mainActivity8 = MainActivity.K0;
                        mainActivity7.r1(null);
                        break;
                }
                return true;
                return true;
            }
        });
        ScrollView scrollViewC6 = C0(this, linearLayoutD3, linearLayoutA16, linearLayoutA17, linearLayoutA18, linearLayoutA19, a0(this, "🎛", "Tuỳ chỉnh thanh", "Cử chỉ, kích thước, độ trong", false, new C0212Ya(this, 1), 44), a0(this, "⚙", "Cài đặt & thử Gemini", "Thử gọi, Circle to Search, trợ lý", false, new X7(this, 26), 44));
        LinearLayout linearLayoutD4 = D0(this, "Theme & Việt hoá", "Việt hoá, nhập MTZ / font, chống reset");
        LinearLayout linearLayoutA20 = a0(this, "🇻🇳", "Việt hoá ngay", "Áp giao diện tiếng Việt", true, new C0212Ya(this, 12), 12);
        LinearLayout linearLayoutA21 = a0(this, "🎨", "Chỉnh theme sáng / tối", "Sửa màu, bo, kính; xuất file ra Download", false, new C0212Ya(this, 13), 44);
        this.v0 = linearLayoutA21;
        if (G0()) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        linearLayoutA21.setVisibility(i4);
        TextView textViewB6 = b1("Mục tiêu việt hoá");
        LinearLayout linearLayoutW2 = w0("✅", "Hệ thống + Biểu tượng", "Thành phần hệ thống và icon app, không kéo hình nền", true);
        LinearLayout linearLayoutW3 = w0("⚪", "Chỉ hệ thống", "Chỉ thành phần hệ thống, không đổi icon, không kéo hình nền", false);
        LinearLayout linearLayoutA22 = a0(this, "📥", "Nhập theme / font / backup", "MTZ, font .ttf, backup Themes", false, new C0212Ya(this, 14), 44);
        View viewA10 = a0(this, "🌐", "Đặt ngôn ngữ vi-VN", "Đổi ngôn ngữ hệ thống", false, new C0212Ya(this, 15), 44);
        View viewA11 = a0(this, "📌", "Lưu mốc", "Bấm khi chữ đang đúng tiếng Việt", false, new C0212Ya(this, 16), 44);
        View viewA12 = a0(this, "🎨", "Thử áp lại theme ngay", "Mở app Chủ đề và tự bấm áp dụng", false, new C0212Ya(this, 17), 44);
        View viewA13 = a0(this, "🛡", "Chống reset & theo dõi theme", "Giữ theme không bị hệ thống xoá", false, new C0212Ya(this, 18), 44);
        H0(viewA13);
        ScrollView scrollViewC7 = C0(this, linearLayoutD4, linearLayoutA20, linearLayoutA21, textViewB6, linearLayoutW2, linearLayoutW3, linearLayoutA22, V("🧩", "Nâng cao", "Ngôn ngữ, lưu mốc, thử áp lại, chống reset", viewA10, viewA11, viewA12, viewA13));
        V0();
        LinearLayout linearLayoutD5 = D0(this, "Hệ thống", "Giữ app, tuỳ chỉnh, sao lưu, tối ưu");
        TextView textViewB7 = b1("NỀN & PIN");
        LinearLayout linearLayoutA23 = a0(this, "🔋", "App ngốn pin", "Xem app tốn pin nhất, đưa về Tối ưu", false, new C0212Ya(this, 4), 44);
        View viewA14 = a0(this, "📋", "Giữ app chạy nền", "Millet và Freezer", false, new C0212Ya(this, 5), 44);
        H0(viewA14);
        View viewA15 = a0(this, "🙈", "Ẩn HH Tool khỏi đa nhiệm", "Luôn bật để không bị vuốt tắt. Mở lại app bằng icon", false, new C0212Ya(this, 6), 44);
        H0(viewA15);
        LinearLayout linearLayoutA24 = a0(this, "🎛", "Tuỳ chỉnh nhanh", "FPS, thanh điều hướng, thông báo nền", false, new C0212Ya(this, 7), 44);
        LinearLayout linearLayoutA110 = a0(this, "🧹", "Tối ưu hệ thống", "Gỡ app rác, DPI, mạng, app mặc định…", false, new C0212Ya(this, 8), 44);
        TextView textViewB8 = b1("DỮ LIỆU");
        LinearLayout linearLayoutA111 = a0(this, "💾", "Sao lưu / khôi phục", null, false, new C0212Ya(this, 9), 60);
        LinearLayout linearLayoutA112 = a0(this, "📜", "Nhật ký", "Lịch sử bị hệ thống ghi đè", false, new C0212Ya(this, 10), 44);
        this.t0 = linearLayoutA112;
        if (G0()) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        linearLayoutA112.setVisibility(i5);
        LinearLayout linearLayoutA113 = a0(this, "🩺", "Tình trạng dịch vụ", "Máy chủ shell, thanh, quyền, bản quyền", false, new C0212Ya(this, 11), 44);
        this.u0 = linearLayoutA113;
        if (G0()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        linearLayoutA113.setVisibility(i6);
        TextView textViewB9 = b1("PHIÊN BẢN");
        LinearLayout linearLayoutA114 = a0(this, "🔄", "Kiểm tra cập nhật", "Đang dùng ".concat(AbstractC0059Gf.B()), false, new C0212Ya(this, i2), 44);
        final int i18 = 1;
        linearLayoutA114.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: ha
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view9) {
                switch (i18) {
                    case 0:
                        MainActivity mainActivity = MainActivity.K0;
                        MainActivity mainActivity2 = this.b;
                        X8.e(mainActivity2, "this$0");
                        mainActivity2.g1();
                        break;
                    case 1:
                        MainActivity mainActivity3 = MainActivity.K0;
                        MainActivity mainActivity4 = this.b;
                        X8.e(mainActivity4, "this$0");
                        F2 f2 = F2.a;
                        try {
                            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.d(mainActivity4, mainActivity4.getPackageName() + ".fileprovider", F2.h(mainActivity4))).addFlags(1);
                            X8.d(intentAddFlags, "addFlags(...)");
                            mainActivity4.startActivity(Intent.createChooser(intentAddFlags, "Gửi file log"));
                        } catch (Throwable unused3) {
                            f2.g("shareLog", "không gửi được");
                        }
                        break;
                    case 2:
                        MainActivity mainActivity5 = this.b;
                        X8.e(mainActivity5, "this$0");
                        MainActivity mainActivity6 = MainActivity.K0;
                        boolean z2 = !mainActivity5.X().getBoolean("bar_hide_landscape", false);
                        mainActivity5.X().edit().putBoolean("bar_hide_landscape", z2).apply();
                        mainActivity5.w1(z2 ? "Đã bật: ẩn thanh khi xoay ngang ở mọi app" : "Đã tắt: chỉ ẩn ở game và app video");
                        break;
                    default:
                        MainActivity mainActivity7 = this.b;
                        X8.e(mainActivity7, "this$0");
                        MainActivity mainActivity8 = MainActivity.K0;
                        mainActivity7.r1(null);
                        break;
                }
                return true;
                return true;
            }
        });
        TextView textViewB10 = b1("CÔNG CỤ");
        H0(textViewB10);
        LinearLayout linearLayoutV2 = V("🧰", "Công cụ khác", "Thử nghiệm", a0(this, "🧰", "Thử Nghiệm", "Quản lý app, tường lửa, ép tối", false, new C0212Ya(this, i3), 44));
        H0(linearLayoutV2);
        ScrollView scrollViewC8 = C0(this, linearLayoutD5, textViewB7, linearLayoutA23, viewA14, viewA15, linearLayoutA24, linearLayoutA110, textViewB8, linearLayoutA111, linearLayoutA112, linearLayoutA113, textViewB9, linearLayoutA114, textViewB10, linearLayoutV2);
        P0();
        listC = I2.c(scrollViewC0, scrollViewC5, scrollViewC6, scrollViewC7, scrollViewC8);
        frameLayout = new FrameLayout(this);
        i7 = -1;
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        it = listC.iterator();
        while (it.hasNext()) {
            frameLayout.addView((View) it.next(), new FrameLayout.LayoutParams(i7, i7));
            i7 = -1;
        }
        linearLayout6 = new LinearLayout(this);
        runnableC0614ia = new RunnableC0614ia(linearLayout6, 0);
        linearLayout6.setOrientation(1);
        linearLayout6.setVisibility(8);
        linearLayout6.setPadding(U(14), U(10), U(14), U(10));
        b0(linearLayout6, 24, -1, 245, 225);
        LinearLayout.LayoutParams layoutParams113 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams113.setMargins(U(14), U(4), U(14), U(2));
        linearLayout6.setLayoutParams(layoutParams113);
        LinearLayout linearLayout19 = new LinearLayout(linearLayout6.getContext());
        linearLayout19.setOrientation(0);
        TextView textView24 = new TextView(linearLayout19.getContext());
        textView24.setText("Nhật ký");
        textView24.setTextSize(12.0f);
        textView24.setTextColor(this.R);
        textView24.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout19.addView(textView24);
        TextView textView25 = new TextView(linearLayout19.getContext());
        textView25.setText("Đóng");
        textView25.setTextSize(13.0f);
        textView25.setTextColor(this.P);
        textView25.setPadding(U(8), U(2), U(8), U(2));
        textView25.setOnClickListener(new ViewOnClickListenerC0658ja(0, linearLayout6));
        linearLayout19.addView(textView25);
        linearLayout6.addView(linearLayout19);
        scrollView = new ScrollView(linearLayout6.getContext());
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, U(150)));
        scrollView.setOnTouchListener(new View.OnTouchListener() { // from class: ka
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view9, MotionEvent motionEvent) {
                MainActivity mainActivity = MainActivity.K0;
                LinearLayout linearLayout110 = linearLayout6;
                X8.e(linearLayout110, "$logSheet");
                Runnable runnable = runnableC0614ia;
                X8.e(runnable, "$hideLog");
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                return false;
                            }
                        }
                    }
                    linearLayout110.removeCallbacks(runnable);
                    linearLayout110.postDelayed(runnable, 5000L);
                    return false;
                }
                linearLayout110.removeCallbacks(runnable);
                return false;
            }
        });
        textView2 = this.n;
        if (textView2 != null) {
            X8.g("tvLog");
            throw null;
        }
        scrollView.addView(textView2);
        linearLayout6.addView(scrollView);
        textView3 = this.n;
        if (textView3 != null) {
            X8.g("tvLog");
            throw null;
        }
        textView3.addTextChangedListener(new C0188Va(linearLayout6, runnableC0614ia, 0));
        arrayList2 = new ArrayList();
        arrayList3 = new ArrayList();
        linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(U(6), U(8), U(6), U(8));
        arrayList4 = new ArrayList();
        final View view9 = new View(this);
        GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.argb(46, 255, 143, 184), Color.argb(70, 255, 107, 157)});
        gradientDrawable4.setCornerRadius(U(15));
        view9.setBackground(gradientDrawable4);
        frameLayout2 = new FrameLayout(this);
        b0(frameLayout2, 34, -1, 225, 185);
        LinearLayout.LayoutParams layoutParams114 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams114.setMargins(U(14), U(6), U(14), U(12));
        frameLayout2.setLayoutParams(layoutParams114);
        FrameLayout.LayoutParams layoutParams115 = new FrameLayout.LayoutParams(U(52), U(30));
        layoutParams115.topMargin = U(8);
        frameLayout2.addView(view9, layoutParams115);
        frameLayout2.addView(linearLayout7, new FrameLayout.LayoutParams(-1, -2));
        final C0093Kd c0093Kd3 = new C0093Kd();
        frameLayout2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: xa
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view10, int i19, int i110, int i111, int i112, int i20, int i21, int i22, int i23) {
                MainActivity mainActivity = MainActivity.K0;
                List list = arrayList4;
                X8.e(list, "$navItems");
                C0093Kd c0093Kd4 = c0093Kd3;
                X8.e(c0093Kd4, "$navIndex");
                MainActivity mainActivity2 = this;
                X8.e(mainActivity2, "this$0");
                View view11 = view9;
                X8.e(view11, "$navPill");
                MainActivity.B0((ArrayList) list, c0093Kd4, mainActivity2, view11, false);
            }
        });
        it2 = I2.c(AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_home), "Trang chủ"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_chart), "Kết nối"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_spark), "Gemini"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_palette), "Theme"), AA.a(Integer.valueOf(com.hh1059.hhtoolpro.R.drawable.ic_nav_gear), "Hệ thống")).iterator();
        i8 = 0;
        while (it2.hasNext()) {
            next = it2.next();
            i9 = i8 + 1;
            if (i8 >= 0) {
                I2.g();
                throw null;
            }
            C0190Vc c0190Vc3 = (C0190Vc) next;
            int iIntValue2 = ((Number) c0190Vc3.a).intValue();
            String str8 = (String) c0190Vc3.b;
            ImageView imageView3 = new ImageView(this);
            imageView3.setImageResource(iIntValue2);
            imageView3.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            Iterator it4 = it2;
            FrameLayout frameLayout6 = frameLayout;
            imageView3.setPadding(U(14), U(4), U(14), U(4));
            imageView3.setLayoutParams(new LinearLayout.LayoutParams(U(52), U(30)));
            TextView textView26 = new TextView(this);
            textView26.setText(str8);
            textView26.setTextSize(11.0f);
            textView26.setGravity(17);
            textView26.setPadding(0, U(2), 0, 0);
            arrayList2.add(imageView3);
            arrayList3.add(textView26);
            LinearLayout linearLayout110 = new LinearLayout(this);
            linearLayout110.setOrientation(1);
            linearLayout110.setGravity(1);
            linearLayout110.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout110.addView(imageView3);
            linearLayout110.addView(textView26);
            T0(this, linearLayout110, 0.9f, 2);
            linearLayout110.setOnClickListener(new View.OnClickListener() { // from class: za
                /* JADX WARN: Type inference failed for: r2v3, types: [F6, i9] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view10) {
                    MainActivity mainActivity = MainActivity.K0;
                    MainActivity mainActivity2 = this.a;
                    X8.e(mainActivity2, "this$0");
                    mainActivity2.y.c(Integer.valueOf(i8));
                }
            });
            arrayList4.add(linearLayout110);
            linearLayout7.addView(linearLayout110);
            it2 = it4;
            i8 = i9;
            frameLayout2 = frameLayout2;
            frameLayout = frameLayout6;
        }
        View view10 = frameLayout;
        C0093Kd c0093Kd4 = new C0093Kd();
        c0093Kd4.a = -1;
        C0196Wa c0196Wa2 = new C0196Wa(c0093Kd4, this, listC, arrayList2, c0093Kd3, view9, arrayList3, arrayList4);
        this.y = c0196Wa2;
        c0196Wa2.c(0);
        linearLayout8.addView(linearLayout9);
        linearLayout8.addView(view10);
        linearLayout8.addView(linearLayout6);
        linearLayout8.addView(frameLayout2);
        setContentView(linearLayout8);
        MA.b(linearLayout8);
        C0204Xa c0204Xa2 = new C0204Xa(editText4, linearLayout5, this);
        c0102Ld.b = c0204Xa2;
        c0204Xa2.a();
        editText4.addTextChangedListener(new C0188Va(linearLayout5, this, 1));
        textView4 = this.m;
        if (textView4 != null) {
            X8.g("tvSelected");
            throw null;
        }
        textView4.setOnClickListener(new ViewOnClickListenerC1025ra(2, this, c0102Ld));
        y1();
        U0();
        r0(new Z1(9, c0102Ld, this));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (K0 == this) {
            K0 = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        h0(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        Handler handler = AbstractC0061Gh.a;
        Context applicationContext = getApplicationContext();
        X8.d(applicationContext, "getApplicationContext(...)");
        try {
            RunnableC1028rd runnableC1028rd = AbstractC0061Gh.c;
            if (runnableC1028rd != null) {
                AbstractC0061Gh.a.removeCallbacks(runnableC1028rd);
            }
            AbstractC0061Gh.c = null;
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("usage_watch", 0);
            long j = sharedPreferences.getLong("fg_start", 0L);
            if (j > 0) {
                String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
                long jCurrentTimeMillis = (System.currentTimeMillis() - j) + sharedPreferences.getLong("fg_" + str, 0L);
                sharedPreferences.edit().putLong("fg_" + str, jCurrentTimeMillis).putLong("fg_start", 0L).apply();
                if (jCurrentTimeMillis > 5400000) {
                    AbstractC0061Gh.c(applicationContext, "online_nhieu", AbstractC1210vb.b(new C0190Vc("dur", String.valueOf(jCurrentTimeMillis / ((long) 1000)))));
                }
            }
        } catch (Throwable unused) {
        }
        AbstractC0895oh.a();
        this.X = false;
        this.W.removeCallbacks(this.Y);
        HashMap map = this.D0;
        Collection collectionValues = map.values();
        X8.d(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ObjectAnimator) it.next()).cancel();
        }
        map.clear();
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        int i = 0;
        super.onResume();
        Handler handler = AbstractC0061Gh.a;
        Context applicationContext = getApplicationContext();
        X8.d(applicationContext, "getApplicationContext(...)");
        try {
            applicationContext.getSharedPreferences("usage_watch", 0).edit().putLong("fg_start", System.currentTimeMillis()).apply();
            RunnableC1028rd runnableC1028rd = AbstractC0061Gh.c;
            Handler handler2 = AbstractC0061Gh.a;
            if (runnableC1028rd != null) {
                handler2.removeCallbacks(runnableC1028rd);
            }
            RunnableC1028rd runnableC1028rd2 = new RunnableC1028rd(applicationContext, 5);
            AbstractC0061Gh.c = runnableC1028rd2;
            handler2.postDelayed(runnableC1028rd2, 1800000L);
        } catch (Throwable unused) {
        }
        G();
        for (ValueAnimator valueAnimator : AbstractC0895oh.a) {
            if (valueAnimator.isPaused()) {
                valueAnimator.resume();
            }
        }
        if (isFinishing()) {
            return;
        }
        int iOrdinal = License.a.j(this).ordinal();
        if (iOrdinal == 0) {
            Z0();
            return;
        }
        if (iOrdinal == 1 || iOrdinal == 4) {
            if (this.Z) {
                return;
            }
            this.Z = true;
            AbstractC1246wA.a(false, null, new C0220Za(getApplicationContext(), this, i), 31);
        } else {
            e0();
        }
    }

    public final void p1() {
        String strE;
        String str = "tắt";
        if (getSharedPreferences("granter", 0).getBoolean("apphide_on", false)) {
            SharedPreferences sharedPreferences = getSharedPreferences("granter", 0);
            Set<String> set = C0828n5.a;
            Set<String> stringSet = sharedPreferences.getStringSet("apphide_apps", set);
            if (stringSet != null) {
                set = stringSet;
            }
            strE = AbstractC0023Cf.e("BẬT (", set.size(), " app)");
        } else {
            strE = "tắt";
        }
        String str2 = getSharedPreferences("granter", 0).getBoolean("devopts_hide", false) ? "BẬT" : "tắt";
        C7 c7 = C7.a;
        int size = C7.a(this, J7.ACCESSIBILITY).size();
        if (size > 0) {
            str = size + " app";
        }
        StringBuilder sbL = AbstractC0023Cf.l("Giúp app ngân hàng, ví điện tử không báo lỗi khi máy bật gỡ lỗi.\n\nẨn theo app: ", strE, "\nẨn Tuỳ chọn nhà phát triển cố định: ", str2, "\nẨn trợ năng: ");
        sbL.append(str);
        t0("Ẩn gỡ lỗi & trợ năng", sbL.toString(), I2.c("Thiết lập nhanh (1 nhấn)", "Ẩn theo app (tự động)", "Ẩn Tuỳ chọn nhà phát triển cố định"), new C0249ab(this, 23), new C0969q8(this, 22));
    }

    public final void q0(TextView textView, int i) {
        float fU = U(i);
        b0(textView, i, -1, 150, 90);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.argb(150, 255, 255, 255), Color.argb(70, 255, 214, 232), Color.argb(120, 255, 255, 255)});
        gradientDrawable.setCornerRadius(fU);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(120, 255, 255, 255), Color.argb(0, 255, 255, 255)});
        gradientDrawable2.setCornerRadius(fU);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2, new C0738l7(fU, U(1) * 1.5f, new int[]{Color.argb(242, 255, 255, 255), Color.argb(102, 255, 179, 207), Color.argb(170, 255, 255, 255), Color.argb(242, 255, 255, 255)})});
        layerDrawable.setLayerInset(1, U(4), U(3), U(4), U(20));
        textView.setBackground(layerDrawable);
    }

    public final void q1(final InterfaceC1150u6 interfaceC1150u6) {
        String strConcat;
        L7 l7 = L7.a;
        final boolean zI = L7.i(this);
        final boolean z = Build.VERSION.SDK_INT >= 31;
        final boolean z2 = z && L7.q(this);
        String strConcat2 = (zI ? "✅ " : "⬜ ").concat("Luôn giữ máy chủ shell sống (canh mỗi 60 giây; tự bật sau khi khởi động máy, khi bị tắt, sau khi ẩn gỡ lỗi)");
        if (z) {
            strConcat = (z2 ? "✅ " : "⬜ ").concat("Tắt bộ diệt tiến trình phụ của Android");
        } else {
            strConcat = "➖ Tắt bộ diệt tiến trình phụ (chỉ có từ Android 12)";
        }
        String[] strArr = {strConcat2, strConcat};
        String strL = L7.l(this);
        if (strL != null) {
            String strConcat3 = "Lần tự bật gần nhất: ".concat(strL);
            if (G0()) {
                s0(strConcat3);
            } else {
                L0 = strConcat3;
            }
        }
        AbstractC1246wA.a(false, null, new C0249ab(this, 24), 31);
        AlertDialog.Builder items = new AlertDialog.Builder(this).setTitle("Giữ kết nối").setItems(strArr, new DialogInterface.OnClickListener() { // from class: ya
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                final int i2 = 0;
                final int i3 = 1;
                MainActivity mainActivity = MainActivity.K0;
                final MainActivity mainActivity2 = this.a;
                X8.e(mainActivity2, "this$0");
                dialogInterface.dismiss();
                final InterfaceC1150u6 interfaceC1150u7 = interfaceC1150u6;
                if (i == 0) {
                    L7 l8 = L7.a;
                    boolean z3 = zI;
                    L7.w(mainActivity2, !z3);
                    mainActivity2.s0(!z3 ? "Đã bật. Tool canh máy chủ shell mỗi 60 giây và tự bật lại qua ADB không dây (hoặc Shizuku nếu đang chạy): sau khi khởi động máy, khi máy chủ bị tắt, khi mở khoá màn hình, khi Wi-Fi lên, và sau khi ẩn gỡ lỗi xong.\nCần: Gỡ lỗi không dây đã bật, đã ghép nối ADB, bản quyền còn hạn." : "Đã tắt tự bật máy chủ shell.");
                    mainActivity2.q1(interfaceC1150u7);
                    return;
                }
                if (i != 1) {
                    return;
                }
                if (!z) {
                    mainActivity2.q1(interfaceC1150u7);
                } else {
                    if (z2) {
                        AbstractC1246wA.a(false, null, new C0090Ka(mainActivity2, interfaceC1150u7, 1), 31);
                        return;
                    }
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(mainActivity2).setTitle("Tắt bộ diệt tiến trình phụ?").setMessage("Đây là cài đặt áp dụng cho cả máy: Android sẽ không còn diệt các tiến trình con chạy ngầm của mọi app (máy chủ shell của HH Tool Pro thuộc loại này). Có thể bật lại bất cứ lúc nào.").setPositiveButton("Tắt", new DialogInterface.OnClickListener() { // from class: Aa
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface2, int i4) {
                            switch (i2) {
                                case 0:
                                    MainActivity mainActivity3 = MainActivity.K0;
                                    MainActivity mainActivity4 = mainActivity2;
                                    X8.e(mainActivity4, "this$0");
                                    AbstractC1246wA.a(false, null, new C0090Ka(mainActivity4, interfaceC1150u7, 2), 31);
                                    break;
                                default:
                                    MainActivity mainActivity5 = MainActivity.K0;
                                    MainActivity mainActivity6 = mainActivity2;
                                    X8.e(mainActivity6, "this$0");
                                    mainActivity6.q1(interfaceC1150u7);
                                    break;
                            }
                        }
                    }).setNegativeButton("Hủy", new DialogInterface.OnClickListener() { // from class: Aa
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface2, int i4) {
                            switch (i3) {
                                case 0:
                                    MainActivity mainActivity3 = MainActivity.K0;
                                    MainActivity mainActivity4 = mainActivity2;
                                    X8.e(mainActivity4, "this$0");
                                    AbstractC1246wA.a(false, null, new C0090Ka(mainActivity4, interfaceC1150u7, 2), 31);
                                    break;
                                default:
                                    MainActivity mainActivity5 = MainActivity.K0;
                                    MainActivity mainActivity6 = mainActivity2;
                                    X8.e(mainActivity6, "this$0");
                                    mainActivity6.q1(interfaceC1150u7);
                                    break;
                            }
                        }
                    }).create();
                    alertDialogCreate.show();
                    mainActivity2.u1(alertDialogCreate);
                }
            }
        });
        X8.d(items, "setItems(...)");
        AlertDialog alertDialogCreate = A1(items, interfaceC1150u6).create();
        alertDialogCreate.show();
        u1(alertDialogCreate);
    }

    public final void r0(Z1 z1) {
        AbstractC1246wA.a(false, null, new C0916p1((Object) getPackageManager(), (Object) this, (Object) z1, 5), 31);
    }

    public final void r1(InterfaceC1150u6 interfaceC1150u6) {
        boolean z;
        try {
            z = Settings.Secure.getInt(getContentResolver(), "navigation_mode", 0) == 2;
        } catch (Throwable unused) {
        }
        boolean z2 = getSharedPreferences("granter", 0).getBoolean("nb_on", false);
        try {
            Settings.Global.getInt(getContentResolver(), "hide_gesture_line");
        } catch (Throwable unused2) {
        }
        if (z) {
            t0("Ẩn thanh điều hướng: ".concat(z2 ? "đang bật" : "đang tắt"), BuildConfig.FLAVOR, z2 ? I2.c("Áp lại ngay", "Tắt (hiện lại thanh)") : I2.b("Bật"), interfaceC1150u6, new C1014r8(z2, this, 3));
            return;
        }
        AlertDialog alertDialogShow = new AlertDialog.Builder(this).setTitle("Ẩn thanh điều hướng").setMessage("Chỉ dùng được khi đang ở điều hướng cử chỉ.").setPositiveButton("Đóng", new N7(interfaceC1150u6, 5)).show();
        X8.b(alertDialogShow);
        u1(alertDialogShow);
    }

    public final void s0(String str) {
        L0 = str;
        if (M0) {
            try {
                getSharedPreferences("granter", 0).edit().putString("ot_last", AbstractC0059Gf.M(1500, str)).apply();
            } catch (Throwable unused) {
            }
        }
        MainActivity mainActivity = K0;
        if (mainActivity == null) {
            mainActivity = this;
        }
        mainActivity.runOnUiThread(new RunnableC0647j8(mainActivity, str, 2));
    }

    public final void s1() {
        if (T6.e(this)) {
            int i = GuardJob.a;
            try {
                if (Qv.b(this)) {
                    stopService(new Intent(this, (Class<?>) GuardService.class));
                } else {
                    startForegroundService(new Intent(this, (Class<?>) GuardService.class));
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void t0(String str, String str2, List list, InterfaceC1150u6 interfaceC1150u6, F6 f6) {
        X8.e(str, "title");
        X8.e(str2, "message");
        C0102Ld c0102Ld = new C0102Ld(false);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(U(20), U(8), U(20), U(8));
        if (true ^ AbstractC0131Of.h(str2)) {
            TextView textView = new TextView(this);
            textView.setText(str2);
            textView.setTextSize(14.0f);
            textView.setTextColor(this.j);
            textView.setPadding(0, 0, 0, U(8));
            linearLayout.addView(textView);
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                I2.g();
                throw null;
            }
            Button buttonQ = Q((String) obj, new C0180Ua(c0102Ld, this, f6, i, str, str2, list, interfaceC1150u6));
            buttonQ.setAllCaps(false);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, U(4), 0, U(4));
            buttonQ.setLayoutParams(layoutParams);
            linearLayout.addView(buttonQ);
            i = i2;
        }
        AlertDialog.Builder title = new AlertDialog.Builder(this).setTitle(str);
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(linearLayout);
        AlertDialog alertDialogShow = title.setView(scrollView).setNegativeButton(interfaceC1150u6 != null ? "Quay lại" : "Đóng", new N7(interfaceC1150u6, 3)).setOnCancelListener(new U7(1, interfaceC1150u6)).show();
        X8.b(alertDialogShow);
        u1(alertDialogShow);
        c0102Ld.b = alertDialogShow;
    }

    public final void t1() {
        C1026rb c1026rb = this.w;
        if (c1026rb == null) {
            return;
        }
        this.w = null;
        try {
            Object systemService = getSystemService("servicediscovery");
            X8.c(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            ((NsdManager) systemService).stopServiceDiscovery(c1026rb);
        } catch (Exception unused) {
        }
    }

    public final String u0(ArrayList arrayList) {
        if (!AbstractC0268au.c(this)) {
            return BuildConfig.FLAVOR;
        }
        String str = C0784m7.a;
        AbstractC1285x3.b(this, C0784m7.a, arrayList);
        String strQ = H2.q(arrayList, " ", null, null, null, 62);
        String str2 = AbstractC1104t6.a;
        String strH = AbstractC1104t6.h(this, C0784m7.h(this));
        List list = C0003Ad.a;
        StringBuilder sbL = AbstractC0023Cf.l("cur=$(settings --user 0 get system MILLET_NO_RESTRICT_APP); [ \"$cur\" = null ] && cur=''; for p in ", strQ, "; do case \",$cur,\" in *\",$p,\"*) ;; *) cur=\"${cur:+$cur,}$p\";; esac; done; settings --user 0 put system MILLET_NO_RESTRICT_APP \"$cur\"; ", strH, C0003Ad.d(this, arrayList));
        sbL.append("echo \"MILLET_NO_RESTRICT_APP=$(settings --user 0 get system MILLET_NO_RESTRICT_APP)\"");
        return sbL.toString();
    }

    public final void u1(AlertDialog alertDialog) {
        TextView textView;
        View decorView;
        Window window = alertDialog.getWindow();
        if (window != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.argb(238, 255, 249, 252));
            gradientDrawable.setCornerRadius(U(28));
            gradientDrawable.setStroke(U(1), Color.argb(90, 200, 120, 160));
            window.setBackgroundDrawable(gradientDrawable);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                Window window2 = alertDialog.getWindow();
                if (window2 != null) {
                    window2.addFlags(4);
                    WindowManager.LayoutParams attributes = window2.getAttributes();
                    attributes.setBlurBehindRadius(U(24));
                    window2.setAttributes(attributes);
                }
            } catch (Throwable unused) {
            }
        }
        Window window3 = alertDialog.getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.3f);
        }
        Window window4 = alertDialog.getWindow();
        if (window4 != null && (decorView = window4.getDecorView()) != null) {
            decorView.setScaleX(0.88f);
            decorView.setScaleY(0.88f);
            decorView.setAlpha(0.0f);
            decorView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new OvershootInterpolator(1.8f)).start();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(decorView, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
        }
        TextView textView2 = (TextView) alertDialog.findViewById(R.id.message);
        int i = this.j;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
        int identifier = getResources().getIdentifier("alertTitle", "id", "android");
        if (identifier != 0 && (textView = (TextView) alertDialog.findViewById(identifier)) != null) {
            textView.setTextColor(i);
        }
        Iterator it = I2.c(-1, -2, -3).iterator();
        while (it.hasNext()) {
            Button button = alertDialog.getButton(((Number) it.next()).intValue());
            if (button != null) {
                button.setTextColor(this.h);
            }
        }
    }

    public final void v1() {
        BarService barService = BarService.o;
        SharedPreferences sharedPreferencesX = X();
        X8.d(sharedPreferencesX, "<get-prefs>(...)");
        C0213Yb.n(this, "bar_on", Wt.e(sharedPreferencesX));
    }

    public final LinearLayout w0(String str, String str2, String str3, boolean z) {
        LinearLayout linearLayoutA0 = a0(this, str, str2, str3, false, new C1106t8(this, z, 3), 44);
        AbstractC0239aA.a(linearLayoutA0, 22, -1, true);
        Drawable foreground = linearLayoutA0.getForeground();
        linearLayoutA0.setForeground(null);
        this.s0.put(Boolean.valueOf(z), new C0018Ca(linearLayoutA0, str3, foreground));
        return linearLayoutA0;
    }

    public final void w1(String str) {
        X8.e(str, "s");
        Toast.makeText(this, str, 0).show();
    }

    public final void x1(Intent... intentArr) {
        for (Intent intent : intentArr) {
            try {
                startActivity(intent);
                return;
            } catch (Exception unused) {
            }
        }
        w1("Không mở được, hãy vào Cài đặt > Ứng dụng > HH Tool Pro để chỉnh");
    }

    public final void y1() {
        TextView textView = this.m;
        if (textView == null) {
            X8.g("tvSelected");
            throw null;
        }
        LinkedHashSet linkedHashSet = this.l;
        textView.setText(linkedHashSet.isEmpty() ? "Chưa chọn ứng dụng" : AbstractC0023Cf.e("Đã chọn ", linkedHashSet.size(), " ứng dụng (chạm vào đây để bỏ chọn hết)"));
    }

    public final void z1(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - this.C >= 5000 || this.D.length() <= 0) {
            AbstractC1246wA.a(false, null, new C0843nb(this, 23), 31);
            return;
        }
        TextView textView = this.o;
        if (textView == null) {
            X8.g("tvStatus");
            throw null;
        }
        textView.setText(this.D);
        c1(this.E);
        F(this.F);
        W0();
        Button button = this.q;
        if (button == null) {
            return;
        }
        button.setVisibility(this.r ? 8 : 0);
    }
}
