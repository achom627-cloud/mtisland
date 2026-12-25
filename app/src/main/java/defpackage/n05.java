package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n05 extends k05 {
    public final t15 f;
    public final String g;
    public final ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n05(t15 t15Var, String str) {
        super(t15Var.b(k39.a(p05.class)), null);
        t15Var.getClass();
        this.h = new ArrayList();
        this.f = t15Var;
        this.g = str;
    }

    @Override // defpackage.k05
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final m05 a() {
        int iHashCode;
        m05 m05Var = (m05) super.a();
        ArrayList arrayList = this.h;
        arrayList.getClass();
        p01 p01Var = m05Var.Z;
        p01Var.getClass();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j05 j05Var = (j05) obj;
            if (j05Var != null) {
                hy6 hy6Var = (hy6) p01Var.d;
                m05 m05Var2 = (m05) p01Var.b;
                xn xnVar = m05Var2.V;
                xn xnVar2 = j05Var.V;
                int i2 = xnVar2.a;
                String str = (String) xnVar2.e;
                if (i2 == 0 && str == null) {
                    ev2.o("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                    return null;
                }
                String str2 = (String) xnVar.e;
                if (str2 != null && oz3.d(str, str2)) {
                    e83.u("Destination ", j05Var, " cannot have the same route as graph ", m05Var2);
                    return null;
                }
                if (i2 == xnVar.a) {
                    e83.u("Destination ", j05Var, " cannot have the same id as graph ", m05Var2);
                    return null;
                }
                j05 j05Var2 = (j05) hy6Var.b(i2);
                if (j05Var2 == j05Var) {
                    continue;
                } else {
                    if (j05Var.W != null) {
                        ev2.r("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                        return null;
                    }
                    if (j05Var2 != null) {
                        j05Var2.W = null;
                    }
                    j05Var.W = m05Var2;
                    hy6Var.d(xnVar2.a, j05Var);
                }
            }
        }
        String str3 = this.g;
        if (str3 == null) {
            if (this.b != null) {
                ev2.r("You must set a start destination route");
                return null;
            }
            ev2.r("You must set a start destination id");
            return null;
        }
        m05 m05Var3 = (m05) p01Var.b;
        if (str3 != null) {
            if (str3.equals((String) m05Var3.V.e)) {
                e83.u("Start destination ", str3, " cannot use the same route as the graph ", m05Var3);
            } else if (r27.G(str3)) {
                ev2.o("Cannot have an empty start destination route");
            } else {
                int i3 = j05.Y;
                iHashCode = "android-app://androidx.navigation/".concat(str3).hashCode();
            }
            return m05Var;
        }
        iHashCode = 0;
        p01Var.c = iHashCode;
        p01Var.f = str3;
        return m05Var;
    }
}
