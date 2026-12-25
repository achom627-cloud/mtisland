package defpackage;

import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h38 extends n38 {
    public final /* synthetic */ Intent U;
    public final /* synthetic */ GoogleApiActivity V;

    public h38(Intent intent, GoogleApiActivity googleApiActivity) {
        this.U = intent;
        this.V = googleApiActivity;
    }

    @Override // defpackage.n38
    public final void a() {
        Intent intent = this.U;
        if (intent != null) {
            this.V.startActivityForResult(intent, 2);
        }
    }
}
