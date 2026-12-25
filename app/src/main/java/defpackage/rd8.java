package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rd8 {
    public static rd8 e;
    public final Object a = new Object();
    public final HashSet b = new HashSet();
    public dd8[] c = new dd8[5];
    public int d;

    public static synchronized rd8 a() {
        try {
            if (e == null) {
                e = new rd8();
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public final dd8 b(String str, ArrayList arrayList, ArrayList arrayList2) {
        dd8 dd8Var;
        c89.e("missing metric name", !a89.f(str));
        synchronized (this.a) {
            try {
                HashSet hashSet = this.b;
                if (hashSet.contains(str)) {
                    StringBuilder sb = new StringBuilder(str.length() + 32);
                    sb.append("Metric with name ");
                    sb.append(str);
                    sb.append(" already exists");
                    throw new IllegalStateException(sb.toString());
                }
                int i = this.d;
                int i2 = i + 1;
                dd8[] dd8VarArr = this.c;
                if (i2 == dd8VarArr.length) {
                    this.c = (dd8[]) Arrays.copyOf(dd8VarArr, dd8VarArr.length + 5);
                }
                dd8Var = new dd8(i, str, arrayList, arrayList2);
                this.c[i] = dd8Var;
                hashSet.add(str);
                this.d++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dd8Var;
    }
}
