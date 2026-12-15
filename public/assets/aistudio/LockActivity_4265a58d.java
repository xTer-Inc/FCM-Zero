package com.hh1059.hhtool;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.hh1059.hhtoolpro.R;
import defpackage.AbstractC0895oh;
import defpackage.EnumC0878o9;
import defpackage.InterfaceC1150u6;
import defpackage.MA;
import defpackage.RunnableC1006r0;
import defpackage.V9;
import defpackage.ViewOnClickListenerC1240w4;
import defpackage.W9;
import defpackage.X8;
import defpackage.Z1;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class LockActivity extends Activity {
    public static final /* synthetic */ int n = 0;
    public TextView b;
    public Button c;
    public boolean d;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final RunnableC1006r0 e = new RunnableC1006r0(8, this);
    public final int f = Color.parseColor("#FFF4F8");
    public final int g = Color.parseColor("#FFF1F6");
    public final int h = Color.parseColor("#3B2A35");
    public final int i = Color.parseColor("#D6457F");
    public final int j = Color.parseColor("#8A6F7C");
    public final int k = Color.parseColor("#FF9DBB");
    public final int l = Color.parseColor("#FF9DBB");
    public final int m = Color.parseColor("#FF6B9D");

    public static final GradientDrawable d(LockActivity lockActivity, float f, float f2, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setGradientCenter(f, f2);
        gradientDrawable.setGradientRadius(lockActivity.a(i));
        gradientDrawable.setColors(new int[]{i2, 16777215 & i2});
        return gradientDrawable;
    }

    public final int a(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final void b(View view, int i, int i2, int i3, int i4) {
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.argb(i3, iRed, iGreen, iBlue), Color.argb(i4, iRed, iGreen, iBlue)});
        gradientDrawable.setCornerRadius(a(i));
        gradientDrawable.setStroke(a(1), Color.argb(204, 255, 255, 255));
        view.setBackground(gradientDrawable);
        view.setElevation(a(3));
        if (Build.VERSION.SDK_INT >= 28) {
            int i5 = this.k;
            view.setOutlineAmbientShadowColor(i5);
            view.setOutlineSpotShadowColor(i5);
        }
    }

    public final Intent c() {
        Uri data;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        Intent intent2 = getIntent();
        String action = intent2 != null ? intent2.getAction() : null;
        if (X8.a(action, "android.intent.action.VIEW") || X8.a(action, "android.intent.action.SEND")) {
            if (X8.a(action, "android.intent.action.VIEW")) {
                data = intent2.getData();
            } else {
                data = Build.VERSION.SDK_INT >= 33 ? (Uri) intent2.getParcelableExtra("android.intent.extra.STREAM", Uri.class) : (Uri) intent2.getParcelableExtra("android.intent.extra.STREAM");
            }
            if (data != null) {
                intent.setAction(action);
                if (X8.a(action, "android.intent.action.VIEW")) {
                    intent.setData(data);
                } else {
                    intent.putExtra("android.intent.extra.STREAM", data);
                }
                intent.setClipData(ClipData.newRawUri(BuildConfig.FLAVOR, data));
                intent.addFlags(1);
            }
        }
        return intent;
    }

    public final Button e(String str, boolean z, InterfaceC1150u6 interfaceC1150u6) {
        Button button = new Button(this);
        button.setText(str);
        button.setAllCaps(false);
        button.setStateListAnimator(null);
        button.setTextSize(14.0f);
        button.setTypeface(null, 1);
        button.setTextColor(z ? -1 : this.h);
        button.setMinHeight(a(46));
        button.setMinimumHeight(a(46));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, z ? new int[]{this.l, this.m} : new int[]{Color.argb(217, 255, 255, 255), Color.argb(128, 255, 255, 255)});
        gradientDrawable.setCornerRadius(a(24));
        if (!z) {
            gradientDrawable.setStroke(a(1), Color.argb(170, 255, 107, 157));
        }
        int i = z ? 1442840575 : 872377245;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(a(24));
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(i), gradientDrawable, gradientDrawable2));
        button.setElevation(a(z ? 5 : 2));
        button.setOnTouchListener(new V9(0.94f, 0.92f));
        button.setOnClickListener(new ViewOnClickListenerC1240w4(interfaceC1150u6, 3));
        return button;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 0;
        super.onCreate(bundle);
        if (License.a.k(this) == EnumC0878o9.a) {
            startActivity(c());
            finish();
            return;
        }
        String strD = License.d(this);
        getWindow().setStatusBarColor(this.g);
        getWindow().setNavigationBarColor(this.f);
        getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 8208);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(a(20), a(24), a(20), a(24));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(a(0), a(10), a(0), a(18));
        ImageView imageView = new ImageView(linearLayout2.getContext());
        imageView.setImageResource(R.drawable.ic_hh_logo);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a(48), a(48));
        layoutParams.setMargins(0, 0, a(12), 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setOnTouchListener(new V9(0.9f, 1.0f));
        MA.d(imageView);
        linearLayout2.addView(imageView);
        TextView textView = new TextView(linearLayout2.getContext());
        textView.setText("HH Tool Pro");
        textView.setTextSize(22.0f);
        int i2 = this.h;
        textView.setTextColor(i2);
        textView.setTypeface(null, 1);
        MA.e(textView, -2079361, -37987, -4883457);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(a(18), a(18), a(18), a(18));
        b(linearLayout3, 28, -1, 190, 140);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, a(7), 0, a(7));
        linearLayout3.setLayoutParams(layoutParams2);
        TextView textView2 = new TextView(this);
        textView2.setText("Xác thực quyền truy cập");
        textView2.setTextSize(18.0f);
        textView2.setTextColor(i2);
        textView2.setTypeface(null, 1);
        linearLayout3.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText("Mã thiết bị");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(this.j);
        textView3.setPadding(0, a(14), 0, a(6));
        linearLayout3.addView(textView3);
        TextView textView4 = new TextView(this);
        textView4.setText(strD);
        textView4.setTextSize(20.0f);
        textView4.setTextColor(this.i);
        textView4.setTypeface(null, 1);
        textView4.setTextIsSelectable(true);
        textView4.setGravity(17);
        textView4.setPadding(a(12), a(14), a(12), a(14));
        b(textView4, 18, -1, 240, 200);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, 0, 0, a(14));
        textView4.setLayoutParams(layoutParams3);
        linearLayout3.addView(textView4);
        View viewE = e("Chép mã", true, new Z1(3, this, strD));
        viewE.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout3.addView(viewE);
        linearLayout.addView(linearLayout3);
        TextView textView5 = new TextView(this);
        textView5.setText("Đang kiểm tra...");
        textView5.setTextSize(14.0f);
        textView5.setTextColor(i2);
        textView5.setLineSpacing(0.0f, 1.15f);
        this.b = textView5;
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(a(18), a(16), a(18), a(16));
        b(linearLayout4, 22, -1, 190, 140);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(0, a(7), 0, a(7));
        linearLayout4.setLayoutParams(layoutParams4);
        TextView textView6 = this.b;
        if (textView6 == null) {
            X8.g("tv");
            throw null;
        }
        linearLayout4.addView(textView6);
        linearLayout.addView(linearLayout4);
        Button buttonE = e("Xóa dữ liệu của HH Tool Pro", false, new W9(this, 1));
        buttonE.setVisibility(8);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(0, a(10), 0, 0);
        buttonE.setLayoutParams(layoutParams5);
        this.c = buttonE;
        linearLayout.addView(buttonE);
        View viewE2 = e("Liên hệ TikTok @hh_1059", false, new W9(this, i));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.setMargins(0, a(10), 0, 0);
        viewE2.setLayoutParams(layoutParams6);
        linearLayout.addView(viewE2);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setBackground(new LayerDrawable(new Drawable[]{new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1, -5390, -2824}), d(this, 0.95f, 0.02f, 300, -1426082865), d(this, 0.02f, 0.45f, 280, -1713780737), d(this, 0.95f, 0.92f, 260, -1711285817)}));
        scrollView.setFillViewport(true);
        scrollView.addView(linearLayout);
        setContentView(scrollView);
        MA.b(scrollView);
        float f = linearLayout.getResources().getDisplayMetrics().density;
        int iMin = Math.min(linearLayout.getChildCount(), 8);
        while (i < iMin) {
            View childAt = linearLayout.getChildAt(i);
            childAt.setAlpha(0.0f);
            childAt.setTranslationY(16.0f * f);
            childAt.animate().alpha(1.0f).translationY(0.0f).setStartDelay((((long) i) * 70) + 60).setDuration(380L).setInterpolator(new DecelerateInterpolator(1.8f)).start();
            i++;
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        AbstractC0895oh.a();
        this.d = false;
        this.a.removeCallbacks(this.e);
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        for (ValueAnimator valueAnimator : AbstractC0895oh.a) {
            if (valueAnimator.isPaused()) {
                valueAnimator.resume();
            }
        }
        this.d = true;
        this.a.post(this.e);
    }
}
