package defpackage;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ol9 {
    public static z1a j;
    public static final iv8 k;
    public final String a;
    public final String b;
    public final fl9 c;
    public final hq6 d;
    public final w5a e;
    public final w5a f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new iv8(1, objArr);
    }

    public ol9(Context context, hq6 hq6Var, fl9 fl9Var) {
        new HashMap();
        this.a = context.getPackageName();
        this.b = bi1.a(context);
        this.d = hq6Var;
        this.c = fl9Var;
        tm9.l();
        this.g = "vision-common";
        i36 i36VarN = i36.N();
        gi3 gi3Var = new gi3(4, this);
        i36VarN.getClass();
        this.e = i36.T(gi3Var);
        i36 i36VarN2 = i36.N();
        hq6Var.getClass();
        b68 b68Var = new b68(hq6Var, 1);
        i36VarN2.getClass();
        this.f = i36.T(b68Var);
        iv8 iv8Var = k;
        this.h = iv8Var.containsKey("vision-common") ? gm2.d(context, (String) iv8Var.get("vision-common"), false) : -1;
    }
}
