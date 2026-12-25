package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mj4 extends sp1 {
    public Context X;
    public List Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ MIRepository a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj4(MIRepository mIRepository, sp1 sp1Var) {
        super(sp1Var);
        this.a0 = mIRepository;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return this.a0.s(null, this);
    }
}
