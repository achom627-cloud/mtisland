package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eh implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;

    public /* synthetic */ eh(long j, x83 x83Var, boolean z) {
        this.V = j;
        this.X = x83Var;
        this.W = z;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        boolean z = this.W;
        Object obj2 = this.X;
        switch (i) {
            case 0:
                oc0 oc0Var = (oc0) obj;
                return oc0Var.a(new wg((x83) obj2, z, l2a.d(oc0Var, Float.intBitsToFloat((int) (oc0Var.U.d() >> 32)) / 2.0f), new o40(5, this.V)));
            case 1:
                gp0 gp0Var = (gp0) obj;
                gp0Var.getClass();
                int iOrdinal = ((lp0) obj2).ordinal();
                long j = this.V;
                boolean z2 = this.W;
                if (iOrdinal == 0) {
                    return gp0.a(gp0Var, j, z2, 0.0f, false, 0.0f, 0L, false, 0.0f, false, 0L, false, 0.0f, null, false, false, false, false, false, 262140);
                }
                if (iOrdinal == 1) {
                    return gp0.a(gp0Var, 0L, false, 0.0f, false, 0.0f, j, z2, 0.0f, false, 0L, false, 0.0f, null, false, false, false, false, false, 262047);
                }
                if (iOrdinal == 2) {
                    return gp0.a(gp0Var, 0L, false, 0.0f, false, 0.0f, 0L, false, 0.0f, false, j, z2, 0.0f, null, false, false, false, false, false, 260607);
                }
                ev2.m();
                return null;
            default:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                Integer num = ((gf1) obj2).c;
                if (num != null) {
                    long jB = hw4.b(num.intValue());
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                    lj2.x0(lj2Var, jB, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 0, 120);
                }
                if (z) {
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / 3.5f;
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) / 2.0f;
                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / 2.0f;
                    lj2.x(lj2Var, this.V, fIntBitsToFloat3, (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), null, 0, 120);
                }
                return mm7.a;
        }
    }

    public /* synthetic */ eh(lp0 lp0Var, long j, boolean z) {
        this.X = lp0Var;
        this.V = j;
        this.W = z;
    }

    public /* synthetic */ eh(gf1 gf1Var, boolean z, long j) {
        this.X = gf1Var;
        this.W = z;
        this.V = j;
    }
}
