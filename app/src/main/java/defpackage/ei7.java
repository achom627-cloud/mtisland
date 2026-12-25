package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ei7 {
    public final by2 a;
    public final tt6 b;
    public final o81 c;
    public final lb6 d;
    public final boolean e;
    public final Map f;

    public /* synthetic */ ei7(by2 by2Var, tt6 tt6Var, o81 o81Var, lb6 lb6Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : by2Var, (i & 2) != 0 ? null : tt6Var, (i & 4) != 0 ? null : o81Var, (i & 8) != 0 ? null : lb6Var, (i & 32) == 0, (i & 64) != 0 ? lr2.U : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei7)) {
            return false;
        }
        ei7 ei7Var = (ei7) obj;
        return oz3.d(this.a, ei7Var.a) && oz3.d(this.b, ei7Var.b) && oz3.d(this.c, ei7Var.c) && oz3.d(this.d, ei7Var.d) && this.e == ei7Var.e && oz3.d(this.f, ei7Var.f);
    }

    public final int hashCode() {
        by2 by2Var = this.a;
        int iHashCode = (by2Var == null ? 0 : by2Var.hashCode()) * 31;
        tt6 tt6Var = this.b;
        int iHashCode2 = (iHashCode + (tt6Var == null ? 0 : tt6Var.hashCode())) * 31;
        o81 o81Var = this.c;
        int iHashCode3 = (iHashCode2 + (o81Var == null ? 0 : o81Var.hashCode())) * 31;
        lb6 lb6Var = this.d;
        return this.f.hashCode() + kq5.g((iHashCode3 + (lb6Var != null ? lb6Var.hashCode() : 0)) * 961, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=null, hold=" + this.e + ", effectsMap=" + this.f + ")";
    }

    public ei7(by2 by2Var, tt6 tt6Var, o81 o81Var, lb6 lb6Var, boolean z, Map map) {
        this.a = by2Var;
        this.b = tt6Var;
        this.c = o81Var;
        this.d = lb6Var;
        this.e = z;
        this.f = map;
    }
}
