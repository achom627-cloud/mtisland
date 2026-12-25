package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z9a {
    public static kt3 a;

    public static final ji0 a(String str, String str2, rw rwVar) {
        str.getClass();
        ArrayList arrayListM = qz8.m(str);
        if (str2 != null) {
            arrayListM.add(str2);
        }
        return new ji0(arrayListM, rwVar);
    }

    public static String b(gc0 gc0Var) {
        StringBuilder sb = new StringBuilder(gc0Var.size());
        for (int i = 0; i < gc0Var.size(); i++) {
            byte b = gc0Var.b(i);
            if (b == 34) {
                sb.append("\\\"");
            } else if (b == 39) {
                sb.append("\\'");
            } else if (b != 92) {
                switch (b) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b < 32 || b > 126) {
                            sb.append('\\');
                            sb.append((char) (((b >>> 6) & 3) + 48));
                            sb.append((char) (((b >>> 3) & 7) + 48));
                            sb.append((char) ((b & 7) + 48));
                        } else {
                            sb.append((char) b);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final ji0 c(s4 s4Var, s4 s4Var2) {
        String strI = s4Var2 != null ? s4Var2.U.i() : null;
        rw rwVar = ((ch0) s4Var.W).U;
        rwVar.getClass();
        String strI2 = s4Var.U.i();
        strI2.getClass();
        return a(strI2, strI, rwVar);
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.LibraryMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.0f, 2.0f, 8.0f, 2.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(12.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(22.0f, 4.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 20.0f, 16.0f, 8.0f, 16.0f);
        uq1.A(bj5VarK, 8.0f, 4.0f, 12.0f, 12.0f);
        bj5VarK.j(12.5f, 15.0f);
        bj5VarK.e(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        bj5VarK.h(15.0f, 7.0f);
        uq1.C(bj5VarK, 3.0f, 18.0f, 5.0f, -4.0f);
        bj5VarK.o(5.51f);
        bj5VarK.e(-0.42f, -0.32f, -0.93f, -0.51f, -1.5f, -0.51f);
        bj5VarK.e(-1.38f, 0.0f, -2.5f, 1.12f, -2.5f, 2.5f);
        bj5VarK.m(1.12f, 2.5f, 2.5f, 2.5f);
        hi0.y(bj5VarK, 4.0f, 6.0f, 2.0f, 6.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        hi0.u(bj5VarK, 14.0f, -2.0f, 4.0f, 20.0f);
        bj5VarK.h(4.0f, 6.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
