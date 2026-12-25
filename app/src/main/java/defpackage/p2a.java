package defpackage;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p2a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SettingsRemote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarJ = j33.j(15.0f, 9.0f, 9.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarJ.o(12.0f);
        bj5VarJ.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarJ.g(6.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarJ.n(10.0f);
        bj5VarJ.d(16.0f, 9.45f, 15.55f, 9.0f, 15.0f, 9.0f);
        bj5VarJ.c();
        bj5VarJ.j(12.0f, 14.25f);
        bj5VarJ.e(-0.69f, 0.0f, -1.25f, -0.56f, -1.25f, -1.25f);
        bj5VarJ.m(0.56f, -1.25f, 1.25f, -1.25f);
        bj5VarJ.m(1.25f, 0.56f, 1.25f, 1.25f);
        bj5VarJ.l(12.69f, 14.25f, 12.0f, 14.25f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarK = j33.k(7.82f, 6.82f, 7.82f, 6.82f);
        bj5VarK.e(0.35f, 0.35f, 0.9f, 0.38f, 1.3f, 0.1f);
        bj5VarK.d(9.93f, 6.34f, 10.93f, 6.0f, 12.0f, 6.0f);
        bj5VarK.e(1.07f, 0.0f, 2.07f, 0.34f, 2.88f, 0.91f);
        bj5VarK.e(0.4f, 0.28f, 0.95f, 0.26f, 1.3f, -0.09f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(0.43f, -0.43f, 0.39f, -1.15f, -0.09f, -1.5f);
        bj5VarK.d(14.94f, 4.49f, 13.53f, 4.0f, 12.0f, 4.0f);
        bj5VarK.e(-1.53f, 0.0f, -2.94f, 0.49f, -4.09f, 1.32f);
        bj5VarK.d(7.42f, 5.67f, 7.39f, 6.39f, 7.82f, 6.82f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarI = j33.i(12.0f, 0.0f);
        bj5VarI.d(9.36f, 0.0f, 6.94f, 0.93f, 5.05f, 2.47f);
        bj5VarI.e(-0.46f, 0.38f, -0.5f, 1.07f, -0.08f, 1.49f);
        bj5VarI.i(0.0f, 0.0f);
        bj5VarI.e(0.36f, 0.36f, 0.93f, 0.39f, 1.32f, 0.07f);
        bj5VarI.d(7.84f, 2.77f, 9.83f, 2.0f, 12.0f, 2.0f);
        bj5VarI.e(2.17f, 0.0f, 4.16f, 0.77f, 5.7f, 2.04f);
        bj5VarI.e(0.39f, 0.32f, 0.96f, 0.29f, 1.32f, -0.07f);
        bj5VarI.i(0.0f, 0.0f);
        bj5VarI.e(0.42f, -0.42f, 0.38f, -1.11f, -0.08f, -1.49f);
        bj5VarI.d(17.06f, 0.93f, 14.64f, 0.0f, 12.0f, 0.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final Shader.TileMode b(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i == 2) {
            return Shader.TileMode.MIRROR;
        }
        return i == 3 ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP;
    }
}
