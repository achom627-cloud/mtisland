package defpackage;

import com.pryshedko.mtisland.AppActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class on extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public Object b0;
    public Object c0;
    public Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on(q05 q05Var, boolean z, AppActivity appActivity, oy4 oy4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.b0 = q05Var;
        this.a0 = z;
        this.c0 = appActivity;
        this.d0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((on) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        switch (i) {
            case 0:
                return new on((q05) this.b0, this.a0, (AppActivity) this.c0, (oy4) this.d0, rp1Var);
            case 1:
                return new on(z, (fi5) this.d0, rp1Var);
            case 2:
                return new on(this.a0, (qx0) this.b0, (hr0) this.c0, (us6) this.d0, rp1Var, 2);
            case 3:
                return new on(this.a0, (c84) this.b0, (d03) this.c0, (tg3) this.d0, rp1Var, 3);
            case 4:
                return new on((c17) this.b0, (l07) this.c0, (m07) this.d0, this.a0, rp1Var);
            default:
                return new on((oy4) this.b0, z, (nx4) this.c0, rp1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
    
        if (r0 == r8) goto L48;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.on.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on(oy4 oy4Var, boolean z, nx4 nx4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 5;
        this.b0 = oy4Var;
        this.a0 = z;
        this.c0 = nx4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on(c17 c17Var, l07 l07Var, m07 m07Var, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 4;
        this.b0 = c17Var;
        this.c0 = l07Var;
        this.d0 = m07Var;
        this.a0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on(boolean z, fi5 fi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.a0 = z;
        this.d0 = fi5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on(boolean z, Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = z;
        this.b0 = obj;
        this.c0 = obj2;
        this.d0 = obj3;
    }
}
