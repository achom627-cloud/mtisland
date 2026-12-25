package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import defpackage.d26;
import defpackage.ev2;
import defpackage.pv9;
import defpackage.tm9;
import defpackage.wd5;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends pv9 {
    public final int b;
    public final tm9[] c;
    public final wd5 d;
    public final wd5 e;
    public final int f;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.b = -1;
        new Rect();
        d26 d26VarC = pv9.c(context, attributeSet, i, i2);
        int i3 = d26VarC.a;
        if (i3 != 0 && i3 != 1) {
            ev2.o("invalid orientation.");
            throw null;
        }
        if (i3 != this.f) {
            this.f = i3;
            wd5 wd5Var = this.d;
            this.d = this.e;
            this.e = wd5Var;
        }
        int i4 = d26VarC.b;
        if (i4 != this.b) {
            this.b = i4;
            new BitSet(this.b);
            this.c = new tm9[this.b];
            for (int i5 = 0; i5 < this.b; i5++) {
                tm9[] tm9VarArr = this.c;
                tm9 tm9Var = new tm9(23);
                new ArrayList();
                tm9VarArr[i5] = tm9Var;
            }
        }
        this.d = wd5.a(this, this.f);
        this.e = wd5.a(this, 1 - this.f);
    }
}
