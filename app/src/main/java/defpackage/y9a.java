package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y9a {
    public static kt3 a;

    public static String a(ec0 ec0Var) {
        byte[] bArr;
        int size = ec0Var.size();
        if (size == 0) {
            bArr = xy3.a;
        } else {
            byte[] bArr2 = new byte[size];
            ec0Var.i(size, bArr2);
            bArr = bArr2;
        }
        return b(bArr);
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b : bArr) {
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

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.LibraryMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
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
        uq1.t(bj5VarK, 17.0f, 7.0f, -2.0f, 5.37f);
        bj5VarK.e(0.0f, 1.27f, -0.9f, 2.44f, -2.16f, 2.6f);
        bj5VarK.e(-1.69f, 0.23f, -3.11f, -1.25f, -2.8f, -2.95f);
        bj5VarK.e(0.2f, -1.1f, 1.18f, -1.95f, 2.3f, -2.02f);
        bj5VarK.e(0.63f, -0.04f, 1.2f, 0.16f, 1.66f, 0.51f);
        bj5VarK.h(14.0f, 6.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.c();
        bj5VarK.j(3.0f, 6.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(13.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(13.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.h(5.0f, 20.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.h(4.0f, 7.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static String d(int i) {
        return "OperatingMode(mode=" + i + ')';
    }
}
