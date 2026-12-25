package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gm6 implements hm6 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final hm6 b;

    public gm6(hm6 hm6Var) {
        this.b = hm6Var;
    }

    @Override // defpackage.hm6
    public final void a(jm6 jm6Var) {
        if (this.a.get()) {
            return;
        }
        this.b.a(jm6Var);
    }

    public final void b() {
        this.a.set(true);
    }
}
