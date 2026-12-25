package defpackage;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oo4 extends MediaController.Callback {
    public final /* synthetic */ j26 a;
    public final /* synthetic */ cv5 b;
    public final /* synthetic */ ez4 c;
    public final /* synthetic */ j26 d;
    public final /* synthetic */ j26 e;
    public final /* synthetic */ pp4 f;

    public oo4(j26 j26Var, cv5 cv5Var, ez4 ez4Var, j26 j26Var2, j26 j26Var3, pp4 pp4Var) {
        this.a = j26Var;
        this.b = cv5Var;
        this.c = ez4Var;
        this.d = j26Var2;
        this.e = j26Var3;
        this.f = pp4Var;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        j26 j26Var = this.a;
        t04 t04Var = (t04) j26Var.U;
        if (t04Var != null) {
            t04Var.m(null);
        }
        pp4 pp4Var = this.f;
        ez4 ez4Var = this.c;
        j26 j26Var2 = this.d;
        j26 j26Var3 = this.e;
        cv5 cv5Var = this.b;
        j26Var.U = t7a.e(cv5Var, null, null, new mo4(ez4Var, j26Var2, j26Var3, cv5Var, pp4Var, (rp1) null), 3);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        pp4 pp4Var = this.f;
        ez4 ez4Var = this.c;
        j26 j26Var = this.e;
        j26 j26Var2 = this.d;
        cv5 cv5Var = this.b;
        t7a.e(cv5Var, null, null, new mo4(ez4Var, j26Var, j26Var2, pp4Var, cv5Var, (rp1) null), 3);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        j26 j26Var = this.e;
        ez4 ez4Var = this.c;
        j26 j26Var2 = this.d;
        cv5 cv5Var = this.b;
        t7a.e(cv5Var, null, null, new no4(ez4Var, j26Var2, j26Var, cv5Var, (rp1) null), 3);
    }
}
