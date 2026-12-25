package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v6a {
    public static vu8 k;
    public static final iv8 l;
    public final String a;
    public final String b;
    public final l6a c;
    public final hq6 d;
    public final w5a e;
    public final w5a f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        l = new iv8(0, objArr);
    }

    public v6a(Context context, hq6 hq6Var, l6a l6aVar, String str) {
        this.a = context.getPackageName();
        this.b = bi1.a(context);
        this.d = hq6Var;
        this.c = l6aVar;
        m7a.B();
        this.g = str;
        i36 i36VarN = i36.N();
        gi3 gi3Var = new gi3(6, this);
        i36VarN.getClass();
        this.e = i36.T(gi3Var);
        i36 i36VarN2 = i36.N();
        Objects.requireNonNull(hq6Var);
        b68 b68Var = new b68(hq6Var, 3);
        i36VarN2.getClass();
        this.f = i36.T(b68Var);
        iv8 iv8Var = l;
        this.h = iv8Var.containsKey(str) ? gm2.d(context, (String) iv8Var.get(str), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * ((double) arrayList.size()))) - 1, 0))).longValue();
    }

    public final void b(t6a t6aVar, cw9 cw9Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (d(cw9Var, jElapsedRealtime)) {
            this.i.put(cw9Var, Long.valueOf(jElapsedRealtime));
            u09.U.execute(new s51((Object) this, (Object) t6aVar.zza(), (Object) cw9Var, (Serializable) c(), 6));
        }
    }

    public final String c() {
        w5a w5aVar = this.e;
        if (w5aVar.f()) {
            return (String) w5aVar.d();
        }
        return ob4.c.a(this.g);
    }

    public final boolean d(cw9 cw9Var, long j) {
        HashMap map = this.i;
        return map.get(cw9Var) == null || j - ((Long) map.get(cw9Var)).longValue() > 30000;
    }
}
