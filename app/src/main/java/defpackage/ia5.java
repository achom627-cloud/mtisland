package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ia5 extends e67 implements n93 {
    public Closeable Y;
    public xq1 Z;
    public eb0 a0;
    public uw b0;
    public s90 c0;
    public h26 d0;
    public int e0;
    public int f0;
    public int g0;
    public /* synthetic */ Object h0;
    public final /* synthetic */ s90 i0;
    public final /* synthetic */ xq1 j0;
    public final /* synthetic */ eb0 k0;
    public final /* synthetic */ uw l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia5(s90 s90Var, xq1 xq1Var, eb0 eb0Var, uw uwVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.i0 = s90Var;
        this.j0 = xq1Var;
        this.k0 = eb0Var;
        this.l0 = uwVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ia5) v((rp1) obj2, (o08) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        ia5 ia5Var = new ia5(this.i0, this.j0, this.k0, this.l0, rp1Var);
        ia5Var.h0 = obj;
        return ia5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.nio.channels.Channel, s90] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        Closeable closeable;
        int i;
        xq1 xq1Var;
        eb0 eb0Var;
        uw uwVar;
        ?? r3;
        h26 h26Var;
        int i2;
        o08 o08Var = (o08) this.h0;
        int i3 = this.g0;
        Throwable th = null;
        try {
            if (i3 == 0) {
                fy9.e(obj);
                closeable = this.i0;
                h26 h26Var2 = new h26();
                i = 0;
                xq1Var = this.j0;
                eb0Var = this.k0;
                uwVar = this.l0;
                r3 = closeable;
                h26Var = h26Var2;
                i2 = 0;
            } else {
                if (i3 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.f0;
                int i4 = this.e0;
                h26Var = this.d0;
                s90 s90Var = this.c0;
                uwVar = this.b0;
                eb0 eb0Var2 = this.a0;
                xq1 xq1Var2 = this.Z;
                closeable = this.Y;
                fy9.e(obj);
                eb0Var = eb0Var2;
                xq1Var = xq1Var2;
                i2 = i4;
                r3 = s90Var;
            }
            while (r3.isOpen() && u6a.g(xq1Var) && h26Var.U >= 0) {
                int iH = g8a.h(eb0Var, new n7(h26Var, (s90) r3, o08Var, uwVar, xq1Var));
                eb0Var.getClass();
                Throwable thB = eb0Var.b();
                if (thB != null) {
                    throw thB;
                }
                if (iH == -1) {
                    break;
                }
                eb0Var.l();
                if (!eb0Var.m()) {
                    this.h0 = o08Var;
                    this.Y = closeable;
                    this.Z = xq1Var;
                    this.a0 = eb0Var;
                    this.b0 = uwVar;
                    this.c0 = r3;
                    this.d0 = h26Var;
                    this.e0 = i2;
                    this.f0 = i;
                    this.g0 = 1;
                    Object objF = eb0Var.f(this);
                    hr1 hr1Var = hr1.U;
                    if (objF == hr1Var) {
                        return hr1Var;
                    }
                }
            }
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th4) {
                    fv9.a(th3, th4);
                }
            }
            th = th3;
        }
        if (th == null) {
            return mm7.a;
        }
        throw th;
    }
}
