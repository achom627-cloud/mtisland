package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c8a {
    public static kt3 a;
    public static kt3 b;

    public static void a(InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = inputStream.read(bArr);
        while (i >= 0) {
            byteArrayOutputStream.write(bArr, 0, i);
            i = inputStream.read(bArr);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Layers", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(11.99f, 18.54f, -7.37f, -5.73f);
        bj5VarW.h(3.0f, 14.07f);
        bj5VarW.i(9.0f, 7.0f);
        j33.t(bj5VarW, 9.0f, -7.0f, -1.63f, -1.27f);
        bj5VarW.j(12.0f, 16.0f);
        bj5VarW.i(7.36f, -5.73f);
        bj5VarW.h(21.0f, 9.0f);
        bj5VarW.i(-9.0f, -7.0f);
        bj5VarW.i(-9.0f, 7.0f);
        j33.x(bj5VarW, 1.63f, 1.27f, 12.0f, 16.0f);
        bj5VarW.j(12.0f, 4.53f);
        bj5VarW.h(17.74f, 9.0f);
        bj5VarW.h(12.0f, 13.47f);
        hi0.A(bj5VarW, 6.26f, 9.0f, 12.0f, 4.53f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SystemUpdate", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(17.0f, 1.01f, 7.0f, 1.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(18.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(19.0f, 3.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
        hi0.y(bj5VarK, 17.0f, 19.0f, 7.0f, 19.0f);
        uq1.A(bj5VarK, 7.0f, 5.0f, 10.0f, 14.0f);
        bj5VarK.j(16.0f, 13.0f);
        uq1.C(bj5VarK, -3.0f, 13.0f, 8.0f, -2.0f);
        bj5VarK.o(5.0f);
        bj5VarK.h(8.0f, 13.0f);
        j33.t(bj5VarK, 4.0f, 4.0f, 4.0f, -4.0f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final byte[] d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        a(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }
}
