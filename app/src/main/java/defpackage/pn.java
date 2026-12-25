package defpackage;

import com.pryshedko.mtisland.AppActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pn implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ AppActivity V;

    public /* synthetic */ pn(AppActivity appActivity, int i) {
        this.U = i;
        this.V = appActivity;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        AppActivity appActivity = this.V;
        switch (i) {
            case 0:
                return appActivity.e();
            case 1:
                return appActivity.h();
            default:
                return appActivity.f();
        }
    }
}
