package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bd0 {
    public final LinkedHashSet a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final y17 f;
    public final to7 g;
    public final HashMap h;
    public final a27 i;
    public final a27 j;

    public bd0(LinkedHashSet linkedHashSet, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, y17 y17Var, to7 to7Var, HashMap map, a27 a27Var, a27 a27Var2) {
        a27Var.getClass();
        this.a = linkedHashSet;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = arrayList4;
        this.f = y17Var;
        this.g = to7Var;
        this.h = map;
        this.i = a27Var;
        this.j = a27Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd0)) {
            return false;
        }
        bd0 bd0Var = (bd0) obj;
        return this.a.equals(bd0Var.a) && this.b.equals(bd0Var.b) && this.c.equals(bd0Var.c) && this.d.equals(bd0Var.d) && this.e.equals(bd0Var.e) && oz3.d(this.f, bd0Var.f) && oz3.d(this.g, bd0Var.g) && this.h.equals(bd0Var.h) && oz3.d(this.i, bd0Var.i) && oz3.d(this.j, bd0Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        y17 y17Var = this.f;
        int iHashCode2 = (iHashCode + (y17Var == null ? 0 : y17Var.hashCode())) * 31;
        to7 to7Var = this.g;
        int iHashCode3 = (this.i.hashCode() + ((this.h.hashCode() + ((iHashCode2 + (to7Var == null ? 0 : to7Var.hashCode())) * 31)) * 31)) * 31;
        a27 a27Var = this.j;
        return iHashCode3 + (a27Var != null ? a27Var.hashCode() : 0);
    }

    public final String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.a + ", cameraUseCases=" + this.b + ", cameraUseCasesToAttach=" + this.c + ", cameraUseCasesToKeep=" + this.d + ", cameraUseCasesToDetach=" + this.e + ", streamSharing=" + this.f + ", placeholderForExtensions=" + this.g + ", useCaseConfigs=" + this.h + ", primaryStreamSpecResult=" + this.i + ", secondaryStreamSpecResult=" + this.j + ')';
    }
}
