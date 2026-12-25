package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p28 extends n28 {
    public final /* synthetic */ p87 V;
    public final /* synthetic */ x18 W;
    public final /* synthetic */ r18 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p28(r18 r18Var, p87 p87Var, p87 p87Var2, x18 x18Var) {
        super(p87Var);
        this.V = p87Var2;
        this.W = x18Var;
        Objects.requireNonNull(r18Var);
        this.X = r18Var;
    }

    @Override // defpackage.n28
    public final void b() {
        r18 r18Var = this.X;
        synchronized (r18Var.f) {
            try {
                p87 p87Var = this.V;
                r18Var.e.add(p87Var);
                w5a w5aVar = p87Var.a;
                e26 e26Var = new e26(24, r18Var, p87Var);
                w5aVar.getClass();
                w5aVar.b.w(new v39(q87.a, e26Var));
                w5aVar.l();
                if (r18Var.l.getAndIncrement() > 0) {
                    r18Var.b.a("Already connected to the service.", new Object[0]);
                }
                r18.b(r18Var, this.W);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
