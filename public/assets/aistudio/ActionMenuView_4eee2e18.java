package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import defpackage.AbstractC0666ji;
import defpackage.C0165Sd;
import defpackage.C0229a0;
import defpackage.C0275b0;
import defpackage.C0363cy;
import defpackage.C0366d0;
import defpackage.F9;
import defpackage.G9;
import defpackage.InterfaceC0118Nb;
import defpackage.InterfaceC0320c0;
import defpackage.InterfaceC0411e0;
import defpackage.InterfaceC1394zb;
import defpackage.MenuC0001Ab;
import defpackage.MenuItemC0028Db;
import defpackage.X;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends G9 implements InterfaceC1394zb {
    public MenuC0001Ab p;
    public Context q;
    public int r;
    public C0275b0 s;
    public InterfaceC0118Nb t;
    public C0165Sd u;
    public boolean v;
    public int w;
    public final int x;
    public final int y;
    public InterfaceC0411e0 z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.x = (int) (56.0f * f);
        this.y = (int) (f * 4.0f);
        this.q = context;
        this.r = 0;
    }

    public static C0366d0 h() {
        C0366d0 c0366d0 = new C0366d0(-2, -2);
        c0366d0.a = false;
        ((LinearLayout.LayoutParams) c0366d0).gravity = 16;
        return c0366d0;
    }

    public static C0366d0 i(ViewGroup.LayoutParams layoutParams) {
        C0366d0 c0366d0;
        if (layoutParams == null) {
            return h();
        }
        if (layoutParams instanceof C0366d0) {
            C0366d0 c0366d1 = (C0366d0) layoutParams;
            c0366d0 = new C0366d0(c0366d1);
            c0366d0.a = c0366d1.a;
        } else {
            c0366d0 = new C0366d0(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0366d0).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0366d0).gravity = 16;
        }
        return c0366d0;
    }

    @Override // defpackage.InterfaceC1394zb
    public final boolean a(MenuItemC0028Db menuItemC0028Db) {
        return this.p.p(menuItemC0028Db, null, 0);
    }

    @Override // defpackage.G9, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0366d0;
    }

    @Override // defpackage.G9
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ F9 generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // defpackage.G9
    /* JADX INFO: renamed from: e */
    public final F9 generateLayoutParams(AttributeSet attributeSet) {
        return new C0366d0(getContext(), attributeSet);
    }

    @Override // defpackage.G9
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ F9 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // defpackage.G9, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // defpackage.G9, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.p == null) {
            Context context = getContext();
            MenuC0001Ab menuC0001Ab = new MenuC0001Ab(context);
            this.p = menuC0001Ab;
            menuC0001Ab.e = new C0165Sd(3, this);
            C0275b0 c0275b0 = new C0275b0(context);
            this.s = c0275b0;
            c0275b0.k = true;
            c0275b0.l = true;
            InterfaceC0118Nb c0363cy = this.t;
            if (c0363cy == null) {
                c0363cy = new C0363cy(3);
            }
            c0275b0.e = c0363cy;
            this.p.b(c0275b0, this.q);
            C0275b0 c0275b1 = this.s;
            c0275b1.g = this;
            this.p = c0275b1.c;
        }
        return this.p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0275b0 c0275b0 = this.s;
        C0229a0 c0229a0 = c0275b0.h;
        if (c0229a0 != null) {
            return c0229a0.getDrawable();
        }
        if (c0275b0.j) {
            return c0275b0.i;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i) {
        boolean zB = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC0320c0)) {
            zB = ((InterfaceC0320c0) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC0320c0)) ? zB : zB | ((InterfaceC0320c0) childAt2).a();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0275b0 c0275b0 = this.s;
        if (c0275b0 != null) {
            c0275b0.b();
            X x = this.s.r;
            if (x == null || !x.b()) {
                return;
            }
            this.s.d();
            this.s.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0275b0 c0275b0 = this.s;
        if (c0275b0 != null) {
            c0275b0.d();
            X x = c0275b0.s;
            if (x == null || !x.b()) {
                return;
            }
            x.j.dismiss();
        }
    }

    @Override // defpackage.G9, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.v) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zA = AbstractC0666ji.a(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0366d0 c0366d0 = (C0366d0) childAt.getLayoutParams();
                if (c0366d0.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0366d0).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0366d0).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0366d0).leftMargin) + ((LinearLayout.LayoutParams) c0366d0).rightMargin;
                    j(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                C0366d0 c0366d1 = (C0366d0) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0366d1.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) c0366d1).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0366d1).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            C0366d0 c0366d2 = (C0366d0) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0366d2.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) c0366d2).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c0366d2).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // defpackage.G9, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        ?? r1;
        int i7;
        MenuC0001Ab menuC0001Ab;
        boolean z2 = this.v;
        boolean z3 = View.MeasureSpec.getMode(i) == 1073741824;
        this.v = z3;
        if (z2 != z3) {
            this.w = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.v && (menuC0001Ab = this.p) != null && size != this.w) {
            this.w = size;
            menuC0001Ab.o(true);
        }
        int childCount = getChildCount();
        if (!this.v || childCount <= 0) {
            for (int i8 = 0; i8 < childCount; i8++) {
                C0366d0 c0366d0 = (C0366d0) getChildAt(i8).getLayoutParams();
                ((LinearLayout.LayoutParams) c0366d0).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0366d0).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i9 = size2 - paddingRight;
        int i10 = this.x;
        int i11 = i9 / i10;
        int i12 = i9 % i10;
        if (i11 == 0) {
            setMeasuredDimension(i9, 0);
            return;
        }
        int i13 = (i12 / i11) + i10;
        int childCount2 = getChildCount();
        int i14 = 0;
        int iMax = 0;
        int i15 = 0;
        boolean z4 = false;
        int i16 = 0;
        int iMax2 = 0;
        long j = 0;
        while (true) {
            i3 = this.y;
            if (i15 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i15);
            int i17 = size3;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i18 = i14 + 1;
                if (z5) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C0366d0 c0366d1 = (C0366d0) childAt.getLayoutParams();
                c0366d1.f = false;
                c0366d1.c = 0;
                c0366d1.b = 0;
                c0366d1.d = false;
                ((LinearLayout.LayoutParams) c0366d1).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0366d1).rightMargin = 0;
                c0366d1.e = z5 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i19 = c0366d1.a ? 1 : i11;
                C0366d0 c0366d2 = (C0366d0) childAt.getLayoutParams();
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z5 ? (ActionMenuItemView) childAt : null;
                boolean z6 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i19 <= 0 || (z6 && i19 < 2)) {
                    i7 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i19 * i13, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i7 = measuredWidth / i13;
                    if (measuredWidth % i13 != 0) {
                        i7++;
                    }
                    if (z6 && i7 < 2) {
                        i7 = 2;
                    }
                }
                c0366d2.d = !c0366d2.a && z6;
                c0366d2.b = i7;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i7 * i13, 1073741824), iMakeMeasureSpec);
                iMax = Math.max(iMax, i7);
                if (c0366d1.d) {
                    i16++;
                }
                if (c0366d1.a) {
                    z4 = true;
                }
                i11 -= i7;
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                if (i7 == 1) {
                    j |= (long) (1 << i15);
                }
                i14 = i18;
            }
            i15++;
            size3 = i17;
            paddingBottom = paddingBottom;
            i9 = i9;
        }
        int i20 = i9;
        int i21 = size3;
        int i22 = iMax2;
        boolean z7 = z4 && i14 == 2;
        boolean z8 = false;
        while (true) {
            if (i16 <= 0 || i11 <= 0) {
                i4 = i22;
                z = z8;
                break;
            }
            int i23 = Integer.MAX_VALUE;
            int i24 = 0;
            int i25 = 0;
            long j2 = 0;
            while (i25 < childCount2) {
                int i26 = i22;
                C0366d0 c0366d3 = (C0366d0) getChildAt(i25).getLayoutParams();
                boolean z9 = z8;
                if (c0366d3.d) {
                    int i27 = c0366d3.b;
                    if (i27 < i23) {
                        j2 = 1 << i25;
                        i23 = i27;
                        i24 = 1;
                    } else if (i27 == i23) {
                        i24++;
                        j2 |= 1 << i25;
                    }
                }
                i25++;
                z8 = z9;
                i22 = i26;
            }
            i4 = i22;
            z = z8;
            j |= j2;
            if (i24 > i11) {
                break;
            }
            int i28 = i23 + 1;
            int i29 = 0;
            while (i29 < childCount2) {
                View childAt2 = getChildAt(i29);
                C0366d0 c0366d4 = (C0366d0) childAt2.getLayoutParams();
                int i30 = mode;
                int i31 = childMeasureSpec;
                int i32 = childCount2;
                long j3 = 1 << i29;
                if ((j2 & j3) != 0) {
                    if (z7 && c0366d4.e) {
                        r1 = 1;
                        r1 = 1;
                        if (i11 == 1) {
                            childAt2.setPadding(i3 + i13, 0, i3, 0);
                        }
                    } else {
                        r1 = 1;
                    }
                    c0366d4.b += r1;
                    c0366d4.f = r1;
                    i11--;
                } else if (c0366d4.b == i28) {
                    j |= j3;
                }
                i29++;
                childMeasureSpec = i31;
                mode = i30;
                childCount2 = i32;
            }
            i22 = i4;
            z8 = true;
        }
        int i33 = childMeasureSpec;
        int i34 = childCount2;
        boolean z10 = !z4 && i14 == 1;
        if (i11 <= 0 || j == 0 || (i11 >= i14 - 1 && !z10 && iMax <= 1)) {
            i5 = i34;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z10) {
                if ((j & 1) != 0 && !((C0366d0) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i35 = i34 - 1;
                if ((j & ((long) (1 << i35))) != 0 && !((C0366d0) getChildAt(i35).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i36 = fBitCount > 0.0f ? (int) ((i11 * i13) / fBitCount) : 0;
            i5 = i34;
            for (int i37 = 0; i37 < i5; i37++) {
                if ((j & ((long) (1 << i37))) != 0) {
                    View childAt3 = getChildAt(i37);
                    C0366d0 c0366d5 = (C0366d0) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0366d5.c = i36;
                        c0366d5.f = true;
                        if (i37 == 0 && !c0366d5.e) {
                            ((LinearLayout.LayoutParams) c0366d5).leftMargin = (-i36) / 2;
                        }
                        z = true;
                    } else if (c0366d5.a) {
                        c0366d5.c = i36;
                        c0366d5.f = true;
                        ((LinearLayout.LayoutParams) c0366d5).rightMargin = (-i36) / 2;
                        z = true;
                    } else {
                        if (i37 != 0) {
                            ((LinearLayout.LayoutParams) c0366d5).leftMargin = i36 / 2;
                        }
                        if (i37 != i5 - 1) {
                            ((LinearLayout.LayoutParams) c0366d5).rightMargin = i36 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            int i38 = 0;
            while (i38 < i5) {
                View childAt4 = getChildAt(i38);
                C0366d0 c0366d6 = (C0366d0) childAt4.getLayoutParams();
                if (c0366d6.f) {
                    i6 = i33;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0366d6.b * i13) + c0366d6.c, 1073741824), i6);
                } else {
                    i6 = i33;
                }
                i38++;
                i33 = i6;
            }
        }
        setMeasuredDimension(i20, mode != 1073741824 ? i4 : i21);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.s.p = z;
    }

    public void setOnMenuItemClickListener(InterfaceC0411e0 interfaceC0411e0) {
        this.z = interfaceC0411e0;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0275b0 c0275b0 = this.s;
        C0229a0 c0229a0 = c0275b0.h;
        if (c0229a0 != null) {
            c0229a0.setImageDrawable(drawable);
        } else {
            c0275b0.j = true;
            c0275b0.i = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
    }

    public void setPopupTheme(int i) {
        if (this.r != i) {
            this.r = i;
            if (i == 0) {
                this.q = getContext();
            } else {
                this.q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C0275b0 c0275b0) {
        this.s = c0275b0;
        c0275b0.g = this;
        this.p = c0275b0.c;
    }

    @Override // defpackage.G9, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0366d0(getContext(), attributeSet);
    }
}
