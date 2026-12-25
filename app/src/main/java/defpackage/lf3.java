package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lf3 implements lo1 {
    public final int a;
    public final Path.FillType b;
    public final mj c;
    public final mj d;
    public final mj e;
    public final mj f;
    public final String g;
    public final boolean h;

    public lf3(String str, int i, Path.FillType fillType, mj mjVar, mj mjVar2, mj mjVar3, mj mjVar4, boolean z) {
        this.a = i;
        this.b = fillType;
        this.c = mjVar;
        this.d = mjVar2;
        this.e = mjVar3;
        this.f = mjVar4;
        this.g = str;
        this.h = z;
    }

    @Override // defpackage.lo1
    public final wn1 a(ti4 ti4Var, ji4 ji4Var, a10 a10Var) {
        return new mf3(ti4Var, ji4Var, a10Var, this);
    }
}
