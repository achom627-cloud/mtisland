package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cm9 implements yk9 {
    public final n74 a;
    public final tk9 b;

    public cm9(Context context, tk9 tk9Var) {
        this.b = tk9Var;
        kc0 kc0Var = kc0.e;
        mi7.b(context);
        uu4 uu4VarC = mi7.a().c(kc0Var);
        if (kc0.d.contains(new as2("json"))) {
            new n74(new vl9(0, uu4VarC));
        }
        this.a = new n74(new vl9(1, uu4VarC));
    }

    @Override // defpackage.yk9
    public final void a(i58 i58Var) {
        li7 li7Var = (li7) this.a.get();
        sv4 sv4Var = sv4.d0;
        h49 h49Var = (h49) i58Var.U;
        ((ev1) i58Var.V).i = false;
        ev1 ev1Var = (ev1) i58Var.V;
        ev1Var.g = Boolean.FALSE;
        h49Var.U = new lh9(ev1Var);
        try {
            tm9.l();
            w99 w99Var = new w99(h49Var);
            uu4 uu4Var = new uu4(23);
            sv4Var.h(uu4Var);
            HashMap map = new HashMap((HashMap) uu4Var.V);
            HashMap map2 = new HashMap((HashMap) uu4Var.W);
            na8 na8Var = (na8) uu4Var.X;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                kb8 kb8Var = new kb8(byteArrayOutputStream, map, map2, na8Var);
                w85 w85Var = (w85) map.get(w99.class);
                if (w85Var == null) {
                    throw new bs2("No encoder for ".concat(String.valueOf(w99.class)));
                }
                w85Var.a(w99Var, kb8Var);
                li7Var.a(new nw(byteArrayOutputStream.toByteArray(), mu5.V));
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
