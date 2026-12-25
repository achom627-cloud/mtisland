package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w7 extends u10 {
    public final v22 A;
    public final x31 B;
    public final g06 C;
    public final t13 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(ra6 ra6Var, es esVar, MIRepository mIRepository, fh1 fh1Var, g32 g32Var, v22 v22Var, h72 h72Var, s62 s62Var, b52 b52Var) {
        super(esVar, fh1Var, g32Var, b52Var, s62Var, h72Var, ra6Var, mIRepository);
        ra6Var.getClass();
        esVar.getClass();
        mIRepository.getClass();
        fh1Var.getClass();
        g32Var.getClass();
        v22Var.getClass();
        h72Var.getClass();
        s62Var.getClass();
        b52Var.getClass();
        this.A = v22Var;
        this.B = x31.X;
        ov1 ov1Var = v22Var.a;
        this.C = pz9.s(new h12(ov1Var.v(), v22Var, 2), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), Integer.valueOf(Build.VERSION.SDK_INT >= 33 ? 90 : 255));
        k();
        this.D = pz9.i(new h12(ov1Var.v(), v22Var, 3));
    }

    @Override // defpackage.u10
    public final x31 l() {
        return this.B;
    }
}
