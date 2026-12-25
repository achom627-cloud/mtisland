package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class cc6 extends e0 implements ir1 {
    public final rp1 Z;

    public cc6(rp1 rp1Var, xq1 xq1Var) {
        super(xq1Var, true);
        this.Z = rp1Var;
    }

    @Override // defpackage.f14
    public final boolean c0() {
        return true;
    }

    @Override // defpackage.f14
    public void d(Object obj) {
        s69.c(o6a.c(this.Z), d29.d(obj));
    }

    @Override // defpackage.f14
    public void e(Object obj) {
        this.Z.j(d29.d(obj));
    }

    @Override // defpackage.ir1
    public final ir1 f() {
        rp1 rp1Var = this.Z;
        if (rp1Var instanceof ir1) {
            return (ir1) rp1Var;
        }
        return null;
    }

    public void B0() {
    }
}
