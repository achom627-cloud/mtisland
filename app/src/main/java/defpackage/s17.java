package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s17 {
    public final int a;
    public final Size b;
    public final int c;
    public final String d;
    public final te5 e;
    public final se5 f;
    public final ue5 g;
    public final fa6 h;
    public final ve5 i;
    public sk0 j;

    public s17(int i, int i2, se5 se5Var, te5 te5Var, ue5 ue5Var, ve5 ve5Var, fa6 fa6Var, Size size, String str) {
        size.getClass();
        str.getClass();
        this.a = i;
        this.b = size;
        this.c = i2;
        this.d = str;
        this.e = te5Var;
        this.f = se5Var;
        this.g = ue5Var;
        this.h = fa6Var;
        this.i = ve5Var;
    }

    public final boolean a() {
        ve5 ve5Var;
        ue5 ue5Var = this.g;
        if (ue5Var == null) {
            return true;
        }
        long j = ue5Var.a;
        if (ue5.a(j, 0L) || ue5.a(j, 1L) || ue5.a(j, 3L) || (ve5Var = this.i) == null) {
            return true;
        }
        long j2 = ve5Var.a;
        return ve5.a(j2, 0L) || ve5.a(j2, 1L);
    }

    public final String toString() {
        return kq5.n("Output-", this.a);
    }
}
