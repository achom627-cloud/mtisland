package defpackage;

import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class np4 extends MediaController.Callback {
    public final /* synthetic */ cv5 a;
    public final /* synthetic */ pp4 b;
    public final /* synthetic */ j26 c;
    public final /* synthetic */ j26 d;
    public final /* synthetic */ ez4 e;
    public final /* synthetic */ gp4 f;
    public final /* synthetic */ j26 g;
    public final /* synthetic */ j26 h;

    public np4(cv5 cv5Var, pp4 pp4Var, j26 j26Var, j26 j26Var2, ez4 ez4Var, gp4 gp4Var, j26 j26Var3, j26 j26Var4) {
        this.a = cv5Var;
        this.b = pp4Var;
        this.c = j26Var;
        this.d = j26Var2;
        this.e = ez4Var;
        this.f = gp4Var;
        this.g = j26Var3;
        this.h = j26Var4;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        j26 j26Var = this.h;
        pp4 pp4Var = this.b;
        j26 j26Var2 = this.c;
        j26 j26Var3 = this.d;
        ez4 ez4Var = this.e;
        gp4 gp4Var = this.f;
        j26 j26Var4 = this.g;
        cv5 cv5Var = this.a;
        t7a.e(cv5Var, null, null, new jk0(pp4Var, j26Var2, j26Var3, ez4Var, gp4Var, j26Var4, cv5Var, j26Var, null), 3);
    }
}
