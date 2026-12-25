package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bb8 {
    public static final bb8 b = new bb8(new ya8(), za8.a);
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public bb8(ab8... ab8VarArr) {
        for (int i = 0; i < 2; i++) {
            ab8 ab8Var = ab8VarArr[i];
            this.a.put(ab8Var.zza(), ab8Var);
        }
    }
}
