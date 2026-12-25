package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vr implements e13 {
    public float U;
    public float V;

    public /* synthetic */ vr(float f, float f2) {
        this.U = f;
        this.V = f2;
    }

    public w03 a(float f) {
        double dB = b(f);
        double d = x03.a;
        double d2 = d - 1.0d;
        return new w03(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.U * this.V))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public double b(float f) {
        float[] fArr = pe.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.U * this.V)));
    }

    @Override // defpackage.e13
    public long g(float f) {
        return ((long) ((((float) Math.log(this.U / Math.abs(f))) * 1000.0f) / this.V)) * 1000000;
    }

    @Override // defpackage.e13
    public float h() {
        return this.U;
    }

    @Override // defpackage.e13
    public float i(float f, float f2) {
        float fAbs = Math.abs(f2);
        float f3 = this.U;
        if (fAbs <= f3) {
            return f;
        }
        double dLog = Math.log(Math.abs(f3 / f2));
        float f4 = this.V;
        return ((f2 / f4) * ((float) Math.exp((((double) f4) * ((dLog / ((double) f4)) * 1000.0d)) / 1000.0d))) + (f - (f2 / f4));
    }

    @Override // defpackage.e13
    public float t(float f, long j) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.V));
    }

    @Override // defpackage.e13
    public float w(float f, float f2, long j) {
        float f3 = this.V;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }
}
