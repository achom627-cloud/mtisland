package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.oq4;
import defpackage.uu4;
import defpackage.vp4;
import defpackage.wp4;
import defpackage.zp4;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements vp4, oq4, AdapterView.OnItemClickListener {
    public static final int[] V = {R.attr.background, R.attr.divider};
    public wp4 U;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        uu4 uu4VarS = uu4.S(context, attributeSet, V, i);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(uu4VarS.C(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(uu4VarS.C(1));
        }
        uu4VarS.T();
    }

    @Override // defpackage.vp4
    public final boolean a(zp4 zp4Var) {
        return this.U.q(zp4Var, null, 0);
    }

    @Override // defpackage.oq4
    public final void b(wp4 wp4Var) {
        this.U = wp4Var;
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
        a((zp4) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
