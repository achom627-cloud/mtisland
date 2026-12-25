package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gl3 {
    public final n93 a;
    public final /* synthetic */ int b;

    public gl3(int i, n93 n93Var) {
        this.b = i;
        this.a = n93Var;
    }

    public final float a(float f, c64 c64Var, c64 c64Var2) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat((int) (c64Var2.u(c64Var, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(((int) (c64Var.S() >> 32)) / 2.0f) << 32)) & 4294967295L));
            default:
                return Float.intBitsToFloat((int) (c64Var2.u(c64Var, (((long) Float.floatToRawIntBits(((int) (c64Var.S() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)) >> 32));
        }
    }
}
