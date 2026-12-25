package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class np6 implements lo1 {
    public final String a;
    public final nj b;
    public final ArrayList c;
    public final mj d;
    public final mj e;
    public final nj f;
    public final int g;
    public final int h;
    public final float i;
    public final boolean j;

    public np6(String str, nj njVar, ArrayList arrayList, mj mjVar, mj mjVar2, nj njVar2, int i, int i2, float f, boolean z) {
        this.a = str;
        this.b = njVar;
        this.c = arrayList;
        this.d = mjVar;
        this.e = mjVar2;
        this.f = njVar2;
        this.g = i;
        this.h = i2;
        this.i = f;
        this.j = z;
    }

    @Override // defpackage.lo1
    public final wn1 a(ti4 ti4Var, ji4 ji4Var, a10 a10Var) {
        return new b37(ti4Var, a10Var, this);
    }
}
