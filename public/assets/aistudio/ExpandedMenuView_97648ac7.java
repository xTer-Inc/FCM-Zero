package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.C0550h1;
import defpackage.InterfaceC1394zb;
import defpackage.MenuItemC0028Db;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC1394zb, AdapterView.OnItemClickListener {
    public static final int[] a = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0550h1 c0550h1O = C0550h1.o(context, attributeSet, a, R.attr.listViewStyle, 0);
        TypedArray typedArray = (TypedArray) c0550h1O.b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c0550h1O.i(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c0550h1O.i(1));
        }
        c0550h1O.p();
    }

    @Override // defpackage.InterfaceC1394zb
    public final boolean a(MenuItemC0028Db menuItemC0028Db) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        throw null;
    }
}
