package cat.xoriguer.compactador;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(XoriguerActualitza.class);   // actualitzacions sense reinstal·lar
        super.onCreate(savedInstanceState);
        XoriguerObliga.comprova(this, "compactador");
        // «Tria un fitxer» amb Xoriguer Arxius si és instal·lat (XoriguerAPKs/plantilla/TriaAmbArxius.java)
        getBridge().getWebView().setWebChromeClient(new TriaAmbArxius(getBridge()));
    }
}
