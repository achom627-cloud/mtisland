package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gaa {
    public static kt3 a;

    public static final void a(int i) {
        if (i >= 1) {
            return;
        }
        ev2.g(kq5.n("Expected positive parallelism level, but got ", i));
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Cancel", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
        bj5VarI.m(4.47f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.47f, 10.0f, -10.0f);
        bj5VarI.l(17.53f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(16.3f, 16.3f);
        bj5VarI.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        bj5VarI.h(12.0f, 13.41f);
        bj5VarI.h(9.11f, 16.3f);
        bj5VarI.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.h(10.59f, 12.0f);
        bj5VarI.h(7.7f, 9.11f);
        bj5VarI.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarI.h(12.0f, 10.59f);
        bj5VarI.i(2.89f, -2.89f);
        bj5VarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.h(13.41f, 12.0f);
        bj5VarI.i(2.89f, 2.89f);
        bj5VarI.e(0.38f, 0.38f, 0.38f, 1.02f, 0.0f, 1.41f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final String c(BufferedReader bufferedReader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = bufferedReader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = bufferedReader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }
}
