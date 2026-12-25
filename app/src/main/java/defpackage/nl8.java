package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nl8 extends uc8 {
    public final ql8 a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final /* synthetic */ ql8 c;

    public nl8(ql8 ql8Var, ql8 ql8Var2) {
        this.c = ql8Var;
        this.a = ql8Var2;
    }

    @Override // defpackage.uc8
    public final pc8 a() {
        if (this.b.compareAndSet(false, true)) {
            we8 we8VarD = this.c.g.d();
            ql8 ql8Var = this.a;
            Objects.requireNonNull(ql8Var);
            we8VarD.b(new il8(ql8Var, 2));
            we8VarD.a();
        }
        return pc8.b("pick_first: requesting connection");
    }
}
