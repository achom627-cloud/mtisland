package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ kf6 Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ float b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(kf6 kf6Var, float f, float f2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = kf6Var;
        this.a0 = f;
        this.b0 = f2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((e1) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new e1(this.Z, this.a0, this.b0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.a0)) << 32) | (((long) Float.floatToRawIntBits(this.b0)) & 4294967295L);
            this.Y = 1;
            Object objA = gf6.a(this.Z.L0, jFloatToRawIntBits, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
