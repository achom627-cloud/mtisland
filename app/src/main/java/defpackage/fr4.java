package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fr4 implements ay2 {
    public final /* synthetic */ int a;
    public final ix5 b;
    public final ix5 c;

    public /* synthetic */ fr4(ix5 ix5Var, ix5 ix5Var2, int i) {
        this.a = i;
        this.b = ix5Var;
        this.c = ix5Var2;
    }

    @Override // defpackage.ix5
    public final Object get() {
        int i = this.a;
        ix5 ix5Var = this.b;
        switch (i) {
            case 0:
                return new er4((Context) ((zr1) ix5Var).b, (ic1) ((zr1) this.c).get());
            default:
                return new r96(new ro3(26), new g68(25), pw.f, (zb6) ix5Var.get(), this.c);
        }
    }
}
