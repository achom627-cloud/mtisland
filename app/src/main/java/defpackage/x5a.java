package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x5a {
    public static final /* synthetic */ int a = 0;

    public static final Object a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a5 A[PHI: r0
      0x00a5: PHI (r0v11 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:54:0x00a3, B:57:0x00a8, B:60:0x00ac, B:63:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object b(b53 b53Var, int i, z83 z83Var) {
        int i2;
        int i3;
        Object objN;
        ku4 ku4VarB;
        x74 x74VarB1;
        gb gbVar;
        if (!b53Var.U.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var = b53Var.U.Y;
        u64 u64VarH = x99.h(b53Var);
        loop0: while (true) {
            i2 = 0;
            i3 = 1;
            objN = null;
            if (u64VarH == null) {
                ku4VarB = null;
                break;
            }
            if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                while (ku4Var != null) {
                    if ((ku4Var.W & 1024) != 0) {
                        ku4VarB = ku4Var;
                        ty4 ty4Var = null;
                        while (ku4VarB != null) {
                            if (ku4VarB instanceof b53) {
                                break loop0;
                            }
                            if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                int i4 = 0;
                                for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                    if ((ku4Var2.W & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            ku4VarB = ku4Var2;
                                        } else {
                                            if (ty4Var == null) {
                                                ty4Var = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var.c(ku4Var2);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var);
                        }
                    }
                    ku4Var = ku4Var.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
        b53 b53Var2 = (b53) ku4VarB;
        if ((b53Var2 == null || !oz3.d(b53Var2.b1(), b53Var.b1())) && (x74VarB1 = b53Var.b1()) != null) {
            int i5 = 5;
            if (i == 5) {
                i3 = i5;
            } else {
                i5 = 6;
                if (i == 6) {
                    i3 = i5;
                } else {
                    i5 = 3;
                    if (i == 3) {
                        i3 = i5;
                    } else {
                        i5 = 4;
                        if (i == 4) {
                            i3 = i5;
                        } else if (i == 1) {
                            i3 = 2;
                        } else if (i != 2) {
                            ev2.r("Unsupported direction for beyond bounds layout");
                        }
                    }
                }
            }
            if (x74VarB1.i0.a() <= 0 || !x74VarB1.i0.c() || !x74VarB1.h0) {
                return z83Var.n(x74.l0);
            }
            boolean zY0 = x74VarB1.Y0(i3);
            y74 y74Var = x74VarB1.i0;
            int iB = zY0 ? y74Var.b() : y74Var.e();
            j26 j26Var = new j26();
            d80 d80Var = x74VarB1.j0;
            d80Var.getClass();
            t74 t74Var = new t74(iB, iB);
            d80Var.a.c(t74Var);
            j26Var.U = t74Var;
            int iD = x74VarB1.i0.d() * 2;
            int iA = x74VarB1.i0.a();
            if (iD > iA) {
                iD = iA;
            }
            while (objN == null && x74VarB1.X0((t74) j26Var.U, i3) && i2 < iD) {
                t74 t74Var2 = (t74) j26Var.U;
                int i6 = t74Var2.a;
                int i7 = t74Var2.b;
                if (x74VarB1.Y0(i3)) {
                    i7++;
                } else {
                    i6--;
                }
                d80 d80Var2 = x74VarB1.j0;
                d80Var2.getClass();
                t74 t74Var3 = new t74(i6, i7);
                d80Var2.a.c(t74Var3);
                x74VarB1.j0.a.m((t74) j26Var.U);
                j26Var.U = t74Var3;
                i2++;
                x99.h(x74VarB1).k();
                objN = z83Var.n(new w74(x74VarB1, j26Var, i3));
            }
            x74VarB1.j0.a.m((t74) j26Var.U);
            x99.h(x74VarB1).k();
            return objN;
        }
        return null;
    }
}
