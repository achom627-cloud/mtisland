package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sl8 extends uc8 {
    public final AtomicBoolean a;
    public final /* synthetic */ tl8 b;

    public /* synthetic */ sl8(tl8 tl8Var) {
        Objects.requireNonNull(tl8Var);
        this.b = tl8Var;
        this.a = new AtomicBoolean(false);
    }

    @Override // defpackage.uc8
    public final pc8 a() {
        if (this.a.compareAndSet(false, true)) {
            tl8 tl8Var = this.b;
            we8 we8VarD = tl8Var.f.d();
            we8VarD.b(new rc(26, tl8Var));
            we8VarD.a();
        }
        return pc8.b("pick_first: requesting connection");
    }
}
