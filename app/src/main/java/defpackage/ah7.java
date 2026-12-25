package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ah7 implements mo6 {
    public final float a;
    public final boolean b;

    public ah7(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        d64Var.getClass();
        dc2Var.getClass();
        float fC = dc2Var.C(this.a);
        float fC2 = dc2Var.C(16.0f);
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        p86 p86Var = new p86(fC2, 0.0f, Float.intBitsToFloat(i) - fC2, Float.intBitsToFloat(i2), (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L), (((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (Float.floatToRawIntBits(fC) << 32), (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        zf zfVarA = bg.a();
        zf.c(zfVarA, p86Var);
        if (!this.b || Float.intBitsToFloat(i2) <= fC) {
            return new ce5(zfVarA);
        }
        zf zfVarA2 = bg.a();
        zf.b(zfVarA2, new x16(0.0f, fC, Float.intBitsToFloat(i), Float.intBitsToFloat(i2)));
        zf zfVarA3 = bg.a();
        zfVarA3.j(zfVarA, zfVarA2, 2);
        return new ce5(zfVarA3);
    }
}
