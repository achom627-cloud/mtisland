package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ux2 {
    public final ArrayList a;
    public final xj3 b;
    public final m11 c;
    public final int d;
    public final Map e;
    public final Integer f;
    public final vx2 g;
    public final pf h;

    public ux2(ArrayList arrayList, xj3 xj3Var, m11 m11Var, int i, Map map, Integer num, vx2 vx2Var, pf pfVar) {
        m11Var.getClass();
        map.getClass();
        this.a = arrayList;
        this.b = xj3Var;
        this.c = m11Var;
        this.d = i;
        this.e = map;
        this.f = num;
        this.g = vx2Var;
        this.h = pfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ux2) {
            ux2 ux2Var = (ux2) obj;
            if (this.a.equals(ux2Var.a) && this.b == ux2Var.b && oz3.d(this.c, ux2Var.c) && this.d == ux2Var.d && oz3.d(this.e, ux2Var.e) && this.f.equals(ux2Var.f) && this.g == ux2Var.g && oz3.d(this.h, ux2Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + hi0.x(this.d, (this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + (Integer.hashCode(2) * 31)) * 31)) * 31)) * 31, 31)) * 31)) * 31)) * 31;
        pf pfVar = this.h;
        return iHashCode + (pfVar == null ? 0 : pfVar.hashCode());
    }

    public final String toString() {
        return "ExtensionSessionConfigData(sessionType=2, outputConfigurations=" + this.a + ", executor=" + this.b + ", stateCallback=" + this.c + ", sessionTemplateId=" + this.d + ", sessionParameters=" + this.e + ", extensionMode=" + this.f + ", extensionStateCallback=" + this.g + ", postviewOutputConfiguration=" + this.h + ')';
    }
}
