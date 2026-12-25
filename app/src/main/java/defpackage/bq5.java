package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    public /* synthetic */ bq5(String str, int i) {
        this.U = i;
        this.V = str;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        boolean z;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        String str = this.V;
        switch (i) {
            case 0:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.e(zk6Var, str);
                xk6.k(zk6Var, 0);
                return mm7Var;
            case 1:
                zk6 zk6Var2 = (zk6) obj;
                zk6Var2.getClass();
                xk6.e(zk6Var2, str);
                xk6.k(zk6Var2, 0);
                return mm7Var;
            case 2:
                xk6.e((zk6) obj, str);
                return mm7Var;
            case 3:
                zk6 zk6Var3 = (zk6) obj;
                zk6Var3.getClass();
                xk6.e(zk6Var3, str);
                xk6.k(zk6Var3, 0);
                return mm7Var;
            case 4:
                zk6 zk6Var4 = (zk6) obj;
                zk6Var4.getClass();
                xk6.e(zk6Var4, str);
                xk6.k(zk6Var4, 0);
                return mm7Var;
            case 5:
                zk6 zk6Var5 = (zk6) obj;
                zk6Var5.getClass();
                xk6.e(zk6Var5, str);
                xk6.k(zk6Var5, 0);
                return mm7Var;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                if (r27.G(str2)) {
                    return str2.length() < str.length() ? str : str2;
                }
                return str.concat(str2);
            case 7:
                zk6 zk6Var6 = (zk6) obj;
                zk6Var6.getClass();
                xk6.e(zk6Var6, str);
                xk6.k(zk6Var6, 0);
                return mm7Var;
            case 8:
                zk6 zk6Var7 = (zk6) obj;
                zk6Var7.getClass();
                xk6.e(zk6Var7, str);
                return mm7Var;
            case 9:
                zk6 zk6Var8 = (zk6) obj;
                o34[] o34VarArr = xk6.a;
                yk6 yk6Var = wk6.k;
                o34 o34Var = xk6.a[3];
                te4 te4Var = new te4();
                yk6Var.getClass();
                zk6Var8.b(yk6Var, te4Var);
                xk6.h(zk6Var8, str);
                return mm7Var;
            case 10:
                zk6 zk6Var9 = (zk6) obj;
                zk6Var9.getClass();
                xk6.e(zk6Var9, str);
                xk6.k(zk6Var9, 0);
                return mm7Var;
            case 11:
                zk6 zk6Var10 = (zk6) obj;
                zk6Var10.getClass();
                xk6.e(zk6Var10, str);
                return mm7Var;
            case 12:
                zk6 zk6Var11 = (zk6) obj;
                zk6Var11.getClass();
                xk6.e(zk6Var11, str);
                xk6.k(zk6Var11, 0);
                return mm7Var;
            default:
                sx7 sx7Var = (sx7) obj;
                if (!r27.G(str)) {
                    String lowerCase = sx7Var.b.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    z = r27.w(lowerCase, str, false);
                }
                return Boolean.valueOf(z);
        }
    }
}
