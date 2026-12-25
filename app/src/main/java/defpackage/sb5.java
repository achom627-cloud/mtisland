package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sb5 extends ku4 implements zn4 {
    public z83 i0;
    public long j0;

    @Override // defpackage.ku4
    public final boolean M0() {
        return true;
    }

    @Override // defpackage.zn4
    public final void c(long j) {
        if (tx3.a(this.j0, j)) {
            return;
        }
        this.i0.n(new tx3(j));
        this.j0 = j;
    }
}
