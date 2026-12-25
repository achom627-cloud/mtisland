package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q25 extends e67 implements o93 {
    public /* synthetic */ r25 Y;
    public /* synthetic */ l25 Z;
    public final /* synthetic */ double a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q25(double d, rp1 rp1Var) {
        super(3, rp1Var);
        this.a0 = d;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        q25 q25Var = new q25(this.a0, (rp1) obj3);
        q25Var.Y = (r25) obj;
        q25Var.Z = (l25) obj2;
        return q25Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        r25 r25Var = this.Y;
        l25 l25Var = this.Z;
        fy9.e(obj);
        if (l25Var == null) {
            return new r25(7);
        }
        double dMax = (Math.max(l25Var.a, l25Var.b) * 8.0d) / 1000000.0d;
        boolean z = r25Var.a;
        double d = this.a0;
        if (z) {
            int i = dMax < d ? r25Var.c + 1 : 0;
            return i >= 2 ? new r25(7) : r25.a(r25Var, 0, i, 3);
        }
        int i2 = dMax >= d ? r25Var.b + 1 : 0;
        return i2 >= 2 ? new r25(6) : r25.a(r25Var, i2, 0, 5);
    }
}
