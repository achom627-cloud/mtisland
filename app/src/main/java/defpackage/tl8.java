package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tl8 extends wc8 {
    public static final pc8 i = pc8.b("pick_first: attempting to connect");
    public final nc8 f;
    public tc8 g;
    public db8 h = db8.X;

    public tl8(nc8 nc8Var) {
        this.f = nc8Var;
    }

    @Override // defpackage.wc8
    public final pe8 a(sc8 sc8Var) {
        Boolean bool;
        List listD = sc8Var.a;
        if (listD.isEmpty()) {
            pe8 pe8Var = pe8.n;
            String strValueOf = String.valueOf(listD);
            String string = sc8Var.b.a.toString();
            pe8 pe8VarE = pe8Var.e(hi0.m(new StringBuilder(strValueOf.length() + 55 + string.length()), "NameResolver returned no usable address. addrs=", strValueOf, ", attrs=", string));
            b(pe8VarE);
            return pe8VarE;
        }
        Object obj = sc8Var.c;
        if ((obj instanceof rl8) && (bool = ((rl8) obj).a) != null && bool.booleanValue()) {
            listD = ql8.d(listD, new Random());
        }
        tc8 tc8Var = this.g;
        if (tc8Var == null) {
            kc8 kc8Var = new kc8();
            c89.e("addrs is empty", !listD.isEmpty());
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listD));
            kc8Var.a = listUnmodifiableList;
            uu4 uu4Var = new uu4(listUnmodifiableList, kc8Var.b, kc8Var.c);
            nc8 nc8Var = this.f;
            tc8 tc8VarA = nc8Var.a(uu4Var);
            tc8VarA.a(new i58(this, tc8VarA, false));
            this.g = tc8VarA;
            mc8 mc8Var = new mc8(i);
            db8 db8Var = db8.U;
            this.h = db8Var;
            nc8Var.b(db8Var, mc8Var);
            tc8VarA.c();
        } else {
            tc8Var.d(listD);
        }
        return pe8.e;
    }

    @Override // defpackage.wc8
    public final void b(pe8 pe8Var) {
        tc8 tc8Var = this.g;
        if (tc8Var != null) {
            tc8Var.b();
            this.g = null;
        }
        mc8 mc8Var = new mc8(pc8.a(pe8Var));
        db8 db8Var = db8.W;
        this.h = db8Var;
        this.f.b(db8Var, mc8Var);
    }

    @Override // defpackage.wc8
    public final void c() {
        tc8 tc8Var = this.g;
        if (tc8Var != null) {
            tc8Var.b();
            this.g = null;
        }
    }
}
