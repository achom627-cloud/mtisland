package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class an6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ byte[] Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ an6(byte[] bArr, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = bArr;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((an6) v((rp1) obj2, (z9) obj)).x(mm7Var);
            default:
                return ((an6) v((rp1) obj2, (x9) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        byte[] bArr = this.Z;
        switch (i) {
            case 0:
                return new an6(bArr, rp1Var, 0);
            default:
                return new an6(bArr, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        byte[] bArr = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                z9 z9VarA = z9.A(bArr);
                z9VarA.getClass();
                return z9VarA;
            default:
                fy9.e(obj);
                x9 x9VarX = x9.x(bArr);
                x9VarX.getClass();
                return x9VarX;
        }
    }
}
