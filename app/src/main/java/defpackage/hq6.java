package defpackage;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hq6 {
    public static final ki1 b;
    public final Context a;

    static {
        p01 p01VarA = ki1.a(hq6.class);
        p01VarA.b(new hc2(1, 0, ht4.class));
        p01VarA.b(new hc2(1, 0, Context.class));
        p01VarA.e = lo8.f0;
        b = p01VarA.g();
    }

    public hq6(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }
}
