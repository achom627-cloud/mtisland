package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fa2 implements ay2 {
    public final ix5 a;
    public final ix5 b;
    public final vb6 c;
    public final ix5 d;
    public final ix5 e;

    public fa2(ix5 ix5Var, ix5 ix5Var2, vb6 vb6Var, ix5 ix5Var3, ix5 ix5Var4) {
        this.a = ix5Var;
        this.b = ix5Var2;
        this.c = vb6Var;
        this.d = ix5Var3;
        this.e = ix5Var4;
    }

    @Override // defpackage.ix5
    public final Object get() {
        return new ea2((Executor) this.a.get(), (er4) this.b.get(), (ic1) this.c.get(), (r96) this.d.get(), (r96) this.e.get());
    }
}
