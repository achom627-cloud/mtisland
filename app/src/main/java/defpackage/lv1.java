package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lv1 extends e67 implements z83 {
    public int Y;

    @Override // defpackage.z83
    public final Object n(Object obj) {
        lv1 lv1Var = (lv1) u((rp1) obj);
        mm7 mm7Var = mm7.a;
        lv1Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new lv1(1, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            this.Y = 1;
            throw null;
        }
        if (i == 1) {
            fy9.e(obj);
            return mm7.a;
        }
        ev2.r("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
