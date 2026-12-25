package defpackage;

import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xo4 extends MediaController.Callback {
    public final /* synthetic */ cv5 a;
    public final /* synthetic */ pp4 b;
    public final /* synthetic */ j26 c;
    public final /* synthetic */ j26 d;
    public final /* synthetic */ ez4 e;
    public final /* synthetic */ j26 f;
    public final /* synthetic */ oo4 g;

    public xo4(cv5 cv5Var, pp4 pp4Var, j26 j26Var, j26 j26Var2, ez4 ez4Var, j26 j26Var3, oo4 oo4Var) {
        this.a = cv5Var;
        this.b = pp4Var;
        this.c = j26Var;
        this.d = j26Var2;
        this.e = ez4Var;
        this.f = j26Var3;
        this.g = oo4Var;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        pp4 pp4Var = this.b;
        j26 j26Var = this.c;
        j26 j26Var2 = this.d;
        ez4 ez4Var = this.e;
        j26 j26Var3 = this.f;
        cv5 cv5Var = this.a;
        t7a.e(cv5Var, null, null, new dr0(pp4Var, j26Var, j26Var2, ez4Var, j26Var3, cv5Var, this.g, null, 5), 3);
    }
}
