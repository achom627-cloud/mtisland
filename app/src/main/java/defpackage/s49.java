package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s49 {
    public static final ij1 a = new ij1(-1419151563, false, new vj1());
    public static kt3 b;
    public static kt3 c;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(16.0f, 1.0f, 4.0f, 1.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.g(2.0f);
        bj5VarK.h(4.0f, 3.0f);
        bj5VarK.g(12.0f);
        bj5VarK.h(16.0f, 1.0f);
        bj5VarK.c();
        bj5VarK.j(19.0f, 5.0f);
        bj5VarK.h(8.0f, 5.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(11.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 7.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 19.0f, 21.0f, 8.0f, 21.0f);
        uq1.A(bj5VarK, 8.0f, 7.0f, 11.0f, 14.0f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Wifi", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(2.06f, 10.06f);
        bj5VarI.e(0.51f, 0.51f, 1.32f, 0.56f, 1.87f, 0.1f);
        bj5VarI.e(4.67f, -3.84f, 11.45f, -3.84f, 16.13f, -0.01f);
        bj5VarI.e(0.56f, 0.46f, 1.38f, 0.42f, 1.89f, -0.09f);
        bj5VarI.e(0.59f, -0.59f, 0.55f, -1.57f, -0.1f, -2.1f);
        bj5VarI.e(-5.71f, -4.67f, -13.97f, -4.67f, -19.69f, 0.0f);
        bj5VarI.e(-0.65f, 0.52f, -0.7f, 1.5f, -0.1f, 2.1f);
        kq5.C(bj5VarI, 9.82f, 17.82f, 1.47f, 1.47f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.i(1.47f, -1.47f);
        bj5VarI.e(0.47f, -0.47f, 0.37f, -1.28f, -0.23f, -1.59f);
        bj5VarI.e(-1.22f, -0.63f, -2.68f, -0.63f, -3.91f, 0.0f);
        bj5VarI.e(-0.57f, 0.31f, -0.68f, 1.12f, -0.21f, 1.59f);
        bj5VarI.c();
        bj5VarI.j(6.09f, 14.09f);
        bj5VarI.e(0.49f, 0.49f, 1.26f, 0.54f, 1.83f, 0.13f);
        bj5VarI.e(2.44f, -1.73f, 5.72f, -1.73f, 8.16f, 0.0f);
        bj5VarI.e(0.57f, 0.4f, 1.34f, 0.36f, 1.83f, -0.13f);
        bj5VarI.i(0.01f, -0.01f);
        bj5VarI.e(0.6f, -0.6f, 0.56f, -1.62f, -0.13f, -2.11f);
        bj5VarI.e(-3.44f, -2.49f, -8.13f, -2.49f, -11.58f, 0.0f);
        bj5VarI.e(-0.69f, 0.5f, -0.73f, 1.51f, -0.12f, 2.12f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final void c(Context context) {
        try {
            context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)));
        } catch (Throwable unused) {
        }
    }

    public static final kl0 d(String str, z83 z83Var, z83 z83Var2, ra3 ra3Var, int i) {
        Context context = (Context) ra3Var.j(id.b);
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = a5a.k(z83Var.n(context));
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO2);
        }
        oy4 oy4Var2 = (oy4) objO2;
        boolean zH = ra3Var.h(context);
        Object objO3 = ra3Var.O();
        if (zH || objO3 == lo8Var) {
            objO3 = new e5(24, oy4Var, (Object) z83Var, (Object) context);
            ra3Var.k0(objO3);
        }
        xq7.c((x83) objO3, ra3Var, 0);
        b4 b4Var = new b4(3);
        boolean zH2 = ra3Var.h(context);
        Object objO4 = ra3Var.O();
        if (zH2 || objO4 == lo8Var) {
            n7 n7Var = new n7(z83Var, context, oy4Var, oy4Var2, 17);
            ra3Var.k0(n7Var);
            objO4 = n7Var;
        }
        cl4 cl4VarQ = pz9.q(b4Var, (z83) objO4, ra3Var, 0);
        boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
        boolean zH3 = ra3Var.h(cl4VarQ) | ((((i & 14) ^ 6) > 4 && ra3Var.f(str)) || (i & 6) == 4);
        Object objO5 = ra3Var.O();
        if (zH3 || objO5 == lo8Var) {
            n7 n7Var2 = new n7(str, z83Var2, cl4VarQ, oy4Var2, 18);
            ra3Var.k0(n7Var2);
            objO5 = n7Var2;
        }
        z83 z83Var3 = (z83) objO5;
        z83Var3.getClass();
        kl0 kl0Var = new kl0();
        kl0Var.a = zBooleanValue;
        kl0Var.b = z83Var3;
        return kl0Var;
    }
}
