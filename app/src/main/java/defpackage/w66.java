package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w66 implements b96 {
    public final p06 a;

    public w66(p06 p06Var) {
        p06Var.getClass();
        this.a = p06Var;
    }

    @Override // defpackage.b96
    public final b96 a() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // defpackage.b96
    public final a96 c() {
        throw new IllegalStateException("already connected");
    }

    @Override // defpackage.b96
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // defpackage.b96
    public final p06 d() {
        return this.a;
    }

    @Override // defpackage.b96
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b96
    public final a96 g() {
        throw new IllegalStateException("already connected");
    }
}
