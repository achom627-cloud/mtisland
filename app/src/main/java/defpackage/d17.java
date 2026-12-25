package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d17 implements m80 {
    public final x83 b;
    public final d64 c;
    public final boolean d;
    public final m80 e;

    public d17(x83 x83Var, d64 d64Var, boolean z, m80 m80Var) {
        this.b = x83Var;
        this.c = d64Var;
        this.d = z;
        this.e = m80Var;
    }

    @Override // defpackage.m80
    public final float a(float f, float f2, float f3) {
        float fIntValue = ((Number) this.b.c()).intValue();
        boolean z = this.c == d64.V;
        if (this.d || !z) {
            f -= fIntValue;
        }
        return this.e.a(f, f2, f3 - fIntValue);
    }
}
