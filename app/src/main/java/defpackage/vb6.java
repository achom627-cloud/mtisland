package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vb6 implements ay2 {
    public final /* synthetic */ int a;
    public final ix5 b;
    public final ix5 c;
    public final ay2 d;

    public /* synthetic */ vb6(ix5 ix5Var, ix5 ix5Var2, ay2 ay2Var, int i) {
        this.a = i;
        this.b = ix5Var;
        this.c = ix5Var2;
        this.d = ay2Var;
    }

    @Override // defpackage.ix5
    public final Object get() {
        int i = this.a;
        ay2 ay2Var = this.d;
        ix5 ix5Var = this.c;
        ix5 ix5Var2 = this.b;
        switch (i) {
            case 0:
                return new ic1(24, (Context) ix5Var2.get(), (r96) ix5Var.get(), (cx) ((kw2) ay2Var).get());
            default:
                return new mi7(new ro3(26), new g68(25), (ea2) ((fa2) ix5Var2).get(), (io7) ((jo7) ix5Var).get(), (gh5) ((a08) ay2Var).get());
        }
    }
}
