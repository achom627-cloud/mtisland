package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b7a {
    public static kt3 a;

    public static final void a(lu4 lu4Var, o9 o9Var, ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        ra3Var.c0(380139498);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= ra3Var.f(o9Var) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 3072) == 0) {
            i5 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            if (i4 != 0) {
                o9Var = ro3.V;
            }
            sn4 sn4VarD = o70.d(o9Var, false);
            boolean zF = ra3Var.f(sn4VarD) | ((i5 & 7168) == 2048);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new ud0(24, sn4VarD, ij1Var);
                ra3Var.k0(objO);
            }
            at9.a(lu4Var, (n93) objO, ra3Var, i5 & 14, 0);
        } else {
            ra3Var.U();
        }
        o9 o9Var2 = o9Var;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(lu4Var, o9Var2, ij1Var, i, i2);
        }
    }

    public static cu7 b(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (cu7) objNewInstance;
            } catch (IllegalAccessException e) {
                b66.i("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                b66.i("Cannot create an instance of ", cls, e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            b66.i("Cannot create an instance of ", cls, e3);
            return null;
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SubdirectoryArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(19.0f, 15.0f, -6.0f, 6.0f);
        bj5VarW.i(-1.42f, -1.42f);
        bj5VarW.h(15.17f, 16.0f);
        bj5VarW.f(4.0f);
        bj5VarW.n(4.0f);
        bj5VarW.g(2.0f);
        bj5VarW.o(10.0f);
        bj5VarW.g(9.17f);
        bj5VarW.i(-3.59f, -3.58f);
        bj5VarW.h(13.0f, 9.0f);
        bj5VarW.i(6.0f, 6.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
