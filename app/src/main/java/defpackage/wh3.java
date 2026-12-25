package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wh3 {
    public final float[] a;
    public final float[] b;
    public final float c;

    public wh3(rz5 rz5Var) {
        rz5Var.getClass();
        float[] fArr = new float[12];
        for (int i = 0; i < 12; i++) {
            fArr[i] = rz5Var.c() * 2.0f * 3.1415927f;
        }
        this.a = fArr;
        float[] fArr2 = new float[7];
        for (int i2 = 0; i2 < 6; i2++) {
            fArr2[i2] = (rz5Var.c() * 0.7f) + 0.3f;
        }
        fArr2[6] = fArr2[0];
        this.b = fArr2;
        this.c = rz5Var.c() * 360.0f;
    }
}
