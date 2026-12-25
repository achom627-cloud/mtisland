package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qo3 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ long Z;

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((qo3) v((rp1) obj2, Long.valueOf(((Number) obj).longValue()))).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        qo3 qo3Var = new qo3(2, rp1Var);
        qo3Var.Z = ((Number) obj).longValue();
        return qo3Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        long j = this.Z;
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            this.Z = j;
            this.Y = 1;
            Object objB = u99.b(j, this);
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
        return mm7.a;
    }
}
