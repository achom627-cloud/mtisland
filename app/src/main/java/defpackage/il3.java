package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class il3 implements mo6 {
    public static final il3 b = new il3(0);
    public static final il3 c = new il3(1);
    public static final il3 d = new il3(2);
    public final /* synthetic */ int a;

    public /* synthetic */ il3(int i) {
        this.a = i;
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        switch (this.a) {
            case 0:
                float fW = dc2Var.W(30.0f);
                return new de5(new x16(0.0f, -fW, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fW));
            case 1:
                d64Var.getClass();
                dc2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
                float f = gn1.d;
                float f2 = fIntBitsToFloat * 0.40661335f;
                float f3 = gn1.e;
                return new ce5(e3a.b(0L, j, f2, 0.06079483f));
            case 2:
                float fW2 = dc2Var.W(30.0f);
                return new de5(new x16(-fW2, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fW2, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new de5(nv9.c(0L, j));
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
