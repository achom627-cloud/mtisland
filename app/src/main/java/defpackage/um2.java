package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class um2 implements cq5 {
    public final float a;
    public final float b;
    public final float c;

    public /* synthetic */ um2(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.cq5
    public long a(float f, float f2) {
        float f3 = f + this.a;
        float f4 = this.b;
        return f13.a(f3 / f4, (f2 + this.c) / f4);
    }
}
