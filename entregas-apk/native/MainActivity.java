package br.com.vanessadoces.entregas;

import android.graphics.Color;
import android.os.Bundle;
import android.view.WindowManager;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(NativoPlugin.class);
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        /* as barras do sistema (a da multimídia, com voltar/início/apps) continuam visíveis e clicáveis:
           o app ocupa só o espaço que sobra abaixo delas, na mesma cor do cabeçalho */
        try {
            getWindow().setStatusBarColor(Color.parseColor("#6B3F20"));
            getWindow().setNavigationBarColor(Color.parseColor("#6B3F20"));
        } catch (Throwable ignorado) { }
    }
}
