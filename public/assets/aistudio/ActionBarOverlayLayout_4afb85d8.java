package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.hh1059.hhtoolpro.R;
import defpackage.AbstractC0187Uh;
import defpackage.AbstractC0203Wh;
import defpackage.AbstractC0393di;
import defpackage.AbstractC0942pi;
import defpackage.C0255ah;
import defpackage.C0804mi;
import defpackage.C0850ni;
import defpackage.C0896oi;
import defpackage.C0982qc;
import defpackage.C1217vi;
import defpackage.C1263wi;
import defpackage.H3;
import defpackage.InterfaceC0890oc;
import defpackage.InterfaceC0936pc;
import defpackage.Mt;
import defpackage.Q;
import defpackage.S;
import defpackage.S8;
import defpackage.T;
import defpackage.U;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0890oc, InterfaceC0936pc {
    public static final int[] y = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public int a;
    public ContentFrameLayout b;
    public ActionBarContainer c;
    public H3 d;
    public Drawable e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public final Rect l;
    public final Rect m;
    public final Rect n;
    public C1263wi o;
    public C1263wi p;
    public C1263wi q;
    public C1263wi r;
    public OverScroller s;
    public ViewPropertyAnimator t;
    public final Q u;
    public final S v;
    public final S w;
    public final C0982qc x;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new Rect();
        this.m = new Rect();
        this.n = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C1263wi c1263wi = C1263wi.b;
        this.o = c1263wi;
        this.p = c1263wi;
        this.q = c1263wi;
        this.r = c1263wi;
        this.u = new Q(this);
        this.v = new S(this, 0);
        this.w = new S(this, 1);
        i(context);
        this.x = new C0982qc();
    }

    public static boolean g(View view, Rect rect, boolean z) {
        boolean z2;
        U u = (U) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) u).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) u).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) u).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) u).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) u).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) u).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) u).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) u).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.InterfaceC0890oc
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.InterfaceC0936pc
    public final void b(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        c(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.InterfaceC0890oc
    public final void c(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof U;
    }

    @Override // defpackage.InterfaceC0890oc
    public final void d(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.e == null || this.f) {
            return;
        }
        if (this.c.getVisibility() == 0) {
            translationY = (int) (this.c.getTranslationY() + this.c.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.e.setBounds(0, translationY, getWidth(), this.e.getIntrinsicHeight() + translationY);
        this.e.draw(canvas);
    }

    @Override // defpackage.InterfaceC0890oc
    public final void e(int i, int i2, int i3, int[] iArr) {
    }

    @Override // defpackage.InterfaceC0890oc
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new U(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new U(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.c;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0982qc c0982qc = this.x;
        return c0982qc.b | c0982qc.a;
    }

    public CharSequence getTitle() {
        j();
        return ((C0255ah) this.d).a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.v);
        removeCallbacks(this.w);
        ViewPropertyAnimator viewPropertyAnimator = this.t;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(y);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.e = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f = context.getApplicationInfo().targetSdkVersion < 19;
        this.s = new OverScroller(context);
    }

    public final void j() {
        H3 wrapper;
        if (this.b == null) {
            this.b = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.c = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof H3) {
                wrapper = (H3) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.d = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        C1263wi c1263wiC = C1263wi.c(windowInsets, this);
        C1217vi c1217vi = c1263wiC.a;
        boolean zG = g(this.c, new Rect(c1217vi.g().a, c1217vi.g().b, c1217vi.g().c, c1217vi.g().d), false);
        Field field = AbstractC0393di.a;
        Rect rect = this.l;
        AbstractC0203Wh.b(this, c1263wiC, rect);
        C1263wi c1263wiH = c1217vi.h(rect.left, rect.top, rect.right, rect.bottom);
        this.o = c1263wiH;
        boolean z = true;
        if (!this.p.equals(c1263wiH)) {
            this.p = this.o;
            zG = true;
        }
        Rect rect2 = this.m;
        if (rect2.equals(rect)) {
            z = zG;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return c1217vi.a().a.c().a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        Field field = AbstractC0393di.a;
        AbstractC0187Uh.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                U u = (U) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) u).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) u).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        AbstractC0942pi c0850ni;
        j();
        measureChildWithMargins(this.c, i, 0, i2, 0);
        U u = (U) this.c.getLayoutParams();
        int iMax = Math.max(0, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) u).leftMargin + ((ViewGroup.MarginLayoutParams) u).rightMargin);
        int iMax2 = Math.max(0, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) u).topMargin + ((ViewGroup.MarginLayoutParams) u).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.c.getMeasuredState());
        Field field = AbstractC0393di.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.a;
            if (this.h && this.c.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            measuredHeight = this.c.getVisibility() != 8 ? this.c.getMeasuredHeight() : 0;
        }
        Rect rect = this.l;
        Rect rect2 = this.n;
        rect2.set(rect);
        C1263wi c1263wi = this.o;
        this.q = c1263wi;
        if (this.g || z) {
            S8 s8A = S8.a(c1263wi.a.g().a, this.q.a.g().b + measuredHeight, this.q.a.g().c, this.q.a.g().d);
            C1263wi c1263wi2 = this.q;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                c0850ni = new C0896oi(c1263wi2);
            } else {
                c0850ni = i3 >= 29 ? new C0850ni(c1263wi2) : new C0804mi(c1263wi2);
            }
            c0850ni.d(s8A);
            this.q = c0850ni.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.q = c1263wi.a.h(0, measuredHeight, 0, 0);
        }
        g(this.b, rect2, true);
        if (!this.r.equals(this.q)) {
            C1263wi c1263wi3 = this.q;
            this.r = c1263wi3;
            ContentFrameLayout contentFrameLayout = this.b;
            WindowInsets windowInsetsB = c1263wi3.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsA = AbstractC0187Uh.a(contentFrameLayout, windowInsetsB);
                if (!windowInsetsA.equals(windowInsetsB)) {
                    C1263wi.c(windowInsetsA, contentFrameLayout);
                }
            }
        }
        measureChildWithMargins(this.b, i, 0, i2, 0);
        U u2 = (U) this.b.getLayoutParams();
        int iMax3 = Math.max(iMax, this.b.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) u2).leftMargin + ((ViewGroup.MarginLayoutParams) u2).rightMargin);
        int iMax4 = Math.max(iMax2, this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) u2).topMargin + ((ViewGroup.MarginLayoutParams) u2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.b.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.i || !z) {
            return false;
        }
        this.s.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.s.getFinalY() > this.c.getHeight()) {
            h();
            this.w.run();
        } else {
            h();
            this.v.run();
        }
        this.j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.k + i2;
        this.k = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.x.a = i;
        this.k = getActionBarHideOffset();
        h();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.c.getVisibility() != 0) {
            return false;
        }
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.i || this.j) {
            return;
        }
        if (this.k <= this.c.getHeight()) {
            h();
            postDelayed(this.v, 600L);
        } else {
            h();
            postDelayed(this.w, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.c.setTranslationY(-Math.max(0, Math.min(i, this.c.getHeight())));
    }

    public void setActionBarVisibilityCallback(T t) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.h = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.i) {
            this.i = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        j();
        C0255ah c0255ah = (C0255ah) this.d;
        c0255ah.d = i != 0 ? Mt.b(c0255ah.a.getContext(), i) : null;
        c0255ah.c();
    }

    public void setLogo(int i) {
        j();
        C0255ah c0255ah = (C0255ah) this.d;
        c0255ah.e = i != 0 ? Mt.b(c0255ah.a.getContext(), i) : null;
        c0255ah.c();
    }

    public void setOverlayMode(boolean z) {
        this.g = z;
        this.f = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((C0255ah) this.d).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        C0255ah c0255ah = (C0255ah) this.d;
        if (c0255ah.g) {
            return;
        }
        c0255ah.h = charSequence;
        if ((c0255ah.b & 8) != 0) {
            Toolbar toolbar = c0255ah.a;
            toolbar.setTitle(charSequence);
            if (c0255ah.g) {
                AbstractC0393di.e(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new U(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        C0255ah c0255ah = (C0255ah) this.d;
        c0255ah.d = drawable;
        c0255ah.c();
    }
}
