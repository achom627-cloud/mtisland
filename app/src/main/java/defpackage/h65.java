package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h65 implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h65(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((q65) obj).g();
                break;
            case 1:
                ((q65) obj).g();
                break;
            default:
                ((oy4) obj).setValue(Boolean.TRUE);
                break;
        }
    }
}
