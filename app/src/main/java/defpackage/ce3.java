package defpackage;

import com.pryshedko.mtisland.service.GlobalActionBarService;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ce3 extends e67 implements q93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public /* synthetic */ Object b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ce3(Object obj, rp1 rp1Var, int i) {
        super(5, rp1Var);
        this.Y = i;
        this.d0 = obj;
    }

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj6 = this.d0;
        switch (i) {
            case 0:
                ((Boolean) obj4).getClass();
                ce3 ce3Var = new ce3((GlobalActionBarService) obj6, (rp1) obj5, 0);
                ce3Var.a0 = (hf5) obj;
                ce3Var.b0 = (ie3) obj2;
                ce3Var.c0 = (zz0) obj3;
                return ce3Var.x(mm7Var);
            default:
                ce3 ce3Var2 = new ce3((Charset) obj6, (rp1) obj5, 1);
                ce3Var2.a0 = (k92) obj2;
                ce3Var2.b0 = (ob0) obj3;
                ce3Var2.c0 = (pj7) obj4;
                return ce3Var2.x(mm7Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x007e, please report this as an issue */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        Charset charset;
        en3 en3VarY;
        String strE;
        gp1 gp1VarA;
        Charset charsetA;
        eg4 eg4Var;
        int i = this.Y;
        Object obj2 = this.d0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                GlobalActionBarService globalActionBarService = (GlobalActionBarService) obj2;
                hf5 hf5Var = (hf5) this.a0;
                ie3 ie3Var = (ie3) this.b0;
                zz0 zz0Var = (zz0) this.c0;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    globalActionBarService.c().a(ie3Var);
                    da2 da2Var = af2.a;
                    ei3 ei3Var = yj4.a.Z;
                    q5 q5Var = new q5((rp1) null, globalActionBarService, ie3Var, hf5Var, zz0Var);
                    this.a0 = null;
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = 1;
                    if (t7a.g(ei3Var, q5Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
            default:
                k92 k92Var = (k92) this.a0;
                ob0 ob0Var = (ob0) this.b0;
                pj7 pj7Var = (pj7) this.c0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    d90 d90Var = (d90) obj;
                    charset = (Charset) obj2;
                    en3VarY = k92Var.y();
                    eg4 eg4Var2 = fo3.a;
                    strE = en3VarY.d().a().e("Content-Type");
                    if (strE != null) {
                        gp1 gp1Var = gp1.e;
                        gp1VarA = g59.a(strE);
                    } else {
                        gp1VarA = null;
                    }
                    charsetA = gp1VarA != null ? jp1.a(gp1VarA) : null;
                    if (charsetA != null) {
                        charset = charsetA;
                    }
                    eg4Var = fo3.a;
                    if (dba.a(eg4Var)) {
                        eg4Var.f("Reading response body for " + en3VarY.c().T() + " as String with charset " + charset);
                    }
                    return u6a.h(d90Var, charset, 2);
                }
                fy9.e(obj);
                if (pj7Var.a.equals(m26.a(String.class))) {
                    this.a0 = k92Var;
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = 1;
                    obj = z7a.j(ob0Var, this);
                    if (obj == hr1Var) {
                        return hr1Var;
                    }
                    d90 d90Var2 = (d90) obj;
                    charset = (Charset) obj2;
                    en3VarY = k92Var.y();
                    eg4 eg4Var3 = fo3.a;
                    strE = en3VarY.d().a().e("Content-Type");
                    if (strE != null) {
                        gp1 gp1Var2 = gp1.e;
                        gp1VarA = g59.a(strE);
                    } else {
                        gp1VarA = null;
                    }
                    if (gp1VarA != null) {
                    }
                    if (charsetA != null) {
                        charset = charsetA;
                    }
                    eg4Var = fo3.a;
                    if (dba.a(eg4Var)) {
                        eg4Var.f("Reading response body for " + en3VarY.c().T() + " as String with charset " + charset);
                    }
                    return u6a.h(d90Var2, charset, 2);
                }
                return null;
        }
    }
}
