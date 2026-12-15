package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.hh1059.hhtoolpro.R;
import defpackage.AbstractC0057Gd;
import defpackage.AbstractC0194Vg;
import defpackage.AbstractC0301bh;
import defpackage.AbstractC0393di;
import defpackage.AbstractC0666ji;
import defpackage.C0165Sd;
import defpackage.C0202Wg;
import defpackage.C0209Xf;
import defpackage.C0210Xg;
import defpackage.C0226Zg;
import defpackage.C0255ah;
import defpackage.C0275b0;
import defpackage.C0550h1;
import defpackage.C1259we;
import defpackage.C1351ye;
import defpackage.G0;
import defpackage.H3;
import defpackage.I0;
import defpackage.InterfaceC0218Yg;
import defpackage.MenuC0001Ab;
import defpackage.MenuItemC0028Db;
import defpackage.Mt;
import defpackage.RunnableC0595i0;
import defpackage.RunnableC1006r0;
import defpackage.U0;
import defpackage.ViewOnClickListenerC0177Tg;
import defpackage.X;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public final ArrayList E;
    public final int[] F;
    public final C0165Sd G;
    public final C1259we H;
    public C0255ah I;
    public C0202Wg J;
    public boolean K;
    public OnBackInvokedCallback L;
    public OnBackInvokedDispatcher M;
    public boolean N;
    public final RunnableC1006r0 O;
    public ActionMenuView a;
    public U0 b;
    public U0 c;
    public G0 d;
    public I0 e;
    public final Drawable f;
    public final CharSequence g;
    public G0 h;
    public View i;
    public Context j;
    public int k;
    public int l;
    public int m;
    public final int n;
    public final int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public C1351ye t;
    public int u;
    public int v;
    public final int w;
    public CharSequence x;
    public CharSequence y;
    public ColorStateList z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.w = 8388627;
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new int[2];
        this.G = new C0165Sd(10);
        new ArrayList();
        this.H = new C1259we(this);
        this.O = new RunnableC1006r0(12, this);
        Context context2 = getContext();
        int[] iArr = AbstractC0057Gd.s;
        C0550h1 c0550h1O = C0550h1.o(context2, attributeSet, iArr, R.attr.toolbarStyle, 0);
        AbstractC0393di.c(this, context, iArr, attributeSet, (TypedArray) c0550h1O.b, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) c0550h1O.b;
        this.l = typedArray.getResourceId(28, 0);
        this.m = typedArray.getResourceId(19, 0);
        this.w = typedArray.getInteger(0, 8388627);
        this.n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.s = dimensionPixelOffset;
        this.r = dimensionPixelOffset;
        this.q = dimensionPixelOffset;
        this.p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.s = dimensionPixelOffset5;
        }
        this.o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        C1351ye c1351ye = this.t;
        c1351ye.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c1351ye.e = dimensionPixelSize;
            c1351ye.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c1351ye.f = dimensionPixelSize2;
            c1351ye.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c1351ye.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f = c0550h1O.i(4);
        this.g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableI = c0550h1O.i(16);
        if (drawableI != null) {
            setNavigationIcon(drawableI);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableI2 = c0550h1O.i(11);
        if (drawableI2 != null) {
            setLogo(drawableI2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c0550h1O.h(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c0550h1O.h(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        c0550h1O.p();
    }

    public static C0210Xg g() {
        C0210Xg c0210Xg = new C0210Xg(-2, -2);
        c0210Xg.b = 0;
        c0210Xg.a = 8388627;
        return c0210Xg;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C0209Xf(getContext());
    }

    public static C0210Xg h(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof C0210Xg;
        if (z) {
            C0210Xg c0210Xg = (C0210Xg) layoutParams;
            C0210Xg c0210Xg2 = new C0210Xg(c0210Xg);
            c0210Xg2.b = 0;
            c0210Xg2.b = c0210Xg.b;
            return c0210Xg2;
        }
        if (z) {
            C0210Xg c0210Xg3 = new C0210Xg((C0210Xg) layoutParams);
            c0210Xg3.b = 0;
            return c0210Xg3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C0210Xg c0210Xg4 = new C0210Xg(layoutParams);
            c0210Xg4.b = 0;
            return c0210Xg4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C0210Xg c0210Xg5 = new C0210Xg(marginLayoutParams);
        c0210Xg5.b = 0;
        ((ViewGroup.MarginLayoutParams) c0210Xg5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c0210Xg5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c0210Xg5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c0210Xg5).bottomMargin = marginLayoutParams.bottomMargin;
        return c0210Xg5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        Field field = AbstractC0393di.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                C0210Xg c0210Xg = (C0210Xg) childAt.getLayoutParams();
                if (c0210Xg.b == 0 && r(childAt) && i(c0210Xg.a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            C0210Xg c0210Xg2 = (C0210Xg) childAt2.getLayoutParams();
            if (c0210Xg2.b == 0 && r(childAt2) && i(c0210Xg2.a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z) {
        C0210Xg c0210XgH;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c0210XgH = g();
        } else {
            c0210XgH = !checkLayoutParams(layoutParams) ? h(layoutParams) : (C0210Xg) layoutParams;
        }
        c0210XgH.b = 1;
        if (!z || this.i == null) {
            addView(view, c0210XgH);
        } else {
            view.setLayoutParams(c0210XgH);
            this.E.add(view);
        }
    }

    public final void c() {
        if (this.h == null) {
            G0 g0 = new G0(getContext());
            this.h = g0;
            g0.setImageDrawable(this.f);
            this.h.setContentDescription(this.g);
            C0210Xg c0210XgG = g();
            c0210XgG.a = (this.n & 112) | 8388611;
            c0210XgG.b = 2;
            this.h.setLayoutParams(c0210XgG);
            this.h.setOnClickListener(new ViewOnClickListenerC0177Tg(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0210Xg);
    }

    public final void d() {
        if (this.t == null) {
            C1351ye c1351ye = new C1351ye();
            c1351ye.a = 0;
            c1351ye.b = 0;
            c1351ye.c = Integer.MIN_VALUE;
            c1351ye.d = Integer.MIN_VALUE;
            c1351ye.e = 0;
            c1351ye.f = 0;
            c1351ye.g = false;
            c1351ye.h = false;
            this.t = c1351ye;
        }
    }

    public final void e() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.a = actionMenuView;
            actionMenuView.setPopupTheme(this.k);
            this.a.setOnMenuItemClickListener(this.H);
            ActionMenuView actionMenuView2 = this.a;
            C0165Sd c0165Sd = new C0165Sd(14, this);
            actionMenuView2.t = null;
            actionMenuView2.u = c0165Sd;
            C0210Xg c0210XgG = g();
            c0210XgG.a = (this.n & 112) | 8388613;
            this.a.setLayoutParams(c0210XgG);
            b(this.a, false);
        }
        ActionMenuView actionMenuView3 = this.a;
        if (actionMenuView3.p == null) {
            MenuC0001Ab menuC0001Ab = (MenuC0001Ab) actionMenuView3.getMenu();
            if (this.J == null) {
                this.J = new C0202Wg(this);
            }
            this.a.setExpandedActionViewsExclusive(true);
            menuC0001Ab.b(this.J, this.j);
            s();
        }
    }

    public final void f() {
        if (this.d == null) {
            this.d = new G0(getContext());
            C0210Xg c0210XgG = g();
            c0210XgG.a = (this.n & 112) | 8388611;
            this.d.setLayoutParams(c0210XgG);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        G0 g0 = this.h;
        if (g0 != null) {
            return g0.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        G0 g0 = this.h;
        if (g0 != null) {
            return g0.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C1351ye c1351ye = this.t;
        if (c1351ye != null) {
            return c1351ye.g ? c1351ye.a : c1351ye.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C1351ye c1351ye = this.t;
        if (c1351ye != null) {
            return c1351ye.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C1351ye c1351ye = this.t;
        if (c1351ye != null) {
            return c1351ye.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C1351ye c1351ye = this.t;
        if (c1351ye != null) {
            return c1351ye.g ? c1351ye.b : c1351ye.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC0001Ab menuC0001Ab;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (menuC0001Ab = actionMenuView.p) == null || !menuC0001Ab.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.v, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = AbstractC0393di.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = AbstractC0393di.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        I0 i0 = this.e;
        if (i0 != null) {
            return i0.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        I0 i0 = this.e;
        if (i0 != null) {
            return i0.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.a.getMenu();
    }

    public View getNavButtonView() {
        return this.d;
    }

    public CharSequence getNavigationContentDescription() {
        G0 g0 = this.d;
        if (g0 != null) {
            return g0.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        G0 g0 = this.d;
        if (g0 != null) {
            return g0.getDrawable();
        }
        return null;
    }

    public C0275b0 getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.j;
    }

    public int getPopupTheme() {
        return this.k;
    }

    public CharSequence getSubtitle() {
        return this.y;
    }

    public final TextView getSubtitleTextView() {
        return this.c;
    }

    public CharSequence getTitle() {
        return this.x;
    }

    public int getTitleMarginBottom() {
        return this.s;
    }

    public int getTitleMarginEnd() {
        return this.q;
    }

    public int getTitleMarginStart() {
        return this.p;
    }

    public int getTitleMarginTop() {
        return this.r;
    }

    public final TextView getTitleTextView() {
        return this.b;
    }

    public H3 getWrapper() {
        Drawable drawable;
        if (this.I == null) {
            C0255ah c0255ah = new C0255ah();
            c0255ah.l = 0;
            c0255ah.a = this;
            c0255ah.h = getTitle();
            c0255ah.i = getSubtitle();
            c0255ah.g = c0255ah.h != null;
            c0255ah.f = getNavigationIcon();
            C0550h1 c0550h1O = C0550h1.o(getContext(), null, AbstractC0057Gd.a, R.attr.actionBarStyle, 0);
            c0255ah.m = c0550h1O.i(15);
            TypedArray typedArray = (TypedArray) c0550h1O.b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                c0255ah.g = true;
                c0255ah.h = text;
                if ((c0255ah.b & 8) != 0) {
                    Toolbar toolbar = c0255ah.a;
                    toolbar.setTitle(text);
                    if (c0255ah.g) {
                        AbstractC0393di.e(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                c0255ah.i = text2;
                if ((c0255ah.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableI = c0550h1O.i(20);
            if (drawableI != null) {
                c0255ah.e = drawableI;
                c0255ah.c();
            }
            Drawable drawableI2 = c0550h1O.i(17);
            if (drawableI2 != null) {
                c0255ah.d = drawableI2;
                c0255ah.c();
            }
            if (c0255ah.f == null && (drawable = c0255ah.m) != null) {
                c0255ah.f = drawable;
                int i = c0255ah.b & 4;
                Toolbar toolbar2 = c0255ah.a;
                if (i != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            c0255ah.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = c0255ah.c;
                if (view != null && (c0255ah.b & 16) != 0) {
                    removeView(view);
                }
                c0255ah.c = viewInflate;
                if (viewInflate != null && (c0255ah.b & 16) != 0) {
                    addView(viewInflate);
                }
                c0255ah.a(c0255ah.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.l = resourceId2;
                U0 u0 = this.b;
                if (u0 != null) {
                    u0.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.m = resourceId3;
                U0 u1 = this.c;
                if (u1 != null) {
                    u1.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            c0550h1O.p();
            if (R.string.abc_action_bar_up_description != c0255ah.l) {
                c0255ah.l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i2 = c0255ah.l;
                    c0255ah.j = i2 != 0 ? getContext().getString(i2) : null;
                    c0255ah.b();
                }
            }
            c0255ah.j = getNavigationContentDescription();
            setNavigationOnClickListener(new ViewOnClickListenerC0177Tg(c0255ah));
            this.I = c0255ah;
        }
        return this.I;
    }

    public final int i(int i) {
        Field field = AbstractC0393di.a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, layoutDirection) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    public final int j(View view, int i) {
        C0210Xg c0210Xg = (C0210Xg) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = c0210Xg.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.w & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0210Xg).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) c0210Xg).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) c0210Xg).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    public final int n(View view, int i, int i2, int[] iArr) {
        C0210Xg c0210Xg = (C0210Xg) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0210Xg).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c0210Xg).rightMargin + iMax;
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        C0210Xg c0210Xg = (C0210Xg) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0210Xg).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c0210Xg).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.O);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0262  */
    /* JADX WARN: Code duplicated, block: B:101:0x0284  */
    /* JADX WARN: Code duplicated, block: B:103:0x0287  */
    /* JADX WARN: Code duplicated, block: B:104:0x028c  */
    /* JADX WARN: Code duplicated, block: B:107:0x029b A[LOOP:0: B:106:0x0299->B:107:0x029b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02b8 A[LOOP:1: B:109:0x02b6->B:110:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02d6 A[LOOP:2: B:112:0x02d4->B:113:0x02d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0317 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0319  */
    /* JADX WARN: Code duplicated, block: B:119:0x031d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0325 A[LOOP:3: B:121:0x0323->B:122:0x0325, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0216  */
    /* JADX WARN: Code duplicated, block: B:89:0x0219  */
    /* JADX WARN: Code duplicated, block: B:91:0x0222 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0224  */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:97:0x023c  */
    /* JADX WARN: Code duplicated, block: B:98:0x025f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iN;
        int iO;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        U0 u0;
        U0 u1;
        C0210Xg c0210Xg;
        C0210Xg c0210Xg2;
        boolean z2;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int iMax2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iMax3;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList;
        int size;
        int iN2;
        int i17;
        int i18;
        int size2;
        int i19;
        int size3;
        int i20;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int size4;
        int i25;
        Field field = AbstractC0393di.a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (r(this.d)) {
            if (z3) {
                iO = o(this.d, i26, iMin2, iArr);
                iN = paddingLeft;
            } else {
                iN = n(this.d, paddingLeft, iMin2, iArr);
            }
            if (r(this.h)) {
                if (z3) {
                    iO = o(this.h, iO, iMin2, iArr);
                } else {
                    iN = n(this.h, iN, iMin2, iArr);
                }
            }
            if (r(this.a)) {
                if (z3) {
                    iN = n(this.a, iN, iMin2, iArr);
                } else {
                    iO = o(this.a, iO, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iN);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iO));
            iMax = Math.max(iN, currentContentInsetLeft);
            iMin = Math.min(iO, i26 - currentContentInsetRight);
            if (r(this.i)) {
                if (z3) {
                    iMin = o(this.i, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.i, iMax, iMin2, iArr);
                }
            }
            if (r(this.e)) {
                if (z3) {
                    iMin = o(this.e, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.e, iMax, iMin2, iArr);
                }
            }
            zR = r(this.b);
            zR2 = r(this.c);
            if (zR) {
                C0210Xg c0210Xg3 = (C0210Xg) this.b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) c0210Xg3).bottomMargin + this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210Xg3).topMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                C0210Xg c0210Xg4 = (C0210Xg) this.c.getLayoutParams();
                measuredHeight += this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210Xg4).topMargin + ((ViewGroup.MarginLayoutParams) c0210Xg4).bottomMargin;
            }
            if (!zR || zR2) {
                if (zR) {
                    u0 = this.b;
                } else {
                    u0 = this.c;
                }
                if (zR2) {
                    u1 = this.c;
                } else {
                    u1 = this.b;
                }
                c0210Xg = (C0210Xg) u0.getLayoutParams();
                c0210Xg2 = (C0210Xg) u1.getLayoutParams();
                z2 = (!zR && this.b.getMeasuredWidth() > 0) || (zR2 && this.c.getMeasuredWidth() > 0);
                i5 = this.w & 112;
                i6 = iMin2;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0210Xg).topMargin + this.r;
                } else if (i5 != 80) {
                    iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i13 = ((ViewGroup.MarginLayoutParams) c0210Xg).topMargin + this.r;
                    if (iMax3 < i13) {
                        iMax3 = i13;
                    } else {
                        i14 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                        i15 = ((ViewGroup.MarginLayoutParams) c0210Xg).bottomMargin;
                        i16 = this.s;
                        if (i14 < i15 + i16) {
                            iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) c0210Xg2).bottomMargin + i16) - i14));
                        }
                    }
                    paddingTop = paddingTop2 + iMax3;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0210Xg2).bottomMargin) - this.s) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i10 = this.p;
                    } else {
                        i10 = 0;
                    }
                    int i27 = i10 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zR) {
                        C0210Xg c0210Xg5 = (C0210Xg) this.b.getLayoutParams();
                        int measuredWidth2 = iMin - this.b.getMeasuredWidth();
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i11 = measuredWidth2 - this.q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c0210Xg5).bottomMargin;
                    } else {
                        i11 = iMin;
                    }
                    if (zR2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210Xg) this.c.getLayoutParams())).topMargin;
                        this.c.layout(iMin - this.c.getMeasuredWidth(), i28, iMin, this.c.getMeasuredHeight() + i28);
                        i12 = iMin - this.q;
                    } else {
                        i12 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i11, i12);
                    }
                    iMax = iMax;
                } else {
                    if (z2) {
                        i7 = this.p;
                    } else {
                        i7 = 0;
                    }
                    int i29 = i7 - iArr[0];
                    iMax2 = Math.max(0, i29) + iMax;
                    iArr[0] = Math.max(0, -i29);
                    if (zR) {
                        C0210Xg c0210Xg6 = (C0210Xg) this.b.getLayoutParams();
                        int measuredWidth3 = this.b.getMeasuredWidth() + iMax2;
                        int measuredHeight3 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(iMax2, paddingTop, measuredWidth3, measuredHeight3);
                        i8 = measuredWidth3 + this.q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c0210Xg6).bottomMargin;
                    } else {
                        i8 = iMax2;
                    }
                    if (zR2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210Xg) this.c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.c.getMeasuredWidth() + iMax2;
                        this.c.layout(iMax2, i30, measuredWidth4, this.c.getMeasuredHeight() + i30);
                        i9 = measuredWidth4 + this.q;
                    } else {
                        i9 = iMax2;
                    }
                    if (z2) {
                        iMax = Math.max(i8, i9);
                    } else {
                        iMax = iMax2;
                    }
                }
            } else {
                paddingLeft = paddingLeft;
                i6 = iMin2;
            }
            arrayList = this.D;
            a(arrayList, 3);
            size = arrayList.size();
            iN2 = iMax;
            for (i17 = 0; i17 < size; i17++) {
                iN2 = n((View) arrayList.get(i17), iN2, i6, iArr);
            }
            i18 = i6;
            a(arrayList, 5);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = o((View) arrayList.get(i19), iMin, i18, iArr);
            }
            a(arrayList, 1);
            int i31 = iArr[0];
            int i32 = iArr[1];
            size3 = arrayList.size();
            i20 = i32;
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view = (View) arrayList.get(i22);
                C0210Xg c0210Xg7 = (C0210Xg) view.getLayoutParams();
                int i33 = ((ViewGroup.MarginLayoutParams) c0210Xg7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) c0210Xg7).rightMargin - i20;
                int iMax4 = Math.max(0, i33);
                int iMax5 = Math.max(0, i34);
                int iMax6 = Math.max(0, -i33);
                int iMax7 = Math.max(0, -i34);
                measuredWidth += view.getMeasuredWidth() + iMax4 + iMax5;
                i22++;
                i20 = iMax7;
                i21 = iMax6;
            }
            i23 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i24 = measuredWidth + i23;
            if (i23 >= iN2) {
                if (i24 > iMin) {
                    iN2 = i23 - (i24 - iMin);
                } else {
                    iN2 = i23;
                }
            }
            size4 = arrayList.size();
            for (i25 = 0; i25 < size4; i25++) {
                iN2 = n((View) arrayList.get(i25), iN2, i18, iArr);
            }
            arrayList.clear();
        }
        iN = paddingLeft;
        iO = i26;
        if (r(this.h)) {
            if (z3) {
                iO = o(this.h, iO, iMin2, iArr);
            } else {
                iN = n(this.h, iN, iMin2, iArr);
            }
        }
        if (r(this.a)) {
            if (z3) {
                iN = n(this.a, iN, iMin2, iArr);
            } else {
                iO = o(this.a, iO, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iN);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iO));
        iMax = Math.max(iN, currentContentInsetLeft2);
        iMin = Math.min(iO, i26 - currentContentInsetRight2);
        if (r(this.i)) {
            if (z3) {
                iMin = o(this.i, iMin, iMin2, iArr);
            } else {
                iMax = n(this.i, iMax, iMin2, iArr);
            }
        }
        if (r(this.e)) {
            if (z3) {
                iMin = o(this.e, iMin, iMin2, iArr);
            } else {
                iMax = n(this.e, iMax, iMin2, iArr);
            }
        }
        zR = r(this.b);
        zR2 = r(this.c);
        if (zR) {
            C0210Xg c0210Xg8 = (C0210Xg) this.b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) c0210Xg8).bottomMargin + this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210Xg8).topMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            C0210Xg c0210Xg9 = (C0210Xg) this.c.getLayoutParams();
            measuredHeight += this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210Xg9).topMargin + ((ViewGroup.MarginLayoutParams) c0210Xg9).bottomMargin;
        }
        if (zR) {
            if (zR) {
                u0 = this.b;
            } else {
                u0 = this.c;
            }
            if (zR2) {
                u1 = this.c;
            } else {
                u1 = this.b;
            }
            c0210Xg = (C0210Xg) u0.getLayoutParams();
            c0210Xg2 = (C0210Xg) u1.getLayoutParams();
            if (zR) {
            }
            i5 = this.w & 112;
            i6 = iMin2;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0210Xg).topMargin + this.r;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) c0210Xg).topMargin + this.r;
                if (iMax3 < i13) {
                    iMax3 = i13;
                } else {
                    i14 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) c0210Xg).bottomMargin;
                    i16 = this.s;
                    if (i14 < i15 + i16) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) c0210Xg2).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0210Xg2).bottomMargin) - this.s) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.p;
                } else {
                    i10 = 0;
                }
                int i210 = i10 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zR) {
                    C0210Xg c0210Xg10 = (C0210Xg) this.b.getLayoutParams();
                    int measuredWidth5 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight4 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i11 = measuredWidth5 - this.q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c0210Xg10).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zR2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210Xg) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i211, iMin, this.c.getMeasuredHeight() + i211);
                    i12 = iMin - this.q;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.p;
                } else {
                    i7 = 0;
                }
                int i212 = i7 - iArr[0];
                iMax2 = Math.max(0, i212) + iMax;
                iArr[0] = Math.max(0, -i212);
                if (zR) {
                    C0210Xg c0210Xg11 = (C0210Xg) this.b.getLayoutParams();
                    int measuredWidth6 = this.b.getMeasuredWidth() + iMax2;
                    int measuredHeight5 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax2, paddingTop, measuredWidth6, measuredHeight5);
                    i8 = measuredWidth6 + this.q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c0210Xg11).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zR2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210Xg) this.c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.c.getMeasuredWidth() + iMax2;
                    this.c.layout(iMax2, i35, measuredWidth7, this.c.getMeasuredHeight() + i35);
                    i9 = measuredWidth7 + this.q;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        } else {
            if (zR) {
                u0 = this.b;
            } else {
                u0 = this.c;
            }
            if (zR2) {
                u1 = this.c;
            } else {
                u1 = this.b;
            }
            c0210Xg = (C0210Xg) u0.getLayoutParams();
            c0210Xg2 = (C0210Xg) u1.getLayoutParams();
            if (zR) {
            }
            i5 = this.w & 112;
            i6 = iMin2;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0210Xg).topMargin + this.r;
            } else if (i5 != 80) {
                iMax3 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i13 = ((ViewGroup.MarginLayoutParams) c0210Xg).topMargin + this.r;
                if (iMax3 < i13) {
                    iMax3 = i13;
                } else {
                    i14 = (((height - paddingBottom) - measuredHeight) - iMax3) - paddingTop2;
                    i15 = ((ViewGroup.MarginLayoutParams) c0210Xg).bottomMargin;
                    i16 = this.s;
                    if (i14 < i15 + i16) {
                        iMax3 = Math.max(0, iMax3 - ((((ViewGroup.MarginLayoutParams) c0210Xg2).bottomMargin + i16) - i14));
                    }
                }
                paddingTop = paddingTop2 + iMax3;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0210Xg2).bottomMargin) - this.s) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i10 = this.p;
                } else {
                    i10 = 0;
                }
                int i213 = i10 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zR) {
                    C0210Xg c0210Xg12 = (C0210Xg) this.b.getLayoutParams();
                    int measuredWidth8 = iMin - this.b.getMeasuredWidth();
                    int measuredHeight6 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i11 = measuredWidth8 - this.q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c0210Xg12).bottomMargin;
                } else {
                    i11 = iMin;
                }
                if (zR2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210Xg) this.c.getLayoutParams())).topMargin;
                    this.c.layout(iMin - this.c.getMeasuredWidth(), i214, iMin, this.c.getMeasuredHeight() + i214);
                    i12 = iMin - this.q;
                } else {
                    i12 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i11, i12);
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i7 = this.p;
                } else {
                    i7 = 0;
                }
                int i215 = i7 - iArr[0];
                iMax2 = Math.max(0, i215) + iMax;
                iArr[0] = Math.max(0, -i215);
                if (zR) {
                    C0210Xg c0210Xg13 = (C0210Xg) this.b.getLayoutParams();
                    int measuredWidth9 = this.b.getMeasuredWidth() + iMax2;
                    int measuredHeight7 = this.b.getMeasuredHeight() + paddingTop;
                    this.b.layout(iMax2, paddingTop, measuredWidth9, measuredHeight7);
                    i8 = measuredWidth9 + this.q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c0210Xg13).bottomMargin;
                } else {
                    i8 = iMax2;
                }
                if (zR2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210Xg) this.c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.c.getMeasuredWidth() + iMax2;
                    this.c.layout(iMax2, i36, measuredWidth10, this.c.getMeasuredHeight() + i36);
                    i9 = measuredWidth10 + this.q;
                } else {
                    i9 = iMax2;
                }
                if (z2) {
                    iMax = Math.max(i8, i9);
                } else {
                    iMax = iMax2;
                }
            }
        }
        arrayList = this.D;
        a(arrayList, 3);
        size = arrayList.size();
        iN2 = iMax;
        while (i17 < size) {
            iN2 = n((View) arrayList.get(i17), iN2, i6, iArr);
        }
        i18 = i6;
        a(arrayList, 5);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = o((View) arrayList.get(i19), iMin, i18, iArr);
        }
        a(arrayList, 1);
        int i37 = iArr[0];
        int i38 = iArr[1];
        size3 = arrayList.size();
        i20 = i38;
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view2 = (View) arrayList.get(i22);
            C0210Xg c0210Xg14 = (C0210Xg) view2.getLayoutParams();
            int i39 = ((ViewGroup.MarginLayoutParams) c0210Xg14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) c0210Xg14).rightMargin - i20;
            int iMax8 = Math.max(0, i39);
            int iMax9 = Math.max(0, i310);
            int iMax10 = Math.max(0, -i39);
            int iMax11 = Math.max(0, -i310);
            measuredWidth += view2.getMeasuredWidth() + iMax8 + iMax9;
            i22++;
            i20 = iMax11;
            i21 = iMax10;
        }
        i23 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i24 = measuredWidth + i23;
        if (i23 >= iN2) {
            if (i24 > iMin) {
                iN2 = i23 - (i24 - iMin);
            } else {
                iN2 = i23;
            }
        }
        size4 = arrayList.size();
        while (i25 < size4) {
            iN2 = n((View) arrayList.get(i25), iN2, i18, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = AbstractC0666ji.a(this);
        int i3 = !zA ? 1 : 0;
        int i4 = 0;
        if (r(this.d)) {
            q(this.d, i, 0, i2, this.o);
            iK = k(this.d) + this.d.getMeasuredWidth();
            iMax = Math.max(0, l(this.d) + this.d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.h)) {
            q(this.h, i, 0, i2, this.o);
            iK = k(this.h) + this.h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.h) + this.h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.F;
        iArr[zA ? 1 : 0] = iMax4;
        if (r(this.a)) {
            q(this.a, i, iMax3, i2, this.o);
            iK2 = k(this.a) + this.a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.a) + this.a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - iK2);
        if (r(this.i)) {
            iMax5 += p(this.i, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        }
        if (r(this.e)) {
            iMax5 += p(this.e, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.e) + this.e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((C0210Xg) childAt.getLayoutParams()).b == 0 && r(childAt)) {
                iMax5 += p(childAt, i, iMax5, i2, 0, iArr);
                iMax = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i6 = this.r + this.s;
        int i7 = this.p + this.q;
        if (r(this.b)) {
            p(this.b, i, iMax5 + i7, i2, i6, iArr);
            int iK3 = k(this.b) + this.b.getMeasuredWidth();
            iL = l(this.b) + this.b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (r(this.c)) {
            iMax2 = Math.max(iMax2, p(this.c, i, iMax5 + i7, i2, iL + i6, iArr));
            iL += l(this.c) + this.c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.K) {
            i4 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i4 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i4);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C0226Zg)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0226Zg c0226Zg = (C0226Zg) parcelable;
        super.onRestoreInstanceState(c0226Zg.a);
        ActionMenuView actionMenuView = this.a;
        MenuC0001Ab menuC0001Ab = actionMenuView != null ? actionMenuView.p : null;
        int i = c0226Zg.c;
        if (i != 0 && this.J != null && menuC0001Ab != null && (menuItemFindItem = menuC0001Ab.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c0226Zg.d) {
            RunnableC1006r0 runnableC1006r0 = this.O;
            removeCallbacks(runnableC1006r0);
            post(runnableC1006r0);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        C1351ye c1351ye = this.t;
        boolean z = i == 1;
        if (z == c1351ye.g) {
            return;
        }
        c1351ye.g = z;
        if (!c1351ye.h) {
            c1351ye.a = c1351ye.e;
            c1351ye.b = c1351ye.f;
            return;
        }
        if (z) {
            int i2 = c1351ye.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = c1351ye.e;
            }
            c1351ye.a = i2;
            int i3 = c1351ye.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = c1351ye.f;
            }
            c1351ye.b = i3;
            return;
        }
        int i4 = c1351ye.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = c1351ye.e;
        }
        c1351ye.a = i4;
        int i5 = c1351ye.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = c1351ye.f;
        }
        c1351ye.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0275b0 c0275b0;
        X x;
        MenuItemC0028Db menuItemC0028Db;
        C0226Zg c0226Zg = new C0226Zg(super.onSaveInstanceState());
        C0202Wg c0202Wg = this.J;
        if (c0202Wg != null && (menuItemC0028Db = c0202Wg.b) != null) {
            c0226Zg.c = menuItemC0028Db.a;
        }
        ActionMenuView actionMenuView = this.a;
        c0226Zg.d = (actionMenuView == null || (c0275b0 = actionMenuView.s) == null || (x = c0275b0.r) == null || !x.b()) ? false : true;
        return c0226Zg;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    public final int p(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    public final void s() {
        boolean z;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = AbstractC0194Vg.a(this);
            C0202Wg c0202Wg = this.J;
            if (c0202Wg == null || c0202Wg.b == null || onBackInvokedDispatcherA == null) {
                z = false;
            } else {
                Field field = AbstractC0393di.a;
                if (isAttachedToWindow() && this.N) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z && this.M == null) {
                if (this.L == null) {
                    this.L = AbstractC0194Vg.b(new RunnableC0595i0(8, this));
                }
                AbstractC0194Vg.c(onBackInvokedDispatcherA, this.L);
                this.M = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.M) == null) {
                return;
            }
            AbstractC0194Vg.d(onBackInvokedDispatcher, this.L);
            this.M = null;
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.N != z) {
            this.N = z;
            s();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(Mt.b(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.K = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.v) {
            this.v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.u) {
            this.u = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(Mt.b(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(Mt.b(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC0218Yg interfaceC0218Yg) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.k != i) {
            this.k = i;
            if (i == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.r = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C0210Xg c0210Xg = new C0210Xg(context, attributeSet);
        c0210Xg.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0057Gd.b);
        c0210Xg.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        c0210Xg.b = 0;
        return c0210Xg;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        G0 g0 = this.h;
        if (g0 != null) {
            g0.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.h.setImageDrawable(drawable);
        } else {
            G0 g0 = this.h;
            if (g0 != null) {
                g0.setImageDrawable(this.f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.e == null) {
                this.e = new I0(getContext(), 0);
            }
            if (!m(this.e)) {
                b(this.e, true);
            }
        } else {
            I0 i0 = this.e;
            if (i0 != null && m(i0)) {
                removeView(this.e);
                this.E.remove(this.e);
            }
        }
        I0 i1 = this.e;
        if (i1 != null) {
            i1.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.e == null) {
            this.e = new I0(getContext(), 0);
        }
        I0 i0 = this.e;
        if (i0 != null) {
            i0.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        G0 g0 = this.d;
        if (g0 != null) {
            g0.setContentDescription(charSequence);
            AbstractC0301bh.a(this.d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.d)) {
                b(this.d, true);
            }
        } else {
            G0 g0 = this.d;
            if (g0 != null && m(g0)) {
                removeView(this.d);
                this.E.remove(this.d);
            }
        }
        G0 g1 = this.d;
        if (g1 != null) {
            g1.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            U0 u0 = this.c;
            if (u0 != null && m(u0)) {
                removeView(this.c);
                this.E.remove(this.c);
            }
        } else {
            if (this.c == null) {
                Context context = getContext();
                U0 u1 = new U0(context, null);
                this.c = u1;
                u1.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!m(this.c)) {
                b(this.c, true);
            }
        }
        U0 u2 = this.c;
        if (u2 != null) {
            u2.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        U0 u0 = this.c;
        if (u0 != null) {
            u0.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            U0 u0 = this.b;
            if (u0 != null && m(u0)) {
                removeView(this.b);
                this.E.remove(this.b);
            }
        } else {
            if (this.b == null) {
                Context context = getContext();
                U0 u1 = new U0(context, null);
                this.b = u1;
                u1.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.l;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.z;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!m(this.b)) {
                b(this.b, true);
            }
        }
        U0 u2 = this.b;
        if (u2 != null) {
            u2.setText(charSequence);
        }
        this.x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.z = colorStateList;
        U0 u0 = this.b;
        if (u0 != null) {
            u0.setTextColor(colorStateList);
        }
    }
}
