package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xn4 {
    public final ms1 a;
    public final float b;
    public float c;
    public float d;
    public final /* synthetic */ yn4 e;

    public xn4(yn4 yn4Var, ms1 ms1Var, float f, float f2) {
        ms1Var.getClass();
        this.e = yn4Var;
        this.a = ms1Var;
        if (f2 < f) {
            ev2.o("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            throw null;
        }
        yn4Var.U.getClass();
        this.b = Float.intBitsToFloat((int) (sv4.g(ms1Var, Float.POSITIVE_INFINITY) & 4294967295L));
        this.c = f;
        this.d = f2;
    }

    public final ch5 a(float f) {
        float fB = xu9.b(f, this.c, this.d);
        float f2 = this.d;
        float f3 = this.c;
        float f4 = (fB - f3) / (f2 - f3);
        yn4 yn4Var = this.e;
        sv4 sv4Var = yn4Var.U;
        float f5 = f4 * this.b;
        sv4Var.getClass();
        ms1 ms1Var = this.a;
        ms1Var.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (sv4.g(ms1Var, f5) >> 32));
        if (0.0f > fIntBitsToFloat || fIntBitsToFloat > 1.0f) {
            ev2.o("Cubic cut point is expected to be between 0 and 1");
            return null;
        }
        ch5 ch5VarD = ms1Var.d(fIntBitsToFloat);
        return new ch5(new xn4(yn4Var, (ms1) ch5VarD.U, this.c, fB), new xn4(yn4Var, (ms1) ch5VarD.V, fB, this.d));
    }

    public final String toString() {
        return "MeasuredCubic(outlineProgress=[" + this.c + " .. " + this.d + "], size=" + this.b + ", cubic=" + this.a + ')';
    }
}
