package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j7 extends u10 {
    public final x31 A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(es esVar, fh1 fh1Var, g32 g32Var, b52 b52Var, s62 s62Var, h72 h72Var, ra6 ra6Var, MIRepository mIRepository) {
        super(esVar, fh1Var, g32Var, b52Var, s62Var, h72Var, ra6Var, mIRepository);
        ra6Var.getClass();
        esVar.getClass();
        mIRepository.getClass();
        fh1Var.getClass();
        g32Var.getClass();
        h72Var.getClass();
        s62Var.getClass();
        b52Var.getClass();
        this.A = x31.W;
        k();
    }

    @Override // defpackage.u10, defpackage.cu7
    public final void d() {
        j7 j7Var;
        List list;
        if (((n31) this.o.U.getValue()).f && ((list = ((y31) this.p.U.getValue()).b) == null || list.isEmpty())) {
            long j = this.w;
            da2 da2Var = af2.a;
            j7Var = this;
            t7a.e(l69.a(o92.W), null, null, new i6(j7Var, j, null, 2), 3);
        } else {
            j7Var = this;
        }
        super.d();
    }

    @Override // defpackage.u10
    public final x31 l() {
        return this.A;
    }

    public final void x() {
        t04 t04Var = this.f;
        rp1 rp1Var = null;
        if (t04Var != null) {
            t04Var.m(null);
        }
        xq7.I(this, new j10(this, rp1Var, 3));
    }
}
