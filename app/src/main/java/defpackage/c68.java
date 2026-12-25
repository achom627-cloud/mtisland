package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c68 {
    public static jx8 i;
    public static final ec8 j = ec8.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;
    public final String b;
    public final a68 c;
    public final hq6 d;
    public final w5a e;
    public final w5a f;
    public final String g;
    public final int h;

    public c68(Context context, hq6 hq6Var, a68 a68Var) {
        new HashMap();
        new HashMap();
        this.a = context.getPackageName();
        this.b = bi1.a(context);
        this.d = hq6Var;
        this.c = a68Var;
        g68.i();
        this.g = "genai-speech-recognition";
        i36 i36VarN = i36.N();
        gi3 gi3Var = new gi3(1, this);
        i36VarN.getClass();
        this.e = i36.T(gi3Var);
        i36 i36VarN2 = i36.N();
        Objects.requireNonNull(hq6Var);
        b68 b68Var = new b68(hq6Var, 0);
        i36VarN2.getClass();
        this.f = i36.T(b68Var);
        ec8 ec8Var = j;
        this.h = ec8Var.containsKey("genai-speech-recognition") ? gm2.d(context, (String) ec8Var.get("genai-speech-recognition"), false) : -1;
    }

    public final void a(cf cfVar, l4a l4aVar) throws Throwable {
        String strA;
        w5a w5aVar = this.e;
        if (w5aVar.f()) {
            strA = (String) w5aVar.d();
        } else {
            strA = ob4.c.a(this.g);
        }
        u09.U.execute(new s51((Object) this, (Object) cfVar, (Object) l4aVar, (Serializable) strA, 1));
    }
}
