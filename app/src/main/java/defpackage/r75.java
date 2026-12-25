package defpackage;

import com.pryshedko.mtisland.service.NotificationService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r75 extends sp1 {
    public mw5 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ NotificationService Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r75(NotificationService notificationService, sp1 sp1Var) {
        super(sp1Var);
        this.Z = notificationService;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return NotificationService.c(this.Z, this);
    }
}
