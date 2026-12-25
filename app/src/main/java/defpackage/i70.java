package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i70 {
    public static final g1 a = new g1(0);
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.Logout", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(17.0f, 8.0f, -1.41f, 1.41f);
        bj5VarW.h(17.17f, 11.0f);
        bj5VarW.f(9.0f);
        bj5VarW.o(2.0f);
        bj5VarW.g(8.17f);
        bj5VarW.i(-1.58f, 1.58f);
        bj5VarW.h(17.0f, 16.0f);
        j33.x(bj5VarW, 4.0f, -4.0f, 17.0f, 8.0f);
        bj5VarW.j(5.0f, 5.0f);
        bj5VarW.g(7.0f);
        bj5VarW.n(3.0f);
        bj5VarW.f(5.0f);
        bj5VarW.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5VarW.o(14.0f);
        bj5VarW.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarW.g(7.0f);
        bj5VarW.o(-2.0f);
        bj5VarW.f(5.0f);
        bj5VarW.n(5.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final int b(j21 j21Var) {
        j21Var.getClass();
        int iOrdinal = j21Var.ordinal();
        if (iOrdinal == 0) {
            return R.drawable.ic_tap_gesture;
        }
        if (iOrdinal == 1) {
            return R.drawable.ic_gesture_test_4;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return R.drawable.ic_gesture_test_2;
        }
        if (iOrdinal == 4) {
            return R.drawable.ic_swipe_left_2;
        }
        if (iOrdinal == 5) {
            return R.drawable.ic_swipe_right_2;
        }
        ev2.m();
        return 0;
    }

    public static final boolean c(j21 j21Var) {
        j21Var.getClass();
        return j21Var == j21.Y || j21Var == j21.Z || j21Var == j21.W;
    }

    public static final Object d(ef7 ef7Var, n93 n93Var) {
        u6a.f(ef7Var, true, new of2(u99.d(ef7Var.Z.i()).y(ef7Var.a0, ef7Var, ef7Var.Y)));
        return f58.B(ef7Var, false, ef7Var, n93Var);
    }

    public static final String e(j21 j21Var) {
        j21Var.getClass();
        int iOrdinal = j21Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                int i = qb3.b;
                return "mtcapsule.action.longpress";
            }
            if (iOrdinal == 2) {
                int i2 = qb3.b;
                return "mtcapsule.action.doubletap";
            }
            if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    int i3 = qb3.b;
                    return "mtcapsule.action.swipeleft";
                }
                if (iOrdinal == 5) {
                    int i4 = qb3.b;
                    return "mtcapsule.action.swiperight";
                }
                ev2.m();
                return null;
            }
        }
        int i5 = qb3.b;
        return "mtcapsule.action.tap";
    }

    public static final int f(j21 j21Var) {
        j21Var.getClass();
        int iOrdinal = j21Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.gesture_tap_title;
        }
        if (iOrdinal == 1) {
            return R.string.gesture_long_press_title;
        }
        if (iOrdinal == 2) {
            return R.string.gesture_double_tap_title;
        }
        if (iOrdinal == 3) {
            return R.string.gesture_tap_title;
        }
        if (iOrdinal == 4) {
            return R.string.gesture_swipe_left_title;
        }
        if (iOrdinal == 5) {
            return R.string.gesture_swipe_right_title;
        }
        ev2.m();
        return 0;
    }

    public static final Object g(long j, n93 n93Var, sp1 sp1Var) {
        if (j > 0) {
            return d(new ef7(j, sp1Var), n93Var);
        }
        throw new df7("Timed out immediately", null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(long j, n93 n93Var, sp1 sp1Var) {
        ff7 ff7Var;
        j26 j26Var;
        if (sp1Var instanceof ff7) {
            ff7Var = (ff7) sp1Var;
            int i = ff7Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ff7Var.Z = i - Integer.MIN_VALUE;
            } else {
                ff7Var = new ff7(sp1Var);
            }
        } else {
            ff7Var = new ff7(sp1Var);
        }
        Object obj = ff7Var.Y;
        int i2 = ff7Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            if (j > 0) {
                j26 j26Var2 = new j26();
                try {
                    ff7Var.X = j26Var2;
                    ff7Var.Z = 1;
                    ef7 ef7Var = new ef7(j, ff7Var);
                    j26Var2.U = ef7Var;
                    Object objD = d(ef7Var, n93Var);
                    hr1 hr1Var = hr1.U;
                    return objD == hr1Var ? hr1Var : objD;
                } catch (df7 e) {
                    e = e;
                    j26Var = j26Var2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j26Var = ff7Var.X;
        try {
            fy9.e(obj);
            return obj;
        } catch (df7 e2) {
            e = e2;
        }
        if (e.U != j26Var.U) {
            throw e;
        }
        return null;
    }
}
