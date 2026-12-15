package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.AbstractC0057Gd;
import defpackage.AbstractC0301bh;
import defpackage.InterfaceC0136Pb;
import defpackage.InterfaceC0320c0;
import defpackage.InterfaceC1394zb;
import defpackage.MenuC0001Ab;
import defpackage.MenuItemC0028Db;
import defpackage.U0;
import defpackage.V;
import defpackage.W;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends U0 implements InterfaceC0136Pb, View.OnClickListener, InterfaceC0320c0 {
    public MenuItemC0028Db h;
    public CharSequence i;
    public Drawable j;
    public InterfaceC1394zb k;
    public V l;
    public W m;
    public boolean n;
    public boolean o;
    public final int p;
    public int q;
    public final int r;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.n = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0057Gd.c, 0, 0);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.q = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.InterfaceC0320c0
    public final boolean a() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.h.getIcon() == null;
    }

    @Override // defpackage.InterfaceC0320c0
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.InterfaceC0136Pb
    public final void c(MenuItemC0028Db menuItemC0028Db) {
        this.h = menuItemC0028Db;
        setIcon(menuItemC0028Db.getIcon());
        setTitle(menuItemC0028Db.getTitleCondensed());
        setId(menuItemC0028Db.a);
        setVisibility(menuItemC0028Db.isVisible() ? 0 : 8);
        setEnabled(menuItemC0028Db.isEnabled());
        if (menuItemC0028Db.hasSubMenu() && this.l == null) {
            this.l = new V(this);
        }
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.InterfaceC0136Pb
    public MenuItemC0028Db getItemData() {
        return this.h;
    }

    public final void h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.i);
        if (this.j != null && ((this.h.y & 4) != 4 || (!this.n && !this.o))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.i : null);
        CharSequence charSequence = this.h.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.h.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.h.r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC0301bh.a(this, z3 ? null : this.h.e);
        } else {
            AbstractC0301bh.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC1394zb interfaceC1394zb = this.k;
        if (interfaceC1394zb != null) {
            interfaceC1394zb.a(this.h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.n = g();
        h();
    }

    @Override // defpackage.U0, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i3 = this.q) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.p;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (z || this.j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        V v;
        if (this.h.hasSubMenu() && (v = this.l) != null && v.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.o != z) {
            this.o = z;
            MenuItemC0028Db menuItemC0028Db = this.h;
            if (menuItemC0028Db != null) {
                MenuC0001Ab menuC0001Ab = menuItemC0028Db.n;
                menuC0001Ab.k = true;
                menuC0001Ab.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.r;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(InterfaceC1394zb interfaceC1394zb) {
        this.k = interfaceC1394zb;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.q = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(W w) {
        this.m = w;
    }

    public void setTitle(CharSequence charSequence) {
        this.i = charSequence;
        h();
    }
}
