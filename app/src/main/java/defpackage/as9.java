package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class as9 {
    public static final sv4 a = new sv4(23);
    public static kt3 b;

    public static final void a(n97 n97Var, Context context, boolean z, String str, long j) {
        if (ad7.c(j) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        Context context2 = context;
        List list = (List) di9.a.n(context2);
        if (list.isEmpty()) {
            return;
        }
        yx4 yx4Var = n97Var.a;
        yx4 yx4Var2 = n97Var.a;
        ba7 ba7Var = ba7.b;
        yx4Var.a(ba7Var);
        int size = list.size();
        int i = 0;
        while (i < size) {
            ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            yx4Var2.a(new w97(new yu5(i), resolveInfo.loadLabel(packageManager).toString(), 0, new la4(context2, resolveInfo, z, str, j)));
            i++;
            context2 = context;
        }
        yx4Var2.a(ba7Var);
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Email", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(22.0f, 6.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.h(4.0f, 4.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(12.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(16.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        hi0.z(bj5VarI, 22.0f, 6.0f, 20.0f, 6.0f);
        bj5VarI.i(-8.0f, 5.0f);
        bj5VarI.i(-8.0f, -5.0f);
        bj5VarI.g(16.0f);
        bj5VarI.c();
        bj5VarI.j(20.0f, 18.0f);
        bj5VarI.h(4.0f, 18.0f);
        bj5VarI.h(4.0f, 8.0f);
        bj5VarI.i(8.0f, 5.0f);
        bj5VarI.i(8.0f, -5.0f);
        bj5VarI.o(10.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
