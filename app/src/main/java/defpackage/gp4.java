package defpackage;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gp4 extends MediaController.Callback {
    public final /* synthetic */ cv5 a;
    public final /* synthetic */ ez4 b;
    public final /* synthetic */ j26 c;
    public final /* synthetic */ j26 d;
    public final /* synthetic */ j26 e;

    public gp4(cv5 cv5Var, ez4 ez4Var, j26 j26Var, j26 j26Var2, j26 j26Var3) {
        this.a = cv5Var;
        this.b = ez4Var;
        this.c = j26Var;
        this.d = j26Var2;
        this.e = j26Var3;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        j26 j26Var = this.d;
        ez4 ez4Var = this.b;
        j26 j26Var2 = this.c;
        cv5 cv5Var = this.a;
        t7a.e(cv5Var, null, null, new fp4(ez4Var, j26Var2, cv5Var, this.e, j26Var, null), 3);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        ez4 ez4Var = this.b;
        j26 j26Var = this.c;
        j26 j26Var2 = this.d;
        cv5 cv5Var = this.a;
        t7a.e(cv5Var, null, null, new fp4(ez4Var, j26Var, j26Var2, cv5Var, this.e, null, 2), 3);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        j26 j26Var = this.d;
        ez4 ez4Var = this.b;
        j26 j26Var2 = this.c;
        cv5 cv5Var = this.a;
        t7a.e(cv5Var, null, null, new no4(ez4Var, j26Var2, cv5Var, j26Var, (rp1) null), 3);
    }
}
