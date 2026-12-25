package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yo6 implements lo1 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final mj d;
    public final mj e;
    public final boolean f;

    public yo6(String str, boolean z, Path.FillType fillType, mj mjVar, mj mjVar2, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = mjVar;
        this.e = mjVar2;
        this.f = z2;
    }

    @Override // defpackage.lo1
    public final wn1 a(ti4 ti4Var, ji4 ji4Var, a10 a10Var) {
        return new wz2(ti4Var, a10Var, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
