package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xg0 implements js3 {
    public final wg0 a;

    public xg0(wg0 wg0Var) {
        this.a = wg0Var;
    }

    @Override // defpackage.js3
    public final u77 a() {
        return this.a.a();
    }

    @Override // defpackage.js3
    public final int b() {
        int iD = uq1.D(this.a.b());
        if (iD == 1) {
            return 2;
        }
        if (iD != 2) {
            return iD != 3 ? 0 : 1;
        }
        return 3;
    }

    @Override // defpackage.js3
    public final long c() {
        return this.a.c();
    }

    @Override // defpackage.js3
    public final int d() {
        return 0;
    }
}
