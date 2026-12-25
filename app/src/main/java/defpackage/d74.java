package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d74 implements un4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ un4 b;
    public final /* synthetic */ i74 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ un4 e;

    public /* synthetic */ d74(un4 un4Var, i74 i74Var, int i, un4 un4Var2, int i2) {
        this.a = i2;
        this.c = i74Var;
        this.d = i;
        this.e = un4Var2;
        this.b = un4Var;
    }

    @Override // defpackage.un4
    public final Map a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.a();
    }

    @Override // defpackage.un4
    public final int b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.b();
    }

    @Override // defpackage.un4
    public final int c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.c();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008b A[LOOP:0: B:11:0x002f->B:30:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008e A[SYNTHETIC] */
    @Override // defpackage.un4
    public final void d() {
        int i = this.a;
        un4 un4Var = this.e;
        int i2 = this.d;
        i74 i74Var = this.c;
        switch (i) {
            case 0:
                i74Var.Y = i2;
                un4Var.d();
                ty4 ty4Var = i74Var.g0;
                hy4 hy4Var = i74Var.f0;
                long[] jArr = hy4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j) < 128) {
                                    int i6 = (i3 << 3) + i5;
                                    Object obj = hy4Var.b[i6];
                                    l37 l37Var = (l37) hy4Var.c[i6];
                                    int iL = ty4Var.l(obj);
                                    if (iL < 0 || iL >= i74Var.Y) {
                                        if (iL >= 0) {
                                            Object[] objArr = ty4Var.U;
                                            Object obj2 = objArr[iL];
                                            objArr[iL] = at9.b;
                                        }
                                        if (i74Var.d0.b(obj)) {
                                            l37Var.a();
                                        }
                                        hy4Var.l(i6);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i4 == 8) {
                                if (i3 != length) {
                                    i3++;
                                }
                            }
                        } else if (i3 != length) {
                            i3++;
                        }
                    }
                }
                i74Var.f(i74Var.X);
                break;
            default:
                i74Var.X = i2;
                un4Var.d();
                if (i74Var.U.b0 == null) {
                    i74Var.f(i74Var.X);
                }
                break;
        }
    }

    @Override // defpackage.un4
    public final n93 e() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.e();
    }

    @Override // defpackage.un4
    public final z83 f() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.f();
    }

    @Override // defpackage.un4
    public final z83 g() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.g();
    }
}
