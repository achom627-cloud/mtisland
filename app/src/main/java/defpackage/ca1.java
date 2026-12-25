package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ca1 implements km2 {
    public final /* synthetic */ float a;

    @Override // defpackage.km2
    public final float a(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        return 1.0f - (((float) Math.exp((-((1.0f - this.a) * 6.2831855f)) * f)) * ((float) Math.cos(f * 6.2831855f)));
    }
}
