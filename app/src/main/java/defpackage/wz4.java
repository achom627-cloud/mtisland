package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wz4 {
    public final uz4 a;
    public final j05 b;
    public final Bundle c;
    public sb4 d;
    public final c05 e;
    public final String f;
    public final Bundle g;
    public final e26 h;
    public boolean i;
    public final ic4 j;
    public sb4 k;
    public final bb6 l;
    public final g77 m;

    public wz4(uz4 uz4Var) {
        this.a = uz4Var;
        this.b = uz4Var.V;
        this.c = uz4Var.W;
        this.d = uz4Var.X;
        this.e = uz4Var.Y;
        this.f = uz4Var.Z;
        this.g = uz4Var.a0;
        this.h = new e26(new za6(uz4Var, new fa5(13, uz4Var)), 3);
        g77 g77Var = new g77(new e04(24));
        this.j = new ic4(uz4Var, true);
        this.k = sb4.V;
        this.l = (bb6) g77Var.getValue();
        this.m = new g77(new e04(25));
    }

    public final Bundle a() {
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
        bundleA.putAll(bundle);
        return bundleA;
    }

    public final void b() {
        if (!this.i) {
            e26 e26Var = this.h;
            e26Var.n();
            this.i = true;
            if (this.e != null) {
                oj9.d(this.a);
            }
            e26Var.o(this.g);
        }
        int iOrdinal = this.d.ordinal();
        int iOrdinal2 = this.k.ordinal();
        ic4 ic4Var = this.j;
        if (iOrdinal < iOrdinal2) {
            ic4Var.g(this.d);
        } else {
            ic4Var.g(this.k);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m26.a(uz4.class).d());
        sb.append("(" + this.f + ')');
        sb.append(" destination=");
        sb.append(this.b);
        return sb.toString();
    }
}
