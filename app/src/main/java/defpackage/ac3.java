package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ac3 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ long W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ long Y;

    public /* synthetic */ ac3(float f, long j, boolean z, long j2, int i) {
        this.U = i;
        this.V = f;
        this.W = j;
        this.X = z;
        this.Y = j2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.X;
        float f = this.V;
        switch (i) {
            case 0:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float f2 = -lj2Var.C(f);
                lj2.x0(lj2Var, this.W, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - f2)) & 4294967295L), 0.0f, null, 0, 120);
                if (z) {
                    lj2.x0(lj2Var, this.Y, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(lj2Var.C(1.0f))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - f2)) & 4294967295L), 0.0f, null, 0, 120);
                }
                break;
            default:
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                float f3 = -lj2Var2.C(f);
                lj2.x0(lj2Var2, this.W, (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L)) - f3)) & 4294967295L), 0.0f, null, 0, 120);
                if (z) {
                    lj2.x0(lj2Var2, this.Y, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(lj2Var2.C(1.0f))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L)) - f3)) & 4294967295L), 0.0f, null, 0, 120);
                }
                break;
        }
        return mm7Var;
    }
}
