package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nx0 extends e67 implements p93 {
    public int Y;
    public /* synthetic */ long Z;

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        nx0 nx0Var = new nx0(4, (rp1) obj4);
        nx0Var.Z = jLongValue;
        return nx0Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        long j = this.Z;
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            long j2 = j <= 5 ? j : 5L;
            this.Z = j;
            this.Y = 1;
            Object objB = u99.b((j2 + 1) * 3000, this);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return Boolean.TRUE;
    }
}
