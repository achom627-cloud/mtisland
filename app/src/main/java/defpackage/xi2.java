package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xi2 extends e67 implements o93 {
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xi2(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 3;
        switch (i) {
            case 0:
                long j = ((p95) obj2).a;
                new xi2(i2, 0, (rp1) obj3).x(mm7Var);
                break;
            case 1:
                ((Number) obj2).floatValue();
                new xi2(i2, 1, (rp1) obj3).x(mm7Var);
                break;
            default:
                long j2 = ((p95) obj2).a;
                new xi2(i2, 2, (rp1) obj3).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                fy9.e(obj);
                break;
            case 1:
                fy9.e(obj);
                break;
            default:
                fy9.e(obj);
                break;
        }
        return mm7Var;
    }
}
