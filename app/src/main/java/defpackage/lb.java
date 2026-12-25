package defpackage;

import android.net.ssl.EchConfigList;
import android.net.ssl.InvalidEchDataException;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lb implements zw6 {
    public final /* synthetic */ int a;

    public /* synthetic */ lb(int i) {
        this.a = i;
    }

    @Override // defpackage.zw6
    public final String a(SSLSocket sSLSocket) {
        switch (this.a) {
            case 0:
                try {
                    String applicationProtocol = sSLSocket.getApplicationProtocol();
                    if (applicationProtocol == null || applicationProtocol.equals("")) {
                        return null;
                    }
                    return applicationProtocol;
                } catch (UnsupportedOperationException unused) {
                    return null;
                }
            default:
                String applicationProtocol2 = sSLSocket.getApplicationProtocol();
                if (applicationProtocol2 == null || applicationProtocol2.equals("")) {
                    return null;
                }
                return applicationProtocol2;
        }
    }

    @Override // defpackage.zw6
    public final boolean b(SSLSocket sSLSocket) {
        switch (this.a) {
            case 0:
                break;
        }
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // defpackage.zw6
    public final void c(SSLSocket sSLSocket, String str, List list, ic0 ic0Var) throws IOException {
        EchConfigList echConfigListFromBytes;
        int i = this.a;
        list.getClass();
        switch (i) {
            case 0:
                try {
                    SSLSockets.setUseSessionTickets(sSLSocket, true);
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    kb kbVar = xl5.a;
                    sSLParameters.setApplicationProtocols((String[]) z09.f(list).toArray(new String[0]));
                    sSLSocket.setSSLParameters(sSLParameters);
                    return;
                } catch (IllegalArgumentException e) {
                    throw new IOException("Android internal error", e);
                }
            default:
                SSLSockets.setUseSessionTickets(sSLSocket, true);
                try {
                    SSLParameters sSLParameters2 = sSLSocket.getSSLParameters();
                    kb kbVar2 = xl5.a;
                    sSLParameters2.setApplicationProtocols((String[]) z09.f(list).toArray(new String[0]));
                    sSLSocket.setSSLParameters(sSLParameters2);
                    if (str == null || ic0Var == null) {
                        return;
                    }
                    try {
                        echConfigListFromBytes = EchConfigList.fromBytes(ic0Var.r());
                        break;
                    } catch (InvalidEchDataException unused) {
                        echConfigListFromBytes = null;
                    }
                    if (echConfigListFromBytes != null) {
                        SSLSockets.setEchConfigList(sSLSocket, echConfigListFromBytes);
                        return;
                    }
                    return;
                } catch (IllegalArgumentException e2) {
                    throw new IOException("Android internal error", e2);
                }
        }
    }

    @Override // defpackage.zw6
    public final boolean d() {
        switch (this.a) {
            case 0:
                kb kbVar = xl5.a;
                return true;
            default:
                kb kbVar2 = xl5.a;
                return Build.VERSION.SDK_INT >= 37;
        }
    }
}
