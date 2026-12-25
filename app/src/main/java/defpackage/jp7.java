package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jp7 implements k46 {
    public final /* synthetic */ np7 U;

    public jp7(np7 np7Var) {
        this.U = np7Var;
    }

    @Override // defpackage.k46
    public final void I(z46 z46Var, long j, y46 y46Var) {
        Integer num;
        if (this.U.q.a == 0 || (num = (Integer) z46Var.b(v77.b)) == null) {
            return;
        }
        np7 np7Var = this.U;
        int iIntValue = num.intValue();
        synchronized (np7Var.c) {
            rs rsVar = np7Var.f;
            Throwable th = new Throwable("Failed in framework level".concat(" with CaptureFailure.reason = " + y46Var.T()));
            while (!rsVar.isEmpty() && ((kp7) rsVar.first()).a <= iIntValue) {
                ((kp7) rsVar.first()).b.y0(th);
                df1.Z(rsVar);
                this.U.q.a();
            }
        }
    }

    @Override // defpackage.k46
    public final void h(z46 z46Var, long j, se seVar) {
        Integer num;
        if (this.U.q.a == 0 || (num = (Integer) z46Var.b(v77.b)) == null) {
            return;
        }
        np7 np7Var = this.U;
        int iIntValue = num.intValue();
        synchronized (np7Var.c) {
            rs rsVar = np7Var.f;
            while (!rsVar.isEmpty() && ((kp7) rsVar.first()).a <= iIntValue) {
                ((kp7) rsVar.first()).b.e0(mm7.a);
                df1.Z(rsVar);
                this.U.q.a();
            }
        }
    }
}
