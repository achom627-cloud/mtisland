package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bg8 {
    public static final ij1 a = new ij1(1518113311, false, new sj1(12));
    public static final ij1 b = new ij1(387571094, false, new sj1(13));
    public static final /* synthetic */ int c = 0;
    public static kt3 d;

    public static final boolean a(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            to7 to7Var = (to7) obj;
            if (to7Var != null && d(to7Var)) {
                return true;
            }
        }
        return false;
    }

    public static final kt3 b() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.Message", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(4.0f, 4.0f);
        bj5Var.g(16.0f);
        bj5Var.o(12.0f);
        bj5Var.h(5.17f, 16.0f);
        bj5Var.h(4.0f, 17.17f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.k(0.0f, -2.0f);
        bj5Var.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.h(2.0f, 22.0f);
        bj5Var.i(4.0f, -4.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 4.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.z(bj5Var, 4.0f, 2.0f, 6.0f, 12.0f);
        hi0.u(bj5Var, 12.0f, 2.0f, 6.0f, 14.0f);
        bj5Var.o(-2.0f);
        bj5Var.c();
        bj5Var.j(6.0f, 9.0f);
        bj5Var.g(12.0f);
        bj5Var.o(2.0f);
        hi0.A(bj5Var, 6.0f, 11.0f, 6.0f, 9.0f);
        hi0.B(bj5Var, 6.0f, 6.0f, 12.0f, 2.0f);
        hi0.A(bj5Var, 6.0f, 8.0f, 6.0f, 6.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public static final lt7 c(ArrayList arrayList, z83 z83Var) {
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int iV = ((qp7) z83Var.n((to7) obj)).v();
            if (iV != 0) {
                if (i2 != iV && i2 != 0) {
                    cba.g("UseCaseUtil", kq5.k(i2, iV, "Unexpected configurations: Overwriting current previewStabilizationMode(", ") with useCasePreviewStabilization(", ")!"));
                }
                i2 = iV;
            }
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            int iN = ((qp7) z83Var.n((to7) obj2)).n();
            if (iN != 0) {
                if (i != iN && i != 0) {
                    cba.g("UseCaseUtil", kq5.k(i, iN, "Unexpected configurations: Overwriting current videoStabilizationMode(", ") with useCaseVideoStabilization(", ")!"));
                }
                i = iN;
            }
        }
        lt7.U.getClass();
        if (i2 == 1 || i == 1) {
            return lt7.W;
        }
        if (i2 == 2) {
            return lt7.Y;
        }
        return i == 2 ? lt7.X : lt7.V;
    }

    public static final boolean d(to7 to7Var) {
        to7Var.getClass();
        if (to7Var.h.a(qp7.N)) {
            return to7Var.h.m() == sp7.X;
        }
        cba.c("UseCaseUtil", to7Var + " UseCase does not have capture type.");
        return false;
    }
}
