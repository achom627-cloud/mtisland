package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uh0 {
    public final String a;
    public final List b;
    public final List c;
    public final ArrayList d;
    public final rk0 e;
    public final int f;
    public final Map g;
    public final int h;
    public final int i;
    public final Map j;
    public final List k;
    public final List l;
    public final Map m;
    public final kr4 n;
    public final wh0 o;

    public uh0(String str, List list, List list2, ArrayList arrayList, rk0 rk0Var, int i, LinkedHashMap linkedHashMap, int i2, jl4 jl4Var, List list3, List list4, wh0 wh0Var) {
        kr4 kr4Var = new kr4();
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = arrayList;
        this.e = rk0Var;
        this.f = i;
        this.g = linkedHashMap;
        this.h = i2;
        this.i = 1;
        this.j = jl4Var;
        this.k = list3;
        this.l = list4;
        this.m = lr2.U;
        this.n = kr4Var;
        this.o = wh0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh0)) {
            return false;
        }
        uh0 uh0Var = (uh0) obj;
        return oz3.d(this.a, uh0Var.a) && oz3.d(this.b, uh0Var.b) && oz3.d(this.c, uh0Var.c) && oz3.d(this.d, uh0Var.d) && oz3.d(this.e, uh0Var.e) && this.f == uh0Var.f && oz3.d(this.g, uh0Var.g) && this.h == uh0Var.h && this.i == uh0Var.i && oz3.d(this.j, uh0Var.j) && oz3.d(this.k, uh0Var.k) && oz3.d(this.l, uh0Var.l) && oz3.d(this.m, uh0Var.m) && oz3.d(this.n, uh0Var.n) && oz3.d(this.o, uh0Var.o);
    }

    public final int hashCode() {
        int iD = uq1.d(this.c, uq1.d(this.b, this.a.hashCode() * 31, 31), 31);
        ArrayList arrayList = this.d;
        int iHashCode = (iD + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        rk0 rk0Var = this.e;
        return (this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + uq1.d(this.l, uq1.d(this.k, (this.j.hashCode() + hi0.x(this.i, hi0.x(this.h, (this.g.hashCode() + hi0.x(this.f, (iHashCode + (rk0Var != null ? rk0Var.hashCode() : 0)) * 31, 31)) * 31, 31), 31)) * 31, 31), 31)) * 29791)) * 31)) * 31;
    }

    public final String toString() {
        return "Config(camera=" + ((Object) ii0.b(this.a)) + ", streams=" + this.b + ", exclusiveStreamGroups=" + this.c + ", input=" + this.d + ", postviewStream=" + this.e + ", sessionTemplate=" + ((Object) c56.b(this.f)) + ", sessionParameters=" + this.g + ", sessionMode=" + ((Object) y9a.d(this.h)) + ", defaultTemplate=" + ((Object) c56.b(this.i)) + ", defaultParameters=" + this.j + ", defaultListeners=" + this.k + ", graphStateListeners=" + this.l + ", requiredParameters=" + this.m + ", cameraBackendId=" + ((Object) "null") + ", customCameraBackend=null, metadataTransform=" + this.n + ", flags=" + this.o + ", sessionColorSpace=" + ((Object) "null") + ')';
    }
}
