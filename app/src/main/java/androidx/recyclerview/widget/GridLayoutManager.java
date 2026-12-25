package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import defpackage.b66;
import defpackage.ev2;
import defpackage.kq5;
import defpackage.pv9;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public final int f;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = -1;
        new SparseIntArray();
        new SparseIntArray();
        SparseIntArray sparseIntArray = new SparseIntArray();
        new SparseIntArray();
        new Rect();
        int i3 = pv9.c(context, attributeSet, i, i2).b;
        if (i3 == this.f) {
            return;
        }
        if (i3 < 1) {
            ev2.o(kq5.n("Span count should be at least 1. Provided ", i3));
            throw null;
        }
        this.f = i3;
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void d(boolean z) {
        if (z) {
            b66.o("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.d(false);
        }
    }
}
