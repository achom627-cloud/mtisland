package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ij1 implements n93, o93, p93, q93, r93, s93, t93, u93, y83, a93, c93, d93, e93, f93, g93, h93, i93, k93, l93 {
    public final int U;
    public final boolean V;
    public j93 W;
    public m16 X;
    public ArrayList Y;

    public ij1(int i, boolean z, j93 j93Var) {
        this.U = i;
        this.V = z;
        this.W = j93Var;
    }

    public final Object a(int i, ra3 ra3Var) {
        ra3Var.c0(this.U);
        p(ra3Var);
        int iA = i | (ra3Var.f(this) ? i29.a(2, 0) : i29.a(1, 0));
        j93 j93Var = this.W;
        qj7.f(2, j93Var);
        Object objK = ((n93) j93Var).k(ra3Var, Integer.valueOf(iA));
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new hj1(2, this, ij1.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, 0);
        }
        return objK;
    }

    public final Object b(Object obj, ra3 ra3Var, int i) {
        ra3Var.c0(this.U);
        p(ra3Var);
        int iA = ra3Var.f(this) ? i29.a(2, 1) : i29.a(1, 1);
        j93 j93Var = this.W;
        int i2 = 3;
        qj7.f(3, j93Var);
        Object objH = ((o93) j93Var).h(obj, ra3Var, Integer.valueOf(iA | i));
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, this, obj, i2);
        }
        return objH;
    }

    @Override // defpackage.t93
    public final /* bridge */ /* synthetic */ Object d(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, ra3 ra3Var, Integer num) {
        return f(obj, bool, obj2, obj3, obj4, ra3Var, num.intValue());
    }

    public final Object f(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, ra3 ra3Var, int i) {
        ra3Var.c0(this.U);
        p(ra3Var);
        int iA = ra3Var.f(this) ? i29.a(2, 6) : i29.a(1, 6);
        j93 j93Var = this.W;
        qj7.f(8, j93Var);
        Object objD = ((t93) j93Var).d(obj, bool, obj2, obj3, obj4, ra3Var, Integer.valueOf(i | iA));
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new gj1(this, obj, bool, obj2, obj3, obj4, i);
        }
        return objD;
    }

    @Override // defpackage.r93
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return l(obj, obj2, obj3, obj4, (ra3) obj5, ((Number) obj6).intValue());
    }

    @Override // defpackage.o93
    public final /* bridge */ /* synthetic */ Object h(Object obj, Object obj2, Object obj3) {
        return b(obj, (ra3) obj2, ((Number) obj3).intValue());
    }

    public final Object i(Object obj, Object obj2, ra3 ra3Var, int i) {
        ra3Var.c0(this.U);
        p(ra3Var);
        int iA = ra3Var.f(this) ? i29.a(2, 2) : i29.a(1, 2);
        j93 j93Var = this.W;
        qj7.f(4, j93Var);
        Object objS = ((p93) j93Var).s(obj, obj2, ra3Var, Integer.valueOf(iA | i));
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(this, obj, obj2, i);
        }
        return objS;
    }

    public final Object j(Object obj, Object obj2, Object obj3, ra3 ra3Var, int i) {
        ra3Var.c0(this.U);
        p(ra3Var);
        int iA = ra3Var.f(this) ? i29.a(2, 3) : i29.a(1, 3);
        j93 j93Var = this.W;
        qj7.f(5, j93Var);
        Object objO = ((q93) j93Var).o(obj, obj2, obj3, ra3Var, Integer.valueOf(iA | i));
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(this, obj, obj2, obj3, i);
        }
        return objO;
    }

    @Override // defpackage.n93
    public final /* bridge */ /* synthetic */ Object k(Object obj, Object obj2) {
        return a(((Number) obj2).intValue(), (ra3) obj);
    }

    public final Object l(Object obj, Object obj2, Object obj3, Object obj4, ra3 ra3Var, int i) {
        ra3Var.c0(this.U);
        p(ra3Var);
        int iA = ra3Var.f(this) ? i29.a(2, 4) : i29.a(1, 4);
        j93 j93Var = this.W;
        qj7.f(6, j93Var);
        Object objG = ((r93) j93Var).g(obj, obj2, obj3, obj4, ra3Var, Integer.valueOf(iA | i));
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new j20(this, obj, obj2, obj3, obj4, i);
        }
        return objG;
    }

    @Override // defpackage.q93
    public final /* bridge */ /* synthetic */ Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return j(obj, obj2, obj3, (ra3) obj4, ((Number) obj5).intValue());
    }

    public final void p(ra3 ra3Var) {
        m16 m16VarZ;
        if (!this.V || (m16VarZ = ra3Var.z()) == null) {
            return;
        }
        m16VarZ.b |= 1;
        m16 m16Var = this.X;
        if (m16Var == null || !m16Var.a() || m16Var == m16VarZ || oz3.d(m16Var.c, m16VarZ.c)) {
            this.X = m16VarZ;
            return;
        }
        ArrayList arrayList = this.Y;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.Y = arrayList2;
            arrayList2.add(m16VarZ);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            m16 m16Var2 = (m16) arrayList.get(i);
            if (m16Var2 == null || !m16Var2.a() || m16Var2 == m16VarZ || oz3.d(m16Var2.c, m16VarZ.c)) {
                arrayList.set(i, m16VarZ);
                return;
            }
        }
        arrayList.add(m16VarZ);
    }

    @Override // defpackage.p93
    public final /* bridge */ /* synthetic */ Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        return i(obj, obj2, (ra3) obj3, ((Number) obj4).intValue());
    }
}
