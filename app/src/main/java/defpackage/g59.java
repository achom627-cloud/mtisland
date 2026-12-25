package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g59 {
    public static final ij1 a = new ij1(641200809, false, new xj1(0, (byte) 0));
    public static final /* synthetic */ int b = 0;
    public static final int c = 9;
    public static final int d = 6;
    public static final int e = 10;
    public static final int f = 5;
    public static final int g = 15;

    public static gp1 a(String str) throws hz {
        str.getClass();
        if (r27.G(str)) {
            return gp1.e;
        }
        cj3 cj3Var = (cj3) df1.P(i4a.c(str));
        String str2 = cj3Var.a;
        List list = cj3Var.b;
        int iD = r27.D(str2, '/', 0, 6);
        if (iD == -1) {
            if (oz3.d(r27.Z(str2).toString(), "*")) {
                return gp1.e;
            }
            throw new hz(str);
        }
        String string = r27.Z(r27.Y(str2, iD)).toString();
        if (string.length() == 0) {
            throw new hz(str);
        }
        String string2 = r27.Z(str2.substring(iD + 1)).toString();
        if (r27.x(string, ' ') || r27.x(string2, ' ')) {
            throw new hz(str);
        }
        if (string2.length() == 0 || r27.x(string2, '/')) {
            throw new hz(str);
        }
        return new gp1(string, string2, list);
    }

    public static final void b(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
