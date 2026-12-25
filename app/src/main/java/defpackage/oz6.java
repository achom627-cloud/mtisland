package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oz6 {
    public final p8 a;
    public final q8 b;
    public final cy c;
    public final o03 d;
    public final List e;
    public final List f;
    public final List g;
    public final Boolean h;
    public final Boolean i;
    public final Boolean j;

    public oz6(p8 p8Var, q8 q8Var, cy cyVar, o03 o03Var, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3) {
        this.a = p8Var;
        this.b = q8Var;
        this.c = cyVar;
        this.d = o03Var;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = bool;
        this.i = bool2;
        this.j = bool3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oz6)) {
            return false;
        }
        oz6 oz6Var = (oz6) obj;
        return oz3.d(this.a, oz6Var.a) && oz3.d(this.b, oz6Var.b) && oz3.d(this.c, oz6Var.c) && oz3.d(this.d, oz6Var.d) && oz3.d(this.e, oz6Var.e) && oz3.d(this.f, oz6Var.f) && oz3.d(this.g, oz6Var.g) && oz3.d(this.h, oz6Var.h) && oz3.d(this.i, oz6Var.i) && oz3.d(this.j, oz6Var.j);
    }

    public final int hashCode() {
        p8 p8Var = this.a;
        int iHashCode = (p8Var == null ? 0 : Integer.hashCode(p8Var.a)) * 31;
        q8 q8Var = this.b;
        int iHashCode2 = (iHashCode + (q8Var == null ? 0 : Integer.hashCode(q8Var.a))) * 31;
        cy cyVar = this.c;
        int iHashCode3 = (iHashCode2 + (cyVar == null ? 0 : Integer.hashCode(cyVar.a))) * 31;
        o03 o03Var = this.d;
        int iHashCode4 = (iHashCode3 + (o03Var == null ? 0 : Integer.hashCode(o03Var.a))) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.g;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.j;
        return iHashCode9 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        return "State3A(aeMode=" + this.a + ", afMode=" + this.b + ", awbMode=" + this.c + ", flashMode=" + this.d + ", aeRegions=" + this.e + ", afRegions=" + this.f + ", awbRegions=" + this.g + ", aeLock=" + this.h + ", afLock=" + this.i + ", awbLock=" + this.j + ')';
    }
}
