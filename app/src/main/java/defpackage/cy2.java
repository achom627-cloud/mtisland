package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cy2 implements b96 {
    public final a96 a;

    public cy2(Throwable th) {
        this.a = new a96(this, th, 2);
    }

    @Override // defpackage.b96
    public final b96 a() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // defpackage.b96
    public final a96 c() {
        return this.a;
    }

    @Override // defpackage.b96
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // defpackage.b96
    public final p06 d() {
        throw new IllegalStateException("unexpected call");
    }

    @Override // defpackage.b96
    public final boolean e() {
        return false;
    }

    @Override // defpackage.b96
    public final a96 g() {
        return this.a;
    }
}
