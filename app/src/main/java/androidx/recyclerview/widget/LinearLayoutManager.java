package androidx.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.d26;
import defpackage.ev2;
import defpackage.kq5;
import defpackage.pv9;
import defpackage.wd5;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends pv9 {
    public final int b;
    public final wd5 c;
    public final boolean d;
    public boolean e = false;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.b = 1;
        this.d = false;
        d26 d26VarC = pv9.c(context, attributeSet, i, i2);
        int i3 = d26VarC.a;
        if (i3 != 0 && i3 != 1) {
            ev2.o(kq5.n("invalid orientation:", i3));
            throw null;
        }
        if (i3 != this.b || this.c == null) {
            this.c = wd5.a(this, i3);
            this.b = i3;
        }
        boolean z = d26VarC.c;
        if (z != this.d) {
            this.d = z;
        }
        d(d26VarC.d);
    }

    public void d(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
    }
}
