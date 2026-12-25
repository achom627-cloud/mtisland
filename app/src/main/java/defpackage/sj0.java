package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sj0 implements r66 {
    public final /* synthetic */ int b;
    public final r66 c;

    public sj0(int i, long j) {
        this.b = i;
        switch (i) {
            case 1:
                this.c = new gf7(j, new rj0(j));
                break;
            default:
                this.c = new sj0(1, j);
                break;
        }
    }

    @Override // defpackage.r66
    public final q66 a(qj0 qj0Var) {
        int i = this.b;
        r66 r66Var = this.c;
        switch (i) {
            case 0:
                if (((gf7) ((sj0) r66Var).c).a(qj0Var).b) {
                    return q66.e;
                }
                Throwable th = (Throwable) qj0Var.c;
                if (th instanceof il0) {
                    cba.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    if (((il0) th).U > 0) {
                        return q66.f;
                    }
                }
                return q66.d;
            default:
                return ((gf7) r66Var).a(qj0Var);
        }
    }

    @Override // defpackage.r66
    public final long b() {
        switch (this.b) {
            case 0:
                return ((gf7) ((sj0) this.c).c).b;
            default:
                return ((gf7) this.c).b;
        }
    }
}
