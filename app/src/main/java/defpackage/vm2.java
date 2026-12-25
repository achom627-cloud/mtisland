package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vm2 extends View {
    public final /* synthetic */ d00 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm2(d00 d00Var, Context context) {
        super(context);
        this.U = d00Var;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.U.run();
    }
}
